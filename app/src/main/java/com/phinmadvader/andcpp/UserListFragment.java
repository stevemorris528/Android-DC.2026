package com.phinmadvader.andcpp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.phinvader.libjdcpp.DCMessage;
import com.phinvader.libjdcpp.DCUser;

/**
 * Created by invader on 8/11/13.
 */
public class UserListFragment extends Fragment {
	private MainActivity mainActivity;
	private ListView userListView;
	private TextView connectedUserCount;
	private UserListAdapter userListAdapter;

	// Thread-safe map of lowercase nick -> DCUserComparable
	private final Map<String, DCUserComparable> nickMap = new ConcurrentHashMap<>();
	private final List<DCUserComparable> filteredList = new ArrayList<>();
	private final Object filterLock = new Object();

	public boolean is_ready = false;
	private String currentHubIp = null;
	private String filterText = "";

	private final Handler mainHandler = new Handler(Looper.getMainLooper());
	private static final ExecutorService workerExecutor = Executors.newSingleThreadExecutor();
	private volatile boolean filterUpdatePending = false;

	private final Runnable debounceFilterRunnable = () -> {
		filterUpdatePending = false;
		applyFilter();
	};

	/** The host of a hub key; a plain host stays as it is. */
	private static String hostOf(String hub) {
		if (hub == null || !hub.contains(":")) return hub;
		com.phinvader.libjdcpp.hub.HubAddress a = com.phinvader.libjdcpp.hub.HubAddress.tryParse(hub);
		return a != null ? a.host : hub;
	}

	public String getHubIp() {
		return currentHubIp;
	}

	/** {@code hubIp}: the hub's key (host:port, nmdcs://host:port, adcs://host:port); a bare host becomes its key. */
	public void setHubIp(String hubIp) {
		String key = hubIp != null && mainActivity != null && mainActivity.mService != null
				? mainActivity.mService.hubKey(hubIp) : null;
		this.currentHubIp = key != null ? key : hubIp;
		if (is_ready) {
			clearNicklistConstraints();
		}
	}

	@Override
	public void onResume() {
		super.onResume();
		if (is_ready && nickMap.isEmpty()) {
			clearNicklistConstraints();
		}
	}

