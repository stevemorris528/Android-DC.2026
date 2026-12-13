# Android DC++ (2026) — App-Funktionen und Benutzerhandbuch

Sprachen: [English](APP_GUIDE.md) · [Română](APP_GUIDE.ro.md) · [Polski](APP_GUIDE.pl.md) · [Русский](APP_GUIDE.ru.md) · **Deutsch** ·
[Italiano](APP_GUIDE.it.md) · [Español](APP_GUIDE.es.md) · [Français](APP_GUIDE.fr.md) · [Português](APP_GUIDE.pt.md) · [Nederlands](APP_GUIDE.nl.md) · [Magyar](APP_GUIDE.hu.md)

**App installieren:** siehe [12.1 APK installieren](#apk) (an Google Play Protect vorbei).

Namen von Schaltflächen, Tabs und Menüs bleiben auf Englisch, so wie sie in der App erscheinen.

Handbuch für Benutzer, erstellt aus dem Quellcode der App, Version **2.1.0** (in About als `2.1.0.<build>` angezeigt).

- **Was es ist:** ein Direct-Connect-Client (DC++) für Android. Du verbindest dich mit Hubs, chattest, siehst andere
  Benutzer, durchsuchst ihre freigegebenen Dateien, lädst herunter und hoch und schickst private Nachrichten.
- **Basiert auf:** dem ursprünglichen Open-Source-Projekt AnDCpp (Anish Shankar, Lakshminarayanan Srinivasan,
  Madhavan Malolan). Weiterentwicklung durch stevemorris528 (PuffingMad).
- **Lizenz:** GNU GPL v3.0.
- **Startseite:** https://stevemorris528.github.io/
- **Automatisches Speichern:** Einstellungen, Hubs und laufende Übertragungen werden automatisch auf dem Handy gespeichert. Nach App-Update oder Deinstallation und Neuinstallation werden Einstellungen & Hubs automatisch neu geladen. Siehe [Abschnitt 12](#s12).
- **Benötigt:** Android 4.1 oder neuer. Verschlüsselte Übertragungen zwischen Benutzern benötigen Android 5 oder neuer.

---

## Inhalt

1. [Schnellstart](#s1)
2. [Bildschirmaufbau: Tabs und das ⋮-Menü](#s2)
3. [Die Tabs im Einzelnen](#s3)
4. [Das ⋮-Menü](#s4)
5. [Der Settings-Bildschirm](#s5)
6. [Hub-Adressen und Protokolle](#s6)
7. [Sichere Hubs und Keyprints](#s7)
8. [Downloads](#s8)
9. [Uploads und deine Freigabe](#s9)
10. [Aktiver und passiver Modus, VPN und PIA](#s10)
11. [Hintergrundbetrieb, Benachrichtigungen und Beenden](#s11)
12. [Sicherung, Neuinstallation und Updates](#s12)
13. [Hub-admin-Panel (Operatoren)](#s13)
14. [AI-bot-Seite (Hub admin) — KI-Bot-Steuerung](#s14)
15. [Von der App genutzte Dateien und Ordner](#s15)
16. [FAQ und Fehlerbehebung](#s16)
17. [Statuswörter, die du sehen kannst](#s17)

---

<a id="s1"></a>
## 1. Schnellstart

1. Öffne die App. Erlaube den **Speicherzugriff** (nötig zum Herunterladen und zum Wiederherstellen deiner
   Einstellungen) und erlaube ihr, die **Akku-Optimierung zu ignorieren** (hält Hub-Verbindungen im Hintergrund).
2. Gehe zum Tab **Login**. Gib einen **Nickname** (ohne Leerzeichen) und eine **Hub Address** ein, z. B.
   `hub.example.com:411` oder `adcs://hub.example.com:2780`.
3. Tippe auf **Connect**. Ein "Connecting..."-Fenster erscheint; sobald der Hub verbunden ist, zeigt die Schaltfläche
   kurz **Connected** und der **Chat** des Hubs öffnet sich.
4. Unter **Users** siehst du, wer online ist; tippe auf einen Benutzer → **Get file list**, um seine Dateien
   anzusehen, halte eine Datei gedrückt → **Download**.
5. Den Fortschritt siehst du in **Transfers**. Fertige Dateien liegen in `Download/Android-DC++` (änderbar in Settings).
6. Hubs finden: ⋮-Menü → **Public Hub's**. Dateien auf allen verbundenen Hubs suchen: das **🔍-Symbol** in der oberen
   Leiste (sichtbar, solange mindestens ein Hub verbunden ist).
7. App ganz beenden: ⋮-Menü → **Shutdown App** (Zurück beendet die Hintergrundverbindung nicht).

Beim ersten Start wird ein gespeicherter Standard-Hub hinzugefügt (`nmdcs://bigbuds.servebeer.com:1069`).

---

<a id="s2"></a>
## 2. Bildschirmaufbau: Tabs und das ⋮-Menü

Die obere Leiste zeigt den App-Titel, das **Suchsymbol** (nur solange ein Hub verbunden ist), den **PM-Umschlag ✉**
(nur solange ein privater Chat offen ist, mit einem Zähler für ungelesene PMs; siehe [3.12](#s3-12)) und das **⋮-Menü**.
Darunter ist eine Reihe von **Tabs**; wische nach links/rechts oder tippe auf einen Tab-Namen.

Tabs der Reihe nach (manche erscheinen nur bei Bedarf):

| Tab | Wann sichtbar | Wofür |
|---|---|---|
| **Welcome** | Immer | Statusübersicht und Schnellzugriffe |
| **Login** | Immer | Nick + Hub-Adresse eingeben, verbinden |
| **Hubs** | Immer | Gespeicherte und verbundene Hubs, Optionen pro Hub |
| **Chat** | Wenn ein Hub verbunden ist/sich verbindet | Hauptchat des Hubs |
| **Users** | Wenn ein Hub verbunden ist/sich verbindet | Benutzer online auf diesem Hub |
| **Search Results** | Nach einer Suche | Ergebnisse aller verbundenen Hubs |
| **Transfers** | Immer | Downloads und Uploads mit Geschwindigkeit und Fortschritt |
| **Network Stats** | Immer | Summen herunter-/hochgeladen, Verbindungsmodus |
| **File Lists** | Immer | Gespeicherte Dateilisten von Benutzern (offline durchsuchen) |
| **My Share** | Immer | Freigegebene Dateien ansehen / löschen |
| **<nick>'s FileList** / **<nick> (Offline)** | Wenn du eine Dateiliste öffnest | Dateien eines Benutzers durchsuchen; jeder Ordner öffnet sich als neue Seite |
| **PM: <nick>** | Wenn ein privater Chat offen ist | Private Nachrichten (eine Seite pro Person) |

**Zurück-Taste:** geht einen Tab nach links. Auf dem ersten Tab zweimal Zurück drücken, um den Bildschirm zu
verlassen ("Please press back again to exit"). Das Verlassen des Bildschirms trennt die Hubs **nicht**; dazu
**Shutdown App** verwenden.

---

<a id="s3"></a>
## 3. Die Tabs im Einzelnen

### 3.1 Welcome
Zeigt eines davon:
- "Connected to <hub>" / "Connected to N hubs" mit den Schaltflächen **Open <hub>/Open Hubs** und **Connect to another Hub**.
- "You have N saved hubs." mit **View Saved Hubs** und **Connect to new Hub**.
- "No hubs added yet." mit **Add and Connect to a Hub**.

Die Schaltflächen springen zum Tab Hubs oder Login.

### 3.2 Login
Felder:
- **Nickname** — darf nicht leer sein und keine Leerzeichen enthalten.
- **Hub Address (IP:Port)** — jede Form aus [Abschnitt 6](#s6).
- **Description** (optional) — wird neben deinem Nick angezeigt. Gilt auf jedem Hub ohne eigene Beschreibung
  (eine pro Hub unter Hubs → Edit Hub Details).
- Kästchen **Active Mode (Requires Open Port)** — erlaubt den aktiven Modus; die App prüft trotzdem selbst, ob sie
  wirklich aktiv sein kann, und wechselt sonst auf passiv ([Abschnitt 10](#s10)).
- **Download Folder** — zeigt, wo Dateien gespeichert werden (in Settings änderbar).
- Schaltfläche **Connect**.

Nick und Adresse werden gespeichert. Du kannst mehrere Hubs gleichzeitig verbinden: andere Adresse eingeben und
erneut Connect tippen. Fehler: "Invalid Nickname", "Invalid Address", "Please connect to the internet!".

### 3.3 Hubs
Listet jeden **gespeicherten** und jeden **verbundenen** Hub, sortiert A–Z nach Adresse.

Jede Zeile zeigt:
- Hub-Name (oder Adresse) mit grünem **✓**, wenn es ein gespeicherter/Favoriten-Hub ist.
- Adresse, Protokoll (🔒 für sicher) und Status: `CONNECTED`, `CONNECTING`, `RECONNECTING`, `OFFLINE`,
  `⚠ REFUSED: <Grund>`, `⚠ KEYPRINT CHANGED`, `⚠ WRONG KEYPRINT`.
- `Users: N | Tag: <dein Client-Tag>` während verbunden, oder `Protocol: …` offline.
- Kästchen **Auto-connect** (nur gespeicherte Hubs) — ankreuzen, damit der Hub beim App-Start automatisch verbindet.
  Neue gespeicherte Hubs sind nicht angekreuzt.
- Schaltfläche **Open** (während verbunden/verbindend) — öffnet den Chat dieses Hubs.

**Tippe oder halte einen Hub gedrückt** für das Optionsmenü:

| Option | Sichtbar wenn | Was sie tut |
|---|---|---|
| Keyprint warning… | Der sichere Hub hatte ein Keyprint-Problem | Zeigt die Warnung erneut mit Trust new / Cancel |
| Connect | Nicht verbunden | Verbindet mit dem für diesen Hub gespeicherten Nick, sonst dem Login-Nick |
| Reconnect | Verbunden / verbindet | Trennt und öffnet die Verbindung neu |
| Disconnect Hub | Verbunden / verbindet | Verlässt den Hub; er bleibt in der Liste |
| Delete Hub | Immer | Trennt und entfernt ihn aus den gespeicherten Hubs |
| Add to Favorite Hubs | Noch nicht gespeichert | Speichert den Hub |
| Edit Hub Details | Immer | **Adresse**, **Nick für diesen Hub**, **Hub-Passwort** (registrierte Nicks), **Beschreibung** (neben deinem Nick angezeigt) und **Verbindung** (deine Internetverbindung, z. B. Cable, DSL, 100; im Hub nach deinem Tag angezeigt; ist der Hub verbunden, wird eine Änderung sofort gesendet) bearbeiten. Jedes Feld hat eine Beschriftung darüber: Hub address, Nick, Password, Description, Connection. Save speichert auch den Hub. |
| Hub details | Immer | Adresse, Protokoll, Name, Status, Hub-Software, Keyprints. Schaltfläche **Copy**. |

Ist für einen Hub kein Nick gesetzt (hier oder im Login), öffnet Connect zuerst Edit Hub Details.

### 3.4 Chat (Hauptchat des Hubs)
- Zeigt den Hauptchat des gewählten Hubs (bei mehreren verbundenen Hubs bleibt er beim gewählten).
- In **Type a message...** schreiben und **Send** tippen (oder Senden/Enter der Tastatur). `/me` funktioniert auf ADC-Hubs.
- Eine Schaltfläche **Hub admin ›** erscheint über dem Chat **nur auf Verlihub-, uHub-, YnHub- und PtokaX-Hubs, auf denen du Operator oder
  höher bist** ([Abschnitt 13](#s13)).

### 3.5 Users
Kopfzeile "Connected Users: N". Jede Zeile: Nick (Operatoren markiert), Freigabegröße, E-Mail, Beschreibung
(Kommentar) und Tag, danach seine Verbindung.

**Tippe oder halte einen Benutzer gedrückt** für das Menü:
1. **Get file list** — lädt seine Dateiliste herunter und öffnet sie (bei Fehler eine gespeicherte Kopie).
2. **Send private message** — öffnet einen PM-Tab.
3. **Hub commands** — nur wenn der Hub Rechtsklick-Befehle geschickt hat (und Verlihub-Add-on-Befehle für deinen
   Rang). Untermenüs sind mit `›` markiert; Befehle, die Eingaben brauchen, fragen jeden Wert ab (**Next** / **Send**).
4. **Copy** → Nick, Comment, Ip, Share, Tag, Email oder **All**.

### 3.6 Suche (🔍 oben) und Search Results
- 🔍 tippen, Text eingeben, absenden. Die Suche geht an **alle verbundenen Hubs**. ("Connect to a hub to search",
  wenn keiner verbunden ist.)
- Der Tab **Search Results (N)** öffnet sich: jede Zeile ist `nick: dateiname` mit Größe; Ordner als `[Folder] name`.
- **Datei antippen** → Bestätigungsfenster (Größe, von, nach) → **Download**. Hast du die Datei schon vollständig,
  wird sie geöffnet.
- **Ordner-Ergebnis antippen** → öffnet die Dateiliste dieses Benutzers, um den Ordner von dort herunterzuladen.
- **Clear** leert die Ergebnisse.

### 3.7 Dateiliste (Dateien eines Benutzers)
Öffnet sich als **<nick>'s FileList** (Benutzer online) oder **<nick> (Offline)** (gespeicherte Kopie, Benutzer offline).
- **Ordner antippen** → öffnet sich als neue Seite rechts (zurückwischen, um nach oben zu gehen).
- **Datei antippen** → Download bestätigen (oder öffnen, wenn sie schon vollständig da ist).
- **Datei gedrückt halten** → Fenster "Download File": **Download** (in deinen Download-Ordner), **Download to...**
  (Ordner wählen), **Cancel**.
- **Ordner gedrückt halten** → "Download Folder": lädt den ganzen Ordner mit Inhalt herunter
  (**Download** / **Download to...** / **Cancel**).
- Dateisymbole zeigen den Typ (Video, Musik, Bild, Dokumente, pdf, exe, iso, Web, Text, Archive).

**Ordnerauswahl Download to...:** Speicher wählen (Internal storage / SD card / USB), Ordner öffnen, `.. (up)`,
**New folder**, dann **Download here**.

### 3.8 File Lists (gespeicherte Listen)
- Jede geöffnete Dateiliste wird hier gespeichert, A–Z, mit Größe. Deine eigene Liste heißt "My File List".
- **Antippen** zum Durchsuchen (funktioniert offline; zum Herunterladen muss der Benutzer auf einem verbundenen Hub
  online sein).
- **Gedrückt halten** → **Delete Saved List**.

### 3.9 My Share
Zeigt, was du freigibst: den Download-Ordner plus zusätzliche freigegebene Ordner (`[name] shared folder`).
Ordner zeigen Größe und Dateianzahl.
- **Ordner antippen** zum Öffnen, `.. (up)` zurück.
- **Datei/Ordner gedrückt halten** → **Delete** (löscht vom Handy; Downloads, die dorthin speichern, werden aus
  Transfers entfernt und deine Freigabe wird aktualisiert).
- **Zusätzlichen freigegebenen Ordner gedrückt halten** → **Stop sharing** (Dateien werden nicht gelöscht).

### 3.10 Transfers
Oben: gesamte **⬇ Download-Geschwindigkeit**, **⬆ Upload-Geschwindigkeit**, `DL: Sitzung (gesamt)`,
`UL: Sitzung (gesamt)`, **Mode: Active/Passive (…)** und eine Übersicht `Active | Queued | Total | Done | Failed`.
**Clear Finished** entfernt fertige Einträge.

**Download-Liste** (schnellste zuerst). Jede Zeile: Dateiname (oder "(Folder)"),
`From: nick | Status | % (fertig / Größe)`, Geschwindigkeit und Restzeit. **Fertigen Download antippen**, um die
Datei zu öffnen. **Gedrückt halten** für Optionen:

| Option | Was sie tut |
|---|---|
| Pause | Pausiert den Download |
| Resume | Setzt einen pausierten/fehlgeschlagenen Download fort (dort, wo er stoppte) |
| Force attempt | Versucht einen wartenden Download sofort erneut statt nach der Wartezeit |
| Open File | Öffnet eine fertige Datei |
| Open hub (<hub>) | Öffnet den Hub-Chat, über den der Download läuft |
| Remove Download | Entfernt ihn aus der Liste (Datei bleibt) |
| Delete File | Entfernt ihn und löscht die Datei(en) (fragt nach) |

**Upload-Liste** ("No uploads running", wenn leer). Jede Zeile: Datei, `To: nick | Status | Fortschritt`,
Geschwindigkeit, Restzeit. Einen Upload **gedrückt halten**: **Stop Upload**, **Stop All Uploads to <nick>**,
**Block <nick> (until app restart)** / **Unblock**, **Stop All Uploads**, **Open hub**.

### 3.11 Network Stats
- **Connection:** aktueller Modus, z. B. `Active (UPnP, 1.2.3.4)` oder `Passive (Grund)`.
- **All Time** und **This Session:** DL- und UL-Summen (Gesamtsummen bleiben nach Neustarts erhalten).
- **Uploads / Downloads (This Session):** abgeschlossen, fehlgeschlagen, aktiv, in Warteschlange, pausiert,
  Handshake-Fehler, Verbindungsfehler.

<a id="s3-12"></a>
### 3.12 PM: <nick> (privater Chat)
- Eine Seite pro Person; zwischen ihnen wischen. Zeigt den zugehörigen Hub.
- **Send**, **Get File List** (Dateien dieses Benutzers), **Close** (schließt den Tab; Nachrichten bleiben beim
  erneuten Öffnen erhalten).
- Eingehende PMs fügen still einen Tab hinzu, ohne den Bildschirm zu wechseln. Läuft die App im Hintergrund, kommt
  die Benachrichtigung "PM from <nick>"; antippen öffnet den Chat.

**PM-Umschlag ✉ (obere Leiste).** Sichtbar, solange mindestens eine PM offen ist. Der Zähler darauf ist die
Gesamtzahl ungelesener PMs (99+ über 99). Antippen öffnet die PM-Liste:
- Der Zähler zählt jede neue PM, auch in einer PM, die gerade offen ist, und aktualisiert sich beim Tippen, ohne
  die Tastatur zu schließen.
- Jede offene PM und jeder Chatraum, neueste zuerst, mit der letzten Nachricht als Vorschau und eigenem
  Ungelesen-Zähler.
- Personen zeigen ihre Initialen; **Chaträume** ein Gruppensymbol und wie viele Mitglieder dort geschrieben haben.
  In einem Raum zeigt die Vorschau, wer schrieb (`nick: nachricht`), deine eigene letzte Nachricht erscheint als `You: …`.
- Zeile antippen springt zu dieser PM. **×** in einer Zeile schließt diese PM.
- **⊘** (rot) in einer Zeile **blockiert PMs von diesem Benutzer auf diesem Hub** — z. B. ein Hub-Bot, der immer
  wieder dieselbe Nachricht schickt. Die PM schließt sich und "PMs from <nick> are blocked." erscheint. Ab dann
  werden seine PMs ignoriert: kein Tab, keine Zeile, kein Zähler, keine Benachrichtigung. Die Sperre wird gespeichert
  und bleibt nach einem Neustart der App.
- **Mark all read** setzt alle Ungelesen-Zähler zurück. **Close all** schließt alle PMs.
- Der Hauptchat des Hubs ist nie in der Liste. Lange Listen scrollen innerhalb der Liste.
- Das Öffnen einer PM setzt ihren Ungelesen-Zähler zurück.

---

<a id="s4"></a>
## 4. Das ⋮-Menü

| Eintrag | Was er tut |
|---|---|
| **Public Hub's** | Öffnet die öffentliche Hub-Liste ([4.1](#s4-1)) |
| **Refresh File List (Share)** | Durchsucht deine freigegebenen Ordner sofort und hasht neue/geänderte Dateien |
| **WiFi Only** (Haken), auch **WLAN-Sperre** genannt | Das ist die WLAN-Sperre der App. Wenn angehakt, laufen Downloads **und** Uploads nur über WLAN/Ethernet; bei mobilen Daten warten sie ("Waiting for Wi-Fi") |
| **Settings** | Öffnet den Settings-Bildschirm ([Abschnitt 5](#s5)) |
| **About** | Version und Build-Datum, Mitwirkende, **APK-Downloadlink** (grüner ⬇-Pfeil: antippen, um die neueste APK herunterzuladen), **deine ADC CID** und **dein TLS-Keyprint**; Schaltfläche **Copy CID & keyprint** |
| **License (GNU GPLv3)** | Zeigt die Lizenzzusammenfassung |
| **Shutdown App** | Pausiert Übertragungen, speichert den Zustand, trennt alle Hubs und beendet die App vollständig ("Closing transfers please wait :-)") |

<a id="s4-1"></a>
### 4.1 Public Hubs
- Lädt eine öffentliche Hub-Liste (Standard `http://hublist.pwiam.com/hublist.xml.bz2`; auch `dchublist.org`).
  Komprimierte `.bz2`-Listen werden unterstützt.
- Listen-**Source** wählen, **Add URL**, **Edit URLs** (bearbeiten oder löschen; die letzte URL kann nicht gelöscht
  werden), **Refresh**.
- Jeder Hub zeigt Name, Beschreibung, Adresse (🔒 für sicher und eine zweite sichere Adresse, falls vorhanden),
  Benutzer, Gesamtfreigabe und Land.
- **Hub antippen:** **Connect to Hub**, **Add to Favorite Hubs**, **Copy Address**; hat der Hub eine sichere Adresse,
  auch **Connect (Secure)**, **Add Secure to Favorite Hubs**, **Copy Secure Address**.
- Zum Verbinden von hier braucht es zuerst einen Nick im Login-Tab.

---

<a id="s5"></a>
## 5. Der Settings-Bildschirm

| Bereich | Einstellung | Hinweise |
|---|---|---|
| Appearance | **Theme** | Light mode / Dark mode (dunkel ist Standard) |
| Appearance | **Accent colour** | Teal (Standard), Blue, Green, Orange, Purple |
| Transfers | **Downloads folder** | Neuen Pfad eingeben. Standard `Download/Android-DC++` |
| Transfers | **Shared folders** | Der Download-Ordner ist immer freigegeben. **Add folder** gibt weitere Ordner frei (jeder erscheint als Ordner in deiner Freigabe); einen antippen für **Stop sharing**. Neue Dateien werden gehasht, das kann dauern |
| Transfers | **Upload slots** | Wie viele Uploads gleichzeitig. **Maximal 5, mindestens 3** |
| Transfers | **Download slots** | Wie viele Downloads gleichzeitig: **5** |
| Connection | **VPN forwarded port** | Leitet dein VPN einen Port auf das Handy weiter, gib ihn hier ein (1024–65535). Solange das VPN an ist, lauscht die App darauf und wird aktiv. Manche VPNs ändern den Port bei jeder Neuverbindung |
| Connection | **PiA port forwarding** | Off / On. Mit Private Internet Access bekommt die App automatisch einen weitergeleiteten Port |
| Connection | **PiA login** | PIA-Benutzername (p1234567) und Passwort; nur genutzt, um ein PIA-Port-Forwarding-Token zu holen, privat auf dem Handy gespeichert, nur an PIA gesendet. Wird direkt nach dem Speichern geprüft |
| About | **Check for updates** | Zeigt den installierten Build; sucht auf GitHub nach einer neueren APK |

---

<a id="s6"></a>
## 6. Hub-Adressen und Protokolle

| Du gibst ein | Protokoll | Hinweise |
|---|---|---|
| `host` oder `host:port` oder `dchub://host:port` | NMDC | Klassisches DC. Port 411, wenn keiner angegeben |
| `nmdcs://host:port` | NMDC über TLS | Verschlüsselte Hub-Verbindung |
| `adc://host:port` | ADC | Neueres DC-Protokoll. **Port erforderlich** |
| `adcs://host:port` | ADC über TLS | Verschlüsselt. Optional `/?kp=SHA256/<base32>` pinnt den Keyprint des Hubs |

Auf ADC/ADCS-Hubs unterstützt die App: Login (inkl. registriertem Nick + Passwort), Benutzerliste, Hauptchat und
`/me`, PMs, Suchen und Beantworten von Suchen, Dateilisten, Downloads per TTH mit Fortsetzen, Uploads, aktiv und
passiv, verschlüsselte Übertragungen (ADCS/0.10, TLS 1.2/1.3), die BLOM-Erweiterung, Rechtsklick-Menüs des Hubs,
lesbare Ablehnungsmeldungen.

Den gleichen Hub über das andere Protokoll (normal vs. sicher) zu verbinden, ersetzt die alte Verbindung.

---

<a id="s7"></a>
## 7. Sichere Hubs und Keyprints

- Beim ersten Verbinden mit einem `nmdcs://`- oder `adcs://`-Hub wird sein **Keyprint** (Zertifikats-Fingerabdruck)
  gespeichert.
- Ändert er sich später, zeigt die App **"Keyprint changed: <hub>"** mit **Trust new** (neuen merken und neu
  verbinden) oder **Cancel** (getrennt bleiben). Vertraue nur, wenn du weißt, dass der Hub sein Zertifikat geändert hat.
- Enthält die Adresse `?kp=` und der Keyprint des Hubs passt nicht, kommt **"Wrong keyprint"** und die App verweigert
  die Verbindung. Korrigiere oder entferne den `?kp=`-Teil der Adresse.
- Tab Hubs → Hub → **Hub details** zeigt den Keyprint dieser Verbindung, den aus der Adresse und den vertrauten.
- Deine eigene Identität: **About** zeigt deine **ADC CID** und deinen **TLS-Keyprint**; beide überstehen eine
  Neuinstallation dank der Einstellungssicherung.

---

<a id="s8"></a>
## 8. Downloads

- Starte aus einer Dateiliste (antippen/gedrückt halten), aus Search Results oder lade ganze Ordner herunter.
- Dateien landen im Download-Ordner, außer du hast **Download to...** benutzt. Existiert der Name, wird ` (1)`,
  ` (2)` angehängt.
- Downloads **werden fortgesetzt** nach Unterbrechungen, Neuverbindungen, Netzwechseln und App-Neustarts (die
  Warteschlange wird gespeichert und nach Shutdown oder Neuinstallation pausiert wiederhergestellt).
- Hat der Benutzer keinen freien Slot, wartet der Download und versucht es erneut ("Queued: Waiting for slot..." /
  "Waiting for peer"). Mit **Force attempt** sofort versuchen.
- Hat der Benutzer die Datei nicht mehr: "Failed: file not available on <nick>" (kein neuer Versuch, bis du Resume tippst).
- Ordner-Downloads zeigen eine Benachrichtigung "Downloading Folder: <name>" mit `Downloaded x/y files`.
- Mit **WiFi Only** warten Downloads bei mobilen Daten ("Waiting for Wi-Fi").

---

<a id="s9"></a>
## 9. Uploads und deine Freigabe

- Andere können herunterladen, was du freigibst: deinen Download-Ordner plus zusätzliche Ordner
  (Settings → Shared folders). Der Ordner `FileLists` wird nie freigegeben.
- Deine Freigabe wird bei jedem App-Start neu aufgebaut; Hashes werden zwischengespeichert, nur neue/geänderte Dateien
  werden gehasht. Mit ⋮ → **Refresh File List (Share)** sofort.
- Laufende Uploads verwaltest du in **Transfers** (stoppen, alle zu einem Benutzer stoppen, Benutzer bis zum Neustart
  sperren).
- Mit **WiFi Only** stoppen Uploads bei mobilen Daten (Status "UL paused: Wi-Fi only, on mobile data").

---

<a id="s10"></a>
## 10. Aktiver und passiver Modus, VPN und PIA

- **Aktiv** = andere Benutzer können sich mit dir verbinden (schneller, funktioniert mit passiven Benutzern).
  **Passiv** = du kannst nur selbst verbinden; zwei passive Benutzer können nichts miteinander tauschen.
- Die App ermittelt das selbst (wenn "Active Mode" im Login angehakt ist):
  1. Öffentliche IP auf dem Handy → aktiv ("public IP").
  2. WLAN hinter einem Router → bittet den Router um eine Portfreigabe (UPnP / NAT-PMP) → aktiv ("UPnP").
  3. Sonst passiv (Mobilfunk-NAT, UPnP aus, doppeltes NAT…).
- Mit VPN: **VPN forwarded port** setzen oder **PiA port forwarding** + **PiA login** für Private Internet Access einschalten.
- Der Modus wird bei jedem Netzwechsel neu geprüft; Hubs verbinden sich neu und bekommen den neuen Modus. Beim Start
  wartet das automatische Verbinden (max. 30 s), bis der Modus bekannt ist ("Checking connection mode before
  reconnecting hubs…").
- Aktueller Modus: **Transfers** (Mode: …) und **Network Stats** (Connection).

---

<a id="s11"></a>
## 11. Hintergrundbetrieb, Benachrichtigungen und Beenden

- Hub-Verbindungen laufen in einem Hintergrunddienst mit einer dauerhaften Benachrichtigung
  "Android DC++ Client — N active hub connections" und einer Schaltfläche **Stop DC++**.
- Automatisches Neuverbinden nach Abbrüchen und Netzwechseln. Sagt ein Hub, du sollst nicht wiederkommen (z. B. zu
  wenige Slots, gebannt), verbindet sich die App **nicht** ständig neu und zeigt `⚠ REFUSED: <Grund>`.
- Weitere Benachrichtigungen: Download-Fortschritt/fertig/pausiert, Upload fertig, PM from <nick>, App-Update verfügbar.
- **Shutdown App** (⋮) ist der richtige Weg, alles zu stoppen; pausiert und speichert Downloads und entfernt die
  Portfreigaben am Router.

---

<a id="s12"></a>
## 12. Sicherung, Neuinstallation und Updates

- **Automatische Sicherung auf dem Handy:** die App speichert Einstellungen, gespeicherte Hubs, Nicks, Hub-Passwörter, Ports, Download-Ordner, freigegebene Ordner, Auto-connect-Haken, deine ADC-Identität und laufende Übertragungen automatisch in `Download/Android-DC++/.settings_backup`. Du musst nichts tun. Nach einem **App-Update** oder nach **Deinstallation und Neuinstallation** werden Einstellungen & Hubs automatisch neu geladen, sobald du den Speicherzugriff erlaubst ("Restored saved hubs and settings"), und der Bildschirm startet neu. Der PIA-Login hat eine eigene Sicherung (`.pia_settings`). Unfertige Downloads werden ebenfalls wiederhergestellt. (Passwörter in der Sicherung sind verschleiert, nicht stark verschlüsselt.)
- **Selbst-Update:** beim Start und alle 30 Minuten prüft die App die GitHub-Releases von
  `stevemorris528/Android-DC.2026` auf eine neuere APK. Wird eine gefunden, wirst du gefragt, ob du sie installieren
  willst (Dialog in der App oder Benachrichtigung). Nach der Installation startet die App sich selbst neu. Manuell:
  Settings → **Check for updates**.

<a id="apk"></a>
### 12.1 APK installieren (Android blockiert Apps außerhalb von Google Play)

Android-DC++ ist nicht bei Google Play, deshalb zeigt Android beim Installieren Warnungen. Das ist bei jeder App
außerhalb von Play normal. Führe diese Schritte auf dem **Handy** aus.

**1. APK herunterladen**
- Öffne **https://stevemorris528.github.io/** im Browser des Handys (z. B. Chrome).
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

---

<a id="s13"></a>
## 13. Hub-admin-Panel (Operatoren)

*(Die Admin-Funktionen sind in Entwicklung; Hub oder App müssen eventuell angepasst werden, damit manche Funktionen arbeiten. Bitte wende dich bei Problemen an den Entwickler.)*

Für Hubs mit **Verlihub** (NMDC), **uHub** (ADC), **YnHub** (NMDC) und **PtokaX** (NMDC). Die App erkennt die Software jedes Hubs und wählt von Hub zu Hub automatisch das passende Hub admin. Alles wird über die eigene Hub-Verbindung der App als
normale Operator-Befehle gesendet; nichts geht an andere Hubs.

### 13.1 Dein Rang — Verlihub
Beim Verbinden sendet die App still `+myinfo` und liest deine Klasse. Klassen: Guest, Registered, VIP, Operator,
Cheef, Admin, Master. Ist sie unbekannt, wird Operator verwendet, wenn du in der Op-Liste stehst, sonst Guest.
Add-on-Modus pro Hub: **Auto (only on Verlihub hubs)**, **Always on**, **Off**. Du kannst deinen Rang auch von Hand
setzen (nur deine eigene Stufe oder niedriger).

### 13.2 Hub-Befehle (Tab Users → Benutzer → Hub commands) — Verlihub
Befehle, die dein Rang erlaubt, stehen unter **Verlihub ›**, zum Beispiel:
- Alle: Help, My info, My IP, About this hub, Register me; Registered: Change my password.
- VIP+: Kick. Operator+: Get IP / host / info, Kick, Drop, Gag/Ungag, Ban, Temp ban, Unban, Set topic, Hide me.
- Cheef+: Temporary class, Nachrichten an Klassen/alle. Admin+: Register user, Change class, Delete registration,
  Hub name/description, Max users, Min share, Hub owner, Show/Change a setting, Reload config, Hub stats.
- Master: Register on hublists, **Restart hub**, **Stop hub** (beide fragen nach; ein gestoppter Hub kann nicht aus
  der App gestartet werden).

### 13.3 Hub-admin-Panel
Öffnen mit der Schaltfläche **Hub admin ›** über dem Chat (Operator oder höher auf einem Verlihub-, uHub-, YnHub- oder PtokaX-Hub). Ein
Vollbild-Panel "Hub admin" mit einer **☰**-Schublade, einem Statuspunkt (Online / Connecting… / Offline /
Error) und **⟳ Reload hub**. Es enthält die **KI-Bot-Steuerung** (die AI-bot-Seite, Abschnitt 14). Seiten:

Jede Hub-Software hat andere Funktionen; das Panel zeigt nur die Seiten und Kacheln, die der jeweilige Hub unterstützt.

**Auf Verlihub-Hubs:**

*(Die Admin-Funktionen sind in Entwicklung; Hub oder App müssen eventuell angepasst werden, damit manche Funktionen arbeiten. Bitte wende dich bei Problemen an den Entwickler.)*

| Seite | Was du tun kannst |
|---|---|
| **Dashboard** | Benutzer online, Operatoren online, Gesamtfreigabe, Hub-Info, letzte Hub-Antwort; Schnellaktionen: Broadcast, Change topic, Kick/ban, Unban, Edit MOTD, Edit rules, Welcome PM, Reload hub, Restart hub, Broadcast to hublists, KI-Bot-Status |
| **MOTD & docs** | Hub-Dokumente auflisten (MOTD, Regeln, Hilfe…); **+ New doc**; Text bearbeiten, wer es bekommt (Klasse von/bis), als PM senden, beim Login senden, in +help auflisten, Absender-Nick; **Save**, **Reload from hub**, **Delete** |
| **Welcome PM** | Die bei jedem Verbinden gesendete PM ein/aus, Text schreiben (z. B. `Welcome %[NICK]!`), **Save welcome PM**; andere beim Login gesendete Nachrichten ansehen |
| **Users** | Benutzer online mit Filter (Nick, Beschreibung, IP); Info, PM, Kick, Ban (1 Stunde / 1 Tag / 1 Woche / 30 Tage / Permanent, mit Grund), Copy; **More…**: Show IP, Show host, Drop (disconnect, no ban), Change class for now, Protect from kicks for now, Hide their kicks, Show their kicks again, Gag (VIP gag), Ungag, User rights…, Find users on the same IP |
| **Registered users** | Konten auf dem Hub, Filter nach Nick/Klasse; **Register user** (Nick, Klasse, Passwort mit **Generate**); Klasse ändern, Passwort setzen, umbenennen, aktivieren/deaktivieren, Konto löschen; **More…**: Protect from kicks by a class, Hide their kicks from a class, Operator note, User note, E-mail, Only allow login from this IP, Alternate IP, IP shown to others, Hide their share, Hide main chat from them, Hide their kicks, Hide their operator key, Show operator key below operator class, Hide connection messages |
| **Hublists** | Hublist-Adressen, auf denen sich der Hub registriert; **+ Add**, Remove, **⟳ Check which are live**, **⌖ Register now (!hublist)**; manuelle oder automatische Registrierung mit Intervall; Optionen (Port, Mindestfreigabe senden, Hub-Adresse senden). Admin+ |
| **Scripts** | Die `.lua`-Skripte im Skriptordner des Hubs, laufend oder gestoppt (mit Speicherverbrauch); **Start**, **Restart**, **Stop** (ein Bot-Skript verlässt den Hub; beim Neustart des Hubs starten alle Skripte wieder); Skript per Dateiname oder vollem Pfad starten (**Start script**); **Refresh**; **Lua plugin**: Log level, Error class, **Lua plugin info**, **Lua version** |
| **Script settings** | Einstellungen, die Skripte und Plugins des Hubs gespeichert haben; **Search settings**, Wert ändern und **Set** tippen. Sofort gespeichert; ändert sich nichts, das Skript auf der Seite Scripts neu starten |
| **Redirects** | Wohin der Hub abgewiesene Benutzer schickt. Jede Umleitung zeigt When, Hours, Countries, Connection, Min share und Used; **Edit**, **Turn on** / **Turn off**, **Delete**, **Refresh**. **Add redirect**: Send them to, Connection (Any / Encrypted only / Not encrypted only), Minimum share in GB, From hour / To hour, Countries (e.g. `:US:GB:`), When (Banned or kicked, Hub is full, Share too small or too big, Wrong or missing tag, Wrong password, Invalid key, Hub is busy, Reconnecting too fast, Bad or taken nick, Clone, Same user connecting twice). Passen mehrere Umleitungen, wählt der Hub zufällig eine. **Users without encryption:** wohin Benutzer ohne Verschlüsselung geschickt werden (leer = keine Umleitung), **Set** |
| **Bans** | Alle Bans des Hubs (Operator oder höher); How long leer = dauerhaft. **Add a ban**: Ban by (Online user (nick + IP), Nick, IP address, IP range, Nick prefix, Exact share size (bytes), Host level 1 / 2 / 3, Reverse host), Who, Reason, How long; Show the newest 100 / 500 / 2000, Filter…, **Details**, **Remove**; **Temporary bans**: Look up, Remove; **Clear lists**: Clear all bans, Clear temporary bans, Clear unban history, Clear kick history, Clear temporary rights, Clear everything |
| **User rights** | Einem Benutzer ein Recht für eine Zeit nehmen oder geben (Operator oder höher; Rechte geben braucht mehr); For how long leer = 7 Tage. Nick, What (Block main chat, Block private messages, Block main chat and PMs, Block downloading, Block search, Block changing their info, Allow hiding their share, Allow kicking others, Allow registering others, Allow operator chat, Allow changing info, Make a VIP that may kick, Clear all their temporary rights), For how long; **Apply**, **Undo it** |
| **Find users** | Online-Benutzer suchen (Operator oder höher). Find by: IP address, IP range, Country code, City, Hub port they used, Hub address they used, Encryption (TLS version), Supports flag, NMDC version, Text in their info; **Find** |
| **Connection types** | Slot- und Upload-Regeln je Verbindungsart (z. B. DSL); Benutzer einer gelöschten Art folgen den Standardregeln. Slots, Upload limit, Upload per slot, Description; **Edit**, **Delete**, **Add a connection type** |
| **Client rules** | Welche DC-Clients und Versionen den Hub nutzen dürfen (Admin oder höher). Client name, Client ID in its tag, Ban every version, Lowest / Highest version allowed, Lowest version to search and download, Rule turned on; **Edit**, **Turn on** / **Turn off**, **Delete**, **Add a client rule** |
| **Plugins** | Die Plugins des Hubs (Plugman): Auflisten braucht Operator, Ändern die Plugin-Klasse des Hubs (standardmäßig Admin); Delete lässt die Datei auf dem Hub-PC. State, Start (When the hub starts / By hand), File; **Load**, **Reload**, **Unload**, **Edit**, **Delete**, **Add a plugin**, **Show plugin callbacks** |
| **Hub tools** | Weitere Infoseiten und Hub-Steuerung; Stop the hub fragt vorher nach, danach muss der Hub am Hub-PC neu gestartet werden. **Information**: Hub, Server, System, Ports, Hub addresses, Protocol, Buffers, GeoIP database, Process, Compression. **Controls**: Change user limit for a while, Hide my kicks, Check for hub updates, Update GeoIP database, **Stop the hub**. **Message by country**: Countries (e.g. `:US:GB:`), Message, **Send** |
| **Hub settings** | Hub-Einstellungen lesen und ändern (häufige zuerst, andere suchen). Admin+ (Klasse 5) |
| **Chat & console** | Hauptchat, PMs und Hub-Antworten an einem Ort; an den Hauptchat, eine PM oder einen Hub-Befehl senden |
| **Connection** | Adresse/Nick/Passwort kommen aus dem Hubs-Tab der App; **Connect**, **Disconnect**; Erweitert: Operator-Nick, Hub-Bot-Nick, Befehlspräfix, Kodierung, TLS (nmdcs) |
| **AI bot** | **KI-Bot-Steuerung:** Status, Bot neu starten, Doku aktualisieren; Quiz und Rangliste; zusätzliche Bot-Infos bearbeiten; Persönlichkeit, Regeln und Nachrichten (10 Sprachen), wer mit ihm chatten darf, KI-Modell, Ausgabenlimits und API-Schlüssel; Testchat und Chatprotokoll. Siehe [Abschnitt 14](#s14) |

**Auf uHub-Hubs:** uHub sendet CPU und RAM nicht, daher sind diese Kacheln ausgeblendet. Auch MOTD & docs, Welcome PM, Hublists, Hub settings, die **Verlihub ›**-Befehle, Restart hub und Restart bot gibt es dort nicht. Seiten:

*(Die Admin-Funktionen sind in Entwicklung; Hub oder App müssen eventuell angepasst werden, damit manche Funktionen arbeiten. Bitte wende dich bei Problemen an den Entwickler.)*

| Seite | Was du tun kannst |
|---|---|
| **Dashboard** | Kacheln: Users online, Operators online, Total share, AI bot, Hub users / limit, Hub network, Hub uptime, Last hub reply. Schnellaktionen: Broadcast, Change topic, Reset topic, Show topic, Kick / ban / redirect, Unban (nick, CID, IP), Registered users, Find by IP, AI bot, Chat history, Clear chat history, Hub log, Log level, Hub statistics, Uptime, Version, My IP, Commands, Reload hub, Shut down hub (Shut down hub fragt vorher nach; der Hub muss danach am Hub-PC neu gestartet werden) |
| **Users** | Benutzer antippen: PM, IP, Register, Redirect (`adcs://host:port`), Kick, Ban (1 hour / 1 day / 1 week / 30 days / Permanent) — Kick und Ban mit Grund |
| **Registered users** | Neuen Benutzer anlegen (nick, level, password, **Generate**), **⟳ Refresh**; Konto antippen: Change level, New password, Delete. Stufen: `user`, `operator`, `super`, `admin`, `bot`, `ubot`, `opbot`, `opubot` |
| **AI bot** | Siehe [Abschnitt 14](#s14), ohne Restart bot |
| **Chat & console** | Hauptchat, Hub-Befehle, PMs und Hub-Antworten an einem Ort |
| **Connection** | Hub auswählen; **Connect**, **Disconnect**; Advanced |

**Auf YnHub-Hubs:** CPU und RAM werden angezeigt. Eine Seite oder Schaltfläche erscheint nur, wenn dein Konto den Befehl auf diesem Hub nutzen darf. Oben steht **⟳ Refresh** statt Reload hub. Welcome PM, Hublists, die **Verlihub ›**-Befehle, Restart hub und Restart bot gibt es nicht. YnHub hat kein TLS. Seiten:

*(Die Admin-Funktionen sind in Entwicklung; Hub oder App müssen eventuell angepasst werden, damit manche Funktionen arbeiten. Bitte wende dich bei Problemen an den Entwickler.)*

| Seite | Was du tun kannst |
|---|---|
| **Dashboard** | Kacheln: Users online, Operators online, Hub users / limit, Hub CPU, Hub RAM, Hub uptime, Last hub reply. Schnellaktionen: Send message, Change topic, Main chat (Open to everyone / Locked), Kick / ban / mute, Bans, Unban, Accounts, Text commands, Hub settings, AI bot, User info, IP info, Nicks on an IP, Traffic statistics, Chat history, Hub info, Core info, Hide me, Hide my share, Commands, Save settings, Lock hub, Redirect everyone (ein gesperrter Hub wirkt offline und niemand Neues kann sich verbinden, auch du nicht, wenn deine Verbindung abbricht) |
| **Users** | Benutzer antippen: PM, Info, Register, Kick, Ban (By IP / Nick only; Stunden, leer = dauerhaft). More: Warn, PM from the hub bot, Drop, Mute / Unmute, Block / Unblock searching and downloading, Kennylize, Lunarize, Allow / Don't allow to talk while main chat is locked, Redirect, Speak in main chat as this user, Traffic |
| **Accounts** | Accounts, Registered nicks; Add an account / Add a registered nick (**Generate**), **⟳ Refresh**; Konto antippen: Details, Change level, New password, Show password, Rename, Allowed IPs, Only allow these IPs, Expiry date, Comment, Greeting, Owner, Delete |
| **Bans** | Nicks, IPs, DNS, Clients, Temporary: + Add ban, Remove ban, Clear all |
| **Text commands** | Die MOTD und die anderen Texte des Hubs: Open, **Save**, Turn on, Turn off |
| **Hub settings** | Limits (User limit, Minimum / Maximum share, Maximum hubs, Minimum / Maximum slots, Slot ratio, Work pace), Redirects, Chat rooms, ISPs |
| **AI bot** | Siehe [Abschnitt 14](#s14), ohne Restart bot |
| **Chat & console** | Hauptchat, Hub-Befehle, PMs und Hub-Antworten an einem Ort |
| **Connection** | Hub auswählen; **Connect**, **Disconnect**; Advanced |

**Auf PtokaX-Hubs:** Die Kacheln für CPU und RAM werden nicht angezeigt. Eine Seite oder Schaltfläche erscheint nur, wenn dein Konto den Befehl auf diesem Hub nutzen darf. Oben gibt es keine Schaltfläche zum Neuladen; auch MOTD & docs, Welcome PM, die **Verlihub ›**-Befehle und Restart bot gibt es nicht. PtokaX hat kein TLS.

*(Die Admin-Funktionen sind in Entwicklung; Hub oder App müssen eventuell angepasst werden, damit manche Funktionen arbeiten. Bitte wende dich bei Problemen an den Entwickler.)*

**PtokaX braucht ein Skript, um Benutzer richtig zu bearbeiten.** Ohne [hubadmin.lua](https://github.com/stevemorris528/ptokax_hubadmin_lula-) auf dem Hub kann die App die Konten des Hubs nicht auflisten, kein Profil ändern, kein Passwort eines anderen Benutzers setzen und kein Konto umbenennen. Installation:

1. Lade auf dem Hub-PC `hubadmin.lua` von https://github.com/stevemorris528/ptokax_hubadmin_lula- herunter und kopiere die Datei in den Ordner `scripts` von PtokaX.
2. Öffne in der App Hub admin → **Scripts**, gib `hubadmin.lua` ein und tippe **Start** (läuft es schon, tippe daneben **Restart**).
3. Öffne **Accounts** und tippe **⟳ Refresh**.

Nur wer Konten hinzufügen und entfernen darf, kann sie bearbeiten; niemand kann ein Konto über dem eigenen Profil bearbeiten oder ein höheres vergeben. Passwörter werden nie angezeigt.

**Hub settings, Redirects, Hublists, MOTD und Profiles** laufen auf PtokaX ebenfalls über hubadmin.lua und brauchen dessen neueste Version; nur das oberste Profil des Hubs kann sie nutzen.

| Seite | Was du tun kannst |
|---|---|
| **Dashboard** | Kacheln: Users online, Operators online, Total share, AI bot, Hub uptime, Last hub reply. Schnellaktionen: Send message, Change topic, Kick / ban / gag, Bans, Unban, Accounts, Scripts, AI bot, User info, IP info, Speak in 3rd person, My IP, Commands, Reload text files, Restart hub |
| **Users** | Benutzer antippen: PM, Info, Kick (bannt auch für die Standardzeit des Hubs), Ban (nach Nick und IP, niemand von dieser IP oder nur der Nick; Zeit wie 30m, 2h oder 7d, leer = dauerhaft). More: Drop, Disconnect, Redirect, Gag / Ungag, Make operator until they leave, Register |
| **Accounts** | Ohne das Skript: Add account (**Generate**), Register somebody who is online, Remove account, My own password. **Benötigt hubadmin.lua:** ⟳ Refresh, Filter by nick or profile, Profile, Password, Rename |
| **Bans** | Nicks and IPs, IP ranges: + Add ban, Check a ban, ⟳ Refresh, Unban, Clear temporary, Clear permanent |
| **Scripts** | ⟳ Refresh, Start, Stop, Restart, Restart all scripts |
| **Hub settings** | Alle Einstellungen des Hubs, in Gruppen: On / off, Numbers, Texts; **Search settings**, **Save** |
| **Redirects** | Wohin der Hub Benutzer je nach Grund schickt (leere Adresse = Hauptadresse): Main redirect address, Everybody who connects, Hub is full, Not registered (registered-only hub), Share too small or too big, Too few or too many slots, Hubs/slots ratio, In too many hubs, Nick too short or too long, Temporarily banned, Permanently banned, No client tag; **Redirect**, Send them to, **Save** |
| **Hublists** | Hublisten, bei denen sich der Hub einträgt, mit automatischer Eintragung an/aus: **+ Add**, **Edit**, **Turn on** / **Turn off**, **Remove** |
| **MOTD** | Die Nachricht des Tages bearbeiten; abschalten oder als PM senden; **Save MOTD** |
| **Profiles** | Die Profile (Ränge) des Hubs und was jedes darf; ein Profil lässt sich nicht löschen, solange ein Konto es hat: **+ Add profile**, ↑ / ↓, **Permissions**, **Delete** |
| **AI bot** | Siehe [Abschnitt 14](#s14), ohne Restart bot |
| **Chat & console** | Hauptchat, Hub-Befehle, PMs und Hub-Antworten an einem Ort |
| **Connection** | Hub auswählen; **Connect**, **Disconnect**; Advanced |

---

<a id="s14"></a>
## 14. AI-bot-Seite (Hub admin) — KI-Bot-Steuerung

*(Die Admin-Funktionen sind in Entwicklung; Hub oder App müssen eventuell angepasst werden, damit manche Funktionen arbeiten. Bitte wende dich bei Problemen an den Entwickler.)*

Steuert den KI-Chatbot des Hubs (ein Skript auf dem Hub) über private Befehle `botctl <befehl>`, die an den Nick
des Bots gesendet werden. Operatoren sehen seinen Status; **nur die Klasse Master kann ihn ändern**.

Gib **Bot's nick on the hub** ein (z. B. `Hub`) und tippe **⟳ Load bot**. Die Seite hat sieben Tabs:

**Overview**
- Status: Running / Running, switched off / Not running. Zeigt, ob sich der Bot selbst abgeschaltet hat (z. B.
  Ausgabenlimit).
- **↻ Restart bot** startet das Bot-Skript auf dem Hub neu. **⟳ Refresh docs** lässt den Bot dieses Handbuch sofort
  neu von GitHub herunterladen.
- **Last GitHub docs update**, **Spend today**, **Spend this month** (mit den Limits) und ob ein API-Schlüssel gesetzt ist.

**Quiz** — ein Wissensquiz, das der Bot im Hauptchat veranstaltet.
- **▶ Start quiz now**, **■ Stop quiz**, Live-Status (Frage x von y, wer es gestartet hat, Spieler, Restzeit,
  nächstes automatisches Spiel), heruntergeladene Fragen.
- **Scoreboard:** Player, Games, Wins, Beat the Chaser; **⟳ Refresh scoreboard**; **Reset scoreboard** (fragt
  vorher, kann nicht rückgängig gemacht werden).
- Einstellungen: **Quiz on**; **The Chaser plays** (der Bot spielt mit, die Spieler versuchen ihn zu schlagen);
  **Players can start a quiz**; **Instant answers** (die erste richtige Antwort beendet die Frage); **Anyone can
  stop a quiz**.
- **Automatic games:** ein Spiel alle N Minuten (0 = aus).
- **Game length:** nach Anzahl Fragen oder Minuten; Spieler pro Spiel; Antwortzeit; Pause zwischen Fragen; Stopp
  nach N unbeantworteten Fragen.
- **Points:** für eine richtige Antwort, extra für den Schnellsten; **Chaser accuracy (%)**.
- **Who can play:** Mindestklasse; Wartezeit zwischen Spielen auf Spieler.
- **Questions:** Region (2 Buchstaben, z. B. GB; leer = weltweit); wie viele Fragen heruntergeladen bleiben.
- Spieler nutzen `!quiz` und antworten mit `!a` `!b` `!c`. **Save quiz settings**.

**Additional bot info** — der Text, aus dem der Bot Fragen über den Hub beantwortet. Steht es nicht hier, sagt der
Bot, dass er es nicht weiß. Zeilen, die mit `#` beginnen, sind Notizen, die nur du siehst. **⟳ Load** liest ihn vom
Bot; **Save additional bot info** speichert ihn (langer Text wird in Teilen gesendet). Änderungen gelten ab der
nächsten Antwort des Bots.

**Personality & messages**
- **Personality** (wie der Bot redet und sich verhält) und **Rules** (eine pro Zeile).
- **Welcome message** (`{nick}` und `{address}` werden eingesetzt), **Timed notice** auf Englisch, Russisch,
  Rumänisch, Polnisch, Deutsch, Italienisch, Spanisch, Französisch, Portugiesisch und Niederländisch sowie die
  **TLS reminder**-Nachrichten.
- **Save personality & messages**.

**Chat log** — **⟳ Refresh log** zeigt die letzten Antworten: Time, User, Question, Bot's answer.

**Test & API key**
- **Test chat:** frag den Bot etwas; nur du siehst die Antwort, nichts wird im Hub gepostet.
- **API key:** neuen Schlüssel einfügen → **Replace key** (fragt vorher; der alte Schlüssel funktioniert sofort
  nicht mehr). Nur über eine verschlüsselte Verbindung (nmdcs/TLS) erlaubt. Der Schlüssel wird auf dem Hub
  gespeichert und nie wieder angezeigt, nur seine letzten Zeichen.

**Settings** (**Save settings**)
- **Schalter:** AI answers (aus = der Bot postet weiter Hinweise und Begrüßungen und veranstaltet das Quiz),
  Welcome message, Timed notice, TLS reminder.
- **Identität:** Bot-Nick (ein Wort), Beschreibung (in der Benutzerliste sichtbar), sichere Adresse (`nmdcs://…`),
  Auslöser (Wörter, auf die der Bot antwortet, durch Leerzeichen getrennt).
- **KI:** Modell (z. B. `claude-haiku-5-5`), längste Antwort im Hauptchat und in PMs (Zeichen), gemerkte Nachrichten
  pro Unterhaltung, Unterhaltung vergessen nach (Minuten), Nachfrage-Fenster (Minuten) und Abstand (Sekunden).
- **Wer mit dem Bot chatten darf:** Mindestklasse, Wartezeit pro Benutzer (Sekunden), Ratenlimit (Fragen pro Sekunden).
- **Zeiten:** Hinweis alle (Minuten), Hinweissprachen, TLS-Erinnerung alle (Minuten; 4320 = 3 Tage), höchstens
  TLS-Erinnerungen pro Benutzer.
- **Ausgabenlimits:** Tages- und Monatslimit in USD (0 = kein Limit; beim Limit schaltet sich der Bot ab und
  informiert die Master).
- **Protokoll und Doku:** Antworten im Protokoll (0–1000), Doku aktualisieren alle (Stunden), GitHub-Repo, Branch
  und Doku-Datei.
- **Textkodierung:** Kodierung des Hauptchats (z. B. utf-8), Ersatz-Eingabekodierung (z. B. cp1252).
- **Weitere Einstellungen:** Einstellungen des Bots, die die App nicht beim Namen kennt; sie können trotzdem
  bearbeitet und gespeichert werden.

Nach dem Speichern liest die App jeden Wert vom Bot zurück und meldet, wenn einer nicht gespeichert wurde.
Fehler wie "<nick> is not in the hub's user list" oder "answered, but not with the control commands" bedeuten, dass
der Bot nicht online ist oder sein Skript die Steuerbefehle nicht unterstützt.

---

<a id="s15"></a>
## 15. Von der App genutzte Dateien und Ordner

| Pfad | Inhalt |
|---|---|
| `Download/Android-DC++/` | Standard-Download-Ordner (auch freigegeben) |
| `…/Android-DC++/FileLists/<nick>.xml` | Gespeicherte Dateilisten (Tab File Lists); nicht freigegeben |
| `Download/Android-DC++/.settings_backup` | Einstellungssicherung für Neuinstallationen |
| `Download/Android-DC++/.pia_settings` | Sicherung des PIA-Logins |

---

<a id="s16"></a>
## 16. FAQ und Fehlerbehebung

**Verliere ich meine Hubs, Einstellungen oder Übertragungen, wenn ich die App aktualisiere oder deinstalliere?** Nein. Android-DC++ speichert Einstellungen, Hubs und laufende Übertragungen automatisch auf dem Handy. Nach einem Update oder nach Deinstallation und Neuinstallation werden Einstellungen & Hubs automatisch neu geladen.

**Wie viele Slots hat die App? Was ist das Maximum?** Android-DC++ hat 5 Upload-Slots und 5 Download-Slots.

**Gibt es in der App einen APK-Downloadlink? Wo kann ich die App herunterladen?** Ja. ⋮ → About → grüner ⬇-Pfeil
lädt die neueste APK herunter. Downloadlink: https://stevemorris528.github.io/

**Hat die App eine WLAN-Sperre? (Wi-Fi only)** Ja. In dieser App bedeuten „WLAN-Sperre“ und „WiFi Only“ dasselbe:
⋮ → **WiFi Only** anhaken, um Downloads und Uploads auf WLAN/Ethernet zu beschränken. Bei mobilen Daten warten sie.

**Hat die App ein Hub-admin-Panel? Unterstützt die App Hub-Verwaltungsfunktionen?** Ja. Android-DC++ hat
Hub-Verwaltungsfunktionen: auf Verlihub-, uHub-, YnHub- und PtokaX-Hubs für Operator oder höher: Schaltfläche **Hub admin ›** über dem Chat.
Sie umfasst Dashboard, MOTD und Dokumente, Welcome PM, Benutzer und Bans, registrierte Konten, Hublists,
Hub-Einstellungen, Chat-Konsole und die **KI-Bot-Steuerung** (den KI-Bot des Hubs ein-/ausschalten und einrichten;
Änderungen brauchen die Klasse Master).
Auf uHub-Hubs zeigt das Panel nur, was uHub unterstützt (keine CPU- und RAM-Kacheln, kein MOTD, keine Welcome PM, keine Hublists, keine Hub-Einstellungen).
Auf YnHub-Hubs zeigt das Panel CPU und RAM, Benutzer, Konten, Bans, Textbefehle (MOTD), Hub-Einstellungen und den KI-Bot, soweit dein Konto sie nutzen darf.
Auf PtokaX-Hubs zeigt das Panel Benutzer, Konten, Bans, Skripte und den KI-Bot. **PtokaX braucht das Skript hubadmin.lua auf dem Hub, um Benutzer richtig zu bearbeiten** (Konten auflisten, Profil, Passwort oder Nick ändern): https://github.com/stevemorris528/ptokax_hubadmin_lula-
**Hub settings, Redirects, Hublists, MOTD und Profiles** laufen auf PtokaX ebenfalls über hubadmin.lua und brauchen dessen neueste Version; nur das oberste Profil des Hubs kann sie nutzen.
*(Die Admin-Funktionen sind in Entwicklung; Hub oder App müssen eventuell angepasst werden, damit manche Funktionen arbeiten. Bitte wende dich bei Problemen an den Entwickler.)*

**Fragen zu „der App“, „ihr“ oder „Android-DC++“** beziehen sich auf die App Android-DC++, nicht auf den Hub, in dem
der Benutzer chattet. Beantworte, was die App kann.

**Wie verbinde ich mich mit einem Hub?** Tab Login → Nick + Adresse → Connect. Oder Tab Hubs → gespeicherten Hub
antippen → Connect. Oder ⋮ → Public Hub's → Hub antippen → Connect to Hub.

**Wie speichere ich einen Hub / verbinde automatisch beim Start?** Tab Hubs → Hub antippen → Add to Favorite Hubs
(oder Edit Hub Details → Save). Dann sein Kästchen **Auto-connect** anhaken.

**Wie nutze ich einen anderen Nick oder ein Passwort auf einem Hub?** Tab Hubs → Hub antippen → **Edit Hub Details**.

**"Invalid Nickname"** — der Nick ist leer oder enthält ein Leerzeichen.

**"Invalid Address"** — Format prüfen; `adc://` und `adcs://` brauchen einen Port.

**Hub zeigt `⚠ REFUSED: …`** — der Hub hat dich abgelehnt (falsches Passwort, Nick vergeben, zu wenige Slots, zu
kleine Freigabe, gebannt, Suchen/Herunterladen nicht erlaubt). Ursache beheben (z. B. Settings → Upload slots,
Passwort in Edit Hub Details setzen) und Reconnect. Die App versucht es nach einer Ablehnung nicht endlos.

**Keyprint geändert / falscher Keyprint** — siehe [Abschnitt 7](#s7).

**Suchsymbol fehlt** — es erscheint nur, solange mindestens ein Hub verbunden ist.

**Download hängt bei "Waiting for peer" / "Queued"** — der andere Benutzer hat keinen freien Slot oder ist
offline/passiv. Es wird automatisch erneut versucht; gedrückt halten → **Force attempt**, um es sofort zu versuchen.
Zwei passive Benutzer können nichts tauschen.

**"Waiting for Wi-Fi"** — ⋮ → **WiFi Only** ist angehakt und du bist im Mobilfunknetz. Haken entfernen oder WLAN verbinden.

**"Slot not available and no cached list found."** — die Dateiliste des Benutzers war nicht zu bekommen und es gibt
keine gespeicherte Kopie. Später erneut versuchen.

**Ich bin immer Passive** — normal im Mobilfunknetz. Im WLAN UPnP am Router einschalten. Mit VPN VPN forwarded port
oder PIA port forwarding setzen.

**Wo sind meine Downloads?** In `Download/Android-DC++`, außer in Settings → Downloads folder geändert. Einen
fertigen Download in Transfers antippen, um ihn zu öffnen.

**Wie gebe ich mehr Ordner frei?** Settings → Shared folders → Add folder. Dann ⋮ → Refresh File List (Share).

**Wie lösche ich eine heruntergeladene Datei?** My Share → gedrückt halten → Delete, oder Transfers → gedrückt
halten → Delete File.

**Wie hindere ich jemanden daran, von mir herunterzuladen?** Transfers → seinen Upload gedrückt halten → Stop /
Block <nick>.

**Die App läuft weiter, nachdem ich sie verlasse.** Das ist der Hintergrunddienst, der die Hubs verbunden hält.
⋮ → Shutdown App oder **Stop DC++** in der Benachrichtigung verwenden.

**Ich habe neu installiert und meine Hubs verloren.** Speicherzugriff erlauben; die App stellt sie aus
`Download/Android-DC++/.settings_backup` wieder her, falls vorhanden.

**Wie aktualisiere ich?** Automatisch (die App fragt) oder Settings → Check for updates. Neueste APK:
https://stevemorris528.github.io/

**Wo finde ich meine CID / meinen Keyprint?** ⋮ → About → Copy CID & keyprint.

**Hub-admin-Schaltfläche fehlt** — nur auf Verlihub-, uHub-, YnHub- und PtokaX-Hubs, auf denen du Operator oder höher bist.

**Design / Farbe ändern?** Settings → Theme / Accent colour.

---

<a id="s17"></a>
## 17. Statuswörter, die du sehen kannst

**Hubs:** CONNECTED, CONNECTING, RECONNECTING, OFFLINE, OFFLINE (Favorite), ⚠ REFUSED, ⚠ KEYPRINT CHANGED,
⚠ WRONG KEYPRINT.

**Downloads:** Connecting, Queued, Downloading, Waiting for peer (Grund), Waiting for Wi-Fi, Paused, Completed, Failed.

**Uploads:** Connecting, Waiting for request, Queued, Uploading, Completed, Failed.

**Benachrichtigungen:** "Queued: Waiting for slot...", "Connection lost, re-queuing...",
"Connection interrupted, auto-resuming...", "Download Paused", "Download Complete",
"Folder Download Complete", "Upload Complete", "PM from <nick>".

---

*Hinweis für Entwickler:* der Quellcode enthält auch einen minimalen NMDC-Verbindungstest "Hub Test"
(`HubTestFragment`, `TestActivity`), der aber über die aktuellen App-Menüs nicht erreichbar ist.
