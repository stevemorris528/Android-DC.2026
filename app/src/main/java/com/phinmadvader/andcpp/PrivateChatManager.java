package com.phinmadvader.andcpp;

import java.util.ArrayList;
import java.util.List;

public class PrivateChatManager {
    private MainActivity mainActivity;
    public List<PrivateChatEntry> chat_stack;

    public static class PrivateChatEntry {
        public String hubIp;
        public String nick;
        // PM envelope drop-down
        public int unreadCount = 0;
        public String lastPreview;
        public boolean isRoom = false;
        public int memberCount = 0;
        /** Senders seen in a chat room (lower case), for memberCount. */
        public final java.util.Set<String> roomSenders = new java.util.HashSet<>();

        public PrivateChatEntry(String hubIp, String nick) {
            this.hubIp = hubIp;
            this.nick = nick;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof PrivateChatEntry)) return false;
            PrivateChatEntry that = (PrivateChatEntry) o;
            String h1 = (hubIp != null) ? hubIp.toLowerCase() : "";
            String h2 = (that.hubIp != null) ? that.hubIp.toLowerCase() : "";
            String n1 = (nick != null) ? nick.toLowerCase() : "";
            String n2 = (that.nick != null) ? that.nick.toLowerCase() : "";
            return h1.equals(h2) && n1.equals(n2);
        }

        @Override
        public int hashCode() {
            String h1 = (hubIp != null) ? hubIp.toLowerCase() : "";
            String n1 = (nick != null) ? nick.toLowerCase() : "";
            return h1.hashCode() ^ n1.hashCode();
        }
    }

    public PrivateChatManager(MainActivity activity) {
        mainActivity = activity;
        chat_stack = new ArrayList<>();
    }

    /**
     * An incoming PM: make sure its chat tab exists, without switching to it or reordering tabs (that pulled
     * the user away from whatever they were doing, on every hub bot's welcome PM). True if a tab was added.
     */
    public boolean addChatQuietly(String hubIp, String nick) {
        if (nick == null || nick.trim().isEmpty()) return false;
        PrivateChatEntry entry = new PrivateChatEntry(hubIp, nick);
        if (chat_stack.contains(entry)) return false;
        chat_stack.add(entry);
        if (mainActivity != null && mainActivity.tab_page_adapter != null) {
            mainActivity.tab_page_adapter.notifyDataSetChanged();
        }
        return true;
    }

    public void openChat(String hubIp, String nick) {
        if (nick == null || nick.trim().isEmpty()) return;
        PrivateChatEntry entry = new PrivateChatEntry(hubIp, nick);
        // If already exists in stack, remove old instance so it moves to end (most recent tab)
        int existing = chat_stack.indexOf(entry);
        if (existing >= 0) entry = chat_stack.remove(existing); // keep its unread count and preview
        chat_stack.add(entry);

        if (mainActivity != null && mainActivity.tab_page_adapter != null) {
            mainActivity.tab_page_adapter.notifyDataSetChanged();
            mainActivity.tab_page_adapter.move_to_last_page();
        }
    }

    public void closeChat(int index) {
        if (index >= 0 && index < chat_stack.size()) {
            chat_stack.remove(index);
            if (mainActivity != null && mainActivity.tab_page_adapter != null) {
                mainActivity.tab_page_adapter.notifyDataSetChanged();
            }
        }
    }

    public int getStackSize() {
        return chat_stack.size();
    }

    public PrivateChatEntry getEntry(int index) {
        if (index >= 0 && index < chat_stack.size()) {
            return chat_stack.get(index);
        }
        return null;
    }

    public int indexOf(String hubIp, String nick) {
        return chat_stack.indexOf(new PrivateChatEntry(hubIp, nick));
    }

    /** Total unread messages across all PMs (envelope badge). */
    public int getTotalUnread() {
        int total = 0;
        for (PrivateChatEntry e : chat_stack) total += e.unreadCount;
        return total;
    }

    /** The PM's page is showing: clear its unread count. */
    public void markRead(int index) {
        PrivateChatEntry e = getEntry(index);
        if (e == null || e.unreadCount == 0) return;
        e.unreadCount = 0;
        if (mainActivity != null) mainActivity.onPmUnreadChanged();
    }

    // ---- Blocked PM senders (hub + nick), kept in the app's settings ----
    private static final String PREF_BLOCKED = "pm_blocked";

    private static String blockKey(String hubIp, String nick) {
        return (hubIp != null ? hubIp.toLowerCase() : "") + "\n" + (nick != null ? nick.toLowerCase() : "");
    }

    public boolean isBlocked(String hubIp, String nick) {
        if (mainActivity == null) return false;
        java.util.Set<String> s = mainActivity.getprefs().getStringSet(PREF_BLOCKED, null);
        return s != null && s.contains(blockKey(hubIp, nick));
    }

    /** PMs from this user on this hub are ignored from now on. */
    public void block(String hubIp, String nick) {
        if (mainActivity == null) return;
        java.util.Set<String> s = new java.util.HashSet<>(
                mainActivity.getprefs().getStringSet(PREF_BLOCKED, new java.util.HashSet<String>()));
        s.add(blockKey(hubIp, nick));
        mainActivity.getprefs().edit().putStringSet(PREF_BLOCKED, s).apply();
    }

    public void markAllRead() {
        for (PrivateChatEntry e : chat_stack) e.unreadCount = 0;
        if (mainActivity != null) mainActivity.onPmUnreadChanged();
    }
}
