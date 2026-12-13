# Android DC++ (2026) — Az alkalmazás funkciói és felhasználói útmutató

Nyelvek: [English](APP_GUIDE.md) · [Română](APP_GUIDE.ro.md) · [Polski](APP_GUIDE.pl.md) · [Русский](APP_GUIDE.ru.md) · [Deutsch](APP_GUIDE.de.md) ·
[Italiano](APP_GUIDE.it.md) · [Español](APP_GUIDE.es.md) · [Français](APP_GUIDE.fr.md) · [Português](APP_GUIDE.pt.md) · [Nederlands](APP_GUIDE.nl.md) · **Magyar**

**Az alkalmazás telepítése:** lásd [12.1 Az APK telepítése](#apk) (a Google Play Protect megkerülése).

A gombok, fülek és menük neve angolul maradt, ahogy az alkalmazásban is megjelenik.

Útmutató felhasználóknak, az alkalmazás forráskódja alapján, **2.1.0** verzió (az About ablakban `2.1.0.<build>` formában látható).

- **Mi ez:** egy Direct Connect (DC++) kliens Androidra. Hubokhoz csatlakozol, chatelsz, látod a többi felhasználót,
  böngészed a megosztott fájljaikat, letöltesz és feltöltesz, és privát üzeneteket küldesz.
- **Alapja:** az eredeti nyílt forráskódú AnDCpp projekt (Anish Shankar, Lakshminarayanan Srinivasan,
  Madhavan Malolan). Továbbfejlesztés: stevemorris528 (PuffingMad).
- **Licenc:** GNU GPL v3.0.
- **Főoldal:** https://stevemorris528.github.io/
- **Automatikus mentés:** a beállításaid, hubjaid és a futó átvitelek automatikusan mentődnek a telefonra. Alkalmazásfrissítés, vagy eltávolítás és újratelepítés után a beállítások és hubok automatikusan újratöltődnek. Lásd a [12. részt](#s12).
- **Követelmény:** Android 4.1 vagy újabb. A felhasználók közötti titkosított átvitelhez Android 5 vagy újabb kell.

---

## Tartalom

1. [Gyors kezdés](#s1)
2. [A képernyő felépítése: fülek és a ⋮ menü](#s2)
3. [A fülek egyenként](#s3)
4. [A ⋮ menü](#s4)
5. [A Settings képernyő](#s5)
6. [Hubcímek és protokollok](#s6)
7. [Biztonságos hubok és keyprintek](#s7)
8. [Letöltések](#s8)
9. [Feltöltések és a megosztásod](#s9)
10. [Aktív és passzív mód, VPN és PIA](#s10)
11. [Futás a háttérben, értesítések és leállítás](#s11)
12. [Mentés, újratelepítés és frissítések](#s12)
13. [Hub admin panel (operátorok)](#s13)
14. [Az AI bot oldal (Hub admin) — AI bot vezérlés](#s14)
15. [Az alkalmazás által használt fájlok és mappák](#s15)
16. [GYIK és hibaelhárítás](#s16)
17. [Állapotszavak, amelyekkel találkozhatsz](#s17)

---

<a id="s1"></a>
## 1. Gyors kezdés

1. Nyisd meg az alkalmazást. Engedélyezd a **tárhely-hozzáférést** (a letöltéshez és a beállítások visszaállításához
   kell), és engedd, hogy **figyelmen kívül hagyja az akkumulátor-optimalizálást** (így a hubkapcsolatok a háttérben is
   élnek).
2. Menj a **Login** fülre. Adj meg egy **Nickname**-et (szóköz nélkül) és egy **Hub Address**-t, pl.
   `hub.example.com:411` vagy `adcs://hub.example.com:2780`.
3. Koppints a **Connect** gombra. Megjelenik egy "Connecting..." ablak; amikor a hub kapcsolódott, a gomb röviden
   **Connected** feliratot mutat, és megnyílik a hub **Chat** füle.
4. A **Users** fülön látod, ki van online; koppints egy felhasználóra → **Get file list** a fájljai böngészéséhez,
   nyomd hosszan egy fájlt → **Download**.
5. A haladást a **Transfers** fülön követheted. A kész fájlok a `Download/Android-DC++` mappába kerülnek (a Settingsben
   módosítható).
6. Hubok kereséséhez: ⋮ menü → **Public Hub's**. Fájlok kereséséhez az összes csatlakozott hubon: a felső sáv
   **🔍 keresés ikonja** (akkor látszik, ha legalább egy hub csatlakozva van).
7. Az alkalmazás teljes bezárásához: ⋮ menü → **Shutdown App** (a Vissza gomb nem állítja le a háttérkapcsolatot).

Az első indításkor egy alapértelmezett mentett hub kerül a listába (`nmdcs://bigbuds.servebeer.com:1069`).

---

<a id="s2"></a>
## 2. A képernyő felépítése: fülek és a ⋮ menü

A felső sávon látható az alkalmazás neve, a **keresés ikon** (csak ha egy hub csatlakozva van), a **PM boríték ✉**
(csak ha van nyitott privát beszélgetés, egy számlálóval az olvasatlan PM-ekről; lásd [3.12](#s3-12)) és a **⋮ menü**.
Alatta a **fülek** sora; húzd balra/jobbra, vagy koppints egy fül nevére.

A fülek sorrendben (némelyik csak akkor jelenik meg, ha szükség van rá):

| Fül | Mikor látszik | Mire való |
|---|---|---|
| **Welcome** | Mindig | Állapotösszefoglaló és gyorsgombok |
| **Login** | Mindig | Nick + hubcím megadása, csatlakozás |
| **Hubs** | Mindig | Mentett és csatlakozott hubjaid, hubonkénti beállítások |
| **Chat** | Ha egy hub csatlakozva van / csatlakozik | A hub fő chatje |
| **Users** | Ha egy hub csatlakozva van / csatlakozik | Az adott hubon online felhasználók |
| **Search Results** | Keresés után | Találatok az összes csatlakozott hubról |
| **Transfers** | Mindig | Letöltések és feltöltések sebességgel és haladással |
| **Network Stats** | Mindig | Összes le-/feltöltés, kapcsolati mód |
| **File Lists** | Mindig | Felhasználók mentett fájllistái (offline böngészés) |
| **My Share** | Mindig | A megosztott fájljaid böngészése / törlése |
| **<nick>'s FileList** / **<nick> (Offline)** | Ha megnyitsz egy fájllistát | Egy felhasználó fájljainak böngészése; minden mappa új oldalként nyílik |
| **PM: <nick>** | Ha van nyitott privát beszélgetés | Privát üzenetek (személyenként egy oldal) |

**Vissza gomb:** egy füllel balra lép. Az első fülön kétszer kell megnyomni a képernyő elhagyásához
("Please press back again to exit"). A képernyő elhagyása **nem** bontja a hubkapcsolatokat; ehhez a
**Shutdown App** kell.

---

<a id="s3"></a>
## 3. A fülek egyenként

### 3.1 Welcome
Az alábbiak egyikét mutatja:
- "Connected to <hub>" / "Connected to N hubs" az **Open <hub>/Open Hubs** és a **Connect to another Hub** gombokkal.
- "You have N saved hubs." a **View Saved Hubs** és a **Connect to new Hub** gombokkal.
- "No hubs added yet." az **Add and Connect to a Hub** gombbal.

A gombok a Hubs vagy a Login fülre visznek.

### 3.2 Login
Mezők:
- **Nickname** — nem lehet üres, és nem tartalmazhat szóközt.
- **Hub Address (IP:Port)** — bármelyik forma a [6. részből](#s6).
- **Description** (nem kötelező) — a nicked mellett jelenik meg. Minden olyan hubon ezt használja, amelynek nincs
  saját leírása (hubonként a Hubs → Edit Hub Details alatt állítható).
- **Active Mode (Requires Open Port)** jelölőnégyzet — engedélyezi az aktív módot; az alkalmazás ettől függetlenül
  maga ellenőrzi, hogy tényleg lehet-e aktív, és ha nem, passzív módra vált ([10. rész](#s10)).
- **Download Folder** — mutatja, hová kerülnek a fájlok (a Settingsben módosítható).
- **Connect** gomb.

A megadott nicket és címet az alkalmazás megjegyzi. Egyszerre több hubhoz is csatlakozhatsz: adj meg egy másik címet,
és koppints újra a Connect gombra. Hibák: "Invalid Nickname", "Invalid Address", "Please connect to the internet!".

### 3.3 Hubs
Felsorol minden **mentett** és minden **csatlakozott** hubot, cím szerint A–Z sorrendben.

Minden sor tartalmazza:
- A hub nevét (vagy címét), zöld **✓** jellel, ha mentett/kedvenc hub.
- A címet, a protokollt (🔒 a biztonságosaknál) és az állapotot: `CONNECTED`, `CONNECTING`, `RECONNECTING`, `OFFLINE`,
  `⚠ REFUSED: <ok>`, `⚠ KEYPRINT CHANGED`, `⚠ WRONG KEYPRINT`.
- `Users: N | Tag: <a kliensed tagje>` csatlakozás közben, vagy `Protocol: …` offline állapotban.
- **Auto-connect** jelölőnégyzet (csak mentett huboknál) — jelöld be, hogy az alkalmazás indításkor automatikusan
  csatlakozzon ehhez a hubhoz. Az új mentett hubok bejelöletlenül kezdenek.
- **Open** gomb (csatlakozva/csatlakozás közben) — megnyitja a hub Chat fülét.

**Koppints vagy nyomj hosszan egy hubra** a beállítások menüjéhez:

| Lehetőség | Mikor látszik | Mit csinál |
|---|---|---|
| Keyprint warning… | A biztonságos hubnál keyprint-probléma volt | Újra megmutatja a figyelmeztetést a Trust new / Cancel gombokkal |
| Connect | Nincs csatlakozva | Csatlakozik a hubhoz mentett nickkel, ha nincs, a Login nickkel |
| Reconnect | Csatlakozva / csatlakozik | Bontja és újranyitja a kapcsolatot |
| Disconnect Hub | Csatlakozva / csatlakozik | Kilép a hubról; a listában marad |
| Delete Hub | Mindig | Bontja a kapcsolatot és törli a mentett hubok közül |
| Add to Favorite Hubs | Még nincs mentve | Elmenti a hubot |
| Edit Hub Details | Mindig | Mezők, mindegyik fölött a felirattal: **Hub address**, **Nick** (ehhez a hubhoz), **Password** (hubjelszó regisztrált nickekhez), **Description** (a nicked mellett látszik) és **Connection** — az internetkapcsolatod, például Cable, DSL, 100. A hubon a tag-ed után jelenik meg; ha a hub csatlakoztatva van, a változás azonnal elküldésre kerül. A mentés a hubot is elmenti. |
| Hub details | Mindig | Cím, protokoll, név, állapot, hubszoftver, keyprintek. **Copy** gomb. |

Ha a hubhoz nincs nick beállítva (sem itt, sem a Login fülön), a Connect először az Edit Hub Details ablakot nyitja meg.

### 3.4 Chat (a hub fő chatje)
- A kiválasztott hub fő chatjét mutatja (több csatlakozott hub esetén a választott hubon marad).
- Írj a **Type a message...** mezőbe, és koppints a **Send** gombra (vagy a billentyűzet Küldés/Enter gombjára).
  ADC hubokon a `/me` is működik.
- A chat fölött egy **Hub admin ›** gomb jelenik meg, **de csak Verlihub, uHub, YnHub és PtokaX hubokon, ahol legalább Operator vagy**
  ([13. rész](#s13)).

### 3.5 Users
Fejléc: "Connected Users: N". Minden sor: nick (az operátorok jelölve), megosztás mérete, e-mail, leírás (megjegyzés)
és a sor végén a felhasználó tagje, utána a kapcsolata.

**Koppints vagy nyomj hosszan egy felhasználóra** a menühöz:
1. **Get file list** — letölti és megnyitja a fájllistáját (ha nem sikerül, a mentett példányt használja).
2. **Send private message** — PM fület nyit.
3. **Hub commands** — csak ha a hub küldött jobbklikkes parancsokat (és a rangodnak megfelelő Verlihub-bővítmény
   parancsokat). Az almenük `›` jellel látszanak; a bemenetet igénylő parancsok minden értéket bekérnek (**Next** / **Send**).
4. **Copy** → Nick, Comment, Ip, Share, Tag, Email vagy **All**.

### 3.6 Keresés (🔍 a felső sávon) és Search Results
- Koppints a 🔍 ikonra, írd be, küldd el. A keresés **minden csatlakozott hubra** elmegy. ("Connect to a hub to search",
  ha nincs egy sem.)
- Megnyílik a **Search Results (N)** fül: minden sor `nick: fájlnév` mérettel; a mappák `[Folder] név` formában.
- **Koppints egy fájlra** → megerősítő ablak (méret, kitől, hová) → **Download**. Ha a teljes fájl már megvan,
  inkább megnyitja.
- **Koppints egy mappa-találatra** → megnyitja a felhasználó fájllistáját, ahonnan a mappát letöltheted.
- A **Clear** gomb törli a találatokat.

### 3.7 Fájllista (egy felhasználó fájljai)
**<nick>'s FileList** (a felhasználó online) vagy **<nick> (Offline)** (mentett példány, a felhasználó nincs online) néven nyílik.
- **Koppints egy mappára** → új oldalként nyílik jobbra (húzd vissza a feljebb lépéshez).
- **Koppints egy fájlra** → letöltés megerősítése (vagy megnyitja, ha már megvan teljesen).
- **Nyomj hosszan egy fájlt** → "Download File" ablak: **Download** (a letöltési mappádba),
  **Download to...** (mappa választása), **Cancel**.
- **Nyomj hosszan egy mappát** → "Download Folder": letölti a teljes mappát mindennel együtt
  (**Download** / **Download to...** / **Cancel**).
- A fájlikonok a típust követik (videó, zene, kép, dokumentumok, pdf, exe, iso, web, szöveg, archívumok).

**Download to... mappaválasztó:** válassz tárhelyet (Belső tárhely / SD-kártya / USB), nyiss meg mappákat, `.. (up)`,
**New folder**, majd **Download here**.

### 3.8 File Lists (mentett listák)
- Minden megnyitott fájllista itt mentődik, A–Z sorrendben, a méretével. A saját listád "My File List" néven látszik.
- **Koppints rá** a böngészéshez (offline is működik; letöltéshez a felhasználónak online kell lennie egy csatlakozott hubon).
- **Hosszú nyomás** → **Delete Saved List**.

### 3.9 My Share
Böngészd, mit osztasz meg: a letöltési mappát és a további megosztott mappákat (`[név] shared folder`).
A mappák mutatják a méretüket és a fájlok számát.
- **Koppints egy mappára** a megnyitáshoz, `.. (up)` a visszalépéshez.
- **Nyomj hosszan egy fájlt/mappát** → **Delete** (törli a telefonról; a bele mentődő letöltések kikerülnek a
  Transfers listából, és a megosztásod frissül).
- **Nyomj hosszan egy további megosztott mappát** → **Stop sharing** (a fájlok nem törlődnek).

### 3.10 Transfers
Felül: összes **⬇ letöltési sebesség**, **⬆ feltöltési sebesség**, `DL: munkamenet (összesen)`, `UL: munkamenet (összesen)`,
**Mode: Active/Passive (…)**, és egy összesítés: `Active | Queued | Total | Done | Failed`. A **Clear Finished**
eltávolítja a befejezett tételeket.

**Letöltések listája** (a leggyorsabb elöl). Minden sor: fájlnév (vagy "(Folder)"), `From: nick | állapot | % (kész / méret)`,
sebesség és hátralévő idő. **Koppints egy befejezett letöltésre** a fájl megnyitásához. **Hosszú nyomás** a lehetőségekhez:

| Lehetőség | Mit csinál |
|---|---|
| Pause | Szünetelteti a letöltést |
| Resume | Folytat egy szüneteltetett/sikertelen letöltést (ott folytatja, ahol abbamaradt) |
| Force attempt | Egy várakozó letöltést azonnal újrapróbál, nem várja meg az újrapróbálási időt |
| Open File | Megnyit egy kész fájlt |
| Open hub (<hub>) | Megnyitja annak a hubnak a chatjét, amelyen át a letöltés megy |
| Remove Download | Eltávolítja a listából (a fájl megmarad) |
| Delete File | Eltávolítja és törli a fájl(oka)t (megerősítést kér) |

**Feltöltések listája** ("No uploads running", ha üres). Minden sor: fájl, `To: nick | állapot | haladás`, sebesség,
hátralévő idő. **Nyomj hosszan** egy feltöltést: **Stop Upload**, **Stop All Uploads to <nick>**,
**Block <nick> (until app restart)** / **Unblock**, **Stop All Uploads**, **Open hub**.

### 3.11 Network Stats
- **Connection:** a jelenlegi módod, pl. `Active (UPnP, 1.2.3.4)` vagy `Passive (ok)`.
- **All Time** és **This Session:** DL és UL összesen (az összesített értékek újraindítás után is megmaradnak).
- **Uploads / Downloads (This Session):** befejezett, sikertelen, aktív, sorban álló, szüneteltetett, kézfogási hibák,
  kapcsolati hibák.

<a id="s3-12"></a>
### 3.12 PM: <nick> (privát beszélgetés)
- Személyenként egy oldal; húzással válthatsz köztük. Mutatja, melyik hubhoz tartozik.
- **Send**, **Get File List** (a felhasználó fájljai), **Close** (bezárja a fület; az üzenetek megmaradnak, ha újranyitod).
- A bejövő PM-ek csendben új fület adnak hozzá, képernyőváltás nélkül. Ha az alkalmazás a háttérben van, értesítést kapsz:
  "PM from <nick>"; koppints rá a beszélgetés megnyitásához.

**PM boríték ✉ (felső sáv).** Akkor látszik, ha legalább egy PM nyitva van. A rajta lévő szám az olvasatlan PM-ek
összesen (99 fölött 99+). Minden új PM-et számol, a képernyőn éppen nyitott PM-ben érkezőt is, és gépelés közben is
frissül, a billentyűzet bezárása nélkül. Koppints rá a PM legördülő listához:
- Minden nyitott PM és chatszoba, a legújabb elöl, az utolsó üzenettel előnézetként és saját olvasatlan-számlálóval.
- A személyeknél a monogramjuk látszik; a **chatszobáknál** csoport ikon és az, hogy hány tag írt ott.
  Szobában az előnézet mutatja, ki írta (`nick: üzenet`), a saját utolsó üzeneted pedig `You: …` formában jelenik meg.
- Koppints egy sorra az adott PM-re ugráshoz. A sor **×** gombja bezárja azt a PM-et.
- A sor piros **⊘** gombja **letiltja az adott felhasználó PM-jeit az adott hubon** — pl. egy hubbotét, amely
  folyton ugyanazt az üzenetet küldi. A PM bezárul, és megjelenik: "PMs from <nick> are blocked." Ettől kezdve a PM-jeit
  figyelmen kívül hagyja: nincs fül, nincs sor, nincs számláló, nincs értesítés. A tiltás mentődik, és az alkalmazás
  újraindítása után is megmarad.
- A **Mark all read** minden olvasatlan-számlálót nulláz. A **Close all** minden PM-et bezár.
- A hub fő Chatje sosem szerepel a listában. A hosszú lista a legördülő ablakon belül görgethető.
- Egy PM megnyitása nullázza az olvasatlan-számlálóját.

---

<a id="s4"></a>
## 4. A ⋮ menü

| Elem | Mit csinál |
|---|---|
| **Public Hub's** | Megnyitja a nyilvános hublistát ([4.1](#s4-1)) |
| **Refresh File List (Share)** | Azonnal újraolvassa a megosztott mappáidat, és kiszámítja az új/módosult fájlok hash-ét |
| **WiFi Only** (pipa), más néven **Wi-Fi zár** | Ez az alkalmazás Wi-Fi zárja. Bejelölve a letöltések **és** a feltöltések csak Wi-Fi/Ethernet kapcsolaton futnak; mobiladaton várnak ("Waiting for Wi-Fi") |
| **Settings** | Megnyitja a Settings képernyőt ([5. rész](#s5)) |
| **About** | Verzió és build dátuma, köszönetnyilvánítás, **APK letöltési link** (zöld ⬇ nyíl: koppints rá a legújabb APK letöltéséhez), **az ADC CID-d** és **a TLS keyprinted**; **Copy CID & keyprint** gomb |
| **License (GNU GPLv3)** | A licenc összefoglalóját mutatja |
| **Shutdown App** | Szünetelteti az átviteleket, menti az állapotot, bontja az összes hubot, és teljesen leállítja az alkalmazást ("Closing transfers please wait :-)") |

<a id="s4-1"></a>
### 4.1 Public Hubs
- Letölt egy nyilvános hublistát (alapértelmezés: `http://hublist.pwiam.com/hublist.xml.bz2`; továbbá `dchublist.org`).
  A tömörített `.bz2` listák is támogatottak.
- Válaszd ki a lista forrását (**Source**), **Add URL**, **Edit URLs** (szerkesztés vagy törlés; az utolsó URL nem
  törölhető), **Refresh**.
- Minden hubnál látszik a név, a leírás, a cím (🔒 a biztonságosnál, és egy második biztonságos cím, ha a hubnak van),
  a felhasználók száma, az összes megosztás és az ország.
- **Koppints egy hubra:** **Connect to Hub**, **Add to Favorite Hubs**, **Copy Address**; ha a hubnak van biztonságos
  címe, akkor **Connect (Secure)**, **Add Secure to Favorite Hubs**, **Copy Secure Address** is.
- Az innen való csatlakozáshoz előbb nick kell a Login fülön.

---

<a id="s5"></a>
## 5. A Settings képernyő

| Szakasz | Beállítás | Megjegyzés |
|---|---|---|
| Appearance | **Theme** | Világos mód / Sötét mód (alapértelmezés a sötét) |
| Appearance | **Accent colour** | Kékeszöld (alapértelmezett), kék, zöld, narancs, lila |
| Transfers | **Downloads folder** | Írj be új útvonalat. Alapértelmezés: `Download/Android-DC++` |
| Transfers | **Shared folders** | A letöltési mappa mindig meg van osztva. Az **Add folder** további mappákat oszt meg (mindegyik mappaként jelenik meg a megosztásodban); koppints egyre a **Stop sharing**-hez. Az új fájlok hash-elése eltarthat egy ideig |
| Transfers | **Upload slots** | Hány feltöltés mehet egyszerre. **Legfeljebb 5, legalább 3** |
| Transfers | **Download slots** | Hány letöltés mehet egyszerre: **5** |
| Connection | **VPN forwarded port** | Ha a VPN-ed portot továbbít a telefonra, add meg (1024–65535). Amíg a VPN be van kapcsolva, az alkalmazás ezen figyel és aktív lesz. Egyes VPN-ek minden újracsatlakozáskor más portot adnak |
| Connection | **PiA port forwarding** | Ki / Be. Private Internet Access használatakor az alkalmazás automatikusan kap továbbított portot |
| Connection | **PiA login** | PIA felhasználónév (p1234567) és jelszó; csak a PIA porttovábbítási token megszerzésére szolgál, a telefonon privátan tárolódik, és csak a PIA-nak küldi el. Mentés után azonnal ellenőrzi |
| About | **Check for updates** | Mutatja a telepített buildet; ellenőrzi a GitHubon, van-e újabb APK |

---

<a id="s6"></a>
## 6. Hubcímek és protokollok

| Amit beírsz | Protokoll | Megjegyzés |
|---|---|---|
| `host` vagy `host:port` vagy `dchub://host:port` | NMDC | Klasszikus DC. 411-es port, ha nincs megadva |
| `nmdcs://host:port` | NMDC TLS-en át | Titkosított hubkapcsolat |
| `adc://host:port` | ADC | Az újabb DC protokoll. **A port kötelező** |
| `adcs://host:port` | ADC TLS-en át | Titkosított. A nem kötelező `/?kp=SHA256/<base32>` rögzíti a hub keyprintjét |

ADC/ADCS hubokon az alkalmazás támogatja: bejelentkezés (regisztrált nick + jelszó is), felhasználólista, fő chat és `/me`,
PM-ek, keresés és válasz mások kereséseire, fájllisták, letöltés TTH alapján folytatással, feltöltés, aktív és passzív mód,
titkosított átvitel (ADCS/0.10, TLS 1.2/1.3), a BLOM bővítmény, a hub jobbklikkes menüi, érthető elutasító üzenetek.

Ha ugyanahhoz a hubhoz a másik protokollal (sima vs. biztonságos) csatlakozol, az felváltja a régi kapcsolatot.

---

<a id="s7"></a>
## 7. Biztonságos hubok és keyprintek

- Amikor először csatlakozol egy `nmdcs://` vagy `adcs://` hubhoz, az alkalmazás megjegyzi a **keyprintjét**
  (a tanúsítvány ujjlenyomatát).
- Ha később megváltozik, az alkalmazás ezt mutatja: **"Keyprint changed: <hub>"**, a **Trust new** (az újat jegyzi meg
  és újracsatlakozik) vagy a **Cancel** (kapcsolat nélkül marad) gombbal. Csak akkor bízz meg benne, ha tudod, hogy a hub
  lecserélte a tanúsítványát.
- Ha a címben szerepel `?kp=`, és a hub keyprintje nem egyezik, **"Wrong keyprint"** üzenetet kapsz, és az alkalmazás nem
  csatlakozik. Javítsd vagy töröld a cím `?kp=` részét.
- Hubs fül → hub → **Hub details** mutatja a jelenlegi kapcsolat keyprintjét, a címben lévőt és a megbízhatónak jelöltet.
- A saját azonosítód: az **About** mutatja az **ADC CID**-det és a **TLS keyprintedet**; mindkettő megmarad
  újratelepítés után a beállítások mentésének köszönhetően.

---

<a id="s8"></a>
## 8. Letöltések

- Indíthatod fájllistából (koppintás/hosszú nyomás), a Search Results fülről, vagy letölthetsz teljes mappákat.
- A fájlok a letöltési mappába kerülnek, hacsak nem a **Download to...** lehetőséget használtad. Ha a név már létezik,
  ` (1)`, ` (2)` kerül a végére.
- A letöltések **folytatódnak** megszakadás, újracsatlakozás, hálózatváltás és az alkalmazás újraindítása után is
  (a sor mentődik, és Shutdown vagy újratelepítés után szüneteltetve áll vissza).
- Ha a felhasználónak nincs szabad slotja, a letöltés vár és újrapróbál ("Queued: Waiting for slot..." / "Waiting for peer").
  A **Force attempt** azonnal megpróbálja.
- Ha a felhasználónál már nincs meg a fájl: "Failed: file not available on <nick>" (nem próbálja újra, amíg a Resume-ra
  nem koppintasz).
- A mappaletöltések egyetlen értesítést mutatnak: "Downloading Folder: <név>", `Downloaded x/y files` szöveggel.
- Ha a **WiFi Only** be van kapcsolva, a letöltések mobiladaton várnak ("Waiting for Wi-Fi").

---

<a id="s9"></a>
## 9. Feltöltések és a megosztásod

- Mások letölthetik, amit megosztasz: a letöltési mappádat és a további megosztott mappákat (Settings → Shared folders).
  A `FileLists` mappa sosincs megosztva.
- A megosztásod minden megnyitáskor újraépül; a hash-ek tárolódnak, így csak az új/módosult fájlokat számolja újra.
  A ⋮ → **Refresh File List (Share)** azonnal elvégzi.
- A futó feltöltéseket a **Transfers** fülön kezelheted (leállítás, minden leállítása egy felhasználónak, egy felhasználó
  tiltása újraindításig).
- Ha a **WiFi Only** be van kapcsolva, a feltöltések mobiladaton leállnak (az állapot: "UL paused: Wi-Fi only, on mobile data").

---

<a id="s10"></a>
## 10. Aktív és passzív mód, VPN és PIA

- **Aktív** = mások csatlakozhatnak hozzád (gyorsabb, passzív felhasználókkal is működik). **Passzív** = csak te
  csatlakozhatsz ki; két passzív felhasználó nem tud egymással átvitelt végezni.
- Az alkalmazás ezt magától állapítja meg (ha a Login fülön az "Active Mode" be van jelölve):
  1. Nyilvános IP a telefonon → aktív ("public IP").
  2. Wi-Fin router mögött → porttovábbítást kér a routertől (UPnP / NAT-PMP) → aktív ("UPnP").
  3. Egyébként passzív (mobilszolgáltatói NAT, kikapcsolt UPnP, dupla NAT…).
- VPN-en: állítsd be a **VPN forwarded port**-ot, vagy Private Internet Access esetén kapcsold be a **PiA port forwarding**
  + **PiA login** beállítást.
- A módot minden hálózatváltáskor újraellenőrzi; a hubok újracsatlakoznak és megkapják az új módot. Indításkor az
  automatikus csatlakozás vár (legfeljebb 30 mp), amíg a mód kiderül ("Checking connection mode before reconnecting hubs…").
- A jelenlegi mód: **Transfers** (Mode: …) és **Network Stats** (Connection).

---

<a id="s11"></a>
## 11. Futás a háttérben, értesítések és leállítás

- A hubkapcsolatok egy háttérszolgáltatásban futnak, állandó értesítéssel:
  "Android DC++ Client — N active hub connections", és egy **Stop DC++** gombbal.
- Automatikus újracsatlakozás kapcsolatvesztés és hálózatváltás után. Ha egy hub azt üzeni, hogy ne térj vissza (pl. túl
  kevés slot, kitiltás), az alkalmazás **nem** csatlakozik újra folyamatosan, és ezt mutatja: `⚠ REFUSED: <ok>`.
- Egyéb értesítések: letöltés haladása/befejezése/szüneteltetése, feltöltés befejezése, PM from <nick>, elérhető frissítés.
- A **Shutdown App** (⋮) a helyes módja mindennek a leállítására; szünetelteti és menti a letöltéseket, és eltávolítja a
  router porttovábbításait.

---

<a id="s12"></a>
## 12. Mentés, újratelepítés és frissítések

- **Automatikus mentés a telefonra:** az alkalmazás automatikusan menti a beállításokat, a mentett hubokat, nickeket, hubjelszavakat, portokat, a letöltési mappát, a megosztott mappákat, az Auto-connect pipákat, az ADC azonosítódat és a futó átviteleket a `Download/Android-DC++/.settings_backup` fájlba. Semmit nem kell tenned. Az **alkalmazás frissítése**, vagy **eltávolítás és újratelepítés** után a beállítások és hubok automatikusan újratöltődnek, amint megadod a tárhely-hozzáférést ("Restored saved hubs and settings"), és a képernyő újraindul. A PIA bejelentkezésnek külön mentése van (`.pia_settings`). A befejezetlen letöltések is visszaállnak. (A mentésben a jelszavak össze vannak keverve, nem erősen titkosítva.)
- **Önfrissítés:** indításkor és 30 percenként az alkalmazás megnézi a `stevemorris528/Android-DC.2026` GitHub kiadásait,
  van-e újabb APK. Ha talál, megkérdezi, telepíted-e (ablak az alkalmazásban vagy értesítés). Telepítés után az alkalmazás
  magától újraindul. Kézi ellenőrzés: Settings → **Check for updates**.

<a id="apk"></a>
### 12.1 Az APK telepítése (az Android blokkolja a Google Playen kívüli alkalmazásokat)

Az Android-DC++ nincs fent a Google Playen, ezért az Android figyelmeztetéseket mutat telepítéskor. Ez minden Playen kívülről
telepített alkalmazásnál így van. Kövesd ezeket a lépéseket a **telefonon**.

**1. Töltsd le az APK-t**
- Nyisd meg a **https://stevemorris528.github.io/** címet a telefon böngészőjében (pl. Chrome).
- Töltsd le a legújabb `.apk` fájlt.
- Ha a Chrome azt írja: **„A fájl ártalmas lehet”**, koppints a **Letöltés mindenképp** gombra.

**2. Nyisd meg a letöltött fájlt**
- Koppints a letöltési értesítésre, vagy nyisd meg a **Fájlok → Letöltések** mappát, és koppints az `.apk` fájlra.

**3. Engedd meg a böngészőnek az alkalmazások telepítését (csak első alkalommal)**
- Az Android jelzi, hogy a telefon nem telepíthet ismeretlen alkalmazásokat ebből a forrásból.
- Koppints a **Beállítások** gombra, kapcsold be az **Engedélyezés ebből a forrásból** lehetőséget, majd nyomd meg a **Vissza** gombot.
- *Régebbi Android (7 és korábbi):* Beállítások → Biztonság → jelöld be az **Ismeretlen források** lehetőséget.

**4. Telepítés**
- Koppints a **Telepítés** gombra.

**5. Ha a Google Play Protect letiltja**
- **„Nem biztonságos alkalmazás letiltva”**: koppints a **További részletek**, majd a **Telepítés mindenképp** gombra.
- Ha azt kéri, hogy küldd el az alkalmazást vizsgálatra, választhatod a **Ne küldje el** lehetőséget. Az alkalmazás így is települ.

**6. Nyisd meg az alkalmazást**
- Koppints a **Megnyitás** gombra. Add meg a kért engedélyeket (értesítések, tárhely), hogy a letöltések és a háttérszolgáltatás működjenek.

**Frissítés**
- A frissítések ugyanígy települnek: **⋮ → About → zöld ⬇ nyíl**, vagy **Settings → Check for updates**. A beállításaid megmaradnak.

---

<a id="s13"></a>
## 13. Hub admin panel (operátorok)

*(Az adminfunkciók fejlesztés alatt állnak, és egyes funkciók működéséhez a hub vagy az alkalmazás átállítására lehet szükség. Probléma esetén fordulj a fejlesztőhöz.)*

**Verlihub** (NMDC), **uHub** (ADC), **YnHub** (NMDC) és **PtokaX** (NMDC) hubokhoz. Az alkalmazás felismeri az egyes hubok szoftverét, és hubról hubra automatikusan a megfelelő Hub admint választja. Minden az alkalmazás saját hubkapcsolatán megy, normál
operátorparancsként; más hubokra semmi nem kerül.

### 13.1 A rangod — Verlihub
Csatlakozáskor az alkalmazás csendben elküldi a `+myinfo` parancsot, és kiolvassa az osztályodat. Osztályok: Guest,
Registered, VIP, Operator, Cheef, Admin, Master. Ha ismeretlen, Operatort használ, ha szerepelsz az op-listán, különben
Guestet. A bővítmény módja hubonként: **Auto (only on Verlihub hubs)**, **Always on**, **Off**. A rangodat kézzel is
beállíthatod (csak a saját szintedre vagy alacsonyabbra).

### 13.2 Hubparancsok (Users fül → felhasználó → Hub commands) — Verlihub
A rangod által engedett parancsok a **Verlihub ›** alatt jelennek meg, például:
- Mindenki: Help, My info, My IP, About this hub, Register me; Registered: Change my password.
- VIP+: Kick. Operator+: Get IP / host / info, Kick, Drop, Gag/Ungag, Ban, Temp ban, Unban, Set topic, Hide me.
- Cheef+: Temporary class, üzenetek osztályoknak/mindenkinek. Admin+: Register user, Change class, Delete registration,
  hubnév/leírás, Max users, Min share, Hub owner, Show/Change a setting, Reload config, Hub stats.
- Master: Register on hublists, **Restart hub**, **Stop hub** (mindkettő megerősítést kér; a leállított hub nem
  indítható el az alkalmazásból).

### 13.3 Hub admin panel
A Chat fölötti **Hub admin ›** gombbal nyílik (legalább Operator egy Verlihub, uHub, YnHub vagy PtokaX hubon). Teljes képernyős
"Hub admin" panel **☰** oldalmenüvel, állapotjelzővel (Online / Connecting… / Offline / Error) és
**⟳ Reload hub** gombbal. Tartalmazza az **AI bot vezérlést** (az AI bot oldal, 14. rész). Oldalak:

Minden hubszoftver más funkciókat tud, ezért a panel csak azokat az oldalakat és csempéket mutatja, amelyeket az adott hub támogat.

**Verlihub hubokon:**

*(Az adminfunkciók fejlesztés alatt állnak, és egyes funkciók működéséhez a hub vagy az alkalmazás átállítására lehet szükség. Probléma esetén fordulj a fejlesztőhöz.)*

| Oldal | Mit tehetsz |
|---|---|
| **Dashboard** | Online felhasználók, online operátorok, összes megosztás, hubinfó, a hub utolsó válasza; gyorsműveletek: Broadcast, Change topic, Kick/ban, Unban, Edit MOTD, Edit rules, Welcome PM, Reload hub, Restart hub, Broadcast to hublists, AI bot állapota |
| **MOTD & docs** | A hub dokumentumai (MOTD, szabályok, súgó…); **+ New doc**; szöveg szerkesztése, ki kapja meg (osztálytól/-ig), küldés PM-ként, küldés belépéskor, megjelenés a +help-ben, küldő nick; **Save**, **Reload from hub**, **Delete** |
| **Welcome PM** | A minden csatlakozáskor küldött PM be-/kikapcsolása, megírása (pl. `Welcome %[NICK]!`), **Save welcome PM**; a belépéskor küldött többi üzenet megtekintése |
| **Users** | Online felhasználók szűrővel (nick, leírás, IP); Info, PM, Kick, Ban (1 óra / 1 nap / 1 hét / 30 nap / végleges, indokkal), Copy; **More…**: Show IP, Show host, Drop (disconnect, no ban), Change class for now, Protect from kicks for now, Hide their kicks, Show their kicks again, Gag (VIP gag), Ungag, User rights…, Find users on the same IP |
| **Registered users** | Fiókok a hubon, szűrés nick/osztály szerint; **Register user** (nick, osztály, jelszó **Generate** gombbal); osztály módosítása, jelszó beállítása, átnevezés, engedélyezés/tiltás, fiók törlése; **More…**: Protect from kicks by a class, Hide their kicks from a class, Operator note, User note, E-mail, Only allow login from this IP, Alternate IP, IP shown to others, Hide their share, Hide main chat from them, Hide their kicks, Hide their operator key, Show operator key below operator class, Hide connection messages |
| **Hublists** | Hublista-címek, ahová a hub regisztrál; **+ Add**, Remove, **⟳ Check which are live**, **⌖ Register now (!hublist)**; kézi vagy automatikus regisztráció időközzel; beállítások (port, min. megosztás küldése, hubcím küldése). Admin+ |
| **Scripts** | A hub scripts mappájában lévő `.lua` szkriptek, futó vagy leállított állapotban (memóriahasználattal); **Start**, **Restart**, **Stop** (a bot szkript kilép a hubról; a hub újraindításkor minden szkriptet újra elindít); szkript indítása fájlnévvel vagy teljes útvonallal (**Start script**); **Refresh**; **Lua plugin**: Log level, Error class, **Lua plugin info**, **Lua version** |
| **Script settings** | A hub szkriptjei és bővítményei által mentett beállítások; **Search settings**, módosítsd az értéket, és koppints a **Set** gombra. Azonnal mentődik; ha nem változik semmi, indítsd újra a szkriptet a Scripts oldalon |
| **Redirects** | Hová küldi a hub az általa elutasított felhasználókat. Minden átirányításnál látszik: When, Hours, Countries, Connection, Min share és Used; **Edit**, **Turn on** / **Turn off**, **Delete**, **Refresh**. **Add redirect**: Send them to, Connection (Any / Encrypted only / Not encrypted only), Minimum share in GB, From hour / To hour, Countries (e.g. `:US:GB:`), When (Banned or kicked, Hub is full, Share too small or too big, Wrong or missing tag, Wrong password, Invalid key, Hub is busy, Reconnecting too fast, Bad or taken nick, Clone, Same user connecting twice). Ha több átirányítás is illik, a hub véletlenszerűen választ egyet. **Users without encryption:** hová kerülnek a titkosítás nélkül csatlakozó felhasználók (üresen = nincs átirányítás), **Set** |
| **Bans** | A hub összes tiltása (legalább Operator); How long üresen = végleges. **Add a ban**: Ban by (Online user (nick + IP), Nick, IP address, IP range, Nick prefix, Exact share size (bytes), Host level 1 / 2 / 3, Reverse host), Who, Reason, How long; Show the newest 100 / 500 / 2000, Filter…, **Details**, **Remove**; **Temporary bans**: Look up, Remove; **Clear lists**: Clear all bans, Clear temporary bans, Clear unban history, Clear kick history, Clear temporary rights, Clear everything |
| **User rights** | Egy jog elvétele vagy megadása egy felhasználónak egy időre (legalább Operator; jog megadásához több kell); For how long üresen = 7 nap. Nick, What (Block main chat, Block private messages, Block main chat and PMs, Block downloading, Block search, Block changing their info, Allow hiding their share, Allow kicking others, Allow registering others, Allow operator chat, Allow changing info, Make a VIP that may kick, Clear all their temporary rights), For how long; **Apply**, **Undo it** |
| **Find users** | Online felhasználók keresése (legalább Operator). Find by: IP address, IP range, Country code, City, Hub port they used, Hub address they used, Encryption (TLS version), Supports flag, NMDC version, Text in their info; **Find** |
| **Connection types** | Slot- és feltöltési szabályok kapcsolattípusonként (pl. DSL); a törölt típus felhasználóira az alapszabályok vonatkoznak. Slots, Upload limit, Upload per slot, Description; **Edit**, **Delete**, **Add a connection type** |
| **Client rules** | Mely DC kliensek és verziók használhatják a hubot (legalább Admin). Client name, Client ID in its tag, Ban every version, Lowest / Highest version allowed, Lowest version to search and download, Rule turned on; **Edit**, **Turn on** / **Turn off**, **Delete**, **Add a client rule** |
| **Plugins** | A hub bővítményei (Plugman): listázáshoz Operator, módosításhoz a hub bővítményosztálya kell (alapból Admin); a Delete a fájlt a hub PC-jén hagyja. State, Start (When the hub starts / By hand), File; **Load**, **Reload**, **Unload**, **Edit**, **Delete**, **Add a plugin**, **Show plugin callbacks** |
| **Hub tools** | További információs oldalak és hubvezérlők; a Stop the hub előbb rákérdez, utána a hubot a hub PC-jén kell újraindítani. **Information**: Hub, Server, System, Ports, Hub addresses, Protocol, Buffers, GeoIP database, Process, Compression. **Controls**: Change user limit for a while, Hide my kicks, Check for hub updates, Update GeoIP database, **Stop the hub**. **Message by country**: Countries (e.g. `:US:GB:`), Message, **Send** |
| **Hub settings** | A hub beállításainak olvasása és módosítása (a gyakoriak elöl, a többi kereshető). Admin+ (5-ös osztály) |
| **Chat & console** | Fő chat, PM-ek és hubválaszok egy helyen; küldés a fő chatre, PM-ben vagy hubparancsként |
| **Connection** | A cím/nick/jelszó az alkalmazás Hubs füléről jön; **Connect**, **Disconnect**; Advanced: operátor nick, hubbot nick, parancselőtag, kódolás, TLS (nmdcs) |
| **AI bot** | **AI bot vezérlés:** állapot, bot újraindítása, dokumentumok frissítése; kvíz és ranglista; a bot kiegészítő információinak szerkesztése; személyiség, szabályok és üzenetek (10 nyelven), ki chatelhet vele, AI modell, költségkorlátok és API-kulcs; tesztchat és a chatnapló megtekintése. Lásd a [14. részt](#s14) |

**uHub hubokon:** a uHub nem küld CPU- és RAM-adatot, ezért ezek a csempék rejtve vannak. A MOTD & docs, Welcome PM, Hublists, Hub settings, a **Verlihub ›** parancsok, a Restart hub és a Restart bot sincs ott. Oldalak:

*(Az adminfunkciók fejlesztés alatt állnak, és egyes funkciók működéséhez a hub vagy az alkalmazás átállítására lehet szükség. Probléma esetén fordulj a fejlesztőhöz.)*

| Oldal | Mit tehetsz |
|---|---|
| **Dashboard** | Csempék: Users online, Operators online, Total share, AI bot, Hub users / limit, Hub network, Hub uptime, Last hub reply. Gyorsműveletek: Broadcast, Change topic, Reset topic, Show topic, Kick / ban / redirect, Unban (nick, CID, IP), Registered users, Find by IP, AI bot, Chat history, Clear chat history, Hub log, Log level, Hub statistics, Uptime, Version, My IP, Commands, Reload hub, Shut down hub (a Shut down hub előbb rákérdez; a hubot utána a hub PC-jén kell újraindítani) |
| **Users** | Koppints egy felhasználóra: PM, IP, Register, Redirect (`adcs://host:port`), Kick, Ban (1 hour / 1 day / 1 week / 30 days / Permanent) — a kickhez és a banhoz indok adható |
| **Registered users** | Új felhasználó hozzáadása (nick, level, password, **Generate**), **⟳ Refresh**; koppints egy fiókra: Change level, New password, Delete. Szintek: `user`, `operator`, `super`, `admin`, `bot`, `ubot`, `opbot`, `opubot` |
| **AI bot** | Lásd a [14. részt](#s14), Restart bot nélkül |
| **Chat & console** | Fő chat, hubparancsok, PM-ek és hubválaszok egy helyen |
| **Connection** | Hub kiválasztása; **Connect**, **Disconnect**; Advanced |

**YnHub hubokon:** a CPU és a RAM látható. Egy oldal vagy gomb csak akkor jelenik meg, ha a fiókod használhatja a parancsát azon a hubon. Felül a Reload hub helyett **⟳ Refresh** van. A Welcome PM, a Hublists, a **Verlihub ›** parancsok, a Restart hub és a Restart bot nincs ott. A YnHubban nincs TLS. Oldalak:

*(Az adminfunkciók fejlesztés alatt állnak, és egyes funkciók működéséhez a hub vagy az alkalmazás átállítására lehet szükség. Probléma esetén fordulj a fejlesztőhöz.)*

| Oldal | Mit tehetsz |
|---|---|
| **Dashboard** | Csempék: Users online, Operators online, Hub users / limit, Hub CPU, Hub RAM, Hub uptime, Last hub reply. Gyorsműveletek: Send message, Change topic, Main chat (Open to everyone / Locked), Kick / ban / mute, Bans, Unban, Accounts, Text commands, Hub settings, AI bot, User info, IP info, Nicks on an IP, Traffic statistics, Chat history, Hub info, Core info, Hide me, Hide my share, Commands, Save settings, Lock hub, Redirect everyone (a zárolt hub offline-nak látszik, és senki új nem tud csatlakozni, te sem, ha megszakad a kapcsolatod) |
| **Users** | Koppints egy felhasználóra: PM, Info, Register, Kick, Ban (By IP / Nick only; óra, üresen = végleges). More: Warn, PM from the hub bot, Drop, Mute / Unmute, Block / Unblock searching and downloading, Kennylize, Lunarize, Allow / Don't allow to talk while main chat is locked, Redirect, Speak in main chat as this user, Traffic |
| **Accounts** | Accounts, Registered nicks; Add an account / Add a registered nick (**Generate**), **⟳ Refresh**; koppints egy fiókra: Details, Change level, New password, Show password, Rename, Allowed IPs, Only allow these IPs, Expiry date, Comment, Greeting, Owner, Delete |
| **Bans** | Nicks, IPs, DNS, Clients, Temporary: + Add ban, Remove ban, Clear all |
| **Text commands** | A MOTD és a hub többi szövege: Open, **Save**, Turn on, Turn off |
| **Hub settings** | Limits (User limit, Minimum / Maximum share, Maximum hubs, Minimum / Maximum slots, Slot ratio, Work pace), Redirects, Chat rooms, ISPs |
| **AI bot** | Lásd a [14. részt](#s14), Restart bot nélkül |
| **Chat & console** | Fő chat, hubparancsok, PM-ek és hubválaszok egy helyen |
| **Connection** | Hub kiválasztása; **Connect**, **Disconnect**; Advanced |

**PtokaX hubokon:** a CPU- és a RAM-csempe nem látható. Egy oldal vagy gomb csak akkor jelenik meg, ha a fiókod használhatja a parancsát azon a hubon. Felül nincs újratöltés gomb, és nincs MOTD & docs, Welcome PM, **Verlihub ›** parancs és Restart bot sem. A PtokaXban nincs TLS.

*(Az adminfunkciók fejlesztés alatt állnak, és egyes funkciók működéséhez a hub vagy az alkalmazás átállítására lehet szükség. Probléma esetén fordulj a fejlesztőhöz.)*

**A PtokaXhoz szkript kell a felhasználók rendes szerkesztéséhez.** Ha nincs [hubadmin.lua](https://github.com/stevemorris528/ptokax_hubadmin_lula-) a hubon, az alkalmazás nem tudja listázni a hub fiókjait, profilt módosítani, más felhasználó jelszavát beállítani vagy fiókot átnevezni. Telepítés:

1. A hub PC-jén töltsd le a `hubadmin.lua` fájlt innen: https://github.com/stevemorris528/ptokax_hubadmin_lula- és másold a PtokaX `scripts` mappájába.
2. Az alkalmazásban nyisd meg: Hub admin → **Scripts**, írd be: `hubadmin.lua`, majd koppints a **Start** gombra (ha már fut, a mellette lévő **Restart** gombra).
3. Nyisd meg az **Accounts** oldalt, és koppints a **⟳ Refresh** gombra.

Csak az szerkeszthet fiókot, aki hozzáadhat és törölhet is; senki sem szerkeszthet a saját profilja feletti fiókot, és nem adhat magasabb profilt. A jelszavak soha nem látszanak.

**A Hub settings, Redirects, Hublists, MOTD és Profiles** PtokaX-en szintén a hubadmin.lua-n keresztül működik, és annak legújabb verziója kell; csak a hub legfelső profilja használhatja őket.

| Oldal | Mit tehetsz |
|---|---|
| **Dashboard** | Csempék: Users online, Operators online, Total share, AI bot, Hub uptime, Last hub reply. Gyorsműveletek: Send message, Change topic, Kick / ban / gag, Bans, Unban, Accounts, Scripts, AI bot, User info, IP info, Speak in 3rd person, My IP, Commands, Reload text files, Restart hub |
| **Users** | Koppints egy felhasználóra: PM, Info, Kick (a hub alapértelmezett idejére ki is tilt), Ban (nick és IP szerint, senki arról az IP-ről, vagy csak a nick; idő, pl. 30m, 2h vagy 7d, üresen = végleges). More: Drop, Disconnect, Redirect, Gag / Ungag, Make operator until they leave, Register |
| **Accounts** | Szkript nélkül: Add account (**Generate**), Register somebody who is online, Remove account, My own password. **hubadmin.lua kell hozzá:** ⟳ Refresh, Filter by nick or profile, Profile, Password, Rename |
| **Bans** | Nicks and IPs, IP ranges: + Add ban, Check a ban, ⟳ Refresh, Unban, Clear temporary, Clear permanent |
| **Scripts** | ⟳ Refresh, Start, Stop, Restart, Restart all scripts |
| **Hub settings** | A hub összes beállítása, csoportokban: On / off, Numbers, Texts; **Search settings**, **Save** |
| **Redirects** | Hová küldi a hub a felhasználókat okonként (üres cím = fő cím): Main redirect address, Everybody who connects, Hub is full, Not registered (registered-only hub), Share too small or too big, Too few or too many slots, Hubs/slots ratio, In too many hubs, Nick too short or too long, Temporarily banned, Permanently banned, No client tag; **Redirect**, Send them to, **Save** |
| **Hublists** | Hublisták, ahová a hub regisztrál, automatikus regisztráció be/ki: **+ Add**, **Edit**, **Turn on** / **Turn off**, **Remove** |
| **MOTD** | A hub napi üzenetének szerkesztése; kikapcsolás vagy küldés PM-ként; **Save MOTD** |
| **Profiles** | A hub profiljai (rangjai) és hogy mit tehet mindegyik; profil nem törölhető, amíg egy fióknak az van: **+ Add profile**, ↑ / ↓, **Permissions**, **Delete** |
| **AI bot** | Lásd a [14. részt](#s14), Restart bot nélkül |
| **Chat & console** | Fő chat, hubparancsok, PM-ek és hubválaszok egy helyen |
| **Connection** | Hub kiválasztása; **Connect**, **Disconnect**; Advanced |

---

<a id="s14"></a>
## 14. Az AI bot oldal (Hub admin) — AI bot vezérlés

*(Az adminfunkciók fejlesztés alatt állnak, és egyes funkciók működéséhez a hub vagy az alkalmazás átállítására lehet szükség. Probléma esetén fordulj a fejlesztőhöz.)*

A hub AI chatbotját (egy hub oldali szkriptet) vezérli `botctl <parancs>` privát üzenetekkel, amelyeket a bot nickjének
küld. Az operátorok látják az állapotát; **módosítani csak Master osztály tudja**.

Add meg a **bot nickjét a hubon** (pl. `Hub`), és koppints a **⟳ Load bot** gombra. Az oldalnak hét füle van:

**Overview**
- Állapot: Running / Running, switched off / Not running. Mutatja, ha a bot magát kapcsolta ki (pl. költségkorlát miatt).
- A **↻ Restart bot** újraindítja a bot szkriptjét a hubon. A **⟳ Refresh docs** hatására a bot azonnal újra letölti ezt
  az útmutatót a GitHubról.
- **Utolsó GitHub-dokumentumfrissítés**, **mai költés**, **e havi költés** (a korlátokkal), és hogy be van-e állítva API-kulcs.

**Quiz** — egy kvíz, amelyet a bot a fő chatben vezet.
- **▶ Start quiz now**, **■ Stop quiz**, élő állapot (x. kérdés y-ból, ki indította, játékosok, hátralévő idő, következő
  automatikus játék), letöltött kérdések.
- **Ranglista:** játékos, játékok, győzelmek, a Chaser legyőzése; **⟳ Refresh scoreboard**; **Reset scoreboard** (előbb
  rákérdez, nem vonható vissza).
- Beállítások: **Quiz on**; **The Chaser plays** (a bot is játszik, a játékosok megpróbálják legyőzni); **Players can start
  a quiz**; **Instant answers** (az első helyes válasz lezárja a kérdést); **Anyone can stop a quiz**.
- **Automatikus játékok:** N percenként egy játék (0 = ki).
- **Játék hossza:** kérdések száma vagy percek szerint; játékosok száma játékonként; válaszidő; szünet a kérdések között;
  leállás N megválaszolatlan kérdés után.
- **Pontok:** helyes válaszért, plusz a leggyorsabbnak; **Chaser pontossága (%)**.
- **Ki játszhat:** minimális osztály; várakozás a játékok között a játékosoknak.
- **Kérdések:** régió (2 betű, pl. GB; üres = az egész világ); hány kérdést tartson letöltve.
- A játékosok a `!quiz` paranccsal játszanak, és `!a` `!b` `!c` válaszokkal. **Save quiz settings**.

**Additional bot info** — a szöveg, amelyből a bot a hubbal kapcsolatos kérdésekre válaszol. Ha valami nincs benne, a bot
azt mondja, nem tudja. A `#` jellel kezdődő sorok csak neked szóló megjegyzések. A **⟳ Load** beolvassa a bottól; a
**Save additional bot info** elmenti (a hosszú szöveg darabokban megy el). A változások a bot következő válaszától érvényesek.

**Personality & messages**
- **Personality** (hogyan beszél és viselkedik a bot) és **Rules** (soronként egy).
- **Üdvözlő üzenet** (a `{nick}` és `{address}` kitöltődik), **időzített közlemény** angolul, oroszul, románul, lengyelül,
  németül, olaszul, spanyolul, franciául, portugálul és hollandul, valamint a **TLS-emlékeztető** üzenetek.
- **Save personality & messages**.

**Chat log** — a **⟳ Refresh log** mutatja a legutóbbi válaszokat: idő, felhasználó, kérdés, a bot válasza.

**Test & API key**
- **Tesztchat:** kérdezz valamit a bottól; a választ csak te látod, a hubra semmi nem kerül ki.
- **API-kulcs:** illeszd be az új kulcsot → **Replace key** (előbb rákérdez; a régi kulcs azonnal megszűnik működni).
  Csak titkosított (nmdcs/TLS) kapcsolaton engedélyezett. A kulcs a hubon tárolódik, és soha többé nem látszik, csak az
  utolsó karakterei.

**Settings** (**Save settings**)
- **Kapcsolók:** AI válaszok (ki = a bot továbbra is küld közleményeket és üdvözlést, és vezeti a kvízt), üdvözlő üzenet,
  időzített közlemény, TLS-emlékeztető.
- **Azonosság:** bot nick (egy szó), leírás (a felhasználólistában látszik), biztonságos cím (`nmdcs://…`),
  kulcsszavak (szavak, amelyekre a bot válaszol, szóközzel elválasztva).
- **AI:** modell (pl. `claude-haiku-5-5`), leghosszabb válasz a fő chatben és PM-ben (karakter), beszélgetésenként
  megjegyzett üzenetek, beszélgetés elfelejtése ennyi idő után (perc), folytatási ablak (perc) és szünet (másodperc).
- **Ki chatelhet a bottal:** minimális osztály, várakozás felhasználónként (másodperc), korlát (kérdés / másodperc).
- **Időzítés:** időzített közlemény gyakorisága (perc), a közlemény nyelvei, TLS-emlékeztető gyakorisága (perc; 4320 = 3 nap),
  TLS-emlékeztetők maximális száma felhasználónként.
- **Költségkorlátok:** napi és havi korlát USD-ben (0 = nincs korlát; a korlát elérésekor a bot kikapcsolja magát, és
  szól a Mastereknek).
- **Napló és dokumentumok:** a naplóban tartott válaszok (0–1000), dokumentumfrissítés gyakorisága (óra), GitHub-tároló,
  ág és dokumentumfájl.
- **Szövegkódolás:** a fő chat kódolása (pl. utf-8), tartalék bemeneti kódolás (pl. cp1252).
- **Egyéb beállítások:** a bot olyan beállításai, amelyeket az alkalmazás nem ismer név szerint; ezek is szerkeszthetők és menthetők.

Mentés után az alkalmazás minden értéket visszaolvas a bottól, és szól, ha valamelyik nem mentődött el.
Az olyan hibák, mint "<nick> is not in the hub's user list" vagy "answered, but not with the control commands" azt
jelentik, hogy a bot nincs online, vagy a szkriptje nem támogatja a vezérlőparancsokat.

---

<a id="s15"></a>
## 15. Az alkalmazás által használt fájlok és mappák

| Útvonal | Tartalom |
|---|---|
| `Download/Android-DC++/` | Alapértelmezett letöltési mappa (meg is van osztva) |
| `…/Android-DC++/FileLists/<nick>.xml` | Mentett fájllisták (File Lists fül); nincs megosztva |
| `Download/Android-DC++/.settings_backup` | Beállítások mentése újratelepítéshez |
| `Download/Android-DC++/.pia_settings` | A PIA bejelentkezés mentése |

---

<a id="s16"></a>
## 16. GYIK és hibaelhárítás

**Elvesznek a hubjaim, beállításaim vagy átviteleim, ha frissítem vagy eltávolítom az alkalmazást?** Nem. Az Android-DC++ automatikusan menti a telefonra a beállításaidat, hubjaidat és a futó átviteleket. Frissítés, vagy eltávolítás és újratelepítés után a beállítások és hubok automatikusan újratöltődnek.

**Hány slotja van az alkalmazásnak? Mennyi a maximum?** Az Android-DC++-nak 5 feltöltési és 5 letöltési slotja van.

**Van APK letöltési link az alkalmazásban? Honnan tölthetem le az alkalmazást?** Igen. ⋮ → About → a zöld ⬇ nyíl letölti a legújabb APK-t. Letöltési link: https://stevemorris528.github.io/

**Van az alkalmazásnak Wi-Fi zárja? (csak Wi-Fi)** Igen. Ebben az alkalmazásban a "Wi-Fi zár" és a "WiFi Only" ugyanazt jelenti: ⋮ → jelöld be a **WiFi Only** lehetőséget, hogy a letöltések és feltöltések csak Wi-Fi/Ethernet kapcsolaton menjenek. Mobiladaton várnak.

**Van az alkalmazásnak Hub admin panelje? Támogatja a hubadminisztrációs funkciókat?** Igen. Az Android-DC++ hubadminisztrációs funkciókkal rendelkezik: Verlihub, uHub, YnHub és PtokaX hubokon, legalább Operator rangtól: **Hub admin ›** gomb a Chat fölött. Tartalmazza a dashboardot, a MOTD-t és dokumentumokat, az üdvözlő PM-et, a felhasználókat és tiltásokat, a regisztrált fiókokat, a hublistákat, a hubbeállításokat, a chatkonzolt és az **AI bot vezérlést** (a hub AI botjának be-/kikapcsolása és beállítása; a módosításhoz Master osztály kell).
uHub hubokon a panel csak azt mutatja, amit a uHub támogat (nincs CPU- és RAM-csempe, MOTD, üdvözlő PM, hublista és hubbeállítás).
YnHub hubokon a panel a CPU-t és a RAM-ot, a felhasználókat, fiókokat, tiltásokat, szövegparancsokat (MOTD), hubbeállításokat és az AI botot mutatja, amennyire a fiókod használhatja őket.
PtokaX hubokon a panel a felhasználókat, fiókokat, tiltásokat, szkripteket és az AI botot mutatja. **A PtokaXhoz a hubon futó hubadmin.lua szkript kell a felhasználók rendes szerkesztéséhez** (fiókok listázása, profil, jelszó vagy nick módosítása): https://github.com/stevemorris528/ptokax_hubadmin_lula-
**A Hub settings, Redirects, Hublists, MOTD és Profiles** PtokaX-en szintén a hubadmin.lua-n keresztül működik, és annak legújabb verziója kell; csak a hub legfelső profilja használhatja őket.
*(Az adminfunkciók fejlesztés alatt állnak, és egyes funkciók működéséhez a hub vagy az alkalmazás átállítására lehet szükség. Probléma esetén fordulj a fejlesztőhöz.)*

**Az "alkalmazásról", "róla" vagy az "Android-DC++"-ról szóló kérdések** az Android-DC++ alkalmazásra vonatkoznak, nem arra a hubra, amelyen a felhasználó éppen chatel. Arra válaszolj, amit az alkalmazás tud.

**Hogyan csatlakozom egy hubhoz?** Login fül → nick + cím → Connect. Vagy Hubs fül → koppints egy mentett hubra → Connect.
Vagy ⋮ → Public Hub's → koppints egy hubra → Connect to Hub.

**Hogyan mentek el egy hubot / csatlakozom automatikusan indításkor?** Hubs fül → koppints a hubra → Add to Favorite Hubs
(vagy Edit Hub Details → Save). Ezután jelöld be az **Auto-connect** négyzetét.

**Hogyan használok más nicket vagy jelszót egy hubon?** Hubs fül → koppints a hubra → **Edit Hub Details**.

**"Invalid Nickname"** — a nick üres, vagy szóköz van benne.

**"Invalid Address"** — ellenőrizd a formátumot; az `adc://` és az `adcs://` címhez port kell.

**A hubnál `⚠ REFUSED: …` látszik** — a hub elutasított (rossz jelszó, foglalt nick, túl kevés slot, túl kicsi megosztás,
kitiltás, nem kereshetsz/tölthetsz le). Szüntesd meg az okát (pl. Settings → Upload slots, állítsd be a jelszót az
Edit Hub Details alatt), és koppints a Reconnect-re. Elutasítás esetén az alkalmazás nem próbálkozik a végtelenségig.

**Keyprint changed / wrong keyprint** — lásd a [7. részt](#s7).

**Nem látszik a keresés ikon** — csak akkor jelenik meg, ha legalább egy hub csatlakozva van.

**A letöltés "Waiting for peer" / "Queued" állapotban ragadt** — a másik felhasználónak nincs szabad slotja, vagy
offline/passzív. Automatikusan újrapróbálja; hosszú nyomás → **Force attempt** az azonnali próbához. Két passzív felhasználó
nem tud átvitelt végezni.

**"Waiting for Wi-Fi"** — a ⋮ → **WiFi Only** be van jelölve, és mobiladaton vagy. Vedd ki a pipát, vagy csatlakozz Wi-Fihez.

**"Slot not available and no cached list found."** — nem sikerült megszerezni a felhasználó fájllistáját, és nincs mentett
példány. Próbáld később.

**Mindig passzív vagyok** — mobiladaton ez normális. Wi-Fin kapcsold be az UPnP-t a routeren. VPN-en állítsd be a
VPN forwarded port-ot vagy a PIA porttovábbítást.

**Hol vannak a letöltéseim?** A `Download/Android-DC++` mappában, hacsak nem módosítottad: Settings → Downloads folder.
Koppints egy befejezett letöltésre a Transfers fülön a megnyitásához.

**Hogyan osztok meg több mappát?** Settings → Shared folders → Add folder. Ezután ⋮ → Refresh File List (Share).

**Hogyan törlök egy letöltött fájlt?** My Share → hosszú nyomás → Delete, vagy Transfers → hosszú nyomás → Delete File.

**Hogyan akadályozom meg, hogy valaki letöltsön tőlem?** Transfers → nyomj hosszan a feltöltésére → Stop / Block <nick>.

**Az alkalmazás tovább fut, miután kiléptem belőle.** Ez a háttérszolgáltatás, amely csatlakozva tartja a hubokat.
Használd a ⋮ → Shutdown App menüt, vagy az értesítés **Stop DC++** gombját.

**Újratelepítettem, és elvesztek a hubjaim.** Add meg a tárhely-hozzáférést; az alkalmazás visszaállítja őket a
`Download/Android-DC++/.settings_backup` fájlból, ha az létezik.

**Hogyan frissítek?** Automatikusan (rákérdez), vagy Settings → Check for updates. A legújabb APK:
https://stevemorris528.github.io/

**Hol találom a CID-emet / keyprintemet?** ⋮ → About → Copy CID & keyprint.

**Nem látszik a Hub admin gomb** — csak Verlihub, uHub, YnHub és PtokaX hubokon jelenik meg, ahol legalább Operator vagy.

**Téma / szín módosítása?** Settings → Theme / Accent colour.

---

<a id="s17"></a>
## 17. Állapotszavak, amelyekkel találkozhatsz

**Hubok:** CONNECTED, CONNECTING, RECONNECTING, OFFLINE, OFFLINE (Favorite), ⚠ REFUSED, ⚠ KEYPRINT CHANGED,
⚠ WRONG KEYPRINT.

**Letöltések:** Connecting, Queued, Downloading, Waiting for peer (ok), Waiting for Wi-Fi, Paused, Completed,
Failed.

**Feltöltések:** Connecting, Waiting for request, Queued, Uploading, Completed, Failed.

**Értesítések:** "Queued: Waiting for slot...", "Connection lost, re-queuing...",
"Connection interrupted, auto-resuming...", "Download Paused", "Download Complete",
"Folder Download Complete", "Upload Complete", "PM from <nick>".

---

*Megjegyzés a fejlesztőtől:* a forráskódban van egy minimális NMDC "Hub Test" kapcsolatpróba is (`HubTestFragment`,
`TestActivity`), de a jelenlegi menükből nem érhető el.
