# Android DC++ (2026) — Funzioni dell'app e guida utente

Lingue: [English](APP_GUIDE.md) · [Română](APP_GUIDE.ro.md) · [Polski](APP_GUIDE.pl.md) · [Русский](APP_GUIDE.ru.md) · [Deutsch](APP_GUIDE.de.md) ·
**Italiano** · [Español](APP_GUIDE.es.md) · [Français](APP_GUIDE.fr.md) · [Português](APP_GUIDE.pt.md) · [Nederlands](APP_GUIDE.nl.md) · [Magyar](APP_GUIDE.hu.md)

**Installare l'app:** vedi [12.1 Installare l'APK](#apk) (come superare Google Play Protect).

I nomi di pulsanti, schede e menu restano in inglese, come appaiono nell'app.

Guida per gli utenti, scritta dal codice sorgente dell'app, versione **2.1.0** (mostrata in About come `2.1.0.<build>`).

- **Cos'è:** un client Direct Connect (DC++) per Android. Ti colleghi agli hub, chatti, vedi gli altri utenti,
  sfogli i loro file condivisi, scarichi e carichi e mandi messaggi privati.
- **Basato su:** il progetto open-source originale AnDCpp (Anish Shankar, Lakshminarayanan Srinivasan,
  Madhavan Malolan). Sviluppo successivo di stevemorris528 (PuffingMad).
- **Licenza:** GNU GPL v3.0.
- **Home:** https://stevemorris528.github.io/
- **Salvataggio automatico:** impostazioni, hub e trasferimenti in corso vengono salvati automaticamente sul telefono. Dopo l'aggiornamento dell'app, o disinstallazione e reinstallazione, impostazioni e hub vengono ricaricati automaticamente. Vedi [sezione 12](#s12).
- **Richiede:** Android 4.1 o successivo. I trasferimenti cifrati tra utenti richiedono Android 5 o successivo.

---

## Indice

1. [Avvio rapido](#s1)
2. [Struttura dello schermo: schede e menu ⋮](#s2)
3. [Le schede, una per una](#s3)
4. [Il menu ⋮](#s4)
5. [La schermata Settings](#s5)
6. [Indirizzi degli hub e protocolli](#s6)
7. [Hub sicuri e keyprint](#s7)
8. [Download](#s8)
9. [Upload e la tua condivisione](#s9)
10. [Modalità attiva e passiva, VPN e PIA](#s10)
11. [Funzionamento in background, notifiche e chiusura](#s11)
12. [Backup, reinstallazione e aggiornamenti](#s12)
13. [Pannello Hub admin (operatori)](#s13)
14. [Pagina AI bot (hub admin) — controllo del bot IA](#s14)
15. [File e cartelle usati dall'app](#s15)
16. [FAQ e risoluzione dei problemi](#s16)
17. [Parole di stato che puoi vedere](#s17)

---

<a id="s1"></a>
## 1. Avvio rapido

1. Apri l'app. Consenti l'**accesso alla memoria** (serve per scaricare e per ripristinare le impostazioni) e
   consentile di **ignorare l'ottimizzazione della batteria** (mantiene attive le connessioni agli hub in background).
2. Vai alla scheda **Login**. Inserisci un **Nickname** (senza spazi) e un **Hub Address**, es. `hub.example.com:411`
   o `adcs://hub.example.com:2780`.
3. Tocca **Connect**. Compare una finestra "Connecting..."; quando l'hub è connesso il pulsante mostra per un attimo
   **Connected** e si apre la **Chat** dell'hub.
4. In **Users** vedi chi è online; tocca un utente → **Get file list** per sfogliarne i file, tieni premuto un file →
   **Download**.
5. Segui l'avanzamento in **Transfers**. I file finiti sono in `Download/Android-DC++` (modificabile in Settings).
6. Per trovare hub: menu ⋮ → **Public Hub's**. Per cercare file su tutti gli hub connessi: l'**icona 🔍** nella barra
   in alto (visibile finché almeno un hub è connesso).
7. Per chiudere del tutto l'app: menu ⋮ → **Shutdown App** (il tasto Indietro non ferma la connessione in background).

Al primo avvio viene aggiunto un hub salvato predefinito (`nmdcs://bigbuds.servebeer.com:1069`).

---

<a id="s2"></a>
## 2. Struttura dello schermo: schede e menu ⋮

La barra in alto mostra il titolo dell'app, l'**icona di ricerca** (solo con un hub connesso), la **busta PM ✉**
(solo con una chat privata aperta, con un badge che conta i PM non letti; vedi [3.12](#s3-12)) e il **menu ⋮**.
Sotto c'è una fila di **schede**; scorri a sinistra/destra o tocca il nome di una scheda.

Schede, in ordine (alcune compaiono solo quando servono):

| Scheda | Quando appare | A cosa serve |
|---|---|---|
| **Welcome** | Sempre | Riepilogo dello stato e pulsanti rapidi |
| **Login** | Sempre | Inserisci nick + indirizzo hub, connetti |
| **Hubs** | Sempre | Hub salvati e connessi, opzioni per hub |
| **Chat** | Con un hub connesso/in connessione | La chat principale dell'hub |
| **Users** | Con un hub connesso/in connessione | Utenti online su quell'hub |
| **Search Results** | Dopo una ricerca | Risultati da tutti gli hub connessi |
| **Transfers** | Sempre | Download e upload con velocità e avanzamento |
| **Network Stats** | Sempre | Totali scaricati/caricati, modalità di connessione |
| **File Lists** | Sempre | Liste di file salvate degli utenti (consultabili offline) |
| **My Share** | Sempre | Sfoglia / elimina i file che condividi |
| **<nick>'s FileList** / **<nick> (Offline)** | Quando apri una lista di file | Sfoglia i file di un utente; ogni cartella si apre come nuova pagina |
| **PM: <nick>** | Con una chat privata aperta | Messaggi privati (una pagina per persona) |

**Tasto Indietro:** si sposta di una scheda a sinistra. Sulla prima scheda premi Indietro due volte per uscire dallo
schermo ("Please press back again to exit"). Uscire dallo schermo **non** disconnette gli hub; usa **Shutdown App**.

---

<a id="s3"></a>
## 3. Le schede, una per una

### 3.1 Welcome
Mostra uno di questi:
- "Connected to <hub>" / "Connected to N hubs" con i pulsanti **Open <hub>/Open Hubs** e **Connect to another Hub**.
- "You have N saved hubs." con **View Saved Hubs** e **Connect to new Hub**.
- "No hubs added yet." con **Add and Connect to a Hub**.

I pulsanti portano alla scheda Hubs o Login.

### 3.2 Login
Campi:
- **Nickname** — non può essere vuoto né contenere spazi.
- **Hub Address (IP:Port)** — qualsiasi forma della [sezione 6](#s6).
- **Description** (facoltativa) — mostrata accanto al tuo nick. Usata su ogni hub senza una descrizione propria
  (impostane una per hub in Hubs → Edit Hub Details).
- Casella **Active Mode (Requires Open Port)** — consente la modalità attiva; l'app verifica comunque da sola se può
  essere davvero attiva e altrimenti passa a passiva ([sezione 10](#s10)).
- **Download Folder** — mostra dove vengono salvati i file (si cambia in Settings).
- Pulsante **Connect**.

Nick e indirizzo inseriti vengono ricordati. Puoi connettere più hub insieme: inserisci un altro indirizzo e tocca di
nuovo Connect. Errori: "Invalid Nickname", "Invalid Address", "Please connect to the internet!".

### 3.3 Hubs
Elenca ogni hub **salvato** e ogni hub **connesso**, in ordine A–Z per indirizzo.

Ogni riga mostra:
- Nome dell'hub (o indirizzo) con una **✓** verde se è un hub salvato/preferito.
- Indirizzo, protocollo (🔒 se sicuro) e stato: `CONNECTED`, `CONNECTING`, `RECONNECTING`, `OFFLINE`,
  `⚠ REFUSED: <motivo>`, `⚠ KEYPRINT CHANGED`, `⚠ WRONG KEYPRINT`.
- `Users: N | Tag: <tag del tuo client>` quando connesso, o `Protocol: …` quando offline.
- Casella **Auto-connect** (solo hub salvati) — spuntala per connettere l'hub automaticamente all'avvio dell'app.
  I nuovi hub salvati partono senza spunta.
- Pulsante **Open** (quando connesso/in connessione) — apre la Chat di quell'hub.

**Tocca o tieni premuto un hub** per il menu delle opzioni:

| Opzione | Appare quando | Cosa fa |
|---|---|---|
| Keyprint warning… | L'hub sicuro ha avuto un problema di keyprint | Mostra di nuovo l'avviso con Trust new / Cancel |
| Connect | Non connesso | Si connette con il nick salvato per questo hub, altrimenti con quello del Login |
| Reconnect | Connesso / in connessione | Chiude e riapre la connessione |
| Disconnect Hub | Connesso / in connessione | Lascia l'hub; resta nell'elenco |
| Delete Hub | Sempre | Disconnette e lo rimuove dagli hub salvati |
| Add to Favorite Hubs | Non ancora salvato | Salva l'hub |
| Edit Hub Details | Sempre | Modifica **indirizzo**, **nick per questo hub**, **password dell'hub** (nick registrati), **descrizione** (mostrata accanto al tuo nick) e **connessione** (la tua connessione internet, ad es. Cable, DSL, 100; mostrata nell'hub dopo il tuo tag; se l'hub è connesso, la modifica viene inviata subito). Ogni campo ha un'etichetta sopra: Hub address, Nick, Password, Description, Connection. Save salva anche l'hub. |
| Hub details | Sempre | Indirizzo, protocollo, nome, stato, software dell'hub, keyprint. Pulsante **Copy**. |

Se per un hub non è impostato alcun nick (qui o nel Login), Connect apre prima Edit Hub Details.

### 3.4 Chat (chat principale dell'hub)
- Mostra la chat principale dell'hub scelto (con più hub connessi resta sull'hub scelto).
- Scrivi in **Type a message...** e tocca **Send** (o Invio della tastiera). `/me` funziona sugli hub ADC.
- Un pulsante **Hub admin ›** appare sopra la chat **solo sugli hub Verlihub, uHub, YnHub e PtokaX dove sei Operator o superiore**
  ([sezione 13](#s13)).

### 3.5 Users
Intestazione "Connected Users: N". Ogni riga: nick (operatori evidenziati), dimensione della condivisione, email,
descrizione (commento) e tag, seguito dalla sua connessione.

**Tocca o tieni premuto un utente** per il menu:
1. **Get file list** — scarica e apre la sua lista di file (se non riesce usa una copia salvata).
2. **Send private message** — apre una scheda PM.
3. **Hub commands** — solo se l'hub ha inviato comandi del menu contestuale (e i comandi dell'add-on Verlihub per il
   tuo grado). I sottomenu sono indicati con `›`; i comandi che richiedono dati chiedono ogni valore (**Next** / **Send**).
4. **Copy** → Nick, Comment, Ip, Share, Tag, Email o **All**.

### 3.6 Ricerca (🔍 in alto) e Search Results
- Tocca 🔍, scrivi, invia. La ricerca va a **tutti gli hub connessi**. ("Connect to a hub to search" se nessuno.)
- Si apre la scheda **Search Results (N)**: ogni riga è `nick: nomefile` con la dimensione; le cartelle come
  `[Folder] nome`.
- **Tocca un file** → finestra di conferma (dimensione, da, dove) → **Download**. Se hai già il file completo, si apre.
- **Tocca una cartella nei risultati** → apre la lista di file di quell'utente per scaricare la cartella da lì.
- Il pulsante **Clear** svuota i risultati.

### 3.7 Lista di file (i file di un utente)
Si apre come **<nick>'s FileList** (utente online) o **<nick> (Offline)** (copia salvata, utente offline).
- **Tocca una cartella** → si apre come nuova pagina a destra (scorri indietro per risalire).
- **Tocca un file** → conferma del download (o lo apre se lo hai già completo).
- **Tieni premuto un file** → finestra "Download File": **Download** (nella cartella dei download),
  **Download to...** (scegli una cartella), **Cancel**.
- **Tieni premuta una cartella** → "Download Folder": scarica l'intera cartella con tutto il contenuto
  (**Download** / **Download to...** / **Cancel**).
- Le icone dei file seguono il tipo (video, musica, immagini, documenti, pdf, exe, iso, web, testo, archivi).

**Selettore di cartella Download to...:** scegli la memoria (Internal storage / SD card / USB), apri le cartelle,
`.. (up)`, **New folder**, poi **Download here**.

### 3.8 File Lists (liste salvate)
- Ogni lista di file aperta viene salvata qui, A–Z, con la dimensione. La tua lista appare come "My File List".
- **Tocca** per sfogliarla (funziona offline; per scaricare l'utente deve essere online su un hub connesso).
- **Tieni premuto** → **Delete Saved List**.

### 3.9 My Share
Sfogli quello che condividi: la cartella dei download più le cartelle condivise aggiuntive (`[nome] shared folder`).
Le cartelle mostrano dimensione e numero di file.
- **Tocca una cartella** per aprirla, `.. (up)` per tornare indietro.
- **Tieni premuto un file/cartella** → **Delete** (lo elimina dal telefono; i download che salvano lì vengono tolti
  da Transfers e la condivisione si aggiorna).
- **Tieni premuta una cartella condivisa aggiuntiva** → **Stop sharing** (i file non vengono eliminati).

### 3.10 Transfers
In alto: **⬇ velocità di download** totale, **⬆ velocità di upload**, `DL: sessione (totale)`,
`UL: sessione (totale)`, **Mode: Active/Passive (…)** e un riepilogo `Active | Queued | Total | Done | Failed`.
**Clear Finished** rimuove gli elementi completati.

**Lista dei download** (i più veloci prima). Ogni riga: nome del file (o "(Folder)"),
`From: nick | stato | % (fatto / dimensione)`, velocità e tempo rimanente. **Tocca un download completato** per
aprire il file. **Tieni premuto** per le opzioni:

| Opzione | Cosa fa |
|---|---|
| Pause | Mette in pausa il download |
| Resume | Riprende un download in pausa/fallito (continua da dove si era fermato) |
| Force attempt | Riprova subito un download in attesa invece di aspettare il ritardo |
| Open File | Apre un file completato |
| Open hub (<hub>) | Apre la chat dell'hub da cui passa il download |
| Remove Download | Lo toglie dall'elenco (il file resta) |
| Delete File | Lo toglie ed elimina il file o i file (chiede conferma) |

**Lista degli upload** ("No uploads running" se vuota). Ogni riga: file, `To: nick | stato | avanzamento`,
velocità, tempo rimanente. **Tieni premuto** un upload: **Stop Upload**, **Stop All Uploads to <nick>**,
**Block <nick> (until app restart)** / **Unblock**, **Stop All Uploads**, **Open hub**.

### 3.11 Network Stats
- **Connection:** la modalità attuale, es. `Active (UPnP, 1.2.3.4)` o `Passive (motivo)`.
- **All Time** e **This Session:** totali DL e UL (i totali complessivi restano dopo i riavvii).
- **Uploads / Downloads (This Session):** completati, falliti, attivi, in coda, in pausa, handshake falliti,
  errori di connessione.

<a id="s3-12"></a>
### 3.12 PM: <nick> (chat privata)
- Una pagina per persona; scorri tra di esse. Mostra l'hub a cui appartiene.
- **Send**, **Get File List** (i file di quell'utente), **Close** (chiude la scheda; i messaggi restano se la riapri).
- I PM in arrivo aggiungono una scheda senza cambiare schermata. Quando l'app è in background ricevi la notifica
  "PM from <nick>"; toccala per aprire la chat.

**Busta PM ✉ (barra in alto).** Visibile finché almeno un PM è aperto. Il badge indica il totale dei PM non letti
(99+ oltre 99). Toccala per l'elenco dei PM:
- Il badge conta ogni nuovo PM, anche in un PM già aperto sullo schermo, e si aggiorna mentre scrivi senza
  chiudere la tastiera.
- Ogni PM e stanza di chat aperta, i più recenti prima, con l'ultimo messaggio come anteprima e il proprio numero di
  non letti.
- Le persone mostrano le iniziali; le **stanze di chat** un'icona di gruppo e quanti membri vi hanno scritto.
  In una stanza l'anteprima mostra chi ha scritto (`nick: messaggio`), e il tuo ultimo messaggio appare come `You: …`.
- Tocca una riga per andare a quel PM. **×** su una riga chiude quel PM.
- **⊘** (rosso) su una riga **blocca i PM di quell'utente su quell'hub** — ad es. un bot dell'hub che continua a
  mandare lo stesso messaggio. Il PM si chiude e appare "PMs from <nick> are blocked.". Da quel momento i suoi PM
  sono ignorati: niente scheda, riga, badge o notifica. Il blocco è salvato e resta dopo il riavvio dell'app.
- **Mark all read** azzera tutti i contatori dei non letti. **Close all** chiude tutti i PM.
- La chat principale dell'hub non è mai nell'elenco. Gli elenchi lunghi scorrono all'interno.
- Aprire un PM ne azzera il contatore dei non letti.

---

<a id="s4"></a>
## 4. Il menu ⋮

| Voce | Cosa fa |
|---|---|
| **Public Hub's** | Apre l'elenco pubblico degli hub ([4.1](#s4-1)) |
| **Refresh File List (Share)** | Riesamina subito le cartelle condivise e calcola l'hash dei file nuovi/modificati |
| **WiFi Only** (spunta), detto anche **blocco Wi-Fi** | È il blocco Wi-Fi dell'app. Se spuntato, download **e** upload funzionano solo su Wi-Fi/Ethernet; con i dati mobili restano in attesa ("Waiting for Wi-Fi") |
| **Settings** | Apre la schermata Settings ([sezione 5](#s5)) |
| **About** | Versione e data della build, riconoscimenti, **link di download dell'APK** (freccia verde ⬇: toccala per scaricare l'APK più recente), **il tuo ADC CID** e **il tuo keyprint TLS**; pulsante **Copy CID & keyprint** |
| **License (GNU GPLv3)** | Mostra il riepilogo della licenza |
| **Shutdown App** | Mette in pausa i trasferimenti, salva lo stato, disconnette tutti gli hub e chiude completamente l'app ("Closing transfers please wait :-)") |

<a id="s4-1"></a>
### 4.1 Public Hubs
- Scarica un elenco pubblico di hub (predefinito `http://hublist.pwiam.com/hublist.xml.bz2`; anche `dchublist.org`).
  Sono supportati gli elenchi compressi `.bz2`.
- Scegli la **Source** dell'elenco, **Add URL**, **Edit URLs** (modifica o elimina; l'ultimo URL non si può
  eliminare), **Refresh**.
- Ogni hub mostra nome, descrizione, indirizzo (🔒 se sicuro, e un secondo indirizzo sicuro se l'hub ne ha uno),
  utenti, totale condiviso e paese.
- **Tocca un hub:** **Connect to Hub**, **Add to Favorite Hubs**, **Copy Address**; se l'hub ha un indirizzo sicuro
  anche **Connect (Secure)**, **Add Secure to Favorite Hubs**, **Copy Secure Address**.
- Per connettersi da qui serve prima un nick nella scheda Login.

---

<a id="s5"></a>
## 5. La schermata Settings

| Sezione | Impostazione | Note |
|---|---|---|
| Appearance | **Theme** | Light mode / Dark mode (scuro predefinito) |
| Appearance | **Accent colour** | Teal (predefinito), Blue, Green, Orange, Purple |
| Transfers | **Downloads folder** | Scrivi un nuovo percorso. Predefinito `Download/Android-DC++` |
| Transfers | **Shared folders** | La cartella dei download è sempre condivisa. **Add folder** condivide altre cartelle (ognuna appare come cartella nella tua condivisione); toccane una per **Stop sharing**. Ai nuovi file viene calcolato l'hash, il che può richiedere tempo |
| Transfers | **Upload slots** | Quanti upload contemporanei. **Massimo 5, minimo 3** |
| Transfers | **Download slots** | Quanti download contemporanei: **5** |
| Connection | **VPN forwarded port** | Se la tua VPN inoltra una porta al telefono, inseriscila (1024–65535). Con la VPN attiva l'app ascolta su quella porta e diventa attiva. Alcune VPN cambiano porta a ogni riconnessione |
| Connection | **PiA port forwarding** | Off / On. Con Private Internet Access l'app ottiene automaticamente una porta inoltrata |
| Connection | **PiA login** | Nome utente PIA (p1234567) e password; usati solo per ottenere un token di port forwarding PIA, conservati in privato sul telefono, inviati solo a PIA. Verificati subito dopo il salvataggio |
| About | **Check for updates** | Mostra la build installata; cerca su GitHub un APK più recente |

---

<a id="s6"></a>
## 6. Indirizzi degli hub e protocolli

| Scrivi | Protocollo | Note |
|---|---|---|
| `host` o `host:port` o `dchub://host:port` | NMDC | DC classico. Porta 411 se non indicata |
| `nmdcs://host:port` | NMDC su TLS | Collegamento cifrato con l'hub |
| `adc://host:port` | ADC | Protocollo DC più recente. **Porta obbligatoria** |
| `adcs://host:port` | ADC su TLS | Cifrato. Opzionale `/?kp=SHA256/<base32>` fissa il keyprint dell'hub |

Sugli hub ADC/ADCS l'app supporta: login (anche nick registrato + password), elenco utenti, chat principale e
`/me`, PM, ricerche e risposte alle ricerche, liste di file, download per TTH con ripresa, upload, attivo e
passivo, trasferimenti cifrati (ADCS/0.10, TLS 1.2/1.3), l'estensione BLOM, i menu contestuali dell'hub, messaggi
di rifiuto leggibili.

Connettere lo stesso hub con l'altro protocollo (normale o sicuro) sostituisce la vecchia connessione.

---

<a id="s7"></a>
## 7. Hub sicuri e keyprint

- La prima volta che ti connetti a un hub `nmdcs://` o `adcs://`, il suo **keyprint** (impronta del certificato)
  viene memorizzato.
- Se in seguito cambia, l'app mostra **"Keyprint changed: <hub>"** con **Trust new** (memorizza il nuovo e
  riconnetti) o **Cancel** (resta disconnesso). Fidati solo se sai che l'hub ha cambiato certificato.
- Se l'indirizzo contiene `?kp=` e il keyprint dell'hub non corrisponde, ottieni **"Wrong keyprint"** e l'app rifiuta
  di connettersi. Correggi o rimuovi la parte `?kp=` dell'indirizzo.
- Scheda Hubs → hub → **Hub details** mostra il keyprint di questa connessione, quello nell'indirizzo e quello fidato.
- La tua identità: **About** mostra il tuo **ADC CID** e il tuo **TLS keyprint**; entrambi restano dopo una
  reinstallazione grazie al backup delle impostazioni.

---

<a id="s8"></a>
## 8. Download

- Parti da una lista di file (tocco/pressione prolungata), da Search Results, oppure scarica cartelle intere.
- I file vanno nella cartella dei download, a meno che tu non abbia usato **Download to...**. Se il nome esiste, si
  aggiunge ` (1)`, ` (2)`.
- I download **riprendono** dopo interruzioni, riconnessioni, cambi di rete e riavvii dell'app (la coda viene salvata
  e ripristinata in pausa dopo uno Shutdown o una reinstallazione).
- Se l'utente non ha uno slot libero, il download attende e riprova ("Queued: Waiting for slot..." /
  "Waiting for peer"). Usa **Force attempt** per provare subito.
- Se l'utente non ha più il file: "Failed: file not available on <nick>" (nessun nuovo tentativo finché non tocchi Resume).
- I download di cartelle mostrano una sola notifica "Downloading Folder: <nome>" con `Downloaded x/y files`.
- Con **WiFi Only** attivo, i download sui dati mobili attendono ("Waiting for Wi-Fi").

---

<a id="s9"></a>
## 9. Upload e la tua condivisione

- Gli altri possono scaricare ciò che condividi: la cartella dei download più le cartelle condivise aggiuntive
  (Settings → Shared folders). La cartella `FileLists` non viene mai condivisa.
- La condivisione viene ricostruita a ogni apertura dell'app; gli hash sono memorizzati, quindi solo i file
  nuovi/modificati vengono elaborati. Usa ⋮ → **Refresh File List (Share)** per farlo subito.
- Gestisci gli upload in corso da **Transfers** (ferma, ferma tutti verso un utente, blocca un utente fino al riavvio).
- Con **WiFi Only** attivo, gli upload si fermano sui dati mobili (lo stato mostra "UL paused: Wi-Fi only, on mobile data").

---

<a id="s10"></a>
## 10. Modalità attiva e passiva, VPN e PIA

- **Attiva** = gli altri utenti possono connettersi a te (più veloce, funziona con utenti passivi). **Passiva** =
  puoi solo connetterti tu; due utenti passivi non possono scambiarsi file.
- L'app lo stabilisce da sola (quando "Active Mode" nel Login è spuntato):
  1. Un IP pubblico sul telefono → attiva ("public IP").
  2. Su Wi-Fi dietro un router → chiede al router una mappatura di porta (UPnP / NAT-PMP) → attiva ("UPnP").
  3. Altrimenti passiva (NAT dell'operatore mobile, UPnP disattivato, doppio NAT…).
- Con una VPN: imposta **VPN forwarded port**, oppure attiva **PiA port forwarding** + **PiA login** per Private
  Internet Access.
- La modalità viene ricontrollata a ogni cambio di rete; gli hub si riconnettono con la nuova modalità. All'avvio la
  connessione automatica attende (max 30 s) finché la modalità è nota ("Checking connection mode before reconnecting hubs…").
- Modalità attuale: **Transfers** (Mode: …) e **Network Stats** (Connection).

---

<a id="s11"></a>
## 11. Funzionamento in background, notifiche e chiusura

- Le connessioni agli hub girano in un servizio in background con una notifica permanente
  "Android DC++ Client — N active hub connections" e un pulsante **Stop DC++**.
- Riconnessione automatica dopo cadute e cambi di rete. Se un hub dice di non tornare (es. troppo pochi slot, ban),
  l'app **non** continua a riconnettersi e mostra `⚠ REFUSED: <motivo>`.
- Altre notifiche: avanzamento/completamento/pausa dei download, upload completato, PM from <nick>, aggiornamento disponibile.
- **Shutdown App** (⋮) è il modo corretto per fermare tutto; mette in pausa e salva i download e rimuove le mappature
  di porta dal router.

---

<a id="s12"></a>
## 12. Backup, reinstallazione e aggiornamenti

- **Backup automatico sul telefono:** l'app salva automaticamente impostazioni, hub salvati, nick, password degli hub, porte, cartella dei download, cartelle condivise, spunte di auto-connect, la tua identità ADC e i trasferimenti in corso in `Download/Android-DC++/.settings_backup`. Non devi fare nulla. Dopo un **aggiornamento dell'app**, o dopo **disinstallazione e reinstallazione**, impostazioni e hub vengono ricaricati automaticamente una volta concesso l'accesso alla memoria ("Restored saved hubs and settings") e la schermata si riavvia. Il login PIA ha il suo backup (`.pia_settings`). Anche i download non finiti vengono ripristinati. (Le password nel backup sono offuscate, non cifrate in modo forte.)
- **Aggiornamento automatico:** all'avvio e ogni 30 minuti l'app controlla le release GitHub di
  `stevemorris528/Android-DC.2026` per un APK più recente. Se lo trova, ti chiede di installarlo (finestra nell'app o
  notifica). Dopo l'installazione l'app si riavvia da sola. Controllo manuale: Settings → **Check for updates**.

<a id="apk"></a>
### 12.1 Installare l'APK (Android blocca le app fuori da Google Play)

Android-DC++ non è su Google Play, quindi Android mostra degli avvisi durante l'installazione. È normale per
qualsiasi app installata fuori da Play. Segui questi passi sul **telefono**.

**1. Scarica l'APK**
- Apri **https://stevemorris528.github.io/** nel browser del telefono (es. Chrome).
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

---

<a id="s13"></a>
## 13. Pannello Hub admin (operatori)

*(Le funzioni di amministrazione sono in fase di sviluppo e potrebbe essere necessario riconfigurare l'hub o l'app perché alcune funzionino. Contatta lo sviluppatore in caso di problemi.)*

Per gli hub **Verlihub** (NMDC), **uHub** (ADC), **YnHub** (NMDC) e **PtokaX** (NMDC). L'app riconosce il software di ogni hub e sceglie automaticamente l'Hub admin giusto, da un hub all'altro. Tutto viene inviato tramite la connessione
dell'app all'hub come normali comandi da operatore; nulla viene inviato ad altri hub.

### 13.1 Il tuo grado — Verlihub
Alla connessione l'app invia in silenzio `+myinfo` e legge la tua classe. Classi: Guest, Registered, VIP, Operator,
Cheef, Admin, Master. Se è sconosciuta usa Operator quando sei nell'elenco degli operatori, altrimenti Guest.
Modalità dell'add-on per hub: **Auto (only on Verlihub hubs)**, **Always on**, **Off**. Puoi anche impostare il grado
a mano (solo il tuo livello o inferiore).

### 13.2 Comandi dell'hub (scheda Users → utente → Hub commands) — Verlihub
I comandi permessi dal tuo grado sono sotto **Verlihub ›**, per esempio:
- Tutti: Help, My info, My IP, About this hub, Register me; Registered: Change my password.
- VIP+: Kick. Operator+: Get IP / host / info, Kick, Drop, Gag/Ungag, Ban, Temp ban, Unban, Set topic, Hide me.
- Cheef+: Temporary class, messaggi alle classi/a tutti. Admin+: Register user, Change class, Delete registration,
  Hub name/description, Max users, Min share, Hub owner, Show/Change a setting, Reload config, Hub stats.
- Master: Register on hublists, **Restart hub**, **Stop hub** (entrambi chiedono conferma; un hub fermato non può
  essere avviato dall'app).

### 13.3 Pannello Hub admin
Si apre con il pulsante **Hub admin ›** sopra la Chat (Operator o superiore su un hub Verlihub, uHub, YnHub o PtokaX). Un pannello a
schermo intero "Hub admin" con un cassetto **☰**, un pallino di stato (Online / Connecting… / Offline / Error) e
**⟳ Reload hub**. Include il **controllo del bot IA** (la pagina AI bot, sezione 14). Pagine:

Ogni software hub ha funzioni diverse; il pannello mostra solo le pagine e i riquadri supportati da quell'hub.

**Sugli hub Verlihub:**

*(Le funzioni di amministrazione sono in fase di sviluppo e potrebbe essere necessario riconfigurare l'hub o l'app perché alcune funzionino. Contatta lo sviluppatore in caso di problemi.)*

| Pagina | Cosa puoi fare |
|---|---|
| **Dashboard** | Utenti online, operatori online, condivisione totale, info sull'hub, ultima risposta dell'hub; azioni rapide: Broadcast, Change topic, Kick/ban, Unban, Edit MOTD, Edit rules, Welcome PM, Reload hub, Restart hub, Broadcast to hublists, stato del bot IA |
| **MOTD & docs** | Elenco dei documenti dell'hub (MOTD, regole, aiuto…); **+ New doc**; modifica del testo, chi lo riceve (classe da/a), invio come PM, invio al login, elenco in +help, nick del mittente; **Save**, **Reload from hub**, **Delete** |
| **Welcome PM** | Attiva/disattiva il PM inviato a ogni connessione, scrivilo (es. `Welcome %[NICK]!`), **Save welcome PM**; vedi gli altri messaggi inviati al login |
| **Users** | Utenti online con filtro (nick, descrizione, IP); Info, PM, Kick, Ban (1 ora / 1 giorno / 1 settimana / 30 giorni / Permanent, con motivo), Copy; **More…**: Show IP, Show host, Drop (disconnect, no ban), Change class for now, Protect from kicks for now, Hide their kicks, Show their kicks again, Gag (VIP gag), Ungag, User rights…, Find users on the same IP |
| **Registered users** | Account sull'hub, filtro per nick/classe; **Register user** (nick, classe, password con **Generate**); cambia classe, imposta password, rinomina, abilita/disabilita, elimina account; **More…**: Protect from kicks by a class, Hide their kicks from a class, Operator note, User note, E-mail, Only allow login from this IP, Alternate IP, IP shown to others, Hide their share, Hide main chat from them, Hide their kicks, Hide their operator key, Show operator key below operator class, Hide connection messages |
| **Hublists** | Indirizzi delle hublist su cui si registra l'hub; **+ Add**, Remove, **⟳ Check which are live**, **⌖ Register now (!hublist)**; registrazione manuale o automatica con intervallo; opzioni (porta, invia condivisione minima, invia indirizzo dell'hub). Admin+ |
| **Scripts** | Gli script `.lua` nella cartella degli script dell'hub, in esecuzione o fermi (con la memoria usata); **Start**, **Restart**, **Stop** (uno script bot lascia l'hub; l'hub riavvia tutti gli script quando si riavvia); avvia uno script per nome file o percorso completo (**Start script**); **Refresh**; **Lua plugin**: Log level, Error class, **Lua plugin info**, **Lua version** |
| **Script settings** | Impostazioni salvate dagli script e dai plugin dell'hub; **Search settings**, cambia un valore e tocca **Set**. Salvato subito; se non cambia nulla, riavvia lo script nella pagina Scripts |
| **Redirects** | Dove l'hub manda gli utenti che respinge. Ogni reindirizzamento mostra When, Hours, Countries, Connection, Min share e Used; **Edit**, **Turn on** / **Turn off**, **Delete**, **Refresh**. **Add redirect**: Send them to, Connection (Any / Encrypted only / Not encrypted only), Minimum share in GB, From hour / To hour, Countries (e.g. `:US:GB:`), When (Banned or kicked, Hub is full, Share too small or too big, Wrong or missing tag, Wrong password, Invalid key, Hub is busy, Reconnecting too fast, Bad or taken nick, Clone, Same user connecting twice). Se più reindirizzamenti corrispondono, l'hub ne sceglie uno a caso. **Users without encryption:** dove vengono mandati gli utenti che si connettono senza crittografia (vuoto = nessun reindirizzamento), **Set** |
| **Bans** | Tutti i ban dell'hub (Operator o superiore); How long vuoto = permanente. **Add a ban**: Ban by (Online user (nick + IP), Nick, IP address, IP range, Nick prefix, Exact share size (bytes), Host level 1 / 2 / 3, Reverse host), Who, Reason, How long; Show the newest 100 / 500 / 2000, Filter…, **Details**, **Remove**; **Temporary bans**: Look up, Remove; **Clear lists**: Clear all bans, Clear temporary bans, Clear unban history, Clear kick history, Clear temporary rights, Clear everything |
| **User rights** | Togliere o dare un diritto a un utente per un periodo (Operator o superiore; dare diritti richiede di più); For how long vuoto = 7 giorni. Nick, What (Block main chat, Block private messages, Block main chat and PMs, Block downloading, Block search, Block changing their info, Allow hiding their share, Allow kicking others, Allow registering others, Allow operator chat, Allow changing info, Make a VIP that may kick, Clear all their temporary rights), For how long; **Apply**, **Undo it** |
| **Find users** | Trovare utenti online (Operator o superiore). Find by: IP address, IP range, Country code, City, Hub port they used, Hub address they used, Encryption (TLS version), Supports flag, NMDC version, Text in their info; **Find** |
| **Connection types** | Regole di slot e upload per tipo di connessione (es. DSL); gli utenti di un tipo eliminato seguono le regole predefinite. Slots, Upload limit, Upload per slot, Description; **Edit**, **Delete**, **Add a connection type** |
| **Client rules** | Quali client DC e versioni possono usare l'hub (Admin o superiore). Client name, Client ID in its tag, Ban every version, Lowest / Highest version allowed, Lowest version to search and download, Rule turned on; **Edit**, **Turn on** / **Turn off**, **Delete**, **Add a client rule** |
| **Plugins** | I plugin dell'hub (Plugman): elencarli richiede Operator, modificarli la classe plugin dell'hub (Admin di default); Delete lascia il file sul PC dell'hub. State, Start (When the hub starts / By hand), File; **Load**, **Reload**, **Unload**, **Edit**, **Delete**, **Add a plugin**, **Show plugin callbacks** |
| **Hub tools** | Altre schermate di informazioni e controlli dell'hub; Stop the hub chiede conferma, poi l'hub va riavviato sul suo PC. **Information**: Hub, Server, System, Ports, Hub addresses, Protocol, Buffers, GeoIP database, Process, Compression. **Controls**: Change user limit for a while, Hide my kicks, Check for hub updates, Update GeoIP database, **Stop the hub**. **Message by country**: Countries (e.g. `:US:GB:`), Message, **Send** |
| **Hub settings** | Leggi e cambia le impostazioni dell'hub (prima le comuni, cerca le altre). Admin+ (classe 5) |
| **Chat & console** | Chat principale, PM e risposte dell'hub in un unico posto; invia alla chat principale, un PM o un comando dell'hub |
| **Connection** | Indirizzo/nick/password vengono dalla scheda Hubs dell'app; **Connect**, **Disconnect**; Avanzate: nick operatore, nick del bot dell'hub, prefisso dei comandi, codifica, TLS (nmdcs) |
| **AI bot** | **Controllo del bot IA:** stato, riavvio del bot, aggiornamento della documentazione; quiz e classifica; modifica delle info aggiuntive del bot; personalità, regole e messaggi (10 lingue), chi può chattare con lui, modello IA, limiti di spesa e chiave API; chat di prova e registro della chat. Vedi [sezione 14](#s14) |

**Sugli hub uHub:** uHub non invia CPU e RAM, quindi quei riquadri sono nascosti. Non ci sono nemmeno MOTD & docs, Welcome PM, Hublists, Hub settings, i comandi **Verlihub ›**, Restart hub e Restart bot. Pagine:

*(Le funzioni di amministrazione sono in fase di sviluppo e potrebbe essere necessario riconfigurare l'hub o l'app perché alcune funzionino. Contatta lo sviluppatore in caso di problemi.)*

| Pagina | Cosa puoi fare |
|---|---|
| **Dashboard** | Riquadri: Users online, Operators online, Total share, AI bot, Hub users / limit, Hub network, Hub uptime, Last hub reply. Azioni rapide: Broadcast, Change topic, Reset topic, Show topic, Kick / ban / redirect, Unban (nick, CID, IP), Registered users, Find by IP, AI bot, Chat history, Clear chat history, Hub log, Log level, Hub statistics, Uptime, Version, My IP, Commands, Reload hub, Shut down hub (Shut down hub chiede conferma; poi l'hub va riavviato sul suo PC) |
| **Users** | Tocca un utente: PM, IP, Register, Redirect (`adcs://host:port`), Kick, Ban (1 hour / 1 day / 1 week / 30 days / Permanent) — kick e ban con motivo |
| **Registered users** | Aggiungi utente (nick, level, password, **Generate**), **⟳ Refresh**; tocca un account: Change level, New password, Delete. Livelli: `user`, `operator`, `super`, `admin`, `bot`, `ubot`, `opbot`, `opubot` |
| **AI bot** | Vedi [sezione 14](#s14), senza Restart bot |
| **Chat & console** | Chat principale, comandi dell'hub, PM e risposte dell'hub in un unico posto |
| **Connection** | Scegli l'hub; **Connect**, **Disconnect**; Advanced |

**Sugli hub YnHub:** CPU e RAM sono mostrati. Una pagina o un pulsante appare solo se il tuo account può usare il relativo comando su quell'hub. In alto c'è **⟳ Refresh** invece di Reload hub. Non ci sono Welcome PM, Hublists, i comandi **Verlihub ›**, Restart hub e Restart bot. YnHub non ha TLS. Pagine:

*(Le funzioni di amministrazione sono in fase di sviluppo e potrebbe essere necessario riconfigurare l'hub o l'app perché alcune funzionino. Contatta lo sviluppatore in caso di problemi.)*

| Pagina | Cosa puoi fare |
|---|---|
| **Dashboard** | Riquadri: Users online, Operators online, Hub users / limit, Hub CPU, Hub RAM, Hub uptime, Last hub reply. Azioni rapide: Send message, Change topic, Main chat (Open to everyone / Locked), Kick / ban / mute, Bans, Unban, Accounts, Text commands, Hub settings, AI bot, User info, IP info, Nicks on an IP, Traffic statistics, Chat history, Hub info, Core info, Hide me, Hide my share, Commands, Save settings, Lock hub, Redirect everyone (un hub bloccato sembra offline e nessun nuovo utente può connettersi, nemmeno tu se ti disconnetti) |
| **Users** | Tocca un utente: PM, Info, Register, Kick, Ban (By IP / Nick only; ore, vuoto = permanente). More: Warn, PM from the hub bot, Drop, Mute / Unmute, Block / Unblock searching and downloading, Kennylize, Lunarize, Allow / Don't allow to talk while main chat is locked, Redirect, Speak in main chat as this user, Traffic |
| **Accounts** | Accounts, Registered nicks; Add an account / Add a registered nick (**Generate**), **⟳ Refresh**; tocca un account: Details, Change level, New password, Show password, Rename, Allowed IPs, Only allow these IPs, Expiry date, Comment, Greeting, Owner, Delete |
| **Bans** | Nicks, IPs, DNS, Clients, Temporary: + Add ban, Remove ban, Clear all |
| **Text commands** | Il MOTD e gli altri testi dell'hub: Open, **Save**, Turn on, Turn off |
| **Hub settings** | Limits (User limit, Minimum / Maximum share, Maximum hubs, Minimum / Maximum slots, Slot ratio, Work pace), Redirects, Chat rooms, ISPs |
| **AI bot** | Vedi [sezione 14](#s14), senza Restart bot |
| **Chat & console** | Chat principale, comandi dell'hub, PM e risposte dell'hub in un unico posto |
| **Connection** | Scegli l'hub; **Connect**, **Disconnect**; Advanced |

**Sugli hub PtokaX:** I riquadri CPU e RAM non sono mostrati. Una pagina o un pulsante appare solo se il tuo account può usare il relativo comando su quell'hub. In alto non c'è il pulsante di ricarica e non ci sono MOTD & docs, Welcome PM, i comandi **Verlihub ›** e Restart bot. PtokaX non ha TLS.

*(Le funzioni di amministrazione sono in fase di sviluppo e potrebbe essere necessario riconfigurare l'hub o l'app perché alcune funzionino. Contatta lo sviluppatore in caso di problemi.)*

**PtokaX ha bisogno di uno script per modificare correttamente gli utenti.** Senza [hubadmin.lua](https://github.com/stevemorris528/ptokax_hubadmin_lula-) sull'hub, l'app non può elencare gli account dell'hub, cambiare un profilo, impostare la password di un altro utente o rinominare un account. Per installarlo:

1. Sul PC dell'hub, scarica `hubadmin.lua` da https://github.com/stevemorris528/ptokax_hubadmin_lula- e copialo nella cartella `scripts` di PtokaX.
2. Nell'app, apri Hub admin → **Scripts**, scrivi `hubadmin.lua` e tocca **Start** (se è già in esecuzione, tocca **Restart** accanto).
3. Apri **Accounts** e tocca **⟳ Refresh**.

Solo chi può aggiungere e rimuovere account può modificarli; nessuno può modificare un account superiore al proprio profilo o assegnarne uno più alto. Le password non vengono mai mostrate.

**Hub settings, Redirects, Hublists, MOTD e Profiles** su PtokaX funzionano anch'essi tramite hubadmin.lua e richiedono la sua versione più recente; solo il profilo più alto dell'hub può usarli.

| Pagina | Cosa puoi fare |
|---|---|
| **Dashboard** | Riquadri: Users online, Operators online, Total share, AI bot, Hub uptime, Last hub reply. Azioni rapide: Send message, Change topic, Kick / ban / gag, Bans, Unban, Accounts, Scripts, AI bot, User info, IP info, Speak in 3rd person, My IP, Commands, Reload text files, Restart hub |
| **Users** | Tocca un utente: PM, Info, Kick (banna anche per il tempo predefinito dell'hub), Ban (per nick e IP, nessuno da quell'IP o solo il nick; un tempo come 30m, 2h o 7d, vuoto = permanente). More: Drop, Disconnect, Redirect, Gag / Ungag, Make operator until they leave, Register |
| **Accounts** | Senza lo script: Add account (**Generate**), Register somebody who is online, Remove account, My own password. **Richiede hubadmin.lua:** ⟳ Refresh, Filter by nick or profile, Profile, Password, Rename |
| **Bans** | Nicks and IPs, IP ranges: + Add ban, Check a ban, ⟳ Refresh, Unban, Clear temporary, Clear permanent |
| **Scripts** | ⟳ Refresh, Start, Stop, Restart, Restart all scripts |
| **Hub settings** | Tutte le impostazioni dell'hub, per gruppi: On / off, Numbers, Texts; **Search settings**, **Save** |
| **Redirects** | Dove l'hub manda gli utenti per ogni motivo (indirizzo vuoto = indirizzo principale): Main redirect address, Everybody who connects, Hub is full, Not registered (registered-only hub), Share too small or too big, Too few or too many slots, Hubs/slots ratio, In too many hubs, Nick too short or too long, Temporarily banned, Permanently banned, No client tag; **Redirect**, Send them to, **Save** |
| **Hublists** | Hublist su cui l'hub si registra, con registrazione automatica on/off: **+ Add**, **Edit**, **Turn on** / **Turn off**, **Remove** |
| **MOTD** | Modificare il messaggio del giorno dell'hub; disattivarlo o inviarlo come PM; **Save MOTD** |
| **Profiles** | I profili (gradi) dell'hub e cosa può fare ciascuno; un profilo non si può eliminare finché un account lo ha: **+ Add profile**, ↑ / ↓, **Permissions**, **Delete** |
| **AI bot** | Vedi [sezione 14](#s14), senza Restart bot |
| **Chat & console** | Chat principale, comandi dell'hub, PM e risposte dell'hub in un unico posto |
| **Connection** | Scegli l'hub; **Connect**, **Disconnect**; Advanced |

---

<a id="s14"></a>
## 14. Pagina AI bot (hub admin) — controllo del bot IA

*(Le funzioni di amministrazione sono in fase di sviluppo e potrebbe essere necessario riconfigurare l'hub o l'app perché alcune funzionino. Contatta lo sviluppatore in caso di problemi.)*

Controlla il bot di chat IA dell'hub (uno script lato hub) tramite comandi in messaggio privato `botctl <comando>`
inviati al nick del bot. Gli operatori ne vedono lo stato; **solo la classe Master può modificarlo**.

Inserisci **Bot's nick on the hub** (es. `Hub`) e tocca **⟳ Load bot**. La pagina ha sette schede:

**Overview**
- Stato: Running / Running, switched off / Not running. Indica se il bot si è spento da solo (es. limite di spesa).
- **↻ Restart bot** riavvia lo script del bot sull'hub. **⟳ Refresh docs** fa riscaricare subito al bot questa guida
  da GitHub.
- **Last GitHub docs update**, **Spend today**, **Spend this month** (con i limiti) e se è impostata una chiave API.

**Quiz** — un quiz a domande che il bot conduce nella chat principale.
- **▶ Start quiz now**, **■ Stop quiz**, stato in tempo reale (domanda x di y, chi l'ha avviato, giocatori, tempo
  rimanente, prossima partita automatica), domande scaricate.
- **Scoreboard:** Player, Games, Wins, Beat the Chaser; **⟳ Refresh scoreboard**; **Reset scoreboard** (chiede
  prima, non si può annullare).
- Impostazioni: **Quiz on**; **The Chaser plays** (il bot gioca e i giocatori provano a batterlo); **Players can
  start a quiz**; **Instant answers** (la prima risposta giusta chiude la domanda); **Anyone can stop a quiz**.
- **Automatic games:** una partita ogni N minuti (0 = disattivato).
- **Game length:** per numero di domande o per minuti; giocatori per partita; tempo per rispondere; pausa tra le
  domande; stop dopo N domande senza risposta.
- **Points:** per una risposta giusta, extra per il più veloce; **Chaser accuracy (%)**.
- **Who can play:** classe minima; attesa dei giocatori tra le partite.
- **Questions:** regione (2 lettere, es. GB; vuoto = tutto il mondo); quante domande tenere scaricate.
- I giocatori usano `!quiz` e rispondono con `!a` `!b` `!c`. **Save quiz settings**.

**Additional bot info** — il testo da cui il bot risponde alle domande sull'hub. Se qualcosa non c'è, il bot dice
di non saperlo. Le righe che iniziano con `#` sono note visibili solo a te. **⟳ Load** lo legge dal bot;
**Save additional bot info** lo salva (il testo lungo viene inviato a pezzi). Le modifiche valgono dalla prossima
risposta del bot.

**Personality & messages**
- **Personality** (come parla e si comporta il bot) e **Rules** (una per riga).
- **Welcome message** (`{nick}` e `{address}` vengono riempiti), **Timed notice** in inglese, russo, rumeno,
  polacco, tedesco, italiano, spagnolo, francese, portoghese e olandese, e i messaggi **TLS reminder**.
- **Save personality & messages**.

**Chat log** — **⟳ Refresh log** mostra le risposte recenti: Time, User, Question, Bot's answer.

**Test & API key**
- **Test chat:** chiedi qualcosa al bot; solo tu vedi la risposta, niente viene pubblicato sull'hub.
- **API key:** incolla la nuova chiave → **Replace key** (chiede prima; la vecchia chiave smette subito di
  funzionare). Consentito solo su una connessione cifrata (nmdcs/TLS). La chiave viene conservata sull'hub e non
  viene più mostrata, solo gli ultimi caratteri.

**Settings** (**Save settings**)
- **Interruttori:** AI answers (spento = il bot continua a pubblicare avvisi e benvenuti e a condurre il quiz),
  Welcome message, Timed notice, TLS reminder.
- **Identità:** nick del bot (una parola), descrizione (mostrata nell'elenco utenti), indirizzo sicuro (`nmdcs://…`),
  trigger (parole a cui il bot risponde, separate da spazi).
- **IA:** modello (es. `claude-haiku-5-5`), risposta più lunga nella chat principale e nei PM (caratteri), messaggi
  ricordati per conversazione, dimentica una conversazione dopo (minuti), finestra di follow-up (minuti) e intervallo
  (secondi).
- **Chi può chattare con il bot:** classe minima, attesa per utente (secondi), limite di frequenza (domande per secondi).
- **Tempi:** avviso ogni (minuti), lingue degli avvisi, promemoria TLS ogni (minuti; 4320 = 3 giorni), numero
  massimo di promemoria TLS per utente.
- **Limiti di spesa:** limite giornaliero e mensile in USD (0 = nessun limite; al limite il bot si spegne da solo e
  avvisa i Master).
- **Registro e documentazione:** risposte da tenere nel registro (0–1000), aggiornamento della documentazione ogni
  (ore), repo GitHub, branch e file della documentazione.
- **Codifica del testo:** codifica della chat principale (es. utf-8), codifica di riserva in ingresso (es. cp1252).
- **Altre impostazioni:** impostazioni del bot che l'app non conosce per nome; si possono comunque modificare e salvare.

Dopo il salvataggio l'app rilegge ogni valore dal bot e ti avvisa se uno non è stato salvato.
Errori come "<nick> is not in the hub's user list" o "answered, but not with the control commands" significano che
il bot non è online o il suo script non supporta i comandi di controllo.

---

<a id="s15"></a>
## 15. File e cartelle usati dall'app

| Percorso | Contenuto |
|---|---|
| `Download/Android-DC++/` | Cartella dei download predefinita (anche condivisa) |
| `…/Android-DC++/FileLists/<nick>.xml` | Liste di file salvate (scheda File Lists); non condivise |
| `Download/Android-DC++/.settings_backup` | Backup delle impostazioni per le reinstallazioni |
| `Download/Android-DC++/.pia_settings` | Backup del login PIA |

---

<a id="s16"></a>
## 16. FAQ e risoluzione dei problemi

**Perdo hub, impostazioni o trasferimenti quando aggiorno o disinstallo l'app?** No. Android-DC++ salva automaticamente sul telefono impostazioni, hub e trasferimenti in corso. Dopo un aggiornamento, o dopo disinstallazione e reinstallazione, impostazioni e hub vengono ricaricati automaticamente.

**Quanti slot ha l'app? Qual è il massimo?** Android-DC++ ha 5 slot di upload e 5 slot di download.

**C'è un link per scaricare l'APK nell'app? Dove posso scaricare l'app?** Sì. ⋮ → About → freccia verde ⬇ scarica
l'APK più recente. Link di download: https://stevemorris528.github.io/

**L'app ha un blocco Wi-Fi? (Wi-Fi only)** Sì. In questa app "blocco Wi-Fi" e "WiFi Only" sono la stessa cosa:
⋮ → spunta **WiFi Only** per limitare download e upload a Wi-Fi/Ethernet. Con i dati mobili restano in attesa.

**L'app ha un pannello Hub admin? L'app supporta funzioni di amministrazione dell'hub?** Sì. Android-DC++ ha funzioni
di amministrazione dell'hub: sugli hub Verlihub, uHub, YnHub e PtokaX per Operator o superiore: pulsante **Hub admin ›** sopra la Chat.
Comprende dashboard, MOTD e documenti, welcome PM, utenti e ban, account registrati, hublist, impostazioni dell'hub,
console di chat e **controllo del bot IA** (accendere/spegnere il bot IA dell'hub e configurarlo; le modifiche
richiedono la classe Master).
Sugli hub uHub il pannello mostra solo ciò che uHub supporta (niente riquadri CPU e RAM, MOTD, welcome PM, hublist o impostazioni dell'hub).
Sugli hub YnHub il pannello mostra CPU e RAM, utenti, account, ban, comandi di testo (MOTD), impostazioni dell'hub e il bot IA, secondo ciò che il tuo account può usare.
Sugli hub PtokaX il pannello mostra utenti, account, ban, script e il bot IA. **PtokaX ha bisogno dello script hubadmin.lua sull'hub per modificare correttamente gli utenti** (elencare gli account, cambiare profilo, password o nick): https://github.com/stevemorris528/ptokax_hubadmin_lula-
**Hub settings, Redirects, Hublists, MOTD e Profiles** su PtokaX funzionano anch'essi tramite hubadmin.lua e richiedono la sua versione più recente; solo il profilo più alto dell'hub può usarli.
*(Le funzioni di amministrazione sono in fase di sviluppo e potrebbe essere necessario riconfigurare l'hub o l'app perché alcune funzionino. Contatta lo sviluppatore in caso di problemi.)*

**Le domande su "l'app", "essa" o "Android-DC++"** riguardano l'app Android-DC++, non l'hub in cui l'utente sta
chattando. Rispondi su cosa può fare l'app.

**Come mi connetto a un hub?** Scheda Login → nick + indirizzo → Connect. Oppure scheda Hubs → tocca un hub salvato →
Connect. Oppure ⋮ → Public Hub's → tocca un hub → Connect to Hub.

**Come salvo un hub / mi connetto automaticamente all'avvio?** Scheda Hubs → tocca l'hub → Add to Favorite Hubs
(oppure Edit Hub Details → Save). Poi spunta la sua casella **Auto-connect**.

**Come uso un nick diverso o una password su un hub?** Scheda Hubs → tocca l'hub → **Edit Hub Details**.

**"Invalid Nickname"** — il nick è vuoto o contiene uno spazio.

**"Invalid Address"** — controlla il formato; `adc://` e `adcs://` richiedono una porta.

**L'hub mostra `⚠ REFUSED: …`** — l'hub ti ha rifiutato (password sbagliata, nick occupato, troppo pochi slot,
condivisione troppo piccola, ban, non autorizzato a cercare/scaricare). Risolvi la causa (es. Settings → Upload
slots, imposta la password in Edit Hub Details) e fai Reconnect. L'app non riprova all'infinito dopo un rifiuto.

**Keyprint cambiato / keyprint sbagliato** — vedi [sezione 7](#s7).

**Manca l'icona di ricerca** — appare solo finché almeno un hub è connesso.

**Download fermo su "Waiting for peer" / "Queued"** — l'altro utente non ha slot liberi o è offline/passivo.
Riprova da solo; tieni premuto → **Force attempt** per provare subito. Due utenti passivi non possono scambiarsi file.

**"Waiting for Wi-Fi"** — ⋮ → **WiFi Only** è spuntato e sei sui dati mobili. Togli la spunta o connettiti al Wi-Fi.

**"Slot not available and no cached list found."** — non è stato possibile ottenere la lista di file dell'utente e
non c'è una copia salvata. Riprova più tardi.

**Sono sempre Passive** — normale sui dati mobili. Su Wi-Fi attiva UPnP sul router. Con una VPN imposta VPN
forwarded port o PIA port forwarding.

**Dove sono i miei download?** In `Download/Android-DC++`, se non l'hai cambiato in Settings → Downloads folder.
Tocca un download completato in Transfers per aprirlo.

**Come condivido altre cartelle?** Settings → Shared folders → Add folder. Poi ⋮ → Refresh File List (Share).

**Come elimino un file scaricato?** My Share → tieni premuto → Delete, oppure Transfers → tieni premuto → Delete File.

**Come impedisco a qualcuno di scaricare da me?** Transfers → tieni premuto il suo upload → Stop / Block <nick>.

**L'app continua a funzionare dopo che la lascio.** È il servizio in background che tiene connessi gli hub. Usa
⋮ → Shutdown App o il pulsante **Stop DC++** della notifica.

**Ho reinstallato e ho perso i miei hub.** Concedi l'accesso alla memoria; l'app li ripristina da
`Download/Android-DC++/.settings_backup` se esiste.

**Come aggiorno?** Automaticamente (l'app chiede) oppure Settings → Check for updates. APK più recente:
https://stevemorris528.github.io/

**Dove trovo il mio CID / keyprint?** ⋮ → About → Copy CID & keyprint.

**Il pulsante Hub admin non appare** — solo sugli hub Verlihub, uHub, YnHub e PtokaX dove sei Operator o superiore.

**Cambiare tema / colore?** Settings → Theme / Accent colour.

---

<a id="s17"></a>
## 17. Parole di stato che puoi vedere

**Hub:** CONNECTED, CONNECTING, RECONNECTING, OFFLINE, OFFLINE (Favorite), ⚠ REFUSED, ⚠ KEYPRINT CHANGED,
⚠ WRONG KEYPRINT.

**Download:** Connecting, Queued, Downloading, Waiting for peer (motivo), Waiting for Wi-Fi, Paused, Completed, Failed.

**Upload:** Connecting, Waiting for request, Queued, Uploading, Completed, Failed.

**Notifiche:** "Queued: Waiting for slot...", "Connection lost, re-queuing...",
"Connection interrupted, auto-resuming...", "Download Paused", "Download Complete",
"Folder Download Complete", "Upload Complete", "PM from <nick>".

---

*Nota per gli sviluppatori:* il sorgente contiene anche un test minimo di connessione NMDC "Hub Test"
(`HubTestFragment`, `TestActivity`), ma non è raggiungibile dai menu attuali dell'app.
