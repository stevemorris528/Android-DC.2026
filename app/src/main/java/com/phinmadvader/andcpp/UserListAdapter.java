package com.phinmadvader.andcpp;

import java.util.ArrayList;
import java.util.List;

import com.phinmadvader.andcpp.DCPPService.FileSize;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Filter;
import android.widget.ImageView;
import android.widget.TextView;

public class UserListAdapter extends ArrayAdapter<DCUserComparable> {

	public interface OnUserMenuClickListener {
		void onUserMenuClick(View anchorView, DCUserComparable user);
	}

	private final Context context;
	private final List<DCUserComparable> nickList;
	private OnUserMenuClickListener menuClickListener;

	public UserListAdapter(Context context, int textViewResourceId,
			List<DCUserComparable> nickList) {
		super(context, textViewResourceId, nickList);
		this.context = context;
		this.nickList = nickList;
	}

	public void setOnUserMenuClickListener(OnUserMenuClickListener listener) {
		this.menuClickListener = listener;
	}

	@Override
	public View getView(int position, View convertView, ViewGroup parent) {
		if (convertView == null) {
			LayoutInflater inflater = (LayoutInflater) context
					.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
			convertView = inflater.inflate(R.layout.row_element, parent, false);
		}

		TextView title = (TextView) convertView.findViewById(R.id.text11);
		TextView support = (TextView) convertView.findViewById(R.id.text12);
		ImageView image = (ImageView) convertView.findViewById(R.id.icon);

		DCUserComparable user = getItem(position);
		if (user == null) return convertView;

		title.setText(user.nick);
		FileSize fs = new FileSize((double)user.share_size);
		// Client tag (e.g. <DC++ V:0.868,M:A,H:1/0/2,S:3>: client, active/passive mode, hubs, slots) on its own line.
		String tag = user.tag != null ? user.tag.trim() : "";
		// The user's comment ($MyINFO description / ADC DE), on its own line above the tag.
		String comment = user.description != null ? user.description.trim() : "";
		// The user's connection ($MyINFO connection field), shown after the tag.
		String connection = user.connection_speed != null ? user.connection_speed.trim() : "";
		String tagLine = tag + (tag.isEmpty() || connection.isEmpty() ? "" : " ") + connection;
		support.setText("Share: "
				+ String.format("%.4g %s", fs.fileSize, fs.unit)  + "  " + (user.email != null ? user.email : "")
				+ (comment.isEmpty() ? "" : "\n" + comment)
				+ (tagLine.isEmpty() ? "" : "\n" + tagLine));
		if (isOtherHybridSide(user)) {
			image.setImageDrawable(blockedIcon(userIcon(user)));
		} else {
			image.setImageResource(userIcon(user));
		}

		View overflowMenu = convertView.findViewById(R.id.user_overflow_menu);
		if (overflowMenu != null) {
			overflowMenu.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View v) {
					if (menuClickListener != null) {
						menuClickListener.onUserMenuClick(v, user);
					}
				}
			});
		}

		return convertView;
	}

	private final java.util.Map<String, Integer> iconIds = new java.util.HashMap<String, Integer>();

	/**
	 * Hybrid hub (e.g. Verlihub with an ADCS and an NMDCS port) that tags each user's description with the side they
	 * logged in on: NMDCS users can only download from NMDCS users, ADCS users only from ADCS users. True for a user
	 * on the other side from this list: "[NMDCS]" in an ADC hub's list, "[ADCS]" in an NMDC hub's list.
	 */
	private static boolean isOtherHybridSide(DCUserComparable user) {
		String d = user.description != null ? user.description.trim() : "";
		return user.sid != null ? d.startsWith("[NMDCS]") : d.startsWith("[ADCS]");
	}

	/** The user's icon with the red ⊘ blocked badge over its corner. */
	@SuppressWarnings("deprecation")
	private android.graphics.drawable.Drawable blockedIcon(int iconId) {
		android.content.res.Resources r = context.getResources();
		return new android.graphics.drawable.LayerDrawable(new android.graphics.drawable.Drawable[] {
				r.getDrawable(iconId), r.getDrawable(R.drawable.user_blocked_badge) });
	}

	/** ApexDC++ user icon (UserInfoBase::getImage), plus phone icons for this app's users. Names: USER_ICON_NAMES.md. */
	private int userIcon(DCUserComparable user) {
		boolean phone = (user.tag != null && user.tag.startsWith("<Android-DC++ "))
				|| (user.client != null && user.client.startsWith("AndroidDC++"));
		String device;
		if (phone) device = user.op ? "phone_op" : "phone";
		else if (user.op) device = "op";
		else if ((user.speed_id & 0x08) != 0) device = "fireball";
		else if ((user.speed_id & 0x04) != 0) device = "server";
		else device = connectionDevice(user.connection_speed);

		boolean adc = user.features.contains("ADC0") && user.features.contains("SEGA")
				&& ((user.features.contains("TCP4") && user.features.contains("UDP4")) || user.features.contains("NAT0"));
		// ADC user the hub sent with no SU at all (e.g. Verlihub's NMDCS-side users): mode unknown, not passive.
		boolean adcNoFeatures = user.sid != null && user.features.isEmpty();
		boolean passive = !user.active && !user.features.contains("NAT0") && !adcNoFeatures;

		StringBuilder name = new StringBuilder("user_").append(device);
		if (user.away) name.append("_away");
		if (adc) name.append("_adc");
		if (passive) name.append("_passive");
		String key = name.toString();

		Integer id = iconIds.get(key);
		if (id == null) {
			id = context.getResources().getIdentifier(key, "drawable", context.getPackageName());
			iconIds.put(key, id);
		}
		return id;
	}

	/** Device part from the $MyINFO connection field; empty / unknown gives "dcpp". */
	private static String connectionDevice(String connection) {
		String c = connection != null ? connection : "";
		if (c.equals("28.8Kbps") || c.equals("33.6Kbps") || c.equals("56Kbps") || c.equals("Modem") || c.equals("ISDN")) return "modem";
		if (c.equals("Satellite") || c.equals("Microwave") || c.equals("Wireless")) return "wireless";
		if (c.equals("DSL") || c.equals("Cable")) return "dsl";
		if (c.startsWith("LAN")) return "lan";
		if (c.startsWith("NetLimiter")) return "netlimiter";
		double v;
		try {
			v = Double.parseDouble(c.trim());
		} catch (NumberFormatException e) {
			v = 0;
		}
		if (v >= 10) return "s10";
		if (v > 0.1) return "s0_1";
		if (v >= 0.01) return "s0_01";
		if (v > 0) return "s0";
		return "dcpp";
	}

	@Override
	public Filter getFilter() {
		return new Filter() {
			@Override
			protected FilterResults performFiltering(CharSequence constraint) {
				return new FilterResults();
			}
			@Override
			protected void publishResults(CharSequence constraint, FilterResults results) {}
		};
	}
}
