package com.phinmadvader.andcpp;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.phinvader.libjdcpp.hub.HubAddress;

/**
 * Created by invader on 8/11/13.
 */
public class LoginFragment extends Fragment {
	private MainActivity mainActivity;
	private TextView downloadLocation;
	private Button connectButton;
	private EditText nickText;
	private EditText descriptionText;
	private EditText ipText;
	private android.widget.CheckBox activeCheckBox;
	private final static String ConnectString = "Connect";
	private final static String DisconnectString = "Disconnect";
	private boolean is_connected = false;
	private final static String VIEW_IS_CONNECTED_BUNDLE_KEY = "VIEWCONNECTSTATE";

	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container,
			Bundle savedInstanceState) {
		this.mainActivity = (MainActivity) getActivity();
		View rootView = inflater.inflate(R.layout.login_layout, container,
				false);
		downloadLocation = (TextView) rootView.findViewById(R.id.textView5);
		nickText = (EditText) rootView.findViewById(R.id.editText2);
		descriptionText = (EditText) rootView.findViewById(R.id.editTextDescription);
		ipText = (EditText) rootView.findViewById(R.id.editText);
		activeCheckBox = (android.widget.CheckBox) rootView.findViewById(R.id.checkBoxActive);
		downloadLocation.setText(Settings.getDCDownloadsDirectory(getActivity()));
		connectButton = (Button) rootView.findViewById(R.id.button);
		connectButton.setText(ConnectString);
		
		
		
		connectButton.setOnClickListener(view -> {
			connect();
		});

		// Get preference
		String ip = mainActivity.getprefs().getString(
				Constants.SETTINGS_IP_KEY, Constants.DEFAULT_FAVORITE_HUB);
		String nick = mainActivity.getprefs().getString(
				Constants.SETTINGS_NICK_KEY, "");
		boolean active = mainActivity.getprefs().getBoolean(
				Constants.SETTINGS_ACTIVE_KEY, true); // active allowed: auto-detected, falls back to passive
		nickText.setText(nick);
		descriptionText.setText(mainActivity.getprefs().getString(Constants.SETTINGS_DESCRIPTION_KEY, Constants.DEFAULT_DESCRIPTION));
		ipText.setText(ip);
		activeCheckBox.setChecked(active);
		if (savedInstanceState != null)
			is_connected = savedInstanceState
					.getBoolean(VIEW_IS_CONNECTED_BUNDLE_KEY);
		else
			is_connected = false;
		if (savedInstanceState == null)
			Log.d("andcpp", "LoginFragment recreated with null state");
		else
			Log.d("andcpp", "LoginFragment recreated with save state");
		setViewState(is_connected);
		shown.add(this);
		return rootView;
	}

	/** Login windows that have their views now. */
	private static final java.util.Set<LoginFragment> shown = new java.util.HashSet<>();
	/** The address box was cleared while no login window had its views: don't bring its old text back. */
	private static boolean clearOnRestore;

	/** Delete Hub: empties the address box, whatever text is in it, and the copy stored for the next start. */
	static void clearAddressBox(Context c) {
		c.getSharedPreferences(Constants.PREFS_NAME, Context.MODE_PRIVATE).edit()
				.putString(Constants.SETTINGS_IP_KEY, "").apply();
		for (LoginFragment f : shown) f.ipText.setText("");
		clearOnRestore = shown.isEmpty();
	}

	@Override
	public void onViewStateRestored(Bundle savedInstanceState) {
		super.onViewStateRestored(savedInstanceState);
		if (clearOnRestore) {
			clearOnRestore = false;
			ipText.setText("");
		}
	}

	@Override
	public void onDestroyView() {
		shown.remove(this);
		super.onDestroyView();
	}

	/**
	 * Called to update view when poller service changes state (On
	 * connect/disconnect)
	 * 
	 * @param is_connected
	 */
	public void setViewState(boolean is_connected) {
		Log.d("andcpp",
				"VIEW STATE SETTING TO : " + Boolean.toString(is_connected));
		// this.is_connected = is_connected; // No longer just a single state
		if (connectButton == null || nickText == null || ipText == null)
			return;
		// For now we allow multiple connects from the same UI,
		// but a more robust multi-hub UI would list active sessions.
		long showConnectedFor = connectedUntil - System.currentTimeMillis();
		if (showConnectedFor > 0) {
			// The hub the user just connected to is up: say so briefly, then back to "Connect".
			connectButton.setText(ConnectedString);
			final Button button = connectButton;
			button.postDelayed(() -> {
				if (System.currentTimeMillis() >= connectedUntil) button.setText(ConnectString);
			}, showConnectedFor);
		} else {
			connectButton.setText(ConnectString);
		}
		nickText.setEnabled(true);
		ipText.setEnabled(true);
	}

	private final static String ConnectedString = "Connected";
	private final static long CONNECTED_SHOW_MILLIS = 3000;
	/** Host of the hub the user last tapped Connect for, until it connects. Static: the fragment gets recreated. */
	private static volatile String pendingConnectHost;
	/** "Connected" stays on the button until this time. */
	private static volatile long connectedUntil;

	/** Called when a hub reports connected; shows "Connected" if it is the hub the user just connected to. */
	public void onHubConnected(String hubIp) {
		String host = pendingConnectHost;
		if (host == null || hubIp == null) return;
		if (MainActivity.isSameHubHost(hubIp, host)) {
			pendingConnectHost = null;
			connectedUntil = System.currentTimeMillis() + CONNECTED_SHOW_MILLIS;
		}
	}

	public void setHubAddress(String hubAddress) {
		if (ipText != null) {
			ipText.setText(hubAddress);
		}
	}

	@Override
	public void onSaveInstanceState(Bundle outState) {
		super.onSaveInstanceState(outState);
		outState.putBoolean(VIEW_IS_CONNECTED_BUNDLE_KEY, is_connected);
		Log.d("andcpp", "Login fragment is saving...");
	}

	public void disconnect() {
		mainActivity.stopBackgroundService();
		connectButton.setText(ConnectString);
	}

	public void connect() {
		String nick = nickText.getText().toString();
		String ip_original = ipText.getText().toString();
		// Accepts host, host:port, dchub://, nmdc://, nmdcs://, adc:// and adcs:// addresses.
		HubAddress addr;
		try {
			addr = HubAddress.parse(ip_original);
		} catch (IllegalArgumentException e) {
			Toast.makeText(mainActivity, e.getMessage() != null ? e.getMessage() : "Invalid Address",
					Toast.LENGTH_LONG).show();
			return;
		}

		if (nick.length() == 0 || nick.contains(" ")) {
			Toast.makeText(mainActivity, "Invalid Nickname", Toast.LENGTH_LONG)
					.show();
			return;
		}
		//Check valid internet connection.
		if(!Connectivity.isConnected(getActivity())){
			Toast.makeText(getActivity(), "Please connect to the internet!", Toast.LENGTH_LONG)
				.show();
			return;
		}
		
		// Saved hubs keep the details they were saved with: only "Edit Hub Details" changes them.
		HubListFragment.keepLoginDetailsForSavedHubs(mainActivity.getprefs());
		HubAddress saved = HubListFragment.savedHub(mainActivity.getprefs(), addr);
		if (saved != null) addr = saved; // its own address, so a ?kp= typed here can't replace its trusted keyprint
		else HubListFragment.rememberTypedPrefix(mainActivity.getprefs(), addr, ip_original); // dchub:// stays as typed

		// Store in preference
		SharedPreferences.Editor editor = mainActivity.getprefs().edit();
		editor.putString(Constants.SETTINGS_NICK_KEY, nick);
		editor.putString(Constants.SETTINGS_DESCRIPTION_KEY, descriptionText.getText().toString().trim());
		editor.putString(Constants.SETTINGS_IP_KEY, ip_original);
		editor.commit();

		// Connect (NMDC, NMDCS, ADC or ADCS, from the address)
		if (mainActivity != null) {
			pendingConnectHost = addr.host; // shown as "Connected" on the button once this hub is up
			if (mainActivity.startBackgroundService(nick, addr, true)) {
				mainActivity.openChatForUserConnect(addr); // this hub's main chat, while connecting and once connected
			}
		}
	}
	public static class Connectivity {
	    public static NetworkInfo getNetworkInfo(Context context){
	        ConnectivityManager cm = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
	        return cm.getActiveNetworkInfo();
	    }
	    public static boolean isConnected(Context context){
	    	Log.d("andcpp", "isConntectd?");
	        NetworkInfo info = Connectivity.getNetworkInfo(context);
	        return (info != null && info.isConnected());
	    }
	}
	@Override
	public void onResume() {
		// Need to refresh directory displayed if changed in settings
		downloadLocation.setText(Settings.getDCDownloadsDirectory(getActivity()));
		super.onResume();
	}
}


