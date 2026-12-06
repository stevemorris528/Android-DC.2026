# Android DC++ (2026) — App Functions & User Guide

Languages: **English** · [Română](APP_GUIDE.ro.md) · [Polski](APP_GUIDE.pl.md) · [Русский](APP_GUIDE.ru.md) · [Deutsch](APP_GUIDE.de.md) ·
[Italiano](APP_GUIDE.it.md) · [Español](APP_GUIDE.es.md) · [Français](APP_GUIDE.fr.md) · [Português](APP_GUIDE.pt.md) · [Nederlands](APP_GUIDE.nl.md)

Reference for users, and for a help bot that answers questions about the app.
Written from the app source, version **2.1.0** (shown in About as `2.1.0.<build>`).

- **What it is:** an Android Direct Connect (DC++) client. You connect to hubs, chat, see other users, browse
  their shared files, download and upload, and send private messages.
- **Based on:** the original open-source AnDCpp project (Anish Shankar, Lakshminarayanan Srinivasan,
  Madhavan Malolan). Further development by stevemorris528 (PuffingMad).
- **Licence:** GNU GPL v3.0.
- **Download (APK and source):** https://tinyurl.com/489d5c2v
- **Needs:** Android 4.1 or newer. Encrypted transfers between users need Android 5 or newer.

---

## Contents

