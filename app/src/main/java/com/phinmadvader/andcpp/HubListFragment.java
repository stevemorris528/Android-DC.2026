package com.phinmadvader.andcpp;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import android.app.AlertDialog;
import com.phinvader.libjdcpp.DCUser;
import com.phinvader.libjdcpp.hub.HubAddress;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class HubListFragment extends Fragment {
    private ListView listView;

    private HubListAdapter adapter;
    private MainActivity mainActivity;
    private static final String FAVORITE_HUBS_PREF = "favorite_hubs";

    /**
     * Adds a hub to the saved hubs unless it is already there. Any address form is accepted; it is stored as
     * {@link HubAddress#id()} ("host" / "host:port" for NMDC, "adc://host:port" etc. for other protocols).
     * For NMDC a bare "host" is the hub on port 411; the same host on another port is a different hub.
     * Returns true when it was added.
     */
    public static boolean saveHub(Context c, String hubId) {
        HubAddress addr = HubAddress.tryParse(hubId);
        if (addr == null) return false;
        final String typed = hubId;
        hubId = addr.id();
        SharedPreferences prefs = c.getSharedPreferences(Constants.PREFS_NAME, Context.MODE_PRIVATE);
        Set<String> favorites = new HashSet<>(prefs.getStringSet(FAVORITE_HUBS_PREF, new HashSet<String>()));
        for (String f : favorites) {
            if (f.equals(hubId)) return false;
            HubAddress saved = HubAddress.tryParse(f);
            if (saved == null || saved.protocol != addr.protocol || !saved.host.equalsIgnoreCase(addr.host)) continue;
            if (saved.port == addr.port) return false;
        }
        favorites.add(hubId);
        HubAutoConnect.set(c, hubId, false); // a newly saved hub starts unticked: auto-connect is the user's choice
        prefs.edit().putStringSet(FAVORITE_HUBS_PREF, favorites).apply();
        if (typed.contains("://")) rememberTypedPrefix(prefs, addr, typed);
        android.util.Log.i("andcpp", "Saved hub " + hubId);
        return true;
    }

    /** The saved hub with this protocol, host and port, as it was saved; null if there is none. */
    static HubAddress savedHub(SharedPreferences prefs, HubAddress addr) {
        for (String f : prefs.getStringSet(FAVORITE_HUBS_PREF, new HashSet<String>())) {
            HubAddress saved = HubAddress.tryParse(f);
            if (addr.sameHub(saved)) return saved;
        }
        return null;
    }

    /** Removes a hub from the saved hubs (every saved form of the same protocol, host and port). */
    public static void removeSavedHub(Context c, String hubId) {
        HubAddress addr = HubAddress.tryParse(hubId);
        if (addr == null) return;
        SharedPreferences prefs = c.getSharedPreferences(Constants.PREFS_NAME, Context.MODE_PRIVATE);
        Set<String> favorites = new HashSet<>(prefs.getStringSet(FAVORITE_HUBS_PREF, new HashSet<String>()));
        boolean changed = false;
        for (String f : new ArrayList<>(favorites)) {
            if (addr.sameHub(HubAddress.tryParse(f))) {
                favorites.remove(f);
                changed = true;
            }
        }
        HubAutoConnect.set(c, hubId, false);
        forgetLoginDetails(prefs, addr);
        if (changed) {
            prefs.edit().putStringSet(FAVORITE_HUBS_PREF, favorites).apply();
            android.util.Log.i("andcpp", "Removed saved hub " + hubId);
        }
    }

    /** Reads a per-hub string pref ("favorite_nicks_", "favorite_passwords_", "hub_name_"); "" if not set. */
    static String getHubPref(SharedPreferences prefs, String prefix, String hubId) {
        HubAddress addr = HubAddress.tryParse(hubId);
        if (addr == null) return prefs.getString(prefix + hubId, "");
        for (String k : addr.prefKeys()) {
            String v = prefs.getString(prefix + k, "");
            if (v != null && !v.isEmpty()) return v;
        }
        return "";
    }

    /** Writes a per-hub string pref under the keys {@link HubAddress#prefKeysToWrite()} lists. */
    static void putHubPref(SharedPreferences.Editor editor, String prefix, String hubId, String value) {
        HubAddress addr = HubAddress.tryParse(hubId);
        if (addr == null) {
            editor.putString(prefix + hubId, value);
            return;
        }
        for (String k : addr.prefKeysToWrite()) editor.putString(prefix + k, value);
        if (addr.protocol == HubAddress.Protocol.NMDC && !addr.portExplicit) {
            editor.putString(prefix + addr.host + ":" + addr.port, value); // read first by a running session
        }
    }

    private static final String[] DETAIL_PREFIXES = {"favorite_nicks_", "favorite_passwords_", "favorite_descriptions_",
            "favorite_connections_", "hub_name_"};

    /** Delete Hub: takes the hub off the saved hubs and deletes everything stored for it. */
    static void deleteHub(Context c, String hubId) {
        HubAddress addr = HubAddress.tryParse(hubId);
        if (addr == null) return;
        removeSavedHub(c, hubId);
        SharedPreferences prefs = c.getSharedPreferences(Constants.PREFS_NAME, Context.MODE_PRIVATE);
        if (addr.protocol == HubAddress.Protocol.NMDC) {
            // Plain hubs also store details under the bare host, which the delete clears. Another saved hub on the
            // same host that relies on those first gets them under its own host:port.
            SharedPreferences.Editor editor = prefs.edit();
            for (String f : prefs.getStringSet(FAVORITE_HUBS_PREF, new HashSet<String>())) {
                HubAddress o = HubAddress.tryParse(f);
                if (o == null || o.protocol != HubAddress.Protocol.NMDC || !o.host.equalsIgnoreCase(addr.host)) continue;
                for (String prefix : DETAIL_PREFIXES) {
                    String shared = prefs.getString(prefix + o.host, "");
                    String own = prefs.getString(prefix + o.host + ":" + o.port, "");
                    String deleted = prefs.getString(prefix + addr.host + ":" + addr.port, "");
                    if (!shared.isEmpty() && own.isEmpty() && (!o.portExplicit || !shared.equals(deleted))) {
                        editor.putString(prefix + o.host + ":" + o.port, shared);
                    }
                }
            }
            editor.commit();
        }
        deleteStoredData(c, addr);
    }

    /** Once: deletes what hubs deleted before this version left behind. */
    static void deleteLeftoversOnce(Context c) {
        SharedPreferences prefs = c.getSharedPreferences(Constants.PREFS_NAME, Context.MODE_PRIVATE);
        if (prefs.getBoolean("deleted_hub_leftovers_removed", false)) return;
        deleteStoredData(c, null);
        prefs.edit().putBoolean("deleted_hub_leftovers_removed", true).apply();
    }

    /** Deletes all stored data of {@code deleted}, or with null of every hub that isn't saved. */
    private static void deleteStoredData(Context c, HubAddress deleted) {
        List<HubAddress> saved = new ArrayList<>();
        for (String f : c.getSharedPreferences(Constants.PREFS_NAME, Context.MODE_PRIVATE)
                .getStringSet(FAVORITE_HUBS_PREF, new HashSet<String>())) {
            HubAddress a = HubAddress.tryParse(f);
            if (a != null) saved.add(a);
        }
        String[][] stores = {
                {Constants.PREFS_NAME, "favorite_nicks_", "favorite_passwords_", "favorite_descriptions_",
                        "favorite_connections_", "hub_name_", "hub_kp_", KEPT_NICK, KEPT_DESCRIPTION, "hloff:", "pxhloff:"},
                {"verlihub_addon", "mode_", "class_"},
                {"verlihub_admin", "prefix_", "bot_"},
                {"ai_bot", "nick_", "ok_", "botscript:", "quizauto:"},
        };
        for (String[] store : stores) {
            SharedPreferences prefs = c.getSharedPreferences(store[0], Context.MODE_PRIVATE);
            SharedPreferences.Editor editor = prefs.edit();
            for (String key : prefs.getAll().keySet()) {
                for (int i = 1; i < store.length; i++) {
                    if (!key.startsWith(store[i])) continue;
                    HubAddress owner = HubAddress.tryParse(key.substring(store[i].length()));
                    if (owner == null) continue;
                    boolean remove = deleted == null || belongsTo(owner, deleted, store[0]);
                    if (remove && (deleted == null || store[0].equals("ai_bot"))) { // AI bot: one key for all protocols
                        for (HubAddress s : saved) if (belongsTo(owner, s, store[0])) remove = false;
                    }
                    if (remove) editor.remove(key);
                }
            }
            editor.commit();
        }
    }

    /** True if data stored under the address {@code owner} is (or may be) used by {@code hub}. */
    private static boolean belongsTo(HubAddress owner, HubAddress hub, String store) {
        if (owner.sameHub(hub)) return true;
        if (owner.protocol != HubAddress.Protocol.NMDC || !owner.host.equalsIgnoreCase(hub.host)) return false;
        if (!owner.portExplicit) return hub.protocol == HubAddress.Protocol.NMDC || !store.equals(Constants.PREFS_NAME);
        return store.equals("ai_bot") && owner.port == hub.port;
    }

    /** Per-hub copies of the login window's nick and description, so later login window entries can't change a saved hub. */
    private static final String KEPT_NICK = "kept_login_nick_";
    private static final String KEPT_DESCRIPTION = "kept_login_description_";

    /** "dchub://" or "nmdc://" as the user typed it: a plain hub is stored as host:port, so it is kept separately. */
    private static final String TYPED_PREFIX = "typed_prefix_";

    static void rememberTypedPrefix(SharedPreferences prefs, HubAddress addr, String typed) {
        if (addr.protocol != HubAddress.Protocol.NMDC) return; // the others are stored with their prefix
        String t = typed.trim();
        int sep = t.indexOf("://");
        prefs.edit().putString(TYPED_PREFIX + keptKey(addr), sep >= 0 ? t.substring(0, sep + 3) : "").apply();
    }

    /** A hub's address for display, with the prefix it was entered with. */
    static String shownAddress(SharedPreferences prefs, String hubId) {
        HubAddress addr = HubAddress.tryParse(hubId);
        if (addr == null || addr.protocol != HubAddress.Protocol.NMDC || hubId.contains("://")) return hubId;
        return prefs.getString(TYPED_PREFIX + keptKey(addr), "") + hubId;
    }

    private static String keptKey(HubAddress addr) {
        return (addr.protocol == HubAddress.Protocol.NMDC ? addr.host + ":" + addr.port : addr.prefKey())
                .toLowerCase(java.util.Locale.ROOT);
    }

    /** The login nick this saved hub was saved with; "" if none is kept. */
    static String keptNick(SharedPreferences prefs, HubAddress addr) {
        return addr == null ? "" : prefs.getString(KEPT_NICK + keptKey(addr), "");
    }

    /** The login description this saved hub was saved with (may be blank); null if none is kept. */
    static String keptDescription(SharedPreferences prefs, HubAddress addr) {
        return addr == null ? null : prefs.getString(KEPT_DESCRIPTION + keptKey(addr), null);
    }

    static void keepLoginDetails(SharedPreferences.Editor editor, HubAddress addr, String nick, String description) {
        if (addr == null) return;
        if (nick != null && !nick.trim().isEmpty()) editor.putString(KEPT_NICK + keptKey(addr), nick.trim());
        editor.putString(KEPT_DESCRIPTION + keptKey(addr), description == null ? "" : description.trim());
    }

    /** Call before the login window stores new entries: saved hubs still using the old ones keep them. */
    static void keepLoginDetailsForSavedHubs(SharedPreferences prefs) {
        String nick = prefs.getString(Constants.SETTINGS_NICK_KEY, "");
        if (nick.trim().isEmpty()) return; // the login window has not been used yet
        String description = prefs.getString(Constants.SETTINGS_DESCRIPTION_KEY, Constants.DEFAULT_DESCRIPTION);
        SharedPreferences.Editor editor = prefs.edit();
        for (String hub : prefs.getStringSet(FAVORITE_HUBS_PREF, new HashSet<String>())) {
            HubAddress addr = HubAddress.tryParse(hub);
            if (addr != null && keptDescription(prefs, addr) == null) keepLoginDetails(editor, addr, nick, description);
        }
        editor.commit();
    }

    private static void forgetLoginDetails(SharedPreferences prefs, HubAddress addr) {
        if (addr == null) return;
        prefs.edit().remove(KEPT_NICK + keptKey(addr)).remove(KEPT_DESCRIPTION + keptKey(addr))
                .remove(TYPED_PREFIX + keptKey(addr)).apply();
    }

    /**
     * The running session for a saved hub, or null. Hubs of a protocol the service can't run yet never have
     * one; without this check getSession()'s "any connected hub" fallback would return an unrelated hub.
     */
    private DCPPService.HubSession sessionForHub(String hubId) {
        if (mainActivity.mService == null) return null;
        HubAddress addr = HubAddress.tryParse(hubId);
        if (addr != null && !addr.isSupported()) return null;
        return mainActivity.mService.getSession(hubId);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mainActivity = (MainActivity) getActivity();
        View view = inflater.inflate(R.layout.hub_list_layout, container, false);
        HubAutoConnect.migrateIfNeeded(mainActivity); // the boxes on each row start from the old global setting
        listView = (ListView) view.findViewById(R.id.hub_list_view);
        listView.setOnTouchListener((v, event) -> {
            v.getParent().requestDisallowInterceptTouchEvent(true);
            if (event.getAction() == android.view.MotionEvent.ACTION_DOWN || event.getAction() == android.view.MotionEvent.ACTION_MOVE) {
                v.getParent().requestDisallowInterceptTouchEvent(true);
            }
            if (event.getAction() == android.view.MotionEvent.ACTION_UP) {
                v.performClick();
            }
            return false;
        });
        adapter = new HubListAdapter();
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view1, position, id) -> {
            HubEntry entry = (HubEntry) adapter.getItem(position);
            showHubOptionsDialog(entry);
        });

        listView.setOnItemLongClickListener((parent, view1, position, id) -> {
            HubEntry entry = (HubEntry) adapter.getItem(position);
            showHubOptionsDialog(entry);
            return true;
        });

        return view;
    }

    /** Opens the hub's chat (the row's "Open" button). */
    private void openHub(HubEntry entry) {
        HubAddress openAddr = HubAddress.tryParse(entry.hubIp);
        String targetIp = entry.session != null ? entry.session.key()
                : (openAddr != null ? openAddr.sessionKey() : entry.hubIp);
        mainActivity.openChatForHub(targetIp);
    }

    private void showHubOptionsDialog(HubEntry entry) {
        if (entry == null) return;
        SharedPreferences prefs = mainActivity.getSharedPreferences(Constants.PREFS_NAME, Context.MODE_PRIVATE);
        Set<String> favorites = prefs.getStringSet(FAVORITE_HUBS_PREF, new HashSet<String>());
        boolean isFav = favorites.contains(entry.hubIp);
        boolean isConnected = (entry.session != null && entry.session.status == DCPPService.DCClientStatus.CONNECTED);
        boolean isConnectingOrReconnecting = (entry.session != null && 
                (entry.session.status == DCPPService.DCClientStatus.CONNECTING || entry.session.status == DCPPService.DCClientStatus.RECONNECTING));

        List<String> optionsList = new ArrayList<>();
        if (isConnected || isConnectingOrReconnecting) {
            optionsList.add("Reconnect");
            optionsList.add("Delete Hub");
        } else {
            optionsList.add("Connect");
            optionsList.add("Delete Hub");
        }
        if (isConnected || isConnectingOrReconnecting) {
            optionsList.add("Disconnect Hub");
        }
        if (!isFav) {
            optionsList.add("Add to Favorite Hubs");
        }
        optionsList.add("Edit Hub Details");
        optionsList.add("Hub details");
        if (entry.session != null && entry.session.keyprintProblem != null) {
            optionsList.add(0, "Keyprint warning…");
        }

        final String[] options = optionsList.toArray(new String[0]);

        new AlertDialog.Builder(getActivity())
                .setTitle(shownAddress(prefs, entry.hubIp))
                .setItems(options, (dialog, which) -> {
                    String selected = options[which];
                    switch (selected) {
                        case "Reconnect":
                            if (mainActivity.mService != null && entry.session != null
                                    && mainActivity.mService.reconnectHub(entry.session.address().sessionKey())) {
                                Toast.makeText(getActivity(), "Reconnecting to " + entry.session.hubIp, Toast.LENGTH_SHORT).show();
                                listView.postDelayed(this::refresh, 500);
                            } else {
                                adapter.connectToHub(entry.hubIp);
                            }
                            break;
                        case "Delete Hub":
                            if (mainActivity.mService != null && entry.session != null) {
                                mainActivity.mService.shutdownSession(entry.session.address().sessionKey());
                            }
                            SharedPreferences delPrefs = mainActivity.getSharedPreferences(Constants.PREFS_NAME, Context.MODE_PRIVATE);
                            Set<String> delFavorites = new HashSet<>(delPrefs.getStringSet(FAVORITE_HUBS_PREF, new HashSet<String>()));
                            delFavorites.remove(entry.hubIp);
                            if (entry.session != null) {
                                delFavorites.remove(entry.session.hubIp + ":" + entry.session.hubPort);
                                delFavorites.remove(entry.session.address().id());
                            }
                            delPrefs.edit().putStringSet(FAVORITE_HUBS_PREF, delFavorites).apply();
                            HubAutoConnect.set(mainActivity, entry.hubIp, false);
                            deleteHub(mainActivity, entry.hubIp);
                            LoginFragment.clearAddressBox(mainActivity);
                            refresh();
                            Toast.makeText(getActivity(), "Hub deleted", Toast.LENGTH_SHORT).show();
                            break;
                        case "Connect":
                            adapter.connectToHub(entry.hubIp);
                            break;
                        case "Disconnect Hub":
                            // Disconnect only: the hub stays in the list (and favorites) to connect again later.
                            if (mainActivity.mService != null && entry.session != null) {
                                mainActivity.mService.shutdownSession(entry.session.address().sessionKey());
                                Toast.makeText(getActivity(), "Disconnected from " + entry.session.hubIp, Toast.LENGTH_SHORT).show();
                            }
                            refresh();
                            break;
                        case "Add to Favorite Hubs":
                            adapter.toggleFavorite(entry.hubIp);
                            refresh();
                            break;
                        case "Save Password":
                            showPasswordDialog(entry.hubIp);
                            break;
                        case "Edit Hub Details":
                            showEditNickPasswordDialog(entry.hubIp);
                            break;
                        case "Hub details":
                            showHubDetails(entry);
                            break;
                        case "Keyprint warning…":
                            if (entry.session != null && entry.session.keyprintProblem != null) {
                                mainActivity.showKeyprintWarning(entry.session.address().sessionKey(),
                                        entry.session.hubName != null ? entry.session.hubName : entry.hubIp,
                                        entry.session.keyprintProblem, entry.session.pendingNewKeyprint != null);
                            }
                            break;
                    }
                })
                .show();
    }

    /** Protocol, status, software and keyprints of a hub (copyable). */
    private void showHubDetails(HubEntry entry) {
        HubAddress addr = entry.session != null ? entry.session.address() : HubAddress.tryParse(entry.hubIp);
        StringBuilder sb = new StringBuilder();
        sb.append("Address: ").append(addr != null ? addr.toUrl() : entry.hubIp).append('\n');
        sb.append("Protocol: ").append(addr != null ? addr.protocol.label : "?")
                .append(addr != null && addr.protocol.secure ? " (encrypted)" : "").append('\n');
        if (entry.session != null) {
            DCPPService.HubSession s = entry.session;
            if (s.hubName != null) sb.append("Name: ").append(s.hubName).append('\n');
            sb.append("Status: ").append(s.status).append('\n');
            if (s.hubSoftware != null) sb.append("Software: ").append(s.hubSoftware).append('\n');
            if (s.hubKeyprint != null) sb.append("\nHub keyprint (this connection):\n").append(s.hubKeyprint).append('\n');
            if (s.keyprintProblem != null) sb.append("\n⚠ ").append(s.keyprintProblem).append('\n');
        }
        if (addr != null && addr.protocol.secure) {
            if (addr.kp != null) sb.append("\nKeyprint in the address:\n").append(addr.kp).append('\n');
            String remembered = KeyprintStore.get(mainActivity, addr);
            sb.append("\nTrusted keyprint:\n").append(remembered != null ? remembered : "(none yet: remembered on first connection)").append('\n');
        }
        final String text = sb.toString().trim();
        new AlertDialog.Builder(getActivity())
                .setTitle("Hub details")
                .setMessage(text)
                .setPositiveButton("OK", null)
                .setNeutralButton("Copy", (d, w) -> {
                    android.content.ClipboardManager cm = (android.content.ClipboardManager)
                            mainActivity.getSystemService(Context.CLIPBOARD_SERVICE);
                    if (cm != null) {
                        cm.setPrimaryClip(android.content.ClipData.newPlainText("Hub details", text));
                        Toast.makeText(getActivity(), "Copied", Toast.LENGTH_SHORT).show();
                    }
                })
                .show();
    }

    private void showEditNickPasswordDialog(final String hubIp) {
        final android.widget.LinearLayout layout = new android.widget.LinearLayout(getActivity());
        layout.setOrientation(android.widget.LinearLayout.VERTICAL);
        layout.setPadding(32, 32, 32, 32);

        final android.widget.EditText addrInput = new android.widget.EditText(getActivity());
        addrInput.setHint("Hub address (e.g. host:port, adcs://host:port)");
        addrInput.setInputType(android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_URI);
        addrInput.setSingleLine(true);
        final String shown = shownAddress(mainActivity.getSharedPreferences(Constants.PREFS_NAME, Context.MODE_PRIVATE), hubIp);
        addrInput.setText(shown);
        addFieldLabel(layout, "Hub address");
        layout.addView(addrInput);

        final android.widget.EditText nickInput = new android.widget.EditText(getActivity());
        nickInput.setHint("Enter nickname for this hub");
        SharedPreferences prefs = mainActivity.getSharedPreferences(Constants.PREFS_NAME, Context.MODE_PRIVATE);
        String savedNick = getHubPref(prefs, "favorite_nicks_", hubIp);
        final HubAddress savedAddr = HubAddress.tryParse(hubIp);
        final String keptDesc = keptDescription(prefs, savedAddr);
        if (savedNick.isEmpty()) {
            savedNick = keptNick(prefs, savedAddr);
        }
        if (savedNick.isEmpty()) {
            savedNick = prefs.getString(Constants.SETTINGS_NICK_KEY, "");
        }
        nickInput.setText(savedNick);
        addFieldLabel(layout, "Nick");
        layout.addView(nickInput);

        final android.widget.EditText passInput = new android.widget.EditText(getActivity());
        passInput.setHint("Enter hub password");
        passInput.setInputType(android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD);
        String savedPass = getHubPref(prefs, "favorite_passwords_", hubIp);
        passInput.setText(savedPass);
        addFieldLabel(layout, "Password");
        layout.addView(passInput);

        final android.widget.EditText descInput = new android.widget.EditText(getActivity());
        descInput.setHint("Description (shown next to your nick)");
        descInput.setSingleLine(true);
        String savedDesc = getHubPref(prefs, "favorite_descriptions_", hubIp);
        descInput.setText(savedDesc.isEmpty() && keptDesc != null ? keptDesc : savedDesc);
        addFieldLabel(layout, "Description");
        layout.addView(descInput);

        final android.widget.EditText connInput = new android.widget.EditText(getActivity());
        connInput.setHint("Connection (e.g. Cable, DSL, 100)");
        connInput.setSingleLine(true);
        connInput.setText(getHubPref(prefs, "favorite_connections_", hubIp));
        addFieldLabel(layout, "Connection");
        layout.addView(connInput);

        new AlertDialog.Builder(getActivity())
                .setTitle("Edit Hub Details for " + shown)
                .setView(layout)
                .setPositiveButton("Save", (dialog, which) -> {
                    String nick = nickInput.getText().toString();
                    String pass = passInput.getText().toString();
                    String desc = descInput.getText().toString().trim();
                    String conn = connInput.getText().toString().trim();

                    String newRaw = addrInput.getText().toString().trim();
                    HubAddress newAddr = newRaw.equals(shown) ? savedAddr : HubAddress.tryParse(newRaw);
                    if (newAddr == null && !newRaw.equals(shown)) {
                        Toast.makeText(getActivity(), "Invalid Hub Address", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    if (newAddr != null && !newRaw.equals(shown) && newAddr.id().equals(hubIp)) {
                        rememberTypedPrefix(prefs, newAddr, newRaw); // same hub, only the prefix was changed
                    } else if (!newRaw.equals(shown)) {
                        String newId = newAddr.id();
                        // Replace the saved hub with the new address, keeping its auto-connect tick.
                        boolean wasAuto = HubAutoConnect.isOn(mainActivity, hubIp);
                        removeSavedHub(mainActivity, hubIp);
                        SharedPreferences.Editor editor = prefs.edit();
                        putHubPref(editor, "favorite_nicks_", newId, nick);
                        putHubPref(editor, "favorite_passwords_", newId, pass);
                        putHubPref(editor, "favorite_descriptions_", newId, desc);
                        putHubPref(editor, "favorite_connections_", newId, conn);
                        if (keptDesc != null) keepLoginDetails(editor, newAddr, nick, desc);
                        editor.apply();
                        saveHub(mainActivity, newId);
                        rememberTypedPrefix(prefs, newAddr, newRaw);
                        HubAutoConnect.set(mainActivity, newId, wasAuto);
                        refresh();
                        Toast.makeText(getActivity(), "Saved details for " + shownAddress(prefs, newId), Toast.LENGTH_SHORT).show();
                        return;
                    }

                    SharedPreferences.Editor editor = prefs.edit();

                    putHubPref(editor, "favorite_nicks_", hubIp, nick);
                    putHubPref(editor, "favorite_passwords_", hubIp, pass);
                    putHubPref(editor, "favorite_descriptions_", hubIp, desc);
                    putHubPref(editor, "favorite_connections_", hubIp, conn);
                    if (keptDesc != null) keepLoginDetails(editor, savedAddr, nick, desc);
                    editor.apply();
                    saveHub(mainActivity, hubIp); // details saved for a hub = keep the hub in the list
                    refresh();

                    if (mainActivity.mService != null) {
                        DCPPService.HubSession session = sessionForHub(hubIp);
                        if (session != null) {
                            if (session.prefs != null) {
                                session.prefs.password = pass;
                            }
                            if (session.myuser != null && !nick.isEmpty()) {
                                session.myuser.nick = nick;
                            }
                            mainActivity.mService.onDescriptionChanged(session, desc);
                            mainActivity.mService.onConnectionChanged(session, conn);
                        }
                    }
                    Toast.makeText(getActivity(), "Saved details for " + shownAddress(prefs, hubIp), Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    /** A small label above a field in the Edit Nick & Password dialog, saying what the field is. */
    private void addFieldLabel(android.widget.LinearLayout layout, String text) {
        android.widget.TextView label = new android.widget.TextView(getActivity());
        label.setText(text);
        label.setTextSize(android.util.TypedValue.COMPLEX_UNIT_SP, 12);
        label.setPadding(0, 16, 0, 0);
        layout.addView(label);
    }

    private void showPasswordDialog(final String hubIp) {
        final android.widget.EditText input = new android.widget.EditText(getActivity());
        input.setHint("Enter hub password");
        input.setInputType(android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD);

        SharedPreferences prefs = mainActivity.getSharedPreferences(Constants.PREFS_NAME, Context.MODE_PRIVATE);
        String savedPass = getHubPref(prefs, "favorite_passwords_", hubIp);
        input.setText(savedPass);

        new AlertDialog.Builder(getActivity())
                .setTitle("Save Password for " + hubIp)
                .setView(input)
                .setPositiveButton("Save", (dialog, which) -> {
                    String pass = input.getText().toString();
                    SharedPreferences.Editor editor = prefs.edit();
                    putHubPref(editor, "favorite_passwords_", hubIp, pass);
                    editor.apply();
                    if (mainActivity.mService != null) {
                        DCPPService.HubSession session = sessionForHub(hubIp);
                        if (session != null && session.prefs != null) {
                            session.prefs.password = pass;
                        }
                    }
                    Toast.makeText(getActivity(), "Password saved for " + hubIp, Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    public void refresh() {
        if (adapter != null) {
            adapter.updateEntries();
            adapter.notifyDataSetChanged();
        }
    }

    private class HubEntry {
        String hubIp;
        DCPPService.HubSession session;
        boolean isFavorite;

        HubEntry(String hubIp, DCPPService.HubSession session, boolean isFavorite) {
            this.hubIp = hubIp;
            this.session = session;
            this.isFavorite = isFavorite;
        }
    }

    private class HubListAdapter extends BaseAdapter {
        private List<HubEntry> entries = new ArrayList<>();

        private void updateEntries() {
            List<HubEntry> newEntries = new ArrayList<>();
            SharedPreferences prefs = mainActivity.getSharedPreferences(Constants.PREFS_NAME, Context.MODE_PRIVATE);
            Set<String> favorites = prefs.getStringSet(FAVORITE_HUBS_PREF, new HashSet<String>());
            
            List<DCPPService.HubSession> activeSessions = new ArrayList<>();
            if (mainActivity.mService != null) {
                activeSessions = mainActivity.mService.getActiveSessions();
            }

            for (DCPPService.HubSession session : activeSessions) {
                // NMDC: "host[:port]" as before; NMDCS: "nmdcs://host:port", matching its saved entry.
                String hubIdentifier = session.address().id();
                newEntries.add(new HubEntry(hubIdentifier, session, savedHub(prefs, session.address()) != null));
            }

            for (String favIp : favorites) {
                // Already listed only if it is the same protocol, host and port: another port is another hub.
                HubAddress fav = HubAddress.tryParse(favIp);
                boolean alreadyAdded = false;
                for (HubEntry e : newEntries) {
                    if (e.hubIp.equals(favIp) || (fav != null && fav.sameHub(HubAddress.tryParse(e.hubIp)))) {
                        alreadyAdded = true;
                        break;
                    }
                }
                if (!alreadyAdded) {
                    newEntries.add(new HubEntry(favIp, null, true));
                }
            }
            // Alphabetical by hub address (without "nmdcs://" etc.), so a hub keeps its place whether it is
            // connected or not (the hub name shown for connected hubs isn't known while disconnected).
            java.util.Collections.sort(newEntries, (a, b) -> sortKey(a).compareTo(sortKey(b)));
            this.entries = newEntries;
        }

        private String sortKey(HubEntry e) {
            String id = e.hubIp != null ? e.hubIp : "";
            int scheme = id.indexOf("://");
            if (scheme >= 0) id = id.substring(scheme + 3);
            return id.toLowerCase(java.util.Locale.ROOT);
        }

        @Override
        public int getCount() {
            return entries.size();
        }

        @Override
        public Object getItem(int position) {
            return entries.get(position);
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(getActivity()).inflate(R.layout.hub_list_item, parent, false);
            }
            final HubEntry entry = (HubEntry) getItem(position);
            TextView address = (TextView) convertView.findViewById(R.id.hub_address);
            TextView status = (TextView) convertView.findViewById(R.id.hub_status);
            TextView info = (TextView) convertView.findViewById(R.id.hub_info);

            // Auto-connect at app start, per hub. Only saved hubs can auto-connect.
            CheckBox auto = (CheckBox) convertView.findViewById(R.id.hub_autoconnect);
            if (auto != null) {
                final String hubId = entry.hubIp;
                boolean saved = entry.isFavorite;
                auto.setOnCheckedChangeListener(null); // the row view is reused: don't fire for the old hub
                auto.setVisibility(saved ? View.VISIBLE : View.GONE);
                auto.setChecked(saved && HubAutoConnect.isOn(mainActivity, hubId));
                auto.setOnCheckedChangeListener((b, on) -> {
                    HubAutoConnect.set(mainActivity, hubId, on);
                    Toast.makeText(mainActivity, on ? "Will connect automatically at start" : "Won't connect automatically",
                            Toast.LENGTH_SHORT).show();
                });
            }

            // Open the hub's chat straight from the row while it is connected or connecting.
            android.widget.Button open = (android.widget.Button) convertView.findViewById(R.id.hub_open);
            if (open != null) {
                boolean live = entry.session != null && (entry.session.status == DCPPService.DCClientStatus.CONNECTED
                        || entry.session.status == DCPPService.DCClientStatus.CONNECTING
                        || entry.session.status == DCPPService.DCClientStatus.RECONNECTING);
                open.setVisibility(live ? View.VISIBLE : View.GONE);
                open.setOnClickListener(live ? v -> openHub(entry) : null);
            }

            String favIndicator = entry.isFavorite ? " ✓" : "";

            if (entry.session != null) {
                String hubNameStr = entry.session.hubName;
                String hubAddressStr = shownAddress(mainActivity.getSharedPreferences(Constants.PREFS_NAME, Context.MODE_PRIVATE),
                        entry.session.address().sessionKey()).replaceFirst("^(nmdcs|adcs?)://", "")
                        + (entry.session.protocol.secure ? " 🔒 " + entry.session.protocol.label
                        : entry.session.protocol.isAdc() ? " " + entry.session.protocol.label : "");
                String statusStr = entry.session.blockedReason != null
                        ? "⚠ REFUSED: " + entry.session.blockedReason
                        : entry.session.keyprintProblem != null
                        ? (entry.session.pendingNewKeyprint != null ? "⚠ KEYPRINT CHANGED" : "⚠ WRONG KEYPRINT")
                        : entry.session.status != null ? entry.session.status.toString() : "UNKNOWN";
                
                if (hubNameStr != null && !hubNameStr.trim().isEmpty()) {
                    address.setText(hubNameStr.trim() + favIndicator);
                    status.setText(hubAddressStr + " (" + statusStr + ")");
                } else {
                    address.setText(hubAddressStr + favIndicator);
                    status.setText(statusStr);
                }
                
                int userCount = 0;
                String tag = "N/A";
                com.phinvader.libjdcpp.hub.HubConnection hubLink = entry.session.hub; // NMDC or ADC
                if (hubLink != null) {
                    List<DCUser> nicks = hubLink.users();
                    if (nicks != null) userCount = nicks.size();
                    if (entry.session.myuser != null && entry.session.myuser.tag != null) tag = entry.session.myuser.tag;
                    // Our tag as the hub broadcasts it (our own entry in its user list): has the real H: and S:.
                    if (nicks != null && entry.session.myuser != null && entry.session.myuser.nick != null) {
                        for (DCUser u : nicks) {
                            if (u != null && entry.session.myuser.nick.equals(u.nick) && u.tag != null && !u.tag.isEmpty()) {
                                tag = u.tag;
                                break;
                            }
                        }
                    }
                }
                info.setText("Users: " + userCount + " | Tag: " + tag);
            } else {
                // Try retrieving saved hub name for offline favorite hubs if present
                SharedPreferences prefs = mainActivity.getSharedPreferences(Constants.PREFS_NAME, Context.MODE_PRIVATE);
                HubAddress addr = HubAddress.tryParse(entry.hubIp);
                String savedName = getHubPref(prefs, "hub_name_", entry.hubIp);
                // Protocols this build can't run yet (ADC/ADCS/NMDCS) say so instead of "OFFLINE".
                boolean unsupported = addr != null && !addr.isSupported();
                String state = unsupported ? addr.unsupportedReason() : "OFFLINE";
                if (!savedName.trim().isEmpty()) {
                    address.setText(savedName.trim() + favIndicator);
                    status.setText(shownAddress(prefs, entry.hubIp) + " (" + state + ")");
                } else {
                    address.setText(shownAddress(prefs, entry.hubIp) + favIndicator);
                    status.setText(unsupported ? state : "OFFLINE (Favorite)");
                }
                info.setText(addr != null ? "Protocol: " + addr.protocol.label : "");
            }

            // Color the favorite tick green if it's a favorite
            if (entry.isFavorite) {
                android.text.SpannableString spannable = new android.text.SpannableString(address.getText());
                int tickIndex = spannable.toString().lastIndexOf("✓");
                if (tickIndex >= 0) {
                    spannable.setSpan(new android.text.style.ForegroundColorSpan(0xFF4CAF50), tickIndex, tickIndex + 1, android.text.Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                }
                address.setText(spannable);
            }

            return convertView;
        }

        private void connectToHub(String hubIp) {
            HubAddress addr = HubAddress.tryParse(hubIp);
            if (addr == null) {
                Toast.makeText(mainActivity, "Invalid Hub Address", Toast.LENGTH_SHORT).show();
                return;
            }
            if (!addr.isSupported()) {
                Toast.makeText(mainActivity, hubIp + ": " + addr.unsupportedReason(), Toast.LENGTH_LONG).show();
                return;
            }

            // Prefer the nick saved for this hub ("Edit Nick & Password"), else the Login tab nick.
            String nick = mainActivity.resolveNickForHub(addr);
            if (nick.isEmpty()) {
                Toast.makeText(mainActivity, "Set a nick for this hub (Edit Hub Details) or on the Login tab", Toast.LENGTH_LONG).show();
                showEditNickPasswordDialog(hubIp);
                return;
            }

            if (mainActivity.startBackgroundService(nick, addr, true)) {
                mainActivity.openChatForUserConnect(addr); // this hub's main chat, while connecting and once connected
            }
        }

        private void toggleFavorite(String hubIp) {
            SharedPreferences prefs = mainActivity.getSharedPreferences(Constants.PREFS_NAME, Context.MODE_PRIVATE);
            Set<String> favorites = new HashSet<>(prefs.getStringSet(FAVORITE_HUBS_PREF, new HashSet<String>()));
            boolean nowSaved;
            if (favorites.contains(hubIp)) {
                favorites.remove(hubIp);
                nowSaved = false;
            } else {
                favorites.add(hubIp);
                nowSaved = true;
            }
            prefs.edit().putStringSet(FAVORITE_HUBS_PREF, favorites).apply();
            HubAutoConnect.set(mainActivity, hubIp, false); // saved: unticked until the user ticks it; removed: off
        }
    }
}
