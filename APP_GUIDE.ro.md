# Android DC++ (2026) — Funcțiile aplicației și ghid de utilizare

Limbi: [English](APP_GUIDE.md) · **Română** · [Polski](APP_GUIDE.pl.md) · [Русский](APP_GUIDE.ru.md) · [Deutsch](APP_GUIDE.de.md) ·
[Italiano](APP_GUIDE.it.md) · [Español](APP_GUIDE.es.md) · [Français](APP_GUIDE.fr.md) · [Português](APP_GUIDE.pt.md) · [Nederlands](APP_GUIDE.nl.md) · [Magyar](APP_GUIDE.hu.md)

**Instalarea aplicației:** vezi [12.1 Instalarea APK-ului](#apk) (cum treci de Google Play Protect).

Numele butoanelor, filelor și meniurilor sunt lăsate în engleză, așa cum apar în aplicație.

Ghid pentru utilizatori, scris din codul sursă al aplicației, versiunea **2.1.0** (afișată în About ca `2.1.0.<build>`).

- **Ce este:** un client Direct Connect (DC++) pentru Android. Te conectezi la huburi, discuți, vezi ceilalți
  utilizatori, răsfoiești fișierele lor partajate, descarci și încarci și trimiți mesaje private.
- **Bazat pe:** proiectul open-source original AnDCpp (Anish Shankar, Lakshminarayanan Srinivasan,
  Madhavan Malolan). Dezvoltare ulterioară de stevemorris528 (PuffingMad).
- **Licență:** GNU GPL v3.0.
- **Acasă:** https://stevemorris528.github.io/
- **Salvare automată:** setările, huburile și transferurile în curs sunt salvate automat pe telefon. După actualizarea aplicației sau dezinstalare și reinstalare, setările și huburile sunt reîncărcate automat. Vezi [secțiunea 12](#s12).
- **Necesită:** Android 4.1 sau mai nou. Transferurile criptate între utilizatori necesită Android 5 sau mai nou.

---

## Cuprins

1. [Pornire rapidă](#s1)
2. [Aspectul ecranului: file și meniul ⋮](#s2)
3. [Filele, una câte una](#s3)
4. [Meniul ⋮](#s4)
5. [Ecranul Settings](#s5)
6. [Adrese de hub și protocoale](#s6)
7. [Huburi securizate și keyprint-uri](#s7)
8. [Descărcări](#s8)
9. [Încărcări și partajarea ta](#s9)
10. [Mod activ și pasiv, VPN și PIA](#s10)
11. [Rulare în fundal, notificări și oprire](#s11)
12. [Backup, reinstalare și actualizări](#s12)
13. [Panoul Hub admin (operatori)](#s13)
14. [Pagina AI bot (hub admin) — controlul botului AI](#s14)
15. [Fișiere și foldere folosite de aplicație](#s15)
16. [Întrebări frecvente și depanare](#s16)
17. [Cuvinte de stare pe care le poți vedea](#s17)

---

<a id="s1"></a>
## 1. Pornire rapidă

1. Deschide aplicația. Permite **accesul la stocare** (necesar pentru descărcări și pentru restaurarea setărilor) și
   permite-i să **ignore optimizarea bateriei** (păstrează conexiunile la huburi active în fundal).
2. Mergi la fila **Login**. Introdu un **Nickname** (fără spații) și o **Hub Address**, de ex. `hub.example.com:411`
   sau `adcs://hub.example.com:2780`.
3. Apasă **Connect**. Apare caseta "Connecting..."; când hubul e conectat, butonul arată scurt **Connected** și se
   deschide **Chat**-ul hubului.
4. Folosește **Users** ca să vezi cine e online, apasă pe un utilizator → **Get file list** ca să-i răsfoiești
   fișierele, ține apăsat pe un fișier → **Download**.
5. Urmărește progresul în **Transfers**. Fișierele terminate sunt în `Download/Android-DC++` (se poate schimba în Settings).
6. Pentru a găsi huburi: meniul ⋮ → **Public Hub's**. Pentru a căuta fișiere pe toate huburile conectate:
   **pictograma 🔍** din bara de sus (apare cât timp cel puțin un hub e conectat).
7. Pentru a închide complet aplicația: meniul ⋮ → **Shutdown App** (butonul Înapoi nu oprește conexiunea din fundal).

La prima pornire se adaugă un hub salvat implicit (`nmdcs://bigbuds.servebeer.com:1069`).

---

<a id="s2"></a>
## 2. Aspectul ecranului: file și meniul ⋮

Bara de sus arată titlul aplicației, **pictograma de căutare** (doar cât timp un hub e conectat), **plicul PM ✉**
(doar cât timp e deschis un chat privat, cu o insignă care numără PM-urile necitite; vezi [3.12](#s3-12))
și **meniul ⋮**. Dedesubt e un rând de **file**; glisează stânga/dreapta sau apasă pe numele unei file.

Filele, în ordine (unele apar doar când e nevoie):

| Filă | Când apare | La ce folosește |
|---|---|---|
| **Welcome** | Mereu | Rezumatul stării și butoane rapide |
| **Login** | Mereu | Introduci nick + adresa hubului, te conectezi |
| **Hubs** | Mereu | Huburile salvate și conectate, opțiuni pe hub |
| **Chat** | Când un hub e conectat/se conectează | Chatul principal al hubului |
| **Users** | Când un hub e conectat/se conectează | Utilizatorii online pe acel hub |
| **Search Results** | După o căutare | Rezultate de pe toate huburile conectate |
| **Transfers** | Mereu | Descărcări și încărcări cu viteză și progres |
| **Network Stats** | Mereu | Totaluri descărcate/încărcate, modul conexiunii |
| **File Lists** | Mereu | Listele de fișiere salvate ale utilizatorilor (răsfoire offline) |
| **My Share** | Mereu | Răsfoiești / ștergi fișierele pe care le partajezi |
| **<nick>'s FileList** / **<nick> (Offline)** | Când deschizi o listă de fișiere | Răsfoiești fișierele unui utilizator; fiecare folder se deschide ca pagină nouă |
| **PM: <nick>** | Când e deschis un chat privat | Mesaje private (o pagină pentru fiecare persoană) |

**Butonul Înapoi:** mută o filă spre stânga. Pe prima filă, apasă Înapoi de două ori ca să ieși din ecran
("Please press back again to exit"). Ieșirea din ecran **nu** deconectează huburile; folosește **Shutdown App**.

---

<a id="s3"></a>
## 3. Filele, una câte una

### 3.1 Welcome
Arată una dintre:
- "Connected to <hub>" / "Connected to N hubs" cu butoanele **Open <hub>/Open Hubs** și **Connect to another Hub**.
- "You have N saved hubs." cu **View Saved Hubs** și **Connect to new Hub**.
- "No hubs added yet." cu **Add and Connect to a Hub**.

Butoanele duc la fila Hubs sau la fila Login.

### 3.2 Login
Câmpuri:
- **Nickname** — nu poate fi gol și nu poate conține spații.
- **Hub Address (IP:Port)** — orice formă din [secțiunea 6](#s6).
- **Description** (opțional) — apare lângă nick-ul tău. Folosită pe fiecare hub care nu are o descriere proprie
  (setează una pe hub în Hubs → Edit Hub Details).
- Caseta **Active Mode (Requires Open Port)** — permite modul activ; aplicația tot detectează singură dacă poate fi
  cu adevărat activă și trece pe pasiv dacă nu ([secțiunea 10](#s10)).
- **Download Folder** — arată unde se salvează fișierele (se schimbă în Settings).
- Butonul **Connect**.

Nickul și adresa introduse sunt memorate. Te poți conecta la mai multe huburi deodată: introdu altă adresă și apasă
din nou Connect. Erori: "Invalid Nickname", "Invalid Address", "Please connect to the internet!".

### 3.3 Hubs
Listează fiecare hub **salvat** și fiecare hub **conectat**, sortate A–Z după adresă.

Fiecare rând arată:
- Numele hubului (sau adresa) cu un **✓** verde dacă e hub salvat/favorit.
- Adresa, protocolul (🔒 pentru securizat) și starea: `CONNECTED`, `CONNECTING`, `RECONNECTING`, `OFFLINE`,
  `⚠ REFUSED: <motiv>`, `⚠ KEYPRINT CHANGED`, `⚠ WRONG KEYPRINT`.
- `Users: N | Tag: <tagul clientului tău>` cât timp e conectat, sau `Protocol: …` cât timp e offline.
- Caseta **Auto-connect** (doar huburi salvate) — bifeaz-o ca hubul să se conecteze automat la pornirea aplicației.
  Huburile salvate noi pornesc nebifate.
- Butonul **Open** (cât timp e conectat/se conectează) — deschide Chat-ul acelui hub.

**Apasă sau ține apăsat pe un hub** pentru meniul de opțiuni:

| Opțiune | Apare când | Ce face |
|---|---|---|
| Keyprint warning… | Hubul securizat a avut o problemă de keyprint | Arată din nou avertismentul cu Trust new / Cancel |
| Connect | Nu e conectat | Se conectează cu nickul salvat pentru acest hub, altfel cu nickul din Login |
| Reconnect | Conectat / se conectează | Închide și redeschide conexiunea |
| Disconnect Hub | Conectat / se conectează | Părăsește hubul; rămâne în listă |
| Delete Hub | Mereu | Deconectează și îl șterge din huburile salvate |
| Add to Favorite Hubs | Încă nesalvat | Salvează hubul |
| Edit Hub Details | Mereu | Editezi **adresa**, **nickul pentru acest hub**, **parola hubului** (nickuri înregistrate), **descrierea** (afișată lângă nickul tău) și **conexiunea** (conexiunea ta la internet, de ex. Cable, DSL, 100; afișată pe hub după tagul tău; dacă hubul e conectat, schimbarea se trimite imediat). Fiecare câmp are o etichetă deasupra: Hub address, Nick, Password, Description, Connection. Save salvează și hubul. |
| Hub details | Mereu | Adresă, protocol, nume, stare, software-ul hubului, keyprint-uri. Buton **Copy**. |

Dacă nu e setat niciun nick pentru un hub (aici sau în Login), Connect deschide mai întâi Edit Hub Details.

### 3.4 Chat (chatul principal al hubului)
- Arată chatul principal al hubului ales (cu mai multe huburi conectate, rămâne pe hubul ales).
- Scrie în **Type a message...** și apasă **Send** (sau Send/Enter de pe tastatură). `/me` funcționează pe huburile ADC.
- Un buton **Hub admin ›** apare deasupra chatului **doar pe huburile Verlihub, uHub, YnHub și PtokaX unde ești Operator sau mai sus**
  ([secțiunea 13](#s13)).

### 3.5 Users
Antet "Connected Users: N". Fiecare rând: nick (operatorii sunt marcați), mărimea partajării, email, descriere
(comentariu) și tag, urmat de conexiunea lui.

**Apasă sau ține apăsat pe un utilizator** pentru meniu:
1. **Get file list** — descarcă și deschide lista lui de fișiere (folosește o copie salvată dacă nu reușește).
2. **Send private message** — deschide o filă PM.
3. **Hub commands** — doar dacă hubul a trimis comenzi de clic dreapta (și comenzile add-on-ului Verlihub pentru
   rangul tău). Submeniurile sunt marcate cu `›`; comenzile care cer date le cer pe rând (**Next** / **Send**).
4. **Copy** → Nick, Comment, Ip, Share, Tag, Email sau **All**.

### 3.6 Căutare (🔍 din bara de sus) și Search Results
- Apasă 🔍, scrie, trimite. Căutarea merge la **toate huburile conectate**. ("Connect to a hub to search" dacă nu e niciunul.)
- Se deschide fila **Search Results (N)**: fiecare rând e `nick: numefișier` cu mărimea; folderele apar ca `[Folder] nume`.
- **Apasă pe un fișier** → dialog de confirmare (mărime, de la, unde) → **Download**. Dacă ai deja fișierul complet,
  se deschide.
- **Apasă pe un folder din rezultate** → deschide lista de fișiere a acelui utilizator ca să descarci folderul de acolo.
- Butonul **Clear** golește rezultatele.

### 3.7 Lista de fișiere (fișierele unui utilizator)
Se deschide ca **<nick>'s FileList** (utilizator online) sau **<nick> (Offline)** (copie salvată, utilizator offline).
- **Apasă pe un folder** → se deschide ca pagină nouă în dreapta (glisează înapoi ca să urci).
- **Apasă pe un fișier** → confirmare de descărcare (sau îl deschide dacă îl ai deja complet).
- **Ține apăsat pe un fișier** → dialogul "Download File": **Download** (în folderul de descărcări),
  **Download to...** (alegi un folder), **Cancel**.
- **Ține apăsat pe un folder** → "Download Folder": descarcă tot folderul cu tot ce e în el
  (**Download** / **Download to...** / **Cancel**).
- Pictogramele fișierelor arată tipul (video, muzică, imagine, documente, pdf, exe, iso, web, text, arhive).

**Selectorul de folder Download to...:** alegi stocarea (Internal storage / SD card / USB), deschizi foldere,
`.. (up)`, **New folder**, apoi **Download here**.

### 3.8 File Lists (liste salvate)
- Fiecare listă de fișiere deschisă e salvată aici, A–Z, cu mărimea ei. Lista ta apare ca "My File List".
- **Apasă** ca s-o răsfoiești (merge offline; pentru descărcare, utilizatorul trebuie să fie online pe un hub conectat).
- **Ține apăsat** → **Delete Saved List**.

### 3.9 My Share
Răsfoiești ce partajezi: folderul de descărcări plus folderele partajate în plus (`[nume] shared folder`).
Folderele arată mărimea și numărul de fișiere.
- **Apasă pe un folder** ca să-l deschizi, `.. (up)` ca să revii.
- **Ține apăsat pe un fișier/folder** → **Delete** (îl șterge de pe telefon; descărcările care salvau în el sunt
  scoase din Transfers și partajarea ta se actualizează).
- **Ține apăsat pe un folder partajat în plus** → **Stop sharing** (fișierele nu se șterg).

### 3.10 Transfers
Sus: **⬇ viteza de descărcare** totală, **⬆ viteza de încărcare**, `DL: sesiune (total)`, `UL: sesiune (total)`,
**Mode: Active/Passive (…)** și un rezumat `Active | Queued | Total | Done | Failed`. **Clear Finished** scoate
elementele terminate.

**Lista de descărcări** (cele mai rapide primele). Fiecare rând: numele fișierului (sau "(Folder)"),
`From: nick | stare | % (gata / mărime)`, viteza și timpul rămas. **Apasă pe o descărcare terminată** ca să deschizi
fișierul. **Ține apăsat** pentru opțiuni:

| Opțiune | Ce face |
|---|---|
| Pause | Pune pe pauză descărcarea |
| Resume | Reia o descărcare pusă pe pauză/eșuată (continuă de unde s-a oprit) |
| Force attempt | Reîncearcă acum o descărcare care așteaptă, în loc să aștepte întârzierea |
| Open File | Deschide un fișier terminat |
| Open hub (<hub>) | Deschide chatul hubului prin care merge descărcarea |
| Remove Download | O scoate din listă (fișierul rămâne) |
| Delete File | O scoate și șterge fișierul/fișierele (cere confirmare) |

**Lista de încărcări** ("No uploads running" când e goală). Fiecare rând: fișier, `To: nick | stare | progres`,
viteză, timp rămas. **Ține apăsat** pe o încărcare: **Stop Upload**, **Stop All Uploads to <nick>**,
**Block <nick> (until app restart)** / **Unblock**, **Stop All Uploads**, **Open hub**.

### 3.11 Network Stats
- **Connection:** modul actual, de ex. `Active (UPnP, 1.2.3.4)` sau `Passive (motiv)`.
- **All Time** și **This Session:** totaluri DL și UL (totalurile all-time se păstrează după reporniri).
- **Uploads / Downloads (This Session):** terminate, eșuate, active, în coadă, pe pauză, eșecuri de handshake,
  erori de conexiune.

<a id="s3-12"></a>
### 3.12 PM: <nick> (chat privat)
- O pagină pentru fiecare persoană; glisezi între ele. Arată hubul de care aparține.
- **Send**, **Get File List** (fișierele acelui utilizator), **Close** (închide fila; mesajele se păstrează dacă o redeschizi).
- PM-urile primite adaugă o filă discret, fără să schimbe ecranul. Când aplicația e în fundal primești notificarea
  "PM from <nick>"; apas-o ca să deschizi chatul.

**Plicul PM ✉ (bara de sus).** Apare cât timp cel puțin un PM e deschis. Insigna de pe el e numărul total de PM-uri
necitite (99+ peste 99). Apasă-l pentru lista PM:
- Insigna numără fiecare PM nou, și într-un PM deja deschis pe ecran, și se actualizează în timp ce scrii fără
  să închidă tastatura.
- Fiecare PM și cameră de chat deschisă, cele mai noi primele, cu ultimul mesaj ca previzualizare și propriul număr
  de necitite.
- Persoanele apar cu inițialele; **camerele de chat** apar cu o pictogramă de grup și câți membri au scris acolo.
  Într-o cameră previzualizarea arată cine a scris (`nick: mesaj`), iar ultimul tău mesaj apare ca `You: …`.
- Apasă pe un rând ca să sari la acel PM. **×** pe un rând închide acel PM.
- **⊘** (roșu) pe un rând **blochează PM-urile de la acel utilizator pe acel hub** — de ex. un bot de hub care tot
  trimite același mesaj. PM-ul se închide și apare "PMs from <nick> are blocked.". De atunci PM-urile lui sunt
  ignorate: fără tab, fără rând, fără insignă, fără notificare. Blocarea e salvată și rămâne după repornirea aplicației.
- **Mark all read** șterge toate numerele de necitite. **Close all** închide toate PM-urile.
- Chatul principal al hubului nu apare niciodată în listă. Listele lungi se derulează în interiorul listei.
- Deschiderea unui PM îi șterge numărul de necitite.

---

<a id="s4"></a>
## 4. Meniul ⋮

| Element | Ce face |
|---|---|
| **Public Hub's** | Deschide lista publică de huburi ([4.1](#s4-1)) |
| **Refresh File List (Share)** | Rescanează acum folderele partajate și calculează hash-ul fișierelor noi/modificate |
| **WiFi Only** (bifă), numit și **blocare Wi-Fi** | Aceasta este blocarea Wi-Fi a aplicației. Când e bifată, descărcările **și** încărcările merg doar pe Wi-Fi/Ethernet; pe date mobile așteaptă ("Waiting for Wi-Fi") |
| **Settings** | Deschide ecranul Settings ([secțiunea 5](#s5)) |
| **About** | Versiune și data build-ului, credite, **linkul de descărcare APK** (săgeata verde ⬇: apas-o ca să descarci cel mai nou APK), **CID-ul tău ADC** și **keyprint-ul tău TLS**; butonul **Copy CID & keyprint** |
| **License (GNU GPLv3)** | Arată rezumatul licenței |
| **Shutdown App** | Pune transferurile pe pauză, salvează starea, deconectează toate huburile și închide complet aplicația ("Closing transfers please wait :-)") |

<a id="s4-1"></a>
### 4.1 Public Hubs
- Descarcă o listă publică de huburi (implicit `http://hublist.pwiam.com/hublist.xml.bz2`; și `dchublist.org`).
  Listele comprimate `.bz2` sunt acceptate.
- Alegi **Source**-ul listei, **Add URL**, **Edit URLs** (editezi sau ștergi; ultimul URL nu poate fi șters), **Refresh**.
- Fiecare hub arată nume, descriere, adresă (🔒 pentru securizat și a doua adresă securizată dacă hubul are una),
  utilizatori, total partajat și țara.
- **Apasă pe un hub:** **Connect to Hub**, **Add to Favorite Hubs**, **Copy Address**; dacă hubul are adresă
  securizată și **Connect (Secure)**, **Add Secure to Favorite Hubs**, **Copy Secure Address**.
- Pentru a te conecta de aici trebuie mai întâi un nick în fila Login.

---

<a id="s5"></a>
## 5. Ecranul Settings

| Secțiune | Setare | Note |
|---|---|---|
| Appearance | **Theme** | Light mode / Dark mode (dark e implicit) |
| Appearance | **Accent colour** | Teal (implicit), Blue, Green, Orange, Purple |
| Transfers | **Downloads folder** | Scrii o cale nouă. Implicit `Download/Android-DC++` |
| Transfers | **Shared folders** | Folderul de descărcări e mereu partajat. **Add folder** partajează mai multe foldere (fiecare apare ca folder în partajarea ta); apasă pe unul pentru **Stop sharing**. Fișierelor noi li se calculează hash-ul, ceea ce poate dura |
| Transfers | **Upload slots** | Câte încărcări în același timp. **Maxim 5, minim 3** |
| Transfers | **Download slots** | Câte descărcări în același timp: **5** |
| Connection | **VPN forwarded port** | Dacă VPN-ul tău redirecționează un port către telefon, introdu-l (1024–65535). Cât timp VPN-ul e pornit, aplicația ascultă pe el și devine activă. Unele VPN-uri schimbă portul la fiecare reconectare |
| Connection | **PiA port forwarding** | Off / On. Cu Private Internet Access, aplicația primește automat un port redirecționat |
| Connection | **PiA login** | Numele de utilizator PIA (p1234567) și parola; folosite doar pentru a obține un token PIA de port forwarding, păstrate privat pe telefon, trimise doar la PIA. Verificate imediat după salvare |
| About | **Check for updates** | Arată build-ul instalat; caută pe GitHub un APK mai nou |

---

<a id="s6"></a>
## 6. Adrese de hub și protocoale

| Scrii | Protocol | Note |
|---|---|---|
| `host` sau `host:port` sau `dchub://host:port` | NMDC | DC clasic. Port 411 dacă nu e dat |
| `nmdcs://host:port` | NMDC peste TLS | Legătură criptată cu hubul |
| `adc://host:port` | ADC | Protocol DC mai nou. **Portul e obligatoriu** |
| `adcs://host:port` | ADC peste TLS | Criptat. Opțional `/?kp=SHA256/<base32>` fixează keyprint-ul hubului |

Pe huburile ADC/ADCS aplicația suportă: login (inclusiv nick înregistrat + parolă), lista de utilizatori, chatul
principal și `/me`, PM-uri, căutare și răspuns la căutări, liste de fișiere, descărcări după TTH cu reluare,
încărcări, activ și pasiv, transferuri criptate (ADCS/0.10, TLS 1.2/1.3), extensia BLOM, meniurile de clic dreapta
ale hubului, mesaje de refuz ușor de citit.

Conectarea aceluiași hub prin celălalt protocol (simplu vs securizat) înlocuiește conexiunea veche.

---

<a id="s7"></a>
## 7. Huburi securizate și keyprint-uri

- Prima dată când te conectezi la un hub `nmdcs://` sau `adcs://`, **keyprint**-ul lui (amprenta certificatului)
  e memorat.
- Dacă se schimbă mai târziu, aplicația arată **"Keyprint changed: <hub>"** cu **Trust new** (memorează noul
  keyprint și se reconectează) sau **Cancel** (rămâi deconectat). Ai încredere doar dacă știi că hubul și-a schimbat
  certificatul.
- Dacă adresa conține `?kp=` și keyprint-ul hubului nu se potrivește, primești **"Wrong keyprint"** și aplicația
  refuză să se conecteze. Corectează sau scoate partea `?kp=` din adresă.
- Fila Hubs → hub → **Hub details** arată keyprint-ul acestei conexiuni, pe cel din adresă și pe cel de încredere.
- Identitatea ta: **About** arată **ADC CID**-ul și **TLS keyprint**-ul tău; ambele se păstrează după reinstalare
  prin backupul setărilor.

---

<a id="s8"></a>
## 8. Descărcări

- Pornești dintr-o listă de fișiere (apăsare/ținere apăsată), din Search Results, sau descarci foldere întregi.
- Fișierele merg în folderul de descărcări, dacă nu ai folosit **Download to...**. Dacă numele există, se adaugă
  ` (1)`, ` (2)`.
- Descărcările **se reiau** după întreruperi, reconectări, schimbări de rețea și reporniri ale aplicației (coada se
  salvează și se restaurează pe pauză după Shutdown sau reinstalare).
- Dacă utilizatorul nu are slot liber, descărcarea așteaptă și reîncearcă ("Queued: Waiting for slot..." /
  "Waiting for peer"). Folosește **Force attempt** ca să încerci acum.
- Dacă utilizatorul nu mai are fișierul: "Failed: file not available on <nick>" (nu se reîncearcă până nu apeși Resume).
- Descărcările de foldere arată o singură notificare "Downloading Folder: <nume>" cu `Downloaded x/y files`.
- Cu **WiFi Only** pornit, descărcările pe date mobile așteaptă ("Waiting for Wi-Fi").

---

<a id="s9"></a>
## 9. Încărcări și partajarea ta

- Alții pot descărca ce partajezi: folderul de descărcări plus folderele partajate în plus (Settings → Shared folders).
  Folderul `FileLists` nu e partajat niciodată.
- Partajarea se reconstruiește la fiecare deschidere a aplicației; hash-urile sunt păstrate, deci doar fișierele
  noi/modificate primesc hash. Folosește ⋮ → **Refresh File List (Share)** ca s-o faci acum.
- Gestionezi încărcările din **Transfers** (oprire, oprirea tuturor către un utilizator, blocarea unui utilizator
  până la repornire).
- Cu **WiFi Only** pornit, încărcările se opresc pe date mobile (starea arată "UL paused: Wi-Fi only, on mobile data").

---

<a id="s10"></a>
## 10. Mod activ și pasiv, VPN și PIA

- **Activ** = alți utilizatori se pot conecta la tine (mai rapid, merge și cu utilizatori pasivi). **Pasiv** = poți
  doar să te conectezi tu; doi utilizatori pasivi nu pot face transferuri între ei.
- Aplicația stabilește singură modul (când "Active Mode" din Login e bifat):
  1. Un IP public pe telefon → activ ("public IP").
  2. Pe Wi-Fi în spatele unui router → cere routerului o mapare de port (UPnP / NAT-PMP) → activ ("UPnP").
  3. Altfel pasiv (NAT de operator mobil, UPnP oprit, NAT dublu…).
- Pe VPN: setează **VPN forwarded port**, sau pornește **PiA port forwarding** + **PiA login** pentru Private
  Internet Access.
- Modul se verifică din nou la fiecare schimbare de rețea; huburile se reconectează și primesc noul mod. La pornire,
  conectarea automată așteaptă (max. 30 s) până se știe modul ("Checking connection mode before reconnecting hubs…").
- Modul actual: **Transfers** (Mode: …) și **Network Stats** (Connection).

---

<a id="s11"></a>
## 11. Rulare în fundal, notificări și oprire

- Conexiunile la huburi rulează într-un serviciu în fundal cu o notificare permanentă
  "Android DC++ Client — N active hub connections" și un buton **Stop DC++**.
- Reconectare automată după căderi și schimbări de rețea. Dacă un hub spune să nu mai revii (de ex. prea puține
  sloturi, ban), aplicația **nu** se tot reconectează și arată `⚠ REFUSED: <motiv>`.
- Alte notificări: progres/terminat/pauză la descărcare, încărcare terminată, PM from <nick>, actualizare disponibilă.
- **Shutdown App** (⋮) e modul corect de a opri totul; pune descărcările pe pauză, le salvează și scoate mapările de
  port din router.

---

<a id="s12"></a>
## 12. Backup, reinstalare și actualizări

- **Backup automat pe telefon:** aplicația salvează automat setările, huburile salvate, nickurile, parolele huburilor, porturile, folderul de descărcări, folderele partajate, bifele de auto-connect, identitatea ta ADC și transferurile în curs în `Download/Android-DC++/.settings_backup`. Nu trebuie să faci nimic. După o **actualizare a aplicației** sau după **dezinstalare și reinstalare**, setările și huburile sunt reîncărcate automat după ce dai acces la stocare ("Restored saved hubs and settings") și ecranul repornește. Login-ul PIA are propriul backup (`.pia_settings`). Descărcările neterminate se restaurează și ele. (Parolele din backup sunt amestecate, nu criptate puternic.)
- **Actualizare automată:** la pornire și la fiecare 30 de minute aplicația verifică release-urile GitHub din
  `stevemorris528/Android-DC.2026` pentru un APK mai nou. Dacă găsește unul, te întreabă dacă vrei să-l instalezi
  (dialog în aplicație sau notificare). După instalare, aplicația repornește singură. Verificare manuală:
  Settings → **Check for updates**.

<a id="apk"></a>
### 12.1 Instalarea APK-ului (Android blochează aplicațiile din afara Google Play)

Android-DC++ nu este pe Google Play, așa că Android afișează avertismente la instalare. Este normal pentru orice
aplicație instalată din afara Play. Urmează pașii pe **telefon**.

**1. Descarcă APK-ul**
- Deschide **https://stevemorris528.github.io/** în browserul telefonului (de ex. Chrome).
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

---

<a id="s13"></a>
## 13. Panoul Hub admin (operatori)

*(Funcțiile de administrare sunt în dezvoltare, iar hubul sau aplicația ar putea necesita reconfigurare pentru ca unele funcții să meargă. Contactează dezvoltatorul dacă ai probleme.)*

Pentru huburile **Verlihub** (NMDC), **uHub** (ADC), **YnHub** (NMDC) și **PtokaX** (NMDC). Aplicația detectează software-ul fiecărui hub și alege automat Hub admin-ul potrivit, de la un hub la altul. Totul se trimite prin conexiunea aplicației
la hub ca și comenzi normale de operator; nimic nu se trimite la alte huburi.

### 13.1 Rangul tău — Verlihub
La conectare aplicația trimite discret `+myinfo` și îți citește clasa. Clase: Guest, Registered, VIP, Operator,
Cheef, Admin, Master. Dacă e necunoscută, folosește Operator când ești în lista de operatori, altfel Guest. Modul
add-on pe hub: **Auto (only on Verlihub hubs)**, **Always on**, **Off**. Îți poți seta și manual rangul (doar
nivelul tău sau mai jos).

### 13.2 Comenzi de hub (fila Users → utilizator → Hub commands) — Verlihub
Comenzile permise de rangul tău apar sub **Verlihub ›**, de exemplu:
- Toți: Help, My info, My IP, About this hub, Register me; Registered: Change my password.
- VIP+: Kick. Operator+: Get IP / host / info, Kick, Drop, Gag/Ungag, Ban, Temp ban, Unban, Set topic, Hide me.
- Cheef+: Temporary class, mesaje către clase/toți. Admin+: Register user, Change class, Delete registration,
  Hub name/description, Max users, Min share, Hub owner, Show/Change a setting, Reload config, Hub stats.
- Master: Register on hublists, **Restart hub**, **Stop hub** (ambele cer confirmare; un hub oprit nu poate fi
  pornit din aplicație).

### 13.3 Panoul Hub admin
Se deschide cu butonul **Hub admin ›** de deasupra Chat-ului (Operator sau mai sus pe un hub Verlihub, uHub, YnHub sau PtokaX). Un panou
pe tot ecranul "Hub admin" cu un sertar **☰**, un punct de stare (Online / Connecting… / Offline / Error) și
**⟳ Reload hub**. Include **controlul botului AI** (pagina AI bot, secțiunea 14). Pagini:

Fiecare software de hub are funcții diferite; panoul arată doar paginile și casetele pe care hubul respectiv le acceptă.

**Pe huburile Verlihub:**

*(Funcțiile de administrare sunt în dezvoltare, iar hubul sau aplicația ar putea necesita reconfigurare pentru ca unele funcții să meargă. Contactează dezvoltatorul dacă ai probleme.)*

| Pagină | Ce poți face |
|---|---|
| **Dashboard** | Utilizatori online, operatori online, total partajat, info hub, ultimul răspuns al hubului; acțiuni rapide: Broadcast, Change topic, Kick/ban, Unban, Edit MOTD, Edit rules, Welcome PM, Reload hub, Restart hub, Broadcast to hublists, starea botului AI |
| **MOTD & docs** | Lista documentelor hubului (MOTD, reguli, help…); **+ New doc**; editezi textul, cine îl primește (clasa de la/până la), trimitere ca PM, trimitere la login, listare în +help, nickul expeditorului; **Save**, **Reload from hub**, **Delete** |
| **Welcome PM** | Pornești/oprești PM-ul trimis la fiecare conectare, îl scrii (de ex. `Welcome %[NICK]!`), **Save welcome PM**; vezi alte mesaje trimise la login |
| **Users** | Utilizatori online cu filtru (nick, descriere, IP); Info, PM, Kick, Ban (1 oră / 1 zi / 1 săptămână / 30 de zile / Permanent, cu motiv), Copy; **More…**: Show IP, Show host, Drop (disconnect, no ban), Change class for now, Protect from kicks for now, Hide their kicks, Show their kicks again, Gag (VIP gag), Ungag, User rights…, Find users on the same IP |
| **Registered users** | Conturile de pe hub, filtru după nick/clasă; **Register user** (nick, clasă, parolă cu **Generate**); schimbi clasa, setezi parola, redenumești, activezi/dezactivezi, ștergi contul; **More…**: Protect from kicks by a class, Hide their kicks from a class, Operator note, User note, E-mail, Only allow login from this IP, Alternate IP, IP shown to others, Hide their share, Hide main chat from them, Hide their kicks, Hide their operator key, Show operator key below operator class, Hide connection messages |
| **Hublists** | Adresele hublist-urilor pe care se înregistrează hubul; **+ Add**, Remove, **⟳ Check which are live**, **⌖ Register now (!hublist)**; înregistrare Manuală sau Automată cu interval; opțiuni (port, trimite share-ul minim, trimite adresa hubului). Admin+ |
| **Scripts** | Scripturile `.lua` din folderul de scripturi al hubului, pornite sau oprite (cu memoria folosită); **Start**, **Restart**, **Stop** (un script de bot părăsește hubul; hubul pornește din nou toate scripturile când repornește); pornește un script după numele fișierului sau calea completă (**Start script**); **Refresh**; **Lua plugin**: Log level, Error class, **Lua plugin info**, **Lua version** |
| **Script settings** | Setări salvate de scripturile și pluginurile hubului; **Search settings**, schimbă o valoare și apasă **Set**. Se salvează imediat; dacă nu se schimbă nimic, repornește scriptul din pagina Scripts |
| **Redirects** | Unde trimite hubul utilizatorii pe care îi refuză. Fiecare redirecționare arată When, Hours, Countries, Connection, Min share și Used; **Edit**, **Turn on** / **Turn off**, **Delete**, **Refresh**. **Add redirect**: Send them to, Connection (Any / Encrypted only / Not encrypted only), Minimum share in GB, From hour / To hour, Countries (e.g. `:US:GB:`), When (Banned or kicked, Hub is full, Share too small or too big, Wrong or missing tag, Wrong password, Invalid key, Hub is busy, Reconnecting too fast, Bad or taken nick, Clone, Same user connecting twice). Dacă se potrivesc mai multe redirecționări, hubul alege una la întâmplare. **Users without encryption:** unde sunt trimiși utilizatorii care se conectează fără criptare (gol = fără redirecționare), **Set** |
| **Bans** | Toate banurile hubului (Operator sau mai sus); How long gol = permanent. **Add a ban**: Ban by (Online user (nick + IP), Nick, IP address, IP range, Nick prefix, Exact share size (bytes), Host level 1 / 2 / 3, Reverse host), Who, Reason, How long; Show the newest 100 / 500 / 2000, Filter…, **Details**, **Remove**; **Temporary bans**: Look up, Remove; **Clear lists**: Clear all bans, Clear temporary bans, Clear unban history, Clear kick history, Clear temporary rights, Clear everything |
| **User rights** | Ia sau dă un drept unui utilizator pentru un timp (Operator sau mai sus; acordarea de drepturi cere mai mult); For how long gol = 7 zile. Nick, What (Block main chat, Block private messages, Block main chat and PMs, Block downloading, Block search, Block changing their info, Allow hiding their share, Allow kicking others, Allow registering others, Allow operator chat, Allow changing info, Make a VIP that may kick, Clear all their temporary rights), For how long; **Apply**, **Undo it** |
| **Find users** | Caută utilizatori online (Operator sau mai sus). Find by: IP address, IP range, Country code, City, Hub port they used, Hub address they used, Encryption (TLS version), Supports flag, NMDC version, Text in their info; **Find** |
| **Connection types** | Reguli de sloturi și upload pentru fiecare tip de conexiune (ex. DSL); utilizatorii unui tip șters urmează regulile implicite. Slots, Upload limit, Upload per slot, Description; **Edit**, **Delete**, **Add a connection type** |
| **Client rules** | Ce clienți DC și versiuni pot folosi hubul (Admin sau mai sus). Client name, Client ID in its tag, Ban every version, Lowest / Highest version allowed, Lowest version to search and download, Rule turned on; **Edit**, **Turn on** / **Turn off**, **Delete**, **Add a client rule** |
| **Plugins** | Pluginurile hubului (Plugman): listarea cere Operator, modificarea cere clasa de pluginuri a hubului (implicit Admin); Delete lasă fișierul pe PC-ul hubului. State, Start (When the hub starts / By hand), File; **Load**, **Reload**, **Unload**, **Edit**, **Delete**, **Add a plugin**, **Show plugin callbacks** |
| **Hub tools** | Alte ecrane de informații și comenzi ale hubului; Stop the hub cere confirmare, apoi hubul trebuie pornit din nou pe PC-ul hubului. **Information**: Hub, Server, System, Ports, Hub addresses, Protocol, Buffers, GeoIP database, Process, Compression. **Controls**: Change user limit for a while, Hide my kicks, Check for hub updates, Update GeoIP database, **Stop the hub**. **Message by country**: Countries (e.g. `:US:GB:`), Message, **Send** |
| **Hub settings** | Citești și schimbi setările hubului (cele obișnuite primele, cauți altele). Admin+ (clasa 5) |
| **Chat & console** | Chatul principal, PM-urile și răspunsurile hubului într-un singur loc; trimiți în chatul principal, un PM sau o comandă de hub |
| **Connection** | Adresa/nickul/parola vin din fila Hubs a aplicației; **Connect**, **Disconnect**; Avansat: nick de operator, nickul botului hubului, prefixul comenzilor, codificare, TLS (nmdcs) |
| **AI bot** | **Controlul botului AI:** stare, repornirea botului, reîmprospătarea documentației; rulezi quizul și clasamentul; editezi informațiile suplimentare ale botului; setezi personalitatea, regulile și mesajele (10 limbi), cine poate vorbi cu el, modelul AI, limitele de cheltuieli și cheia API; chat de test și jurnalul de chat. Vezi [secțiunea 14](#s14) |

**Pe huburile uHub:** uHub nu trimite CPU și RAM, așa că acele casete sunt ascunse. Nu există nici MOTD & docs, Welcome PM, Hublists, Hub settings, comenzile **Verlihub ›**, Restart hub sau Restart bot. Pagini:

*(Funcțiile de administrare sunt în dezvoltare, iar hubul sau aplicația ar putea necesita reconfigurare pentru ca unele funcții să meargă. Contactează dezvoltatorul dacă ai probleme.)*

| Pagina | Ce poți face |
|---|---|
| **Dashboard** | Casete: Users online, Operators online, Total share, AI bot, Hub users / limit, Hub network, Hub uptime, Last hub reply. Acțiuni rapide: Broadcast, Change topic, Reset topic, Show topic, Kick / ban / redirect, Unban (nick, CID, IP), Registered users, Find by IP, AI bot, Chat history, Clear chat history, Hub log, Log level, Hub statistics, Uptime, Version, My IP, Commands, Reload hub, Shut down hub (Shut down hub cere confirmare; apoi hubul trebuie pornit din nou pe PC-ul hubului) |
| **Users** | Apasă pe un utilizator: PM, IP, Register, Redirect (`adcs://host:port`), Kick, Ban (1 hour / 1 day / 1 week / 30 days / Permanent) — kick și ban cu motiv |
| **Registered users** | Adaugă utilizator (nick, level, password, **Generate**), **⟳ Refresh**; apasă pe un cont: Change level, New password, Delete. Niveluri: `user`, `operator`, `super`, `admin`, `bot`, `ubot`, `opbot`, `opubot` |
| **AI bot** | Vezi [secțiunea 14](#s14), fără Restart bot |
| **Chat & console** | Chatul principal, comenzile hubului, PM-urile și răspunsurile hubului într-un singur loc |
| **Connection** | Alege hubul; **Connect**, **Disconnect**; Advanced |

**Pe huburile YnHub:** CPU și RAM sunt afișate. O pagină sau un buton apare doar dacă contul tău poate folosi comanda respectivă pe acel hub. Sus este **⟳ Refresh** în loc de Reload hub. Nu există Welcome PM, Hublists, comenzile **Verlihub ›**, Restart hub sau Restart bot. YnHub nu are TLS. Pagini:

*(Funcțiile de administrare sunt în dezvoltare, iar hubul sau aplicația ar putea necesita reconfigurare pentru ca unele funcții să meargă. Contactează dezvoltatorul dacă ai probleme.)*

| Pagina | Ce poți face |
|---|---|
| **Dashboard** | Casete: Users online, Operators online, Hub users / limit, Hub CPU, Hub RAM, Hub uptime, Last hub reply. Acțiuni rapide: Send message, Change topic, Main chat (Open to everyone / Locked), Kick / ban / mute, Bans, Unban, Accounts, Text commands, Hub settings, AI bot, User info, IP info, Nicks on an IP, Traffic statistics, Chat history, Hub info, Core info, Hide me, Hide my share, Commands, Save settings, Lock hub, Redirect everyone (un hub blocat pare offline și nimeni nou nu se poate conecta, nici tu dacă te deconectezi) |
| **Users** | Apasă pe un utilizator: PM, Info, Register, Kick, Ban (By IP / Nick only; ore, gol = permanent). More: Warn, PM from the hub bot, Drop, Mute / Unmute, Block / Unblock searching and downloading, Kennylize, Lunarize, Allow / Don't allow to talk while main chat is locked, Redirect, Speak in main chat as this user, Traffic |
| **Accounts** | Accounts, Registered nicks; Add an account / Add a registered nick (**Generate**), **⟳ Refresh**; apasă pe un cont: Details, Change level, New password, Show password, Rename, Allowed IPs, Only allow these IPs, Expiry date, Comment, Greeting, Owner, Delete |
| **Bans** | Nicks, IPs, DNS, Clients, Temporary: + Add ban, Remove ban, Clear all |
| **Text commands** | MOTD și celelalte texte ale hubului: Open, **Save**, Turn on, Turn off |
| **Hub settings** | Limits (User limit, Minimum / Maximum share, Maximum hubs, Minimum / Maximum slots, Slot ratio, Work pace), Redirects, Chat rooms, ISPs |
| **AI bot** | Vezi [secțiunea 14](#s14), fără Restart bot |
| **Chat & console** | Chatul principal, comenzile hubului, PM-urile și răspunsurile hubului într-un singur loc |
| **Connection** | Alege hubul; **Connect**, **Disconnect**; Advanced |

**Pe huburile PtokaX:** Casetele CPU și RAM nu sunt afișate. O pagină sau un buton apare doar dacă contul tău poate folosi comanda respectivă pe acel hub. Sus nu există buton de reîncărcare și nu există nici MOTD & docs, Welcome PM, comenzile **Verlihub ›** sau Restart bot. PtokaX nu are TLS.

*(Funcțiile de administrare sunt în dezvoltare, iar hubul sau aplicația ar putea necesita reconfigurare pentru ca unele funcții să meargă. Contactează dezvoltatorul dacă ai probleme.)*

**PtokaX are nevoie de un script pentru a edita corect utilizatorii.** Fără [hubadmin.lua](https://github.com/stevemorris528/ptokax_hubadmin_lula-) pe hub, aplicația nu poate lista conturile hubului, schimba un profil, seta parola altui utilizator sau redenumi un cont. Instalare:

1. Pe PC-ul hubului, descarcă `hubadmin.lua` de la https://github.com/stevemorris528/ptokax_hubadmin_lula- și copiază-l în folderul `scripts` al PtokaX.
2. În aplicație, deschide Hub admin → **Scripts**, scrie `hubadmin.lua` și apasă **Start** (dacă rulează deja, apasă **Restart** lângă el).
3. Deschide **Accounts** și apasă **⟳ Refresh**.

Doar cine poate adăuga și șterge conturi le poate edita; nimeni nu poate edita un cont peste propriul profil sau acorda unul mai mare. Parolele nu sunt afișate niciodată.

**Hub settings, Redirects, Hublists, MOTD și Profiles** pe PtokaX funcționează tot prin hubadmin.lua și au nevoie de cea mai nouă versiune a lui; doar cel mai înalt profil al hubului le poate folosi.

| Pagina | Ce poți face |
|---|---|
| **Dashboard** | Casete: Users online, Operators online, Total share, AI bot, Hub uptime, Last hub reply. Acțiuni rapide: Send message, Change topic, Kick / ban / gag, Bans, Unban, Accounts, Scripts, AI bot, User info, IP info, Speak in 3rd person, My IP, Commands, Reload text files, Restart hub |
| **Users** | Apasă pe un utilizator: PM, Info, Kick (banează și pentru durata implicită a hubului), Ban (după nick și IP, nimeni de pe acel IP sau doar nickul; un timp precum 30m, 2h sau 7d, gol = permanent). More: Drop, Disconnect, Redirect, Gag / Ungag, Make operator until they leave, Register |
| **Accounts** | Fără script: Add account (**Generate**), Register somebody who is online, Remove account, My own password. **Necesită hubadmin.lua:** ⟳ Refresh, Filter by nick or profile, Profile, Password, Rename |
| **Bans** | Nicks and IPs, IP ranges: + Add ban, Check a ban, ⟳ Refresh, Unban, Clear temporary, Clear permanent |
| **Scripts** | ⟳ Refresh, Start, Stop, Restart, Restart all scripts |
| **Hub settings** | Toate setările hubului, pe grupe: On / off, Numbers, Texts; **Search settings**, **Save** |
| **Redirects** | Unde trimite hubul utilizatorii pentru fiecare motiv (adresă goală = adresa principală): Main redirect address, Everybody who connects, Hub is full, Not registered (registered-only hub), Share too small or too big, Too few or too many slots, Hubs/slots ratio, In too many hubs, Nick too short or too long, Temporarily banned, Permanently banned, No client tag; **Redirect**, Send them to, **Save** |
| **Hublists** | Hublisturile pe care se înregistrează hubul, cu înregistrare automată pornită/oprită: **+ Add**, **Edit**, **Turn on** / **Turn off**, **Remove** |
| **MOTD** | Editează mesajul zilei al hubului; oprește-l sau trimite-l ca PM; **Save MOTD** |
| **Profiles** | Profilurile (rangurile) hubului și ce poate face fiecare; un profil nu poate fi șters cât timp un cont îl are: **+ Add profile**, ↑ / ↓, **Permissions**, **Delete** |
| **AI bot** | Vezi [secțiunea 14](#s14), fără Restart bot |
| **Chat & console** | Chatul principal, comenzile hubului, PM-urile și răspunsurile hubului într-un singur loc |
| **Connection** | Alege hubul; **Connect**, **Disconnect**; Advanced |

---

<a id="s14"></a>
## 14. Pagina AI bot (hub admin) — controlul botului AI

*(Funcțiile de administrare sunt în dezvoltare, iar hubul sau aplicația ar putea necesita reconfigurare pentru ca unele funcții să meargă. Contactează dezvoltatorul dacă ai probleme.)*

Controlează botul de chat AI al hubului (un script pe hub) prin comenzi în mesaj privat `botctl <comandă>` trimise
la nickul botului. Operatorii îi pot vedea starea; **doar clasa Master îl poate schimba**.

Introdu **Bot's nick on the hub** (de ex. `Hub`) și apasă **⟳ Load bot**. Pagina are șapte file:

**Overview**
- Stare: Running / Running, switched off / Not running. Arată dacă botul s-a oprit singur (de ex. limita de cheltuieli).
- **↻ Restart bot** repornește scriptul botului pe hub. **⟳ Refresh docs** face botul să descarce acum din nou
  acest ghid de pe GitHub.
- **Last GitHub docs update**, **Spend today**, **Spend this month** (cu limitele) și dacă e setată o cheie API.

**Quiz** — un quiz de cultură generală pe care botul îl rulează în chatul principal.
- **▶ Start quiz now**, **■ Stop quiz**, stare în timp real (întrebarea x din y, cine l-a pornit, jucători, timp
  rămas, următorul joc automat), întrebări descărcate.
- **Scoreboard:** Player, Games, Wins, Beat the Chaser; **⟳ Refresh scoreboard**; **Reset scoreboard** (cere
  confirmare, nu se poate anula).
- Setări: **Quiz on**; **The Chaser plays** (botul joacă și el, iar jucătorii încearcă să-l întreacă); **Players
  can start a quiz**; **Instant answers** (primul răspuns corect încheie întrebarea); **Anyone can stop a quiz**.
- **Automatic games:** un joc la fiecare N minute (0 = oprit).
- **Game length:** după numărul de întrebări sau după minute; jucători pe joc; timp de răspuns; pauză între
  întrebări; oprire după N întrebări fără răspuns.
- **Points:** pentru un răspuns corect, în plus pentru cel mai rapid; **Chaser accuracy (%)**.
- **Who can play:** clasa minimă; așteptare între jocuri pentru jucători.
- **Questions:** regiune (2 litere, de ex. GB; gol = în toată lumea); câte întrebări să fie păstrate descărcate.
- Jucătorii folosesc `!quiz` și răspund cu `!a` `!b` `!c`. **Save quiz settings**.

**Additional bot info** — textul din care botul răspunde la întrebări despre hub. Dacă nu e aici, botul spune că
nu știe. Rândurile care încep cu `#` sunt note pe care doar tu le vezi. **⟳ Load** îl citește de la bot;
**Save additional bot info** îl salvează (textul lung e trimis pe bucăți). Modificările se aplică de la următorul
răspuns al botului.

**Personality & messages**
- **Personality** (cum vorbește și se comportă botul) și **Rules** (câte una pe rând).
- **Welcome message** (`{nick}` și `{address}` sunt completate automat), **Timed notice** în engleză, rusă, română,
  poloneză, germană, italiană, spaniolă, franceză, portugheză și olandeză, și mesajele **TLS reminder**.
- **Save personality & messages**.

**Chat log** — **⟳ Refresh log** arată răspunsurile recente: Time, User, Question, Bot's answer.

**Test & API key**
- **Test chat:** întrebi botul ceva; doar tu vezi răspunsul, nimic nu se postează pe hub.
- **API key:** lipești cheia nouă → **Replace key** (cere confirmare; cheia veche nu mai merge imediat). Permis doar
  printr-o conexiune criptată (nmdcs/TLS). Cheia e păstrată pe hub și nu mai e arătată niciodată, doar ultimele
  caractere.

**Settings** (**Save settings**)
- **Comutatoare:** AI answers (oprit = botul tot postează anunțuri și mesaje de bun venit și rulează quizul),
  Welcome message, Timed notice, TLS reminder.
- **Identitate:** nickul botului (un cuvânt), descrierea (afișată în lista de utilizatori), adresa securizată
  (`nmdcs://…`), triggere (cuvinte care fac botul să răspundă, separate prin spații).
- **AI:** modelul (de ex. `claude-haiku-5-5`), cel mai lung răspuns în chatul principal și în PM (caractere),
  mesaje reținute pe conversație, uitarea unei conversații după (minute), fereastra de follow-up (minute) și pauza
  (secunde).
- **Cine poate vorbi cu botul:** clasa minimă, cooldown pe utilizator (secunde), limită de rată (întrebări pe secunde).
- **Temporizare:** timed notice la fiecare (minute), limbile pentru timed notice, TLS reminder la fiecare (minute;
  4320 = 3 zile), numărul maxim de TLS reminder-e pe utilizator.
- **Limite de cheltuieli:** limită zilnică și lunară în USD (0 = fără limită; la limită botul se oprește singur și
  anunță Masterii).
- **Jurnal și documentație:** răspunsuri păstrate în jurnal (0–1000), reîmprospătarea documentației la fiecare (ore),
  repo-ul GitHub, branch-ul și fișierul de documentație.
- **Codificarea textului:** codificarea chatului principal (de ex. utf-8), codificarea de rezervă pentru intrare
  (de ex. cp1252).
- **Alte setări:** setări pe care botul le are, dar aplicația nu le știe după nume; pot fi totuși editate și salvate.

După salvare, aplicația citește înapoi fiecare valoare de la bot și îți spune dacă una nu s-a salvat.
Erori ca "<nick> is not in the hub's user list" sau "answered, but not with the control commands" înseamnă că
botul nu e online sau scriptul lui nu suportă comenzile de control.

---

<a id="s15"></a>
## 15. Fișiere și foldere folosite de aplicație

| Cale | Conținut |
|---|---|
| `Download/Android-DC++/` | Folderul implicit de descărcări (și partajat) |
| `…/Android-DC++/FileLists/<nick>.xml` | Liste de fișiere salvate (fila File Lists); nepartajate |
| `Download/Android-DC++/.settings_backup` | Backupul setărilor pentru reinstalări |
| `Download/Android-DC++/.pia_settings` | Backupul login-ului PIA |

---

<a id="s16"></a>
## 16. Întrebări frecvente și depanare

**Îmi pierd huburile, setările sau transferurile când actualizez sau dezinstalez aplicația?** Nu. Android-DC++ salvează automat pe telefon setările, huburile și transferurile în curs. După o actualizare sau după dezinstalare și reinstalare, setările și huburile sunt reîncărcate automat.

**Câte sloturi are aplicația? Care e maximul?** Android-DC++ are 5 sloturi de încărcare și 5 sloturi de descărcare.

**Există în aplicație un link de descărcare a APK-ului? De unde pot descărca aplicația?** Da. ⋮ → About → săgeata
verde ⬇ descarcă cel mai nou APK. Link de descărcare: https://stevemorris528.github.io/

**Are aplicația blocare Wi-Fi? (Wi-Fi only)** Da. În această aplicație „blocare Wi-Fi” și „WiFi Only” înseamnă
același lucru: ⋮ → bifează **WiFi Only** ca să blochezi descărcările și încărcările pe Wi-Fi/Ethernet. Pe date
mobile așteaptă.

**Are aplicația un panou Hub admin? Suportă aplicația funcții de administrare a hubului?** Da. Android-DC++ are
funcții de administrare a hubului: pe huburile Verlihub, uHub, YnHub și PtokaX pentru Operator sau mai sus: butonul **Hub admin ›** de
deasupra Chat-ului. Acoperă dashboard-ul, MOTD și documente, welcome PM, utilizatori și banuri, conturi
înregistrate, hublist-uri, setările hubului, consola de chat și **controlul botului AI** (pornești/oprești botul AI
al hubului și îl configurezi; modificările necesită clasa Master).
Pe huburile uHub panoul arată doar ce acceptă uHub (fără casete CPU și RAM, MOTD, welcome PM, hublists sau setări ale hubului).
Pe huburile YnHub panoul arată CPU și RAM, utilizatori, conturi, banuri, comenzi text (MOTD), setările hubului și botul AI, în măsura în care contul tău le poate folosi.
Pe huburile PtokaX panoul arată utilizatori, conturi, banuri, scripturi și botul AI. **PtokaX are nevoie de scriptul hubadmin.lua pe hub pentru a edita corect utilizatorii** (listarea conturilor, schimbarea profilului, parolei sau nickului): https://github.com/stevemorris528/ptokax_hubadmin_lula-
**Hub settings, Redirects, Hublists, MOTD și Profiles** pe PtokaX funcționează tot prin hubadmin.lua și au nevoie de cea mai nouă versiune a lui; doar cel mai înalt profil al hubului le poate folosi.
*(Funcțiile de administrare sunt în dezvoltare, iar hubul sau aplicația ar putea necesita reconfigurare pentru ca unele funcții să meargă. Contactează dezvoltatorul dacă ai probleme.)*

**Întrebările despre „aplicație”, „ea” sau „Android-DC++”** se referă la aplicația Android-DC++, nu la hubul pe
care discută utilizatorul. Răspunde ce poate face aplicația.

**Cum mă conectez la un hub?** Fila Login → nick + adresă → Connect. Sau fila Hubs → apasă pe un hub salvat →
Connect. Sau ⋮ → Public Hub's → apasă pe un hub → Connect to Hub.

**Cum salvez un hub / mă conectez automat la pornire?** Fila Hubs → apasă pe hub → Add to Favorite Hubs (sau Edit Hub Details → Save). Apoi bifează caseta lui **Auto-connect**.

**Cum folosesc alt nick sau o parolă pe un hub?** Fila Hubs → apasă pe hub → **Edit Hub Details**.

**"Invalid Nickname"** — nickul e gol sau are un spațiu.

**"Invalid Address"** — verifică formatul; `adc://` și `adcs://` au nevoie de port.

**Hubul arată `⚠ REFUSED: …`** — hubul te-a refuzat (parolă greșită, nick ocupat, prea puține sloturi, partajare
prea mică, ban, nu ai voie să cauți/descarci). Rezolvă cauza (de ex. Settings → Upload slots, setează parola în
Edit Hub Details) și apasă Reconnect. Aplicația nu reîncearcă la nesfârșit după un refuz.

**Keyprint schimbat / keyprint greșit** — vezi [secțiunea 7](#s7).

**Lipsește pictograma de căutare** — apare doar cât timp cel puțin un hub e conectat.

**Descărcarea stă pe "Waiting for peer" / "Queued"** — celălalt utilizator nu are slot liber sau e offline/pasiv.
Reîncearcă automat; ține apăsat → **Force attempt** ca să încerci acum. Doi utilizatori pasivi nu pot face transferuri.

**"Waiting for Wi-Fi"** — ⋮ → **WiFi Only** e bifat și ești pe date mobile. Debifează-l sau conectează-te la Wi-Fi.

**"Slot not available and no cached list found."** — nu s-a putut obține lista de fișiere a utilizatorului și nu
există o copie salvată. Încearcă mai târziu.

**Sunt mereu Passive** — normal pe date mobile. Pe Wi-Fi, pornește UPnP pe router. Pe VPN, setează VPN forwarded
port sau PIA port forwarding.

**Unde sunt descărcările mele?** În `Download/Android-DC++`, dacă nu ai schimbat în Settings → Downloads folder.
Apasă pe o descărcare terminată în Transfers ca s-o deschizi.

**Cum partajez mai multe foldere?** Settings → Shared folders → Add folder. Apoi ⋮ → Refresh File List (Share).

**Cum șterg un fișier descărcat?** My Share → ține apăsat → Delete, sau Transfers → ține apăsat → Delete File.

**Cum opresc pe cineva să descarce de la mine?** Transfers → ține apăsat pe încărcarea lui → Stop / Block <nick>.

**Aplicația continuă să ruleze după ce o părăsesc.** E serviciul din fundal care ține huburile conectate. Folosește
⋮ → Shutdown App sau butonul **Stop DC++** din notificare.

**Am reinstalat și mi-am pierdut huburile.** Dă acces la stocare; aplicația restaurează din
`Download/Android-DC++/.settings_backup` dacă există.

**Cum actualizez?** Automat (te întreabă) sau Settings → Check for updates. Cel mai nou APK:
https://stevemorris528.github.io/

**Unde găsesc CID-ul / keyprint-ul meu?** ⋮ → About → Copy CID & keyprint.

**Nu apare butonul Hub admin** — doar pe huburile Verlihub, uHub, YnHub și PtokaX unde ești Operator sau mai sus.

**Schimb tema / culoarea?** Settings → Theme / Accent colour.

---

<a id="s17"></a>
## 17. Cuvinte de stare pe care le poți vedea

**Huburi:** CONNECTED, CONNECTING, RECONNECTING, OFFLINE, OFFLINE (Favorite), ⚠ REFUSED, ⚠ KEYPRINT CHANGED,
⚠ WRONG KEYPRINT.

**Descărcări:** Connecting, Queued, Downloading, Waiting for peer (motiv), Waiting for Wi-Fi, Paused, Completed, Failed.

**Încărcări:** Connecting, Waiting for request, Queued, Uploading, Completed, Failed.

**Notificări:** "Queued: Waiting for slot...", "Connection lost, re-queuing...",
"Connection interrupted, auto-resuming...", "Download Paused", "Download Complete",
"Folder Download Complete", "Upload Complete", "PM from <nick>".

---

*Notă pentru dezvoltatori:* sursa conține și un test minimal de conexiune NMDC "Hub Test" (`HubTestFragment`,
`TestActivity`), dar nu e accesibil din meniurile actuale ale aplicației.