1. [Quick start](#1-quick-start)
2. [Screen layout: tabs and the ⋮ menu](#2-screen-layout-tabs-and-the--menu)
3. [The tabs, one by one](#3-the-tabs-one-by-one)
4. [The ⋮ (overflow) menu](#4-the--overflow-menu)
5. [Settings screen](#5-settings-screen)
6. [Hub addresses and protocols](#6-hub-addresses-and-protocols)
7. [Secure hubs and keyprints](#7-secure-hubs-and-keyprints)
8. [Downloads](#8-downloads)
9. [Uploads and your share](#9-uploads-and-your-share)
10. [Active and passive mode, VPN and PIA](#10-active-and-passive-mode-vpn-and-pia)
11. [Background running, notifications and shutdown](#11-background-running-notifications-and-shutdown)
12. [Backup, reinstall and updates](#12-backup-reinstall-and-updates)
13. [Verlihub add-on and the Hub admin panel (operators)](#13-verlihub-add-on-and-the-hub-admin-panel-operators)
14. [AI bot page (hub admin)](#14-ai-bot-page-hub-admin--ai-bot-control)
15. [Files and folders the app uses](#15-files-and-folders-the-app-uses)
16. [FAQ and troubleshooting](#16-faq-and-troubleshooting)
17. [Status words you may see](#17-status-words-you-may-see)

---

## 1. Quick start

1. Open the app. Allow **storage permission** (needed to download and to restore your settings) and allow it to
   **ignore battery optimisation** (keeps hub connections alive in the background).
2. Go to the **Login** tab. Enter a **Nickname** (no spaces) and a **Hub Address**, e.g. `hub.example.com:411`
   or `adcs://hub.example.com:2780`.
3. Tap **Connect**. A "Connecting..." box appears; when the hub is up the button briefly shows **Connected** and
   the hub's **Chat** opens.
4. Use **Users** to see who is online, tap a user → **Get file list** to browse their files, long-press a file →
   **Download**.
5. Follow progress in **Transfers**. Finished files are in `Download/Android-DC++` (changeable in Settings).
6. To find hubs: ⋮ menu → **Public Hub's**. To search files on all connected hubs: the **🔍 search icon** in
   the top bar (shown while at least one hub is connected).
7. To close the app fully: ⋮ menu → **Shutdown App** (pressing Back does not stop the background connection).

A default saved hub is added on first start (`nmdcs://bigbuds.servebeer.com:1069`).

---

## 2. Screen layout: tabs and the ⋮ menu

The top bar shows the app title, the **search icon** (only while a hub is connected), the **PM envelope ✉**
(only while a private chat is open, with a badge counting unread PMs; see [3.12](#312-pm-nick-private-chat))
and the **⋮ menu**.
Below it is a row of **tabs**; swipe left/right or tap a tab name.

Tabs, in order (some appear only when needed):

| Tab | When it shows | What it is for |
|---|---|---|
| **Welcome** | Always | Status summary and shortcut buttons |
| **Login** | Always | Enter nick + hub address, connect |
| **Hubs** | Always | Your saved and connected hubs, per-hub options |
| **Chat** | When a hub is connected/connecting | The hub's main chat |
| **Users** | When a hub is connected/connecting | Users online on that hub |
| **Search Results** | After you search | Results from all connected hubs |
| **Transfers** | Always | Downloads and uploads with speed and progress |
| **Network Stats** | Always | Totals downloaded/uploaded, connection mode |
| **File Lists** | Always | Saved file lists of users (browse offline) |
| **My Share** | Always | Browse / delete the files you share |
| **<nick>'s FileList** / **<nick> (Offline)** | When you open a file list | Browse a user's files; each folder opens as a new page |
| **PM: <nick>** | When a private chat is open | Private messages (one page per person) |

**Back button:** moves one tab to the left. On the first tab, press Back twice to leave the screen
("Please press back again to exit"). Leaving the screen does **not** disconnect hubs; use **Shutdown App**.

---

## 3. The tabs, one by one

### 3.1 Welcome
Shows one of:
- "Connected to <hub>" / "Connected to N hubs" with buttons **Open <hub>/Open Hubs** and **Connect to another Hub**.
- "You have N saved hubs." with **View Saved Hubs** and **Connect to new Hub**.
- "No hubs added yet." with **Add and Connect to a Hub**.

The buttons jump to the Hubs tab or the Login tab.

### 3.2 Login
Fields:
- **Nickname** — must not be empty and must not contain spaces.
- **Hub Address (IP:Port)** — any form in [section 6](#6-hub-addresses-and-protocols).
- **Description** (optional) — shown next to your nick. Used on every hub that has no description of its own
  (set one per hub in Hubs → Edit Hub Details).
- **Active Mode (Requires Open Port)** checkbox — allows active mode; the app still auto-detects whether it can
  really be active and falls back to passive ([section 10](#10-active-and-passive-mode-vpn-and-pia)).
- **Download Folder** — shows where files are saved (change it in Settings).
- **Connect** button.

The nick and address you enter are remembered. You can connect several hubs at once: enter another address and
tap Connect again. Errors: "Invalid Nickname", "Invalid Address", "Please connect to the internet!".

### 3.3 Hubs
Lists every **saved** hub and every **connected** hub, sorted A–Z by address.

Each row shows:
- Hub name (or address) with a green **✓** if it is a saved/favourite hub.
- Address, protocol (🔒 for secure), and status: `CONNECTED`, `CONNECTING`, `RECONNECTING`, `OFFLINE`,
  `⚠ REFUSED: <reason>`, `⚠ KEYPRINT CHANGED`, `⚠ WRONG KEYPRINT`.
- `Users: N | Tag: <your client tag>` while connected, or `Protocol: …` while offline.
- **Auto-connect** checkbox (saved hubs only) — tick to connect this hub automatically when the app starts.
  New saved hubs start unticked.
- **Open** button (while connected/connecting) — opens that hub's Chat.

**Tap or long-press a hub** for the options menu:

| Option | Shown when | What it does |
|---|---|---|
| Keyprint warning… | The secure hub had a keyprint problem | Shows the warning again with Trust new / Cancel |
| Connect | Not connected | Connects using the nick saved for this hub, else the Login nick |
| Reconnect | Connected / connecting | Drops and re-opens the connection |
| Disconnect Hub | Connected / connecting | Leaves the hub; it stays in the list |
| Delete Hub | Always | Disconnects and removes it from saved hubs |
| Add to Favorite Hubs | Not saved yet | Saves the hub |
| Edit Hub Details | Always | Edit **address**, **nickname for this hub**, **hub password** (registered nicks), **description** (shown next to your nick) and **connection** (your internet connection, e.g. Cable, DSL, 100; shown in the hub after your tag; if the hub is connected, a change is sent straight away). Each box has a label above it: Hub address, Nick, Password, Description, Connection. Save also saves the hub. |
| Hub details | Always | Address, protocol, name, status, hub software, keyprints. **Copy** button. |

If no nick is set for a hub (here or on Login), Connect opens Edit Hub Details first.

### 3.4 Chat (hub main chat)
- Shows the main chat of the hub you picked (with several hubs connected, it stays on the hub you chose).
- Type in **Type a message...** and tap **Send** (or the keyboard's Send/Enter). `/me` works on ADC hubs.
- A **Hub admin ›** button appears above the chat **only on Verlihub hubs where you are Operator or higher**
  ([section 13](#13-verlihub-add-on-and-the-hub-admin-panel-operators)).

### 3.5 Users
Header "Connected Users: N". Each row: nick (operators marked), share size, email, description (comment) and tag, followed by their connection.

**Tap or long-press a user** for the menu:
1. **Get file list** — downloads and opens their file list (falls back to a saved copy if it fails).
2. **Send private message** — opens a PM tab.
3. **Hub commands** — only if the hub sent right-click commands (and Verlihub add-on commands for your rank).
   Submenus are shown with `›`; commands that need input ask for each value (**Next** / **Send**).
4. **Copy** → Nick, Comment, Ip, Share, Tag, Email, or **All**.

### 3.6 Search (top-bar 🔍) and Search Results
- Tap 🔍, type, submit. The search goes to **every connected hub**. ("Connect to a hub to search" if none.)
- The **Search Results (N)** tab opens: each line is `nick: filename` with size; folders show as `[Folder] name`.
- **Tap a file** → confirm dialog (size, from, to) → **Download**. If you already have the complete file, it
  opens instead.
- **Tap a folder result** → opens that user's file list so you can download the folder from there.
- **Clear** button empties the results.

### 3.7 File list (a user's files)
Opens as **<nick>'s FileList** (user online) or **<nick> (Offline)** (saved copy, user not online).
- **Tap a folder** → opens it as a new page to the right (swipe back to go up).
- **Tap a file** → download confirm (or opens it if you already have it complete).
- **Long-press a file** → "Download File" dialog: **Download** (into your download folder),
  **Download to...** (pick a folder), **Cancel**.
- **Long-press a folder** → "Download Folder": downloads the whole folder and everything inside
  (**Download** / **Download to...** / **Cancel**).
- File icons follow the type (video, music, image, documents, pdf, exe, iso, web, text, archives).

**Download to... folder picker:** choose a storage (Internal storage / SD card / USB), open folders, `.. (up)`,
**New folder**, then **Download here**.

### 3.8 File Lists (saved lists)
- Every file list you have opened is saved here, A–Z, with its size. Your own list shows as "My File List".
- **Tap** to browse it (works offline; to download, the user must be online on a connected hub).
- **Long-press** → **Delete Saved List**.

### 3.9 My Share
Browse what you share: the download folder plus any extra shared folders (`[name] shared folder`).
Folders show their size and file count.
- **Tap a folder** to open it, `.. (up)` to go back.
- **Long-press a file/folder** → **Delete** (deletes it from the phone; downloads saving into it are removed from
  Transfers and your share is updated).
- **Long-press an extra shared folder** → **Stop sharing** (files are not deleted).

### 3.10 Transfers
Top: total **⬇ download speed**, **⬆ upload speed**, `DL: session (all-time)`, `UL: session (all-time)`,
**Mode: Active/Passive (…)**, and a summary `Active | Queued | Total | Done | Failed`. **Clear Finished** removes
completed items.

**Downloads list** (fastest first). Each row: file name (or "(Folder)"), `From: nick | status | % (done / size)`,
speed and time left. **Tap a completed download** to open the file. **Long-press** for options:

| Option | What it does |
|---|---|
| Pause | Pauses the download |
| Resume | Resumes a paused/failed download (resume continues where it stopped) |
| Force attempt | Retries a waiting download right now instead of after the retry delay |
| Open File | Opens a finished file |
| Open hub (<hub>) | Opens the hub chat the download goes through |
| Remove Download | Removes it from the list (file kept) |
| Delete File | Removes it and deletes the file(s) (asks to confirm) |

**Uploads list** ("No uploads running" when empty). Each row: file, `To: nick | status | progress`, speed, time
left. **Long-press** an upload: **Stop Upload**, **Stop All Uploads to <nick>**,
**Block <nick> (until app restart)** / **Unblock**, **Stop All Uploads**, **Open hub**.

### 3.11 Network Stats
- **Connection:** your current mode, e.g. `Active (UPnP, 1.2.3.4)` or `Passive (reason)`.
- **All Time** and **This Session:** DL and UL totals (all-time totals are kept across restarts).
- **Uploads / Downloads (This Session):** completed, failed, active, queued, paused, handshake failures,
  connection errors.

### 3.12 PM: <nick> (private chat)
- One page per person; swipe between them. Shows the hub it belongs to.
- **Send**, **Get File List** (that user's files), **Close** (closes the tab; messages are kept if you reopen it).
- Incoming PMs add a tab quietly without switching screen. When the app is in the background you get a
  notification "PM from <nick>"; tap it to open the chat.

**PM envelope ✉ (top bar).** Shows while at least one PM is open. The badge on it is the total number of unread
PMs (99+ above 99). It counts every new PM, also in a PM that is already open on screen, and it updates while
you type without closing the keyboard. Tap it for the PM drop-down:
- Every open PM and chat room, newest first, with the last message as a preview and its own unread count.
- People show their initials; **chat rooms** show a group icon and how many members have spoken there.
  In a room the preview shows who wrote it (`nick: message`), and your own last message shows as `You: …`.
- Tap a row to jump to that PM. **×** on a row closes that PM.
- **⊘** (red) on a row **blocks PMs from that user on that hub** — e.g. a hub bot that keeps sending the same
  message. The PM closes and "PMs from <nick> are blocked." shows. From then on their PMs are ignored: no tab, no
  row, no badge, no notification. The block is saved and stays after the app restarts.
- **Mark all read** clears every unread count. **Close all** closes every PM.
- The hub's main Chat is never in the list. Long lists scroll inside the drop-down.
- Opening a PM clears its unread count.

---

## 4. The ⋮ (overflow) menu

| Item | What it does |
|---|---|
| **Public Hub's** | Opens the public hub list ([4.1](#41-public-hubs)) |
| **Refresh File List (Share)** | Rescans your shared folders now and hashes new/changed files |
| **WiFi Only** (tick), also called the **Wi-Fi lock** | This is the app's Wi-Fi lock. When ticked, downloads **and** uploads run only on Wi-Fi/Ethernet; on mobile data they wait ("Waiting for Wi-Fi") |
| **Settings** | Opens the Settings screen ([section 5](#5-settings-screen)) |
| **About** | Version and build date, credits, **APK download link** (green ⬇ arrow: tap it to download the latest APK), **your ADC CID** and **your TLS keyprint**; **Copy CID & keyprint** button |
| **License (GNU GPLv3)** | Shows the licence summary |
| **Shutdown App** | Pauses transfers, saves state, disconnects all hubs and ends the app completely ("Closing transfers please wait :-)") |

### 4.1 Public Hubs
- Downloads a public hub list (default `http://hublist.pwiam.com/hublist.xml.bz2`; also `dchublist.org`).
  Compressed `.bz2` lists are supported.
- Choose the list **Source**, **Add URL**, **Edit URLs** (edit or delete; the last URL can't be deleted),
  **Refresh**.
- Each hub shows name, description, address (🔒 for secure, and a second secure address if the hub has one),
  users, total shared and country.
- **Tap a hub:** **Connect to Hub**, **Add to Favorite Hubs**, **Copy Address**; if the hub has a secure address
  also **Connect (Secure)**, **Add Secure to Favorite Hubs**, **Copy Secure Address**.
- Connecting from here needs a nick on the Login tab first.

---

## 5. Settings screen

| Section | Setting | Notes |
|---|---|---|
| Appearance | **Theme** | Light mode / Dark mode (dark is default) |
| Appearance | **Accent colour** | Teal (default), Blue, Green, Orange, Purple |
| Transfers | **Downloads folder** | Type a new path. Default `Download/Android-DC++` |
| Transfers | **Shared folders** | The download folder is always shared. **Add folder** shares more folders (each appears as a folder inside your share); tap one to **Stop sharing**. New files are hashed, which can take a while |
| Transfers | **Upload slots** | How many uploads at the same time. **Maximum 5, minimum 3** |
| Transfers | **Download slots** | How many downloads at the same time: **5** |
| Connection | **VPN forwarded port** | If your VPN forwards a port to the phone, enter it (1024–65535). While the VPN is on, the app listens on it and goes active. Some VPNs change the port on each reconnect |
| Connection | **PiA port forwarding** | Off / On. With Private Internet Access, the app gets a forwarded port automatically |
| Connection | **PiA login** | PIA username (p1234567) and password; used only to get a PIA port-forwarding token, stored privately on the phone, sent only to PIA. Checked right after saving |
| About | **Check for updates** | Shows the installed build; checks GitHub for a newer APK |

---

## 6. Hub addresses and protocols

| You type | Protocol | Notes |
|---|---|---|
| `host` or `host:port` or `dchub://host:port` | NMDC | Classic DC. Port 411 if none given |
| `nmdcs://host:port` | NMDC over TLS | Encrypted hub link |
| `adc://host:port` | ADC | Newer DC protocol. **Port required** |
| `adcs://host:port` | ADC over TLS | Encrypted. Optional `/?kp=SHA256/<base32>` pins the hub's keyprint |

On ADC/ADCS hubs the app supports: login (incl. registered nick + password), user list, main chat and `/me`,
PMs, searching and answering searches, file lists, downloads by TTH with resume, uploads, active and passive,
encrypted transfers (ADCS/0.10, TLS 1.2/1.3), the BLOM extension, hub right-click menus, readable refusal messages.

Connecting the same hub over the other protocol (plain vs secure) replaces the old connection.

---

## 7. Secure hubs and keyprints

- The first time you connect to an `nmdcs://` or `adcs://` hub, its **keyprint** (certificate fingerprint) is
  remembered.
- If it changes later, the app shows **"Keyprint changed: <hub>"** with **Trust new** (remember new one and
  reconnect) or **Cancel** (stay disconnected). Only trust it if you know the hub changed its certificate.
- If the address contains `?kp=` and the hub's keyprint does not match, you get **"Wrong keyprint"** and the app
  refuses to connect. Fix or remove the `?kp=` part of the address.
- Hubs tab → hub → **Hub details** shows the keyprint of this connection, the one in the address and the trusted one.
- Your own identity: **About** shows your **ADC CID** and **TLS keyprint**; both survive a reinstall via the
  settings backup.

---

## 8. Downloads

- Start from a file list (tap/long-press), from Search Results, or download whole folders.
- Files go to the download folder unless you used **Download to...**. If a name exists, ` (1)`, ` (2)` is added.
- Downloads **resume** after interruptions, reconnects, network changes and app restarts (the queue is saved and
  restored paused after a Shutdown or reinstall).
- If the user has no free slot the download waits and retries ("Queued: Waiting for slot..." / "Waiting for peer").
  Use **Force attempt** to try now.
- If the user no longer has the file: "Failed: file not available on <nick>" (not retried until you tap Resume).
- Folder downloads show one notification "Downloading Folder: <name>" with `Downloaded x/y files`.
- With **WiFi Only** on, downloads on mobile data wait ("Waiting for Wi-Fi").

---

## 9. Uploads and your share

- Others can download what you share: your download folder plus extra shared folders (Settings → Shared folders).
  The `FileLists` folder is never shared.
- Your share is rebuilt each time the app opens; hashes are cached so only new/changed files are hashed. Use
  ⋮ → **Refresh File List (Share)** to do it now.
- Manage running uploads from **Transfers** (stop, stop all to a user, block a user until restart).
- With **WiFi Only** on, uploads stop on mobile data (status shows "UL paused: Wi-Fi only, on mobile data").

---

## 10. Active and passive mode, VPN and PIA

- **Active** = other users can connect to you (faster, works with passive users). **Passive** = you can only
  connect out; two passive users cannot transfer with each other.
- The app works it out automatically (when "Active Mode" on Login is ticked):
  1. A public IP on the phone → active ("public IP").
  2. On Wi-Fi behind a router → asks the router for a port mapping (UPnP / NAT-PMP) → active ("UPnP").
  3. Otherwise passive (mobile carrier NAT, UPnP off, double NAT…).
- On a VPN: set **VPN forwarded port**, or turn on **PiA port forwarding** + **PiA login** for Private Internet
  Access.
- The mode is re-checked on every network change; hubs reconnect and get the new mode. At startup, auto-connect
  waits (max 30 s) until the mode is known ("Checking connection mode before reconnecting hubs…").
- Current mode: **Transfers** (Mode: …) and **Network Stats** (Connection).

---

## 11. Background running, notifications and shutdown

- Hub connections run in a background service with a permanent notification
  "Android DC++ Client — N active hub connections" and a **Stop DC++** button.
- Automatic reconnect after drops and network changes. If a hub says not to come back (e.g. too few slots,
  banned) the app does **not** keep reconnecting and shows `⚠ REFUSED: <reason>`.
- Other notifications: download progress/complete/paused, upload complete, PM from <nick>, app update available.
- **Shutdown App** (⋮) is the proper way to stop everything; it pauses and saves downloads and removes router
  port mappings.

---

## 12. Backup, reinstall and updates

- **Settings backup:** saved hubs, nicks, hub passwords, ports, download folder, shared folders, auto-connect
  ticks and your ADC identity are copied to `Download/Android-DC++/.settings_backup`. After uninstall + reinstall,
  once you grant storage permission they are restored ("Restored saved hubs and settings") and the screen restarts.
  PIA login has its own backup (`.pia_settings`). Unfinished downloads are also restored.
  (Passwords in the backup are scrambled, not strongly encrypted.)
- **Self-update:** on start and every 30 minutes the app checks the GitHub releases of
  `stevemorris528/Android-DC.2026` for a newer APK. If found you are asked to install it (dialog in the app, or a
  notification). After installing, the app restarts itself. Manual check: Settings → **Check for updates**.

### 12.1 Installing the APK (Android blocks apps from outside Google Play)

Languages: [English](#english) · [Română](#română) · [Polski](#polski) · [Русский](#русский) · [Deutsch](#deutsch) ·
[Italiano](#italiano) · [Español](#español) · [Français](#français) · [Português](#português) · [Nederlands](#nederlands)

#### English

Android-DC++ isn't on Google Play, so Android shows warnings when you install it. That's normal for any app
installed from outside Play. Follow these steps on your **phone**.

**1. Download the APK**
- Open **https://tinyurl.com/489d5c2v** in your phone's browser (e.g. Chrome).
- Download the latest `.apk` file.
- If Chrome says **"File might be harmful"**, tap **Download anyway**.

**2. Open the downloaded file**
- Tap the download notification, or open **Files → Downloads** and tap the `.apk`.

**3. Allow your browser to install apps (first time only)**
- Android says **"For your security, your phone is not allowed to install unknown apps from this source."**
- Tap **Settings**, switch on **Allow from this source**, then press **Back**.
- *Older Android (7 and below):* Settings → Security → tick **Unknown sources**.

**4. Install**
- Tap **Install**.

**5. If Google Play Protect blocks it**
- **"Unsafe app blocked"** or **"Play Protect doesn't recognise this app"**: tap **More details**, then **Install anyway**.
- If it asks to **"Send app for scanning"**, you can choose **Don't send**. Either way the app still installs.

**6. Open the app**
- Tap **Open**. Allow the permissions it asks for (notifications, storage) so downloads and the background service work.

**Updating**
- Updates install the same way: **⋮ → About → green ⬇ arrow**, or **Settings → Check for updates**. Your settings are kept.

#### Română

Android-DC++ nu este pe Google Play, așa că Android afișează avertismente la instalare. Este normal pentru orice
aplicație instalată din afara Play. Urmează pașii pe **telefon**.

**1. Descarcă APK-ul**
- Deschide **https://tinyurl.com/489d5c2v** în browserul telefonului (de ex. Chrome).
- Descarcă cel mai nou fișier `.apk`.
- Dacă Chrome spune **„Fișierul poate fi dăunător”**, apasă **Descarcă oricum**.

**2. Deschide fișierul descărcat**
- Apasă notificarea de descărcare sau deschide **Fișiere → Descărcări** și apasă pe `.apk`.

**3. Permite browserului să instaleze aplicații (doar prima dată)**
- Android spune că telefonul nu are voie să instaleze aplicații necunoscute din această sursă.
- Apasă **Setări**, activează **Permite din această sursă**, apoi apasă **Înapoi**.
- *Android mai vechi (7 și mai jos):* Setări → Securitate → bifează **Surse necunoscute**.

**4. Instalează**
- Apasă **Instalează**.

**5. Dacă Google Play Protect o blochează**
- **„Aplicație nesigură blocată”**: apasă **Mai multe detalii**, apoi **Instalează oricum**.
- Dacă cere să trimiți aplicația la scanare, poți alege **Nu trimite**. Aplicația se instalează oricum.

**6. Deschide aplicația**
- Apasă **Deschide**. Acordă permisiunile cerute (notificări, stocare) ca descărcările și serviciul din fundal să funcționeze.

**Actualizări**
- Actualizările se instalează la fel: **⋮ → About → săgeata verde ⬇**, sau **Settings → Check for updates**. Setările tale se păstrează.

#### Polski

Android-DC++ nie jest w Google Play, więc Android pokazuje ostrzeżenia przy instalacji. To normalne dla każdej
aplikacji spoza Play. Wykonaj te kroki na **telefonie**.

**1. Pobierz APK**
- Otwórz **https://tinyurl.com/489d5c2v** w przeglądarce telefonu (np. Chrome).
- Pobierz najnowszy plik `.apk`.
- Jeśli Chrome napisze **„Plik może być szkodliwy”**, stuknij **Pobierz mimo to**.

**2. Otwórz pobrany plik**
- Stuknij powiadomienie o pobraniu albo otwórz **Pliki → Pobrane** i stuknij `.apk`.

**3. Pozwól przeglądarce instalować aplikacje (tylko za pierwszym razem)**
- Android napisze, że telefon nie może instalować nieznanych aplikacji z tego źródła.
- Stuknij **Ustawienia**, włącz **Zezwalaj z tego źródła**, potem naciśnij **Wstecz**.
- *Starszy Android (7 i niżej):* Ustawienia → Zabezpieczenia → zaznacz **Nieznane źródła**.

**4. Zainstaluj**
- Stuknij **Zainstaluj**.

**5. Jeśli Google Play Protect zablokuje instalację**
- **„Zablokowano niebezpieczną aplikację”**: stuknij **Więcej szczegółów**, potem **Zainstaluj mimo to**.
- Jeśli poprosi o wysłanie aplikacji do skanowania, możesz wybrać **Nie wysyłaj**. Aplikacja i tak się zainstaluje.

**6. Otwórz aplikację**
- Stuknij **Otwórz**. Zezwól na uprawnienia, o które prosi (powiadomienia, pamięć), żeby pobieranie i usługa w tle działały.

**Aktualizacje**
- Aktualizacje instaluje się tak samo: **⋮ → About → zielona strzałka ⬇** albo **Settings → Check for updates**. Twoje ustawienia zostają.

#### Русский

Android-DC++ нет в Google Play, поэтому Android показывает предупреждения при установке. Это нормально для любого
приложения не из Play. Выполните шаги на **телефоне**.

**1. Скачайте APK**
- Откройте **https://tinyurl.com/489d5c2v** в браузере телефона (например, Chrome).
- Скачайте последний файл `.apk`.
- Если Chrome пишет **«Файл может быть опасен»**, нажмите **Всё равно скачать**.

**2. Откройте скачанный файл**
- Нажмите на уведомление о загрузке или откройте **Файлы → Загрузки** и нажмите на `.apk`.

**3. Разрешите браузеру устанавливать приложения (только в первый раз)**
- Android сообщит, что телефону запрещено устанавливать неизвестные приложения из этого источника.
- Нажмите **Настройки**, включите **Разрешить установку из этого источника**, затем нажмите **Назад**.
- *Старый Android (7 и ниже):* Настройки → Безопасность → отметьте **Неизвестные источники**.

**4. Установите**
- Нажмите **Установить**.

**5. Если Google Play Защита блокирует установку**
- **«Небезопасное приложение заблокировано»**: нажмите **Подробнее**, затем **Всё равно установить**.
- Если предложит отправить приложение на проверку, можно выбрать **Не отправлять**. Приложение всё равно установится.

**6. Откройте приложение**
- Нажмите **Открыть**. Дайте разрешения, которые оно просит (уведомления, хранилище), чтобы загрузки и фоновая служба работали.

**Обновления**
- Обновления устанавливаются так же: **⋮ → About → зелёная стрелка ⬇** или **Settings → Check for updates**. Ваши настройки сохраняются.

#### Deutsch

Android-DC++ ist nicht bei Google Play, deshalb zeigt Android beim Installieren Warnungen. Das ist bei jeder App
außerhalb von Play normal. Führe diese Schritte auf dem **Handy** aus.

**1. APK herunterladen**
- Öffne **https://tinyurl.com/489d5c2v** im Browser des Handys (z. B. Chrome).
- Lade die neueste `.apk`-Datei herunter.
- Wenn Chrome **„Datei könnte schädlich sein“** meldet, tippe auf **Trotzdem herunterladen**.

**2. Heruntergeladene Datei öffnen**
- Tippe auf die Download-Benachrichtigung oder öffne **Dateien → Downloads** und tippe auf die `.apk`.

**3. Dem Browser das Installieren erlauben (nur beim ersten Mal)**
- Android meldet, dass das Handy keine unbekannten Apps aus dieser Quelle installieren darf.
- Tippe auf **Einstellungen**, schalte **Dieser Quelle vertrauen** ein und drücke dann **Zurück**.
- *Älteres Android (7 und älter):* Einstellungen → Sicherheit → **Unbekannte Quellen** ankreuzen.

**4. Installieren**
- Tippe auf **Installieren**.

**5. Wenn Google Play Protect die App blockiert**
- **„Unsichere App blockiert“**: tippe auf **Weitere Details**, dann **Trotzdem installieren**.
- Wenn gefragt wird, ob die App zur Prüfung gesendet werden soll, kannst du **Nicht senden** wählen. Die App wird trotzdem installiert.

**6. App öffnen**
- Tippe auf **Öffnen**. Erlaube die angefragten Berechtigungen (Benachrichtigungen, Speicher), damit Downloads und der Hintergrunddienst funktionieren.

**Updates**
- Updates werden genauso installiert: **⋮ → About → grüner Pfeil ⬇** oder **Settings → Check for updates**. Deine Einstellungen bleiben erhalten.

#### Italiano

Android-DC++ non è su Google Play, quindi Android mostra degli avvisi durante l'installazione. È normale per
qualsiasi app installata fuori da Play. Segui questi passi sul **telefono**.

**1. Scarica l'APK**
- Apri **https://tinyurl.com/489d5c2v** nel browser del telefono (es. Chrome).
- Scarica il file `.apk` più recente.
- Se Chrome dice **"Il file potrebbe essere dannoso"**, tocca **Scarica comunque**.

**2. Apri il file scaricato**
- Tocca la notifica del download, oppure apri **File → Download** e tocca il file `.apk`.

**3. Consenti al browser di installare app (solo la prima volta)**
- Android avvisa che il telefono non può installare app sconosciute da questa origine.
- Tocca **Impostazioni**, attiva **Consenti da questa origine**, poi premi **Indietro**.
- *Android meno recente (7 e precedenti):* Impostazioni → Sicurezza → spunta **Origini sconosciute**.

**4. Installa**
- Tocca **Installa**.

**5. Se Google Play Protect la blocca**
- **"App non sicura bloccata"**: tocca **Altri dettagli**, poi **Installa comunque**.
- Se chiede di inviare l'app per la scansione, puoi scegliere **Non inviare**. L'app si installa comunque.

**6. Apri l'app**
- Tocca **Apri**. Concedi i permessi richiesti (notifiche, archiviazione) perché download e servizio in background funzionino.

**Aggiornamenti**
- Gli aggiornamenti si installano allo stesso modo: **⋮ → About → freccia verde ⬇**, oppure **Settings → Check for updates**. Le tue impostazioni restano.

#### Español

Android-DC++ no está en Google Play, así que Android muestra avisos al instalarla. Es normal en cualquier app
instalada fuera de Play. Sigue estos pasos en el **teléfono**.

**1. Descarga el APK**
- Abre **https://tinyurl.com/489d5c2v** en el navegador del teléfono (p. ej. Chrome).
- Descarga el archivo `.apk` más reciente.
- Si Chrome dice **"El archivo puede ser dañino"**, toca **Descargar de todos modos**.

**2. Abre el archivo descargado**
- Toca la notificación de descarga, o abre **Archivos → Descargas** y toca el `.apk`.

**3. Permite que el navegador instale apps (solo la primera vez)**
- Android avisa de que el teléfono no puede instalar apps desconocidas de esta fuente.
- Toca **Ajustes**, activa **Permitir de esta fuente** y luego pulsa **Atrás**.
- *Android antiguo (7 o anterior):* Ajustes → Seguridad → marca **Orígenes desconocidos**.

**4. Instala**
- Toca **Instalar**.

**5. Si Google Play Protect la bloquea**
- **"Se ha bloqueado una app no segura"**: toca **Más detalles** y luego **Instalar de todos modos**.
- Si pide enviar la app para analizarla, puedes elegir **No enviar**. La app se instala igualmente.

**6. Abre la app**
- Toca **Abrir**. Concede los permisos que pida (notificaciones, almacenamiento) para que las descargas y el servicio en segundo plano funcionen.

**Actualizaciones**
- Las actualizaciones se instalan igual: **⋮ → About → flecha verde ⬇**, o **Settings → Check for updates**. Tus ajustes se conservan.

#### Français

Android-DC++ n'est pas sur Google Play, donc Android affiche des avertissements à l'installation. C'est normal
pour toute appli installée hors de Play. Suivez ces étapes sur le **téléphone**.

**1. Télécharger l'APK**
- Ouvrez **https://tinyurl.com/489d5c2v** dans le navigateur du téléphone (par ex. Chrome).
- Téléchargez le fichier `.apk` le plus récent.
- Si Chrome indique **« Ce fichier peut être dangereux »**, appuyez sur **Télécharger quand même**.

**2. Ouvrir le fichier téléchargé**
- Appuyez sur la notification de téléchargement, ou ouvrez **Fichiers → Téléchargements** et appuyez sur le `.apk`.

**3. Autoriser le navigateur à installer des applis (la première fois seulement)**
- Android indique que le téléphone n'est pas autorisé à installer des applis inconnues de cette source.
- Appuyez sur **Paramètres**, activez **Autoriser cette source**, puis appuyez sur **Retour**.
- *Android plus ancien (7 et moins) :* Paramètres → Sécurité → cochez **Sources inconnues**.

**4. Installer**
- Appuyez sur **Installer**.

**5. Si Google Play Protect bloque l'appli**
- **« Application dangereuse bloquée »** : appuyez sur **Plus d'infos**, puis **Installer quand même**.
- S'il propose d'envoyer l'appli pour analyse, vous pouvez choisir **Ne pas envoyer**. L'appli s'installe quand même.

**6. Ouvrir l'appli**
- Appuyez sur **Ouvrir**. Accordez les autorisations demandées (notifications, stockage) pour que les téléchargements et le service en arrière-plan fonctionnent.

**Mises à jour**
- Les mises à jour s'installent de la même façon : **⋮ → About → flèche verte ⬇**, ou **Settings → Check for updates**. Vos paramètres sont conservés.

#### Português

O Android-DC++ não está no Google Play, por isso o Android mostra avisos na instalação. É normal em qualquer app
instalada fora do Play. Siga estes passos no **telemóvel/celular**.

**1. Baixe o APK**
- Abra **https://tinyurl.com/489d5c2v** no navegador do telemóvel/celular (ex.: Chrome).
- Baixe o ficheiro/arquivo `.apk` mais recente.
- Se o Chrome disser **"O arquivo pode ser perigoso"**, toque em **Fazer o download mesmo assim**.

**2. Abra o ficheiro/arquivo baixado**
- Toque na notificação de download, ou abra **Ficheiros/Arquivos → Downloads** e toque no `.apk`.

**3. Permita que o navegador instale apps (só na primeira vez)**
- O Android avisa que o aparelho não pode instalar apps desconhecidas desta fonte.
- Toque em **Definições/Configurações**, ative **Permitir desta fonte** e depois prima **Voltar**.
- *Android mais antigo (7 ou anterior):* Configurações → Segurança → marque **Fontes desconhecidas**.

**4. Instale**
- Toque em **Instalar**.

**5. Se o Google Play Protect bloquear**
- **"App não segura bloqueada"**: toque em **Mais detalhes** e depois em **Instalar mesmo assim**.
- Se pedir para enviar a app para análise, pode escolher **Não enviar**. A app instala-se na mesma.

**6. Abra a app**
- Toque em **Abrir**. Dê as permissões pedidas (notificações, armazenamento) para que os downloads e o serviço em segundo plano funcionem.

**Atualizações**
- As atualizações instalam-se da mesma forma: **⋮ → About → seta verde ⬇**, ou **Settings → Check for updates**. As suas definições mantêm-se.

#### Nederlands

Android-DC++ staat niet in Google Play, dus Android toont waarschuwingen bij het installeren. Dat is normaal voor
elke app van buiten Play. Volg deze stappen op de **telefoon**.

**1. Download de APK**
- Open **https://tinyurl.com/489d5c2v** in de browser van je telefoon (bijv. Chrome).
- Download het nieuwste `.apk`-bestand.
- Als Chrome **"Bestand kan schadelijk zijn"** meldt, tik op **Toch downloaden**.

**2. Open het gedownloade bestand**
- Tik op de downloadmelding, of open **Bestanden → Downloads** en tik op de `.apk`.

**3. Sta de browser toe apps te installeren (alleen de eerste keer)**
- Android meldt dat de telefoon geen onbekende apps van deze bron mag installeren.
- Tik op **Instellingen**, zet **Toestaan van deze bron** aan en druk dan op **Terug**.
- *Oudere Android (7 en lager):* Instellingen → Beveiliging → vink **Onbekende bronnen** aan.

**4. Installeren**
- Tik op **Installeren**.

**5. Als Google Play Protect de app blokkeert**
- **"Onveilige app geblokkeerd"**: tik op **Meer informatie** en dan **Toch installeren**.
- Als gevraagd wordt de app te sturen voor een scan, kun je **Niet verzenden** kiezen. De app wordt toch geïnstalleerd.

**6. Open de app**
- Tik op **Openen**. Geef de gevraagde rechten (meldingen, opslag) zodat downloads en de achtergronddienst werken.

**Updates**
- Updates installeer je op dezelfde manier: **⋮ → About → groene pijl ⬇**, of **Settings → Check for updates**. Je instellingen blijven bewaard.

---

## 13. Verlihub add-on and the Hub admin panel (operators)

For **Verlihub** NMDC hubs (detected from the hub's software). Everything is sent over the app's own hub
connection as normal operator commands; nothing is sent to other hubs.

### 13.1 Your rank
On connect the app quietly sends `+myinfo` and reads your class. Classes: Guest, Registered, VIP, Operator,
Cheef, Admin, Master. If unknown it uses Operator when you are in the op list, else Guest. Add-on mode per hub:
**Auto (only on Verlihub hubs)**, **Always on**, **Off**. You can also set your rank by hand (only your own level
or lower).

### 13.2 Hub commands (Users tab → user → Hub commands)
Commands your rank allows appear under **Verlihub ›**, for example:
- Everyone: Help, My info, My IP, About this hub, Register me; Registered: Change my password.
- VIP+: Kick. Operator+: Get IP / host / info, Kick, Drop, Gag/Ungag, Ban, Temp ban, Unban, Set topic, Hide me.
- Cheef+: Temporary class, messages to classes/everyone. Admin+: Register user, Change class, Delete registration,
  Hub name/description, Max users, Min share, Hub owner, Show/Change a setting, Reload config, Hub stats.
- Master: Register on hublists, **Restart hub**, **Stop hub** (both ask to confirm; a stopped hub can't be
  started from the app).

### 13.3 Hub admin panel
Open with the **Hub admin ›** button above the Chat (Operator or higher on a Verlihub hub). A full-screen
"Verlihub Admin" panel with a **☰** drawer, a status dot (Online / Connecting… / Offline / Error) and
**⟳ Reload hub**. It includes **AI bot control** (the AI bot page, section 14). Pages:

| Page | What you can do |
|---|---|
| **Dashboard** | Users online, operators online, total share, hub info, last hub reply; quick actions: Broadcast, Change topic, Kick/ban, Unban, Edit MOTD, Edit rules, Welcome PM, Reload hub, Restart hub, Broadcast to hublists, AI bot status |
| **MOTD & docs** | List hub docs (MOTD, rules, help…); **+ New doc**; edit text, who receives it (class from/to), send as PM, send on login, list in +help, sender nick; **Save**, **Reload from hub**, **Delete** |
| **Welcome PM** | Turn the PM sent on every connect on/off, write it (e.g. `Welcome %[NICK]!`), **Save welcome PM**; see other messages sent on login |
| **Users** | Online users with filter (nick, description, IP); Info, PM, Kick, Ban (1 hour / 1 day / 1 week / 30 days / Permanent, with reason), Copy |
| **Registered users** | Accounts on the hub, filter by nick/class; **Register user** (nick, class, password with **Generate**); change class, set password, rename, enable/disable, delete account |
| **Hublists** | Hublist addresses the hub registers on; **+ Add**, Remove, **⟳ Check which are live**, **⌖ Register now (!hublist)**; Manual or Automatic registration with interval; options (port, send min share, send hub address). Admin+ |
| **Hub settings** | Read and change hub settings (common ones first, search for others). Admin+ (class 5) |
| **Chat & console** | Main chat, PMs and hub replies in one place; send to main chat, a PM, or a hub command |
| **Connection** | Address/nick/password come from the app's Hubs tab; **Connect**, **Disconnect**; Advanced: operator nick, hub bot nick, command prefix, encoding, TLS (nmdcs) |
| **AI bot** | **AI bot control:** status, restart bot, refresh docs; run the quiz and scoreboard; edit the additional bot info; set personality, rules and messages (10 languages), who can chat with it, AI model, spend limits and API key; test chat and see the chat log. See [section 14](#14-ai-bot-page-hub-admin--ai-bot-control) |

---

## 14. AI bot page (hub admin) — AI bot control

Controls the hub's AI chat bot (a hub-side script) by private message commands `botctl <command>` sent to the
bot's nick. Operators can see its status; **only Master class can change it**.

Enter the **Bot's nick on the hub** (e.g. `Hub`) and tap **⟳ Load bot**. The page has seven tabs:

**Overview**
- Status: Running / Running, switched off / Not running. Shows if the bot turned itself off (e.g. spend cap).
- **↻ Restart bot** restarts the bot script on the hub. **⟳ Refresh docs** makes the bot download this guide
  from GitHub again now.
- **Last GitHub docs update**, **Spend today**, **Spend this month** (with the caps), and whether an API key is set.

**Quiz** — a trivia quiz the bot runs in main chat.
- **▶ Start quiz now**, **■ Stop quiz**, live status (question x of y, who started it, players, time left, next
  automatic game), questions downloaded.
- **Scoreboard:** Player, Games, Wins, Beat the Chaser; **⟳ Refresh scoreboard**; **Reset scoreboard** (asks first,
  can't be undone).
- Settings: **Quiz on**; **The Chaser plays** (the bot plays along and players try to beat it); **Players can start
  a quiz**; **Instant answers** (first right answer ends the question); **Anyone can stop a quiz**.
- **Automatic games:** a game every N minutes (0 = off).
- **Game length:** set by number of questions or by minutes; players per game; time to answer; pause between
  questions; stop after N unanswered questions.
- **Points:** for a right answer, extra for the fastest; **Chaser accuracy (%)**.
- **Who can play:** minimum class; wait between games for players.
- **Questions:** region (2 letters, e.g. GB; empty = worldwide); how many questions to keep downloaded.
- Players use `!quiz` and answer with `!a` `!b` `!c`. **Save quiz settings**.

**Additional bot info** — the text the bot answers hub questions from. If it isn't in here, the bot says it doesn't
know. Lines starting with `#` are notes only you see. **⟳ Load** reads it from the bot; **Save additional bot info**
saves it (long text is sent in pieces). Changes work from the bot's next answer.

**Personality & messages**
- **Personality** (how the bot talks and behaves) and **Rules** (one per line).
- **Welcome message** (`{nick}` and `{address}` are filled in), **Timed notice** in English, Russian, Romanian,
  Polish, German, Italian, Spanish, French, Portuguese and Dutch, and the **TLS reminder** messages.
- **Save personality & messages**.

**Chat log** — **⟳ Refresh log** shows recent replies: Time, User, Question, Bot's answer.

**Test & API key**
- **Test chat:** ask the bot something; only you see the answer, nothing is posted to the hub.
- **API key:** paste the new key → **Replace key** (asks first; the old key stops working straight away). Only
  allowed over an encrypted (nmdcs/TLS) connection. The key is stored on the hub and never shown again, only its
  last characters.

**Settings** (**Save settings**)
- **Switches:** AI answers (off = the bot still posts notices and welcomes and runs the quiz), Welcome message,
  Timed notice, TLS reminder.
- **Identity:** bot nick (one word), description (shown in the user list), secure address (`nmdcs://…`),
  triggers (words that make the bot answer, separated by spaces).
- **AI:** model (e.g. `claude-haiku-5-5`), longest reply in main chat and in PM (characters), messages remembered
  per conversation, forget a conversation after (minutes), follow-up window (minutes) and gap (seconds).
- **Who can chat with the bot:** minimum class, cooldown per user (seconds), rate limit (questions per seconds).
- **Timing:** timed notice every (minutes), timed notice languages, TLS reminder every (minutes; 4320 = 3 days),
  most TLS reminders per user.
- **Spend limits:** daily and monthly cap in USD (0 = no cap; at the cap the bot turns itself off and tells Masters).
- **Log and docs:** replies to keep in the log (0–1000), docs refresh every (hours), GitHub repo, branch and docs file.
- **Text encoding:** main chat encoding (e.g. utf-8), fallback input encoding (e.g. cp1252).
- **Other settings:** settings the bot has that the app doesn't know by name; they can still be edited and saved.

After saving, the app reads each value back from the bot and tells you if one wasn't saved.
Errors such as "<nick> is not in the hub's user list" or "answered, but not with the control commands" mean the
bot isn't online or its script doesn't support control commands.

---

## 15. Files and folders the app uses

| Path | Content |
|---|---|
| `Download/Android-DC++/` | Default download folder (also shared) |
| `…/Android-DC++/FileLists/<nick>.xml` | Saved file lists (File Lists tab); not shared |
| `Download/Android-DC++/.settings_backup` | Settings backup for reinstalls |
| `Download/Android-DC++/.pia_settings` | PIA login backup |

---

## 16. FAQ and troubleshooting

**How many slots does the app have? What is the maximum?** Android-DC++ has 5 upload slots and 5 download slots.

**Is there an APK download link in the app? Where can I download the app?** Yes. ⋮ → About → green ⬇ arrow downloads the latest APK. Download link: https://tinyurl.com/489d5c2v

**Does the app have a Wi-Fi lock? (Wi-Fi only)** Yes. In this app "Wi-Fi lock" and "WiFi Only" mean the same thing: ⋮ → tick **WiFi Only** to lock downloads and uploads to Wi-Fi/Ethernet. On mobile data they wait.

**Does the app have a Hub admin panel? Does the app support hub admin functions?** Yes. Android-DC++ has hub admin functions: on Verlihub hubs for Operator or higher: **Hub admin ›** button above the Chat. It covers the dashboard, MOTD and docs, welcome PM, users and bans, registered accounts, hublists, hub settings, chat console, and **AI bot control** (turn the hub AI bot on/off and set it up; changes need Master class).

**Questions about "the app", "it" or "Android-DC++"** are about the Android-DC++ app, not about the hub the user is chatting in. Answer what the app can do.

**How do I connect to a hub?** Login tab → nick + address → Connect. Or Hubs tab → tap a saved hub → Connect.
Or ⋮ → Public Hub's → tap a hub → Connect to Hub.

**How do I save a hub / connect automatically at start?** Hubs tab → tap hub → Add to Favorite Hubs (or Edit Nick
& Password → Save). Then tick its **Auto-connect** box.

**How do I use a different nick or a password on one hub?** Hubs tab → tap hub → **Edit Hub Details**.

**"Invalid Nickname"** — nick is empty or has a space.

**"Invalid Address"** — check the format; `adc://` and `adcs://` need a port.

**Hub shows `⚠ REFUSED: …`** — the hub refused you (wrong password, nick taken, too few slots, share too small,
banned, not allowed to search/download). Fix the cause (e.g. Settings → Upload slots, set the password in
Edit Hub Details) and Reconnect. The app does not retry endlessly on refusals.

**Keyprint changed / wrong keyprint** — see [section 7](#7-secure-hubs-and-keyprints).

**Search icon missing** — it shows only while at least one hub is connected.

**Download stuck on "Waiting for peer" / "Queued"** — the other user has no free slot or is offline/passive.
It retries automatically; long-press → **Force attempt** to try now. Two passive users can't transfer.

**"Waiting for Wi-Fi"** — ⋮ → **WiFi Only** is ticked and you are on mobile data. Untick it or join Wi-Fi.

**"Slot not available and no cached list found."** — couldn't get the user's file list and there is no saved copy.
Try again later.

**I'm always Passive** — normal on mobile data. On Wi-Fi, enable UPnP on the router. On a VPN, set
VPN forwarded port or PIA port forwarding.

**Where are my downloads?** `Download/Android-DC++` unless changed in Settings → Downloads folder. Tap a
completed download in Transfers to open it.

**How do I share more folders?** Settings → Shared folders → Add folder. Then ⋮ → Refresh File List (Share).

**How do I delete a downloaded file?** My Share → long-press → Delete, or Transfers → long-press → Delete File.

**How do I stop someone downloading from me?** Transfers → long-press their upload → Stop / Block <nick>.

**The app keeps running after I leave it.** That's the background service keeping hubs connected. Use
⋮ → Shutdown App, or the notification's **Stop DC++**.

**I reinstalled and lost my hubs.** Grant storage permission; the app restores from
`Download/Android-DC++/.settings_backup` if it exists.

**How do I update?** Automatic (asks you), or Settings → Check for updates. Latest APK:
https://tinyurl.com/489d5c2v

**Where do I find my CID / keyprint?** ⋮ → About → Copy CID & keyprint.

**Hub admin button not shown** — only on Verlihub hubs where you are Operator or higher.

**Change theme / colour?** Settings → Theme / Accent colour.

---

## 17. Status words you may see

**Hubs:** CONNECTED, CONNECTING, RECONNECTING, OFFLINE, OFFLINE (Favorite), ⚠ REFUSED, ⚠ KEYPRINT CHANGED,
⚠ WRONG KEYPRINT.

**Downloads:** Connecting, Queued, Downloading, Waiting for peer (reason), Waiting for Wi-Fi, Paused, Completed,
Failed.

**Uploads:** Connecting, Waiting for request, Queued, Uploading, Completed, Failed.

**Notifications:** "Queued: Waiting for slot...", "Connection lost, re-queuing...",
"Connection interrupted, auto-resuming...", "Download Paused", "Download Complete",
"Folder Download Complete", "Upload Complete", "PM from <nick>".

---

*Developer note:* the source also contains a minimal NMDC "Hub Test" connection probe (`HubTestFragment`,
`TestActivity`), but it is not reachable from the current app menus.