	@Override
	public void onPause() {
		super.onPause();
		mainHandler.removeCallbacks(debounceFilterRunnable);
	}

	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container,
			Bundle savedInstanceState) {
		this.mainActivity = (MainActivity) getActivity();
		View rootView = inflater.inflate(R.layout.userlist_layout, container,
				false);

		userListAdapter = new UserListAdapter(mainActivity,
				android.R.layout.simple_list_item_1, filteredList);
		userListAdapter.setOnUserMenuClickListener(new UserListAdapter.OnUserMenuClickListener() {
			@Override
			public void onUserMenuClick(View anchorView, DCUserComparable user) {
				showUserContextMenu(anchorView, user);
			}
		});

		userListView = (ListView) rootView.findViewById(R.id.listView);
		userListView.setAdapter(userListAdapter);
		userListView
				.setOnItemClickListener(new AdapterView.OnItemClickListener() {
					@Override
					public void onItemClick(AdapterView<?> adapterView,
							View view, int i, long l) {
						synchronized (filterLock) {
							if (i >= 0 && i < filteredList.size()) {
								DCUserComparable user = filteredList.get(i);
								showUserContextMenu(view, user);
							}
						}
					}
				});
		userListView
				.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
					@Override
					public boolean onItemLongClick(AdapterView<?> adapterView,
							View view, int i, long l) {
						synchronized (filterLock) {
							if (i >= 0 && i < filteredList.size()) {
								DCUserComparable user = filteredList.get(i);
								showUserContextMenu(view, user);
								return true;
							}
						}
						return false;
					}
				});

		EditText filterInput = (EditText) rootView.findViewById(R.id.filterInput);
		if (filterInput != null) {
			filterInput.setVisibility(View.GONE);
		}

		connectedUserCount = (TextView) rootView.findViewById(R.id.textView2);

		is_ready = true;
		clearNicklistConstraints();
		return rootView;
	}

	private void showUserContextMenu(View anchorView, final DCUserComparable user) {
		if (getActivity() == null || user == null) return;

		android.widget.PopupMenu popup = new android.widget.PopupMenu(getActivity(), anchorView);
		popup.getMenu().add(0, 1, 0, "1. Get file list");
		popup.getMenu().add(0, 2, 1, "2. Send private message");

		// Hub commands: only if this user's hub sent user-list commands to us ($UserCommand, context 2).
		final List<DCPPService.UserCommand> hubCommands = (mainActivity != null && mainActivity.mService != null)
				? mainActivity.mService.getUserCommands(currentHubIp, DCPPService.UserCommand.CONTEXT_USER)
				: new ArrayList<DCPPService.UserCommand>();
		boolean hasHubCommands = false;
		for (DCPPService.UserCommand uc : hubCommands) {
			if (!uc.isSeparator()) { hasHubCommands = true; break; }
		}
		if (hasHubCommands) {
			popup.getMenu().add(0, 3, 2, "3. Hub commands");
		}

		// Copy submenu (ids 10-16): copies one field of this user to the clipboard.
		android.view.SubMenu copyMenu = popup.getMenu().addSubMenu(0, 4, 3,
				(hasHubCommands ? "4" : "3") + ". Copy");
		copyMenu.add(0, 10, 0, "Nick");
		copyMenu.add(0, 11, 1, "Comment");
		copyMenu.add(0, 12, 2, "Ip");
		copyMenu.add(0, 13, 3, "Share");
		copyMenu.add(0, 14, 4, "Tag");
		copyMenu.add(0, 15, 5, "Email");
		copyMenu.add(0, 16, 6, "All");

		popup.setOnMenuItemClickListener(new android.widget.PopupMenu.OnMenuItemClickListener() {
			@Override
			public boolean onMenuItemClick(android.view.MenuItem item) {
				int id = item.getItemId();
				if (id >= 10 && id <= 16) {
					copyUserField(user, id);
					return true;
				}
				switch (id) {
					case 1:
						mainActivity.open_file_list(currentHubIp, user);
						return true;
					case 2:
						mainActivity.open_private_chat(hostOf(currentHubIp), user.nick); // PMs go by the host, as before
						return true;
					case 3:
						showHubCommandMenu(user, hubCommands, "");
						return true;
					default:
						return false;
				}
			}
		});

		popup.show();
	}

	private static String orEmpty(String s) {
		return s != null ? s.trim() : "";
	}

	private static String formatShare(DCUser user) {
		DCPPService.FileSize fs = new DCPPService.FileSize((double) user.share_size);
		return String.format("%.4g %s", fs.fileSize, fs.unit);
	}

	/** Copies one field (menu ids 10 Nick .. 15 Email, 16 All) of the user to the clipboard. */
	private void copyUserField(DCUserComparable user, int id) {
		if (getActivity() == null) return;
		String label;
		String text;
		switch (id) {
			case 10: label = "Nick"; text = orEmpty(user.nick); break;
			case 11: label = "Comment"; text = orEmpty(user.description); break;
			case 12: label = "Ip"; text = orEmpty(user.ip); break;
			case 13: label = "Share"; text = formatShare(user); break;
			case 14: label = "Tag"; text = orEmpty(user.tag); break;
			case 15: label = "Email"; text = orEmpty(user.email); break;
			default:
				label = "All";
				text = "Nick: " + orEmpty(user.nick)
						+ "\nComment: " + orEmpty(user.description)
						+ "\nIp: " + orEmpty(user.ip)
						+ "\nShare: " + formatShare(user)
						+ "\nTag: " + orEmpty(user.tag)
						+ "\nEmail: " + orEmpty(user.email);
				break;
		}
		if (text.isEmpty()) {
			Toast.makeText(getActivity(), "No " + label.toLowerCase() + " for " + user.nick, Toast.LENGTH_SHORT).show();
			return;
		}
		android.content.ClipboardManager cm = (android.content.ClipboardManager)
				getActivity().getSystemService(android.content.Context.CLIPBOARD_SERVICE);
		if (cm == null) return;
		cm.setPrimaryClip(android.content.ClipData.newPlainText(label, text));
		Toast.makeText(getActivity(), "Copied " + label.toLowerCase(), Toast.LENGTH_SHORT).show();
	}

	/**
	 * Shows one level of the hub's command menu. Titles use '\' for submenus ("Ops\Kick"): entries below
	 * the current path become submenus ("Ops ›"), the rest are commands.
	 */
	private void showHubCommandMenu(final DCUserComparable user, final List<DCPPService.UserCommand> commands,
									final String path) {
		if (getActivity() == null) return;
		final List<String> labels = new ArrayList<>();
		final List<Object> targets = new ArrayList<>(); // String = submenu path, UserCommand = command
		for (DCPPService.UserCommand uc : commands) {
			if (uc.isSeparator() || uc.title == null || !uc.title.startsWith(path)) continue;
			String rest = uc.title.substring(path.length());
			int slash = rest.indexOf('\\');
			if (slash > 0) {
				String sub = path + rest.substring(0, slash + 1);
				if (!targets.contains(sub)) {
					labels.add(rest.substring(0, slash) + "  ›");
					targets.add(sub);
				}
			} else if (!rest.isEmpty()) {
				labels.add(rest);
				targets.add(uc);
			}
		}
		if (labels.isEmpty()) {
			Toast.makeText(getActivity(), "No hub commands here", Toast.LENGTH_SHORT).show();
			return;
		}
		String title = path.isEmpty() ? "Hub commands: " + user.nick
				: path.substring(0, path.length() - 1).replace("\\", " › ");
		new android.app.AlertDialog.Builder(getActivity())
				.setTitle(title)
				.setItems(labels.toArray(new String[0]), (dialog, which) -> {
					Object t = targets.get(which);
					if (t instanceof String) {
						showHubCommandMenu(user, commands, (String) t);
					} else {
						DCPPService.UserCommand uc = (DCPPService.UserCommand) t;
						askLineValues(user, uc, uc.linePrompts(), 0, new java.util.LinkedHashMap<String, String>());
					}
				})
				.setNegativeButton("Close", null)
				.show();
	}

	/** Asks for each %[line:prompt] value in turn, then runs the command. Cancel aborts. */
	private void askLineValues(final DCUserComparable user, final DCPPService.UserCommand uc,
							   final List<String> prompts, final int index, final java.util.Map<String, String> values) {
		if (getActivity() == null) return;
		if (index >= prompts.size()) {
			boolean sent = mainActivity != null && mainActivity.mService != null
					&& mainActivity.mService.runUserCommand(currentHubIp, uc, user.nick, values);
			Toast.makeText(getActivity(), sent ? "Sent: " + uc.title.substring(uc.title.lastIndexOf('\\') + 1)
					: "Not connected to the hub", Toast.LENGTH_SHORT).show();
			return;
		}
		final EditText input = new EditText(getActivity());
		input.setSingleLine(true);
		String prompt = prompts.get(index);
		new android.app.AlertDialog.Builder(getActivity())
				.setTitle(prompt.isEmpty() ? "Enter value" : prompt)
				.setView(input)
				.setPositiveButton(index + 1 < prompts.size() ? "Next" : "Send", (d, w) -> {
					values.put(prompt, input.getText().toString());
					askLineValues(user, uc, prompts, index + 1, values);
				})
				.setNegativeButton("Cancel", null)
				.show();
	}

	private void scheduleFilterUpdate() {
		if (!filterUpdatePending) {
			filterUpdatePending = true;
			mainHandler.postDelayed(debounceFilterRunnable, 300);
		}
	}

	private void applyFilter() {
		workerExecutor.execute(() -> {
			List<DCUserComparable> sorted = new ArrayList<>(nickMap.values());
			Collections.sort(sorted);

			List<DCUserComparable> newFiltered = new ArrayList<>();
			String query = filterText.toLowerCase();
			for (DCUserComparable user : sorted) {
				if (query.isEmpty() || (user.nick != null && user.nick.toLowerCase().contains(query))) {
					newFiltered.add(user);
				}
			}

			mainHandler.post(() -> {
				synchronized (filterLock) {
					filteredList.clear();
					filteredList.addAll(newFiltered);
				}
				if (userListAdapter != null) {
					userListAdapter.notifyDataSetChanged();
				}
				if (connectedUserCount != null) {
					connectedUserCount.setText(String.valueOf(newFiltered.size()));
				}
			});
		});
	}

	public void addOneNick(DCMessage nick_msg) {
		if (nick_msg == null) return;
		if (currentHubIp != null && nick_msg.hubname_s != null) {
			if (!currentHubIp.equals(nick_msg.hubname_s)) { // exact hub key: several hubs can share one host
				return;
			}
		}
		if (nick_msg.myinfo == null || nick_msg.myinfo.nick == null) return;
		workerExecutor.execute(() -> {
			DCUserComparable u = new DCUserComparable(nick_msg.myinfo);
			nickMap.put(u.nick.toLowerCase(), u);
			scheduleFilterUpdate();
		});
	}

	public void addNick(final List<DCUserComparable> nicks) {
		if (nicks == null || nicks.isEmpty()) return;
		workerExecutor.execute(() -> {
			for (DCUserComparable nick : nicks) {
				if (nick != null && nick.nick != null) {
					nickMap.put(nick.nick.toLowerCase(), nick);
				}
			}
			scheduleFilterUpdate();
		});
	}

	public void delNick(final DCMessage msg) {
		if (msg == null) return;
		if (currentHubIp != null && msg.hubname_s != null) {
			if (!currentHubIp.equals(msg.hubname_s)) { // exact hub key: several hubs can share one host
				return;
			}
		}
		String nickStr = msg.quit_s;
		if (nickStr == null || nickStr.isEmpty()) return;
		workerExecutor.execute(() -> {
			nickMap.remove(nickStr.toLowerCase());
			scheduleFilterUpdate();
		});
	}

	/** NMDC $OpList: mark the listed users as operators so their icon changes. */
	public void markOps(final DCMessage msg) {
		if (msg == null || msg.oplist == null) return;
		if (currentHubIp != null && msg.hubname_s != null) {
			if (!currentHubIp.equals(msg.hubname_s)) { // exact hub key: several hubs can share one host
				return;
			}
		}
		workerExecutor.execute(() -> {
			for (String n : msg.oplist) {
				DCUserComparable u = nickMap.get(n.toLowerCase());
				if (u != null) u.op = true;
			}
			scheduleFilterUpdate();
		});
	}

	public void clearNicklistConstraints() {
		if (mainActivity == null || !is_ready) return;
		workerExecutor.execute(() -> {
			nickMap.clear();

			if (mainActivity != null && mainActivity.mService != null) {
				List<DCUser> nicks = null;
				if (currentHubIp != null) {
					nicks = mainActivity.mService.get_nick_list(currentHubIp);
				}
				// Fall back to another hub only when no hub was chosen. An empty list for the chosen hub is real
				// (e.g. between reconnects): showing another hub's users under its name confused everything.
				if (currentHubIp == null && (nicks == null || nicks.isEmpty())
						&& !mainActivity.mService.getActiveSessions().isEmpty()) {
					for (DCPPService.HubSession s : mainActivity.mService.getActiveSessions()) {
						if (s.status == DCPPService.DCClientStatus.CONNECTED) {
							nicks = mainActivity.mService.get_nick_list(s.key());
							if (currentHubIp == null) currentHubIp = s.key();
							break;
						}
					}
				}

				android.util.Log.d("andcpp", "[USERLIST] Users tab showing " + currentHubIp + ": "
						+ (nicks != null ? nicks.size() : 0) + " users");
				if (nicks != null) {
					for (DCUser u : nicks) {
						if (u != null && u.nick != null) {
							DCUserComparable cu = new DCUserComparable(u);
							nickMap.put(cu.nick.toLowerCase(), cu);
						}
					}
				}
			}
			applyFilter();
		});
	}

	public void sortNickList(int sortBy) {
		workerExecutor.execute(() -> {
			List<DCUserComparable> sorted = new ArrayList<>(nickMap.values());
			Collections.sort(sorted, new DCUserComparable.ShareSizeCompare());
			mainHandler.post(() -> {
				synchronized (filterLock) {
					filteredList.clear();
					filteredList.addAll(sorted);
				}
				if (userListAdapter != null) {
					userListAdapter.notifyDataSetChanged();
				}
			});
		});
	}

	public void refreshViewFromData() {
		applyFilter();
	}
}
