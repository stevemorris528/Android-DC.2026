# Android DC++ (2026) — Functies van de app en gebruikershandleiding

Talen: [English](APP_GUIDE.md) · [Română](APP_GUIDE.ro.md) · [Polski](APP_GUIDE.pl.md) · [Русский](APP_GUIDE.ru.md) · [Deutsch](APP_GUIDE.de.md) ·
[Italiano](APP_GUIDE.it.md) · [Español](APP_GUIDE.es.md) · [Français](APP_GUIDE.fr.md) · [Português](APP_GUIDE.pt.md) · **Nederlands** · [Magyar](APP_GUIDE.hu.md)

**De app installeren:** zie [12.1 De APK installeren](#apk) (voorbij Google Play Protect).

Namen van knoppen, tabbladen en menu's staan in het Engels, zoals ze in de app verschijnen.

Handleiding voor gebruikers, geschreven op basis van de broncode van de app, versie **2.1.0** (in About te zien als `2.1.0.<build>`).

- **Wat het is:** een Direct Connect-client (DC++) voor Android. Je maakt verbinding met hubs, chat, ziet andere
  gebruikers, bladert door hun gedeelde bestanden, downloadt en uploadt, en stuurt privéberichten.
- **Gebaseerd op:** het oorspronkelijke open-sourceproject AnDCpp (Anish Shankar, Lakshminarayanan Srinivasan,
  Madhavan Malolan). Verder ontwikkeld door stevemorris528 (PuffingMad).
- **Licentie:** GNU GPL v3.0.
- **Home:** https://stevemorris528.github.io/
- **Automatisch opslaan:** je instellingen, hubs en lopende overdrachten worden automatisch op je telefoon opgeslagen. Na app-update, of verwijderen en opnieuw installeren, worden instellingen & hubs automatisch herladen. Zie [sectie 12](#s12).
- **Vereist:** Android 4.1 of nieuwer. Versleutelde overdrachten tussen gebruikers vereisen Android 5 of nieuwer.

---

## Inhoud

1. [Snel aan de slag](#s1)
2. [Schermindeling: tabbladen en het ⋮-menu](#s2)
3. [De tabbladen één voor één](#s3)
4. [Het ⋮-menu](#s4)
5. [Het Settings-scherm](#s5)
6. [Hubadressen en protocollen](#s6)
7. [Beveiligde hubs en keyprints](#s7)
8. [Downloads](#s8)
9. [Uploads en je gedeelde bestanden](#s9)
10. [Actieve en passieve modus, VPN en PIA](#s10)
11. [Draaien op de achtergrond, meldingen en afsluiten](#s11)
12. [Back-up, opnieuw installeren en updates](#s12)
13. [Hub admin-paneel (operators)](#s13)
14. [AI bot-pagina (hub admin) — AI-botbediening](#s14)
15. [Bestanden en mappen die de app gebruikt](#s15)
16. [Veelgestelde vragen en problemen oplossen](#s16)
17. [Statuswoorden die je kunt zien](#s17)

---

<a id="s1"></a>
## 1. Snel aan de slag

1. Open de app. Sta **opslagtoegang** toe (nodig om te downloaden en je instellingen te herstellen) en sta toe dat
   de app **batterijoptimalisatie negeert** (houdt hubverbindingen op de achtergrond actief).
2. Ga naar het tabblad **Login**. Vul een **Nickname** in (zonder spaties) en een **Hub Address**, bijv.
   `hub.example.com:411` of `adcs://hub.example.com:2780`.
3. Tik op **Connect**. Er verschijnt een venster "Connecting..."; zodra de hub verbonden is, toont de knop even
   **Connected** en opent de **Chat** van de hub.
4. In **Users** zie je wie online is; tik op een gebruiker → **Get file list** om zijn bestanden te bekijken, houd een
   bestand ingedrukt → **Download**.
5. Volg de voortgang in **Transfers**. Klaar bestanden staan in `Download/Android-DC++` (te wijzigen in Settings).
6. Hubs zoeken: ⋮-menu → **Public Hub's**. Bestanden zoeken op alle verbonden hubs: het **🔍-pictogram** in de
   bovenbalk (zichtbaar zolang er minstens één hub verbonden is).
7. De app helemaal afsluiten: ⋮-menu → **Shutdown App** (Terug stopt de achtergrondverbinding niet).

Bij de eerste start wordt een standaard opgeslagen hub toegevoegd (`nmdcs://bigbuds.servebeer.com:1069`).

---

<a id="s2"></a>
## 2. Schermindeling: tabbladen en het ⋮-menu

De bovenbalk toont de app-titel, het **zoekpictogram** (alleen als er een hub verbonden is), de **PM-envelop ✉**
(alleen als er een privéchat open is, met een teller voor ongelezen PM's; zie [3.12](#s3-12)) en het **⋮-menu**.
Daaronder staat een rij **tabbladen**; veeg naar links/rechts of tik op de naam van een tabblad.

Tabbladen, op volgorde (sommige verschijnen alleen wanneer nodig):

| Tabblad | Wanneer zichtbaar | Waarvoor |
|---|---|---|
| **Welcome** | Altijd | Statusoverzicht en snelknoppen |
| **Login** | Altijd | Nick + hubadres invullen, verbinden |
| **Hubs** | Altijd | Opgeslagen en verbonden hubs, opties per hub |
| **Chat** | Als een hub verbonden is/verbinding maakt | De hoofdchat van de hub |
| **Users** | Als een hub verbonden is/verbinding maakt | Gebruikers online op die hub |
| **Search Results** | Na een zoekopdracht | Resultaten van alle verbonden hubs |
| **Transfers** | Altijd | Downloads en uploads met snelheid en voortgang |
| **Network Stats** | Altijd | Totaal gedownload/geüpload, verbindingsmodus |
| **File Lists** | Altijd | Opgeslagen bestandslijsten van gebruikers (offline bekijken) |
| **My Share** | Altijd | De bestanden die je deelt bekijken / verwijderen |
| **<nick>'s FileList** / **<nick> (Offline)** | Als je een bestandslijst opent | Door de bestanden van een gebruiker bladeren; elke map opent als nieuwe pagina |
| **PM: <nick>** | Als er een privéchat open is | Privéberichten (één pagina per persoon) |

**Terug-knop:** gaat één tabblad naar links. Druk op het eerste tabblad twee keer op Terug om het scherm te verlaten
("Please press back again to exit"). Het scherm verlaten verbreekt de hubs **niet**; gebruik **Shutdown App**.

---

<a id="s3"></a>
## 3. De tabbladen één voor één

### 3.1 Welcome
Toont een van deze:
- "Connected to <hub>" / "Connected to N hubs" met de knoppen **Open <hub>/Open Hubs** en **Connect to another Hub**.
- "You have N saved hubs." met **View Saved Hubs** en **Connect to new Hub**.
- "No hubs added yet." met **Add and Connect to a Hub**.

De knoppen springen naar het tabblad Hubs of Login.

### 3.2 Login
Velden:
- **Nickname** — mag niet leeg zijn en geen spaties bevatten.
- **Hub Address (IP:Port)** — elke vorm uit [sectie 6](#s6).
- **Description** (optioneel) — staat naast je nick. Gebruikt op elke hub zonder eigen beschrijving
  (stel er een per hub in via Hubs → Edit Hub Details).
- Vakje **Active Mode (Requires Open Port)** — staat de actieve modus toe; de app controleert toch zelf of hij echt
  actief kan zijn en valt anders terug op passief ([sectie 10](#s10)).
- **Download Folder** — toont waar bestanden worden opgeslagen (wijzigen in Settings).
- Knop **Connect**.

De ingevulde nick en het adres worden onthouden. Je kunt meerdere hubs tegelijk verbinden: vul een ander adres in en
tik opnieuw op Connect. Fouten: "Invalid Nickname", "Invalid Address", "Please connect to the internet!".

### 3.3 Hubs
Toont elke **opgeslagen** en elke **verbonden** hub, gesorteerd A–Z op adres.

Elke regel toont:
- Hubnaam (of adres) met een groen **✓** als het een opgeslagen/favoriete hub is.
- Adres, protocol (🔒 voor beveiligd) en status: `CONNECTED`, `CONNECTING`, `RECONNECTING`, `OFFLINE`,
  `⚠ REFUSED: <reden>`, `⚠ KEYPRINT CHANGED`, `⚠ WRONG KEYPRINT`.
- `Users: N | Tag: <de tag van je client>` als verbonden, of `Protocol: …` als offline.
- Vakje **Auto-connect** (alleen opgeslagen hubs) — aanvinken om de hub automatisch te verbinden bij het starten van de
  app. Nieuwe opgeslagen hubs staan uit.
- Knop **Open** (verbonden/verbindend) — opent de Chat van die hub.

**Tik op een hub of houd hem ingedrukt** voor het optiemenu:

| Optie | Zichtbaar als | Wat het doet |
|---|---|---|
| Keyprint warning… | De beveiligde hub had een keyprint-probleem | Toont de waarschuwing opnieuw met Trust new / Cancel |
| Connect | Niet verbonden | Verbindt met de nick die voor deze hub is opgeslagen, anders die van Login |
| Reconnect | Verbonden / verbindend | Verbreekt en opent de verbinding opnieuw |
| Disconnect Hub | Verbonden / verbindend | Verlaat de hub; hij blijft in de lijst |
| Delete Hub | Altijd | Verbreekt en verwijdert hem uit de opgeslagen hubs |
| Add to Favorite Hubs | Nog niet opgeslagen | Slaat de hub op |
| Edit Hub Details | Altijd | **Adres**, **nick voor deze hub**, **hubwachtwoord** (geregistreerde nicks), **beschrijving** (naast je nick getoond) en **verbinding** (je internetverbinding, bijv. Cable, DSL, 100; in de hub getoond na je tag; is de hub verbonden, dan wordt een wijziging meteen verstuurd) bewerken. Elk veld heeft een label erboven: Hub address, Nick, Password, Description, Connection. Save slaat ook de hub op. |
| Hub details | Altijd | Adres, protocol, naam, status, hubsoftware, keyprints. Knop **Copy**. |

Als er voor een hub geen nick is ingesteld (hier of in Login), opent Connect eerst Edit Hub Details.

### 3.4 Chat (hoofdchat van de hub)
- Toont de hoofdchat van de gekozen hub (met meerdere verbonden hubs blijft hij op de gekozen hub).
- Typ in **Type a message...** en tik op **Send** (of Verzenden/Enter op het toetsenbord). `/me` werkt op ADC-hubs.
- Een knop **Hub admin ›** verschijnt boven de chat **alleen op Verlihub-, uHub-, YnHub- en PtokaX-hubs waar je Operator of hoger bent**
  ([sectie 13](#s13)).

### 3.5 Users
Kop "Connected Users: N". Elke regel: nick (operators gemarkeerd), gedeelde grootte, e-mail, beschrijving
(opmerking) en tag, gevolgd door zijn verbinding.

**Tik op een gebruiker of houd hem ingedrukt** voor het menu:
1. **Get file list** — downloadt en opent zijn bestandslijst (als dat mislukt, een opgeslagen kopie).
2. **Send private message** — opent een PM-tabblad.
3. **Hub commands** — alleen als de hub rechtermuisknop-opdrachten heeft gestuurd (en de Verlihub-add-on-opdrachten
   voor jouw rang). Submenu's hebben `›`; opdrachten die invoer nodig hebben vragen elke waarde (**Next** / **Send**).
4. **Copy** → Nick, Comment, Ip, Share, Tag, Email of **All**.

### 3.6 Zoeken (🔍 bovenaan) en Search Results
- Tik op 🔍, typ, verstuur. De zoekopdracht gaat naar **alle verbonden hubs**. ("Connect to a hub to search" als er
  geen is.)
- Het tabblad **Search Results (N)** opent: elke regel is `nick: bestandsnaam` met grootte; mappen als `[Folder] naam`.
- **Tik op een bestand** → bevestigingsvenster (grootte, van, naar) → **Download**. Heb je het bestand al helemaal,
  dan wordt het geopend.
- **Tik op een map in de resultaten** → opent de bestandslijst van die gebruiker om de map daar te downloaden.
- De knop **Clear** maakt de resultaten leeg.

### 3.7 Bestandslijst (de bestanden van een gebruiker)
Opent als **<nick>'s FileList** (gebruiker online) of **<nick> (Offline)** (opgeslagen kopie, gebruiker offline).
- **Tik op een map** → opent als nieuwe pagina rechts (veeg terug om omhoog te gaan).
- **Tik op een bestand** → download bevestigen (of openen als je het al helemaal hebt).
- **Houd een bestand ingedrukt** → venster "Download File": **Download** (naar je downloadmap), **Download to...**
  (map kiezen), **Cancel**.
- **Houd een map ingedrukt** → "Download Folder": downloadt de hele map met alles erin
  (**Download** / **Download to...** / **Cancel**).
- Bestandspictogrammen volgen het type (video, muziek, afbeelding, documenten, pdf, exe, iso, web, tekst, archieven).

**Mapkiezer Download to...:** kies een opslag (Internal storage / SD card / USB), open mappen, `.. (up)`,
**New folder**, dan **Download here**.

### 3.8 File Lists (opgeslagen lijsten)
- Elke bestandslijst die je opent wordt hier opgeslagen, A–Z, met de grootte. Je eigen lijst heet "My File List".
- **Tik** om erdoor te bladeren (werkt offline; om te downloaden moet de gebruiker online zijn op een verbonden hub).
- **Houd ingedrukt** → **Delete Saved List**.

### 3.9 My Share
Bekijk wat je deelt: de downloadmap plus extra gedeelde mappen (`[naam] shared folder`).
Mappen tonen hun grootte en aantal bestanden.
- **Tik op een map** om hem te openen, `.. (up)` om terug te gaan.
- **Houd een bestand/map ingedrukt** → **Delete** (verwijdert het van de telefoon; downloads die erin opslaan worden
  uit Transfers gehaald en je gedeelde bestanden worden bijgewerkt).
- **Houd een extra gedeelde map ingedrukt** → **Stop sharing** (bestanden worden niet verwijderd).

### 3.10 Transfers
Bovenaan: totale **⬇ downloadsnelheid**, **⬆ uploadsnelheid**, `DL: sessie (totaal)`, `UL: sessie (totaal)`,
**Mode: Active/Passive (…)** en een overzicht `Active | Queued | Total | Done | Failed`. **Clear Finished**
verwijdert klare items.

**Downloadlijst** (snelste eerst). Elke regel: bestandsnaam (of "(Folder)"),
`From: nick | status | % (klaar / grootte)`, snelheid en resterende tijd. **Tik op een klare download** om het
bestand te openen. **Houd ingedrukt** voor opties:

| Optie | Wat het doet |
|---|---|
| Pause | Pauzeert de download |
| Resume | Hervat een gepauzeerde/mislukte download (gaat verder waar hij stopte) |
| Force attempt | Probeert een wachtende download meteen opnieuw in plaats van na de wachttijd |
| Open File | Opent een klaar bestand |
| Open hub (<hub>) | Opent de hubchat waarlangs de download loopt |
| Remove Download | Haalt hem uit de lijst (bestand blijft) |
| Delete File | Haalt hem weg en verwijdert het bestand of de bestanden (vraagt bevestiging) |

**Uploadlijst** ("No uploads running" als hij leeg is). Elke regel: bestand, `To: nick | status | voortgang`,
snelheid, resterende tijd. **Houd een upload ingedrukt**: **Stop Upload**, **Stop All Uploads to <nick>**,
**Block <nick> (until app restart)** / **Unblock**, **Stop All Uploads**, **Open hub**.

### 3.11 Network Stats
- **Connection:** je huidige modus, bijv. `Active (UPnP, 1.2.3.4)` of `Passive (reden)`.
- **All Time** en **This Session:** DL- en UL-totalen (de totalen aller tijden blijven bewaard na herstarten).
- **Uploads / Downloads (This Session):** voltooid, mislukt, actief, in de wachtrij, gepauzeerd,
  handshake-fouten, verbindingsfouten.

<a id="s3-12"></a>
### 3.12 PM: <nick> (privéchat)
- Eén pagina per persoon; veeg ertussen. Toont de hub waar hij bij hoort.
- **Send**, **Get File List** (de bestanden van die gebruiker), **Close** (sluit het tabblad; berichten blijven
  bewaard als je het opnieuw opent).
- Binnenkomende PM's voegen stil een tabblad toe zonder van scherm te wisselen. Als de app op de achtergrond draait,
  krijg je de melding "PM from <nick>"; tik erop om de chat te openen.

**PM-envelop ✉ (bovenbalk).** Zichtbaar zolang er minstens één PM open is. De teller erop is het totaal aantal
ongelezen PM's (99+ boven 99). Tik erop voor de PM-lijst:
- De teller telt elke nieuwe PM, ook in een PM die al open op het scherm staat, en werkt bij tijdens het typen
  zonder het toetsenbord te sluiten.
- Elke open PM en chatroom, nieuwste eerst, met het laatste bericht als voorbeeld en een eigen aantal ongelezen.
- Personen tonen hun initialen; **chatrooms** een groepspictogram en hoeveel leden er hebben geschreven.
  In een chatroom toont het voorbeeld wie het schreef (`nick: bericht`), en je eigen laatste bericht verschijnt als `You: …`.
- Tik op een regel om naar die PM te gaan. **×** op een regel sluit die PM.
- **⊘** (rood) op een regel **blokkeert PM's van die gebruiker op die hub** — bijv. een hub-bot die steeds
  hetzelfde bericht stuurt. De PM sluit en "PMs from <nick> are blocked." verschijnt. Daarna worden zijn PM's
  genegeerd: geen tab, regel, teller of melding. De blokkade wordt bewaard en blijft na een herstart van de app.
- **Mark all read** zet alle ongelezen-tellers op nul. **Close all** sluit alle PM's.
- De hoofdchat van de hub staat nooit in de lijst. Lange lijsten scrollen binnen de lijst.
- Een PM openen zet zijn ongelezen-teller op nul.

---

<a id="s4"></a>
## 4. Het ⋮-menu

| Item | Wat het doet |
|---|---|
| **Public Hub's** | Opent de openbare hublijst ([4.1](#s4-1)) |
| **Refresh File List (Share)** | Scant je gedeelde mappen meteen opnieuw en berekent de hash van nieuwe/gewijzigde bestanden |
| **WiFi Only** (vinkje), ook wel **wifi-slot** genoemd | Dit is het wifi-slot van de app. Aangevinkt lopen downloads **en** uploads alleen via wifi/ethernet; op mobiele data wachten ze ("Waiting for Wi-Fi") |
| **Settings** | Opent het Settings-scherm ([sectie 5](#s5)) |
| **About** | Versie en builddatum, credits, **APK-downloadlink** (groene ⬇-pijl: tik erop om de nieuwste APK te downloaden), **je ADC CID** en **je TLS-keyprint**; knop **Copy CID & keyprint** |
| **License (GNU GPLv3)** | Toont de samenvatting van de licentie |
| **Shutdown App** | Pauzeert overdrachten, slaat de status op, verbreekt alle hubs en sluit de app volledig af ("Closing transfers please wait :-)") |

<a id="s4-1"></a>
### 4.1 Public Hubs
- Downloadt een openbare hublijst (standaard `http://hublist.pwiam.com/hublist.xml.bz2`; ook `dchublist.org`).
  Gecomprimeerde `.bz2`-lijsten worden ondersteund.
- Kies de **Source** van de lijst, **Add URL**, **Edit URLs** (bewerken of verwijderen; de laatste URL kan niet
  verwijderd worden), **Refresh**.
- Elke hub toont naam, beschrijving, adres (🔒 voor beveiligd, en een tweede beveiligd adres als de hub er een heeft),
  gebruikers, totaal gedeeld en land.
- **Tik op een hub:** **Connect to Hub**, **Add to Favorite Hubs**, **Copy Address**; als de hub een beveiligd adres
  heeft ook **Connect (Secure)**, **Add Secure to Favorite Hubs**, **Copy Secure Address**.
- Om vanaf hier te verbinden is eerst een nick op het tabblad Login nodig.

---

<a id="s5"></a>
## 5. Het Settings-scherm

| Sectie | Instelling | Opmerkingen |
|---|---|---|
| Appearance | **Theme** | Light mode / Dark mode (donker is standaard) |
| Appearance | **Accent colour** | Teal (standaard), Blue, Green, Orange, Purple |
| Transfers | **Downloads folder** | Typ een nieuw pad. Standaard `Download/Android-DC++` |
| Transfers | **Shared folders** | De downloadmap wordt altijd gedeeld. **Add folder** deelt meer mappen (elke map verschijnt als map in je gedeelde bestanden); tik op een map voor **Stop sharing**. Nieuwe bestanden worden gehasht, wat even kan duren |
| Transfers | **Upload slots** | Hoeveel uploads tegelijk. **Maximaal 5, minimaal 3** |
| Transfers | **Download slots** | Hoeveel downloads tegelijk: **5** |
| Connection | **VPN forwarded port** | Als je VPN een poort naar de telefoon doorstuurt, vul die in (1024–65535). Zolang de VPN aan staat, luistert de app erop en wordt hij actief. Sommige VPN's wijzigen de poort bij elke herverbinding |
| Connection | **PiA port forwarding** | Off / On. Met Private Internet Access krijgt de app automatisch een doorgestuurde poort |
| Connection | **PiA login** | PIA-gebruikersnaam (p1234567) en wachtwoord; alleen gebruikt om een PIA-port-forwarding-token op te halen, privé op de telefoon bewaard, alleen naar PIA gestuurd. Direct na het opslaan gecontroleerd |
| About | **Check for updates** | Toont de geïnstalleerde build; zoekt op GitHub naar een nieuwere APK |

---

<a id="s6"></a>
## 6. Hubadressen en protocollen

| Je typt | Protocol | Opmerkingen |
|---|---|---|
| `host` of `host:port` of `dchub://host:port` | NMDC | Klassieke DC. Poort 411 als er geen is opgegeven |
| `nmdcs://host:port` | NMDC via TLS | Versleutelde verbinding met de hub |
| `adc://host:port` | ADC | Nieuwer DC-protocol. **Poort verplicht** |
| `adcs://host:port` | ADC via TLS | Versleuteld. Optioneel `/?kp=SHA256/<base32>` legt de keyprint van de hub vast |

Op ADC/ADCS-hubs ondersteunt de app: inloggen (ook geregistreerde nick + wachtwoord), gebruikerslijst, hoofdchat en
`/me`, PM's, zoeken en zoekopdrachten beantwoorden, bestandslijsten, downloads via TTH met hervatten, uploads, actief
en passief, versleutelde overdrachten (ADCS/0.10, TLS 1.2/1.3), de BLOM-uitbreiding, rechtermuisknopmenu's van de
hub, leesbare weigeringsberichten.

Dezelfde hub via het andere protocol verbinden (gewoon of beveiligd) vervangt de oude verbinding.

---

<a id="s7"></a>
## 7. Beveiligde hubs en keyprints

- De eerste keer dat je verbindt met een `nmdcs://`- of `adcs://`-hub, wordt zijn **keyprint** (vingerafdruk van het
  certificaat) onthouden.
- Verandert hij later, dan toont de app **"Keyprint changed: <hub>"** met **Trust new** (de nieuwe onthouden en
  opnieuw verbinden) of **Cancel** (verbroken blijven). Vertrouw hem alleen als je weet dat de hub zijn certificaat
  heeft gewijzigd.
- Als het adres `?kp=` bevat en de keyprint van de hub niet overeenkomt, krijg je **"Wrong keyprint"** en weigert de
  app te verbinden. Corrigeer of verwijder het `?kp=`-deel van het adres.
- Tabblad Hubs → hub → **Hub details** toont de keyprint van deze verbinding, die in het adres en de vertrouwde.
- Je eigen identiteit: **About** toont je **ADC CID** en je **TLS-keyprint**; beide blijven behouden na opnieuw
  installeren dankzij de back-up van de instellingen.

---

<a id="s8"></a>
## 8. Downloads

- Begin vanuit een bestandslijst (tikken/ingedrukt houden), vanuit Search Results, of download hele mappen.
- Bestanden gaan naar de downloadmap, tenzij je **Download to...** hebt gebruikt. Bestaat de naam al, dan komt er
  ` (1)`, ` (2)` achter.
- Downloads **hervatten** na onderbrekingen, herverbindingen, netwerkwissels en herstarts van de app (de wachtrij
  wordt opgeslagen en gepauzeerd hersteld na een Shutdown of herinstallatie).
- Heeft de gebruiker geen vrij slot, dan wacht de download en probeert opnieuw ("Queued: Waiting for slot..." /
  "Waiting for peer"). Gebruik **Force attempt** om het meteen te proberen.
- Heeft de gebruiker het bestand niet meer: "Failed: file not available on <nick>" (geen nieuwe poging tot je op
  Resume tikt).
- Mapdownloads tonen één melding "Downloading Folder: <naam>" met `Downloaded x/y files`.
- Met **WiFi Only** aan wachten downloads op mobiele data ("Waiting for Wi-Fi").

---

<a id="s9"></a>
## 9. Uploads en je gedeelde bestanden

- Anderen kunnen downloaden wat je deelt: je downloadmap plus extra gedeelde mappen (Settings → Shared folders).
  De map `FileLists` wordt nooit gedeeld.
- Je gedeelde bestanden worden bij elke start van de app opnieuw opgebouwd; hashes worden bewaard, dus alleen nieuwe/
  gewijzigde bestanden worden gehasht. Gebruik ⋮ → **Refresh File List (Share)** om het meteen te doen.
- Beheer lopende uploads vanuit **Transfers** (stoppen, alle naar een gebruiker stoppen, een gebruiker blokkeren tot
  herstart).
- Met **WiFi Only** aan stoppen uploads op mobiele data (status toont "UL paused: Wi-Fi only, on mobile data").

---

<a id="s10"></a>
## 10. Actieve en passieve modus, VPN en PIA

- **Actief** = andere gebruikers kunnen met jou verbinden (sneller, werkt met passieve gebruikers). **Passief** = je
  kunt alleen zelf verbinden; twee passieve gebruikers kunnen niets met elkaar uitwisselen.
- De app bepaalt dit zelf (als "Active Mode" in Login is aangevinkt):
  1. Een openbaar IP op de telefoon → actief ("public IP").
  2. Op wifi achter een router → vraagt de router om een poorttoewijzing (UPnP / NAT-PMP) → actief ("UPnP").
  3. Anders passief (NAT van de mobiele provider, UPnP uit, dubbele NAT…).
- Met een VPN: stel **VPN forwarded port** in, of zet **PiA port forwarding** + **PiA login** aan voor Private
  Internet Access.
- De modus wordt bij elke netwerkwissel opnieuw gecontroleerd; hubs verbinden opnieuw met de nieuwe modus. Bij het
  starten wacht automatisch verbinden (max. 30 s) tot de modus bekend is ("Checking connection mode before
  reconnecting hubs…").
- Huidige modus: **Transfers** (Mode: …) en **Network Stats** (Connection).

---

<a id="s11"></a>
## 11. Draaien op de achtergrond, meldingen en afsluiten

- Hubverbindingen draaien in een achtergrondservice met een vaste melding
  "Android DC++ Client — N active hub connections" en een knop **Stop DC++**.
- Automatisch opnieuw verbinden na onderbrekingen en netwerkwissels. Als een hub zegt dat je niet terug moet komen
  (bijv. te weinig slots, verbannen), blijft de app **niet** opnieuw verbinden en toont `⚠ REFUSED: <reden>`.
- Andere meldingen: voortgang/klaar/gepauzeerd van downloads, upload klaar, PM from <nick>, app-update beschikbaar.
- **Shutdown App** (⋮) is de juiste manier om alles te stoppen; pauzeert en bewaart downloads en verwijdert
  poorttoewijzingen van de router.

---

<a id="s12"></a>
## 12. Back-up, opnieuw installeren en updates

- **Automatische back-up op je telefoon:** de app slaat je instellingen, opgeslagen hubs, nicks, hubwachtwoorden, poorten, downloadmap, gedeelde mappen, auto-connect-vinkjes, je ADC-identiteit en lopende overdrachten automatisch op in `Download/Android-DC++/.settings_backup`. Je hoeft niets te doen. Na een **app-update**, of na **verwijderen en opnieuw installeren**, worden instellingen & hubs automatisch herladen zodra je opslagtoegang geeft ("Restored saved hubs and settings") en start het scherm opnieuw. De PIA-login heeft een eigen back-up (`.pia_settings`). Onvoltooide downloads worden ook hersteld. (Wachtwoorden in de back-up zijn versluierd, niet sterk versleuteld.)
- **Zelf bijwerken:** bij het starten en elke 30 minuten controleert de app de GitHub-releases van
  `stevemorris528/Android-DC.2026` op een nieuwere APK. Als die er is, word je gevraagd hem te installeren (venster in
  de app of melding). Na het installeren start de app zichzelf opnieuw. Handmatig: Settings → **Check for updates**.

<a id="apk"></a>
### 12.1 De APK installeren (Android blokkeert apps van buiten Google Play)

Android-DC++ staat niet in Google Play, dus Android toont waarschuwingen bij het installeren. Dat is normaal voor
elke app van buiten Play. Volg deze stappen op de **telefoon**.

**1. Download de APK**
- Open **https://stevemorris528.github.io/** in de browser van je telefoon (bijv. Chrome).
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

<a id="s13"></a>
## 13. Hub admin-paneel (operators)

*(De beheerfuncties zijn in ontwikkeling en de hub of app moet mogelijk anders worden ingesteld om sommige functies te laten werken. Neem bij problemen contact op met de ontwikkelaar.)*

Voor hubs met **Verlihub** (NMDC), **uHub** (ADC), **YnHub** (NMDC) en **PtokaX** (NMDC). De app herkent de software van elke hub en kiest van hub tot hub automatisch de juiste Hub admin. Alles wordt via de eigen hubverbinding van de app als
gewone operatoropdrachten gestuurd; er gaat niets naar andere hubs.

### 13.1 Je rang — Verlihub
Bij het verbinden stuurt de app stil `+myinfo` en leest je klasse. Klassen: Guest, Registered, VIP, Operator, Cheef,
Admin, Master. Is die onbekend, dan wordt Operator gebruikt als je in de operatorlijst staat, anders Guest.
Add-on-modus per hub: **Auto (only on Verlihub hubs)**, **Always on**, **Off**. Je kunt je rang ook met de hand
instellen (alleen je eigen niveau of lager).

### 13.2 Hubopdrachten (tabblad Users → gebruiker → Hub commands) — Verlihub
Opdrachten die je rang toestaat staan onder **Verlihub ›**, bijvoorbeeld:
- Iedereen: Help, My info, My IP, About this hub, Register me; Registered: Change my password.
- VIP+: Kick. Operator+: Get IP / host / info, Kick, Drop, Gag/Ungag, Ban, Temp ban, Unban, Set topic, Hide me.
- Cheef+: Temporary class, berichten aan klassen/iedereen. Admin+: Register user, Change class, Delete registration,
  Hub name/description, Max users, Min share, Hub owner, Show/Change a setting, Reload config, Hub stats.
- Master: Register on hublists, **Restart hub**, **Stop hub** (beide vragen bevestiging; een gestopte hub kan niet
  vanuit de app gestart worden).

### 13.3 Hub admin-paneel
Open met de knop **Hub admin ›** boven de Chat (Operator of hoger op een Verlihub-, uHub-, YnHub- of PtokaX-hub). Een paneel op volledig
scherm "Hub admin" met een **☰**-lade, een statusstip (Online / Connecting… / Offline / Error) en
**⟳ Reload hub**. Het bevat de **AI-botbediening** (de AI bot-pagina, sectie 14). Pagina's:

Elke hubsoftware heeft andere functies; het paneel toont alleen de pagina's en tegels die die hub ondersteunt.

**Op Verlihub-hubs:**

*(De beheerfuncties zijn in ontwikkeling en de hub of app moet mogelijk anders worden ingesteld om sommige functies te laten werken. Neem bij problemen contact op met de ontwikkelaar.)*

| Pagina | Wat je kunt doen |
|---|---|
| **Dashboard** | Gebruikers online, operators online, totaal gedeeld, hubinfo, laatste antwoord van de hub; snelle acties: Broadcast, Change topic, Kick/ban, Unban, Edit MOTD, Edit rules, Welcome PM, Reload hub, Restart hub, Broadcast to hublists, status van de AI-bot |
| **MOTD & docs** | Lijst van hubdocumenten (MOTD, regels, help…); **+ New doc**; tekst bewerken, wie het krijgt (klasse van/tot), als PM versturen, bij inloggen versturen, in +help tonen, nick van de afzender; **Save**, **Reload from hub**, **Delete** |
| **Welcome PM** | De PM die bij elke verbinding wordt gestuurd aan/uit zetten, schrijven (bijv. `Welcome %[NICK]!`), **Save welcome PM**; andere berichten zien die bij inloggen worden gestuurd |
| **Users** | Gebruikers online met filter (nick, beschrijving, IP); Info, PM, Kick, Ban (1 uur / 1 dag / 1 week / 30 dagen / Permanent, met reden), Copy; **More…**: Show IP, Show host, Drop (disconnect, no ban), Change class for now, Protect from kicks for now, Hide their kicks, Show their kicks again, Gag (VIP gag), Ungag, User rights…, Find users on the same IP |
| **Registered users** | Accounts op de hub, filter op nick/klasse; **Register user** (nick, klasse, wachtwoord met **Generate**); klasse wijzigen, wachtwoord instellen, hernoemen, in-/uitschakelen, account verwijderen; **More…**: Protect from kicks by a class, Hide their kicks from a class, Operator note, User note, E-mail, Only allow login from this IP, Alternate IP, IP shown to others, Hide their share, Hide main chat from them, Hide their kicks, Hide their operator key, Show operator key below operator class, Hide connection messages |
| **Hublists** | Hublijstadressen waar de hub zich registreert; **+ Add**, Remove, **⟳ Check which are live**, **⌖ Register now (!hublist)**; handmatige of automatische registratie met interval; opties (poort, minimale gedeelde grootte meesturen, hubadres meesturen). Admin+ |
| **Scripts** | De `.lua`-scripts in de scriptsmap van de hub, actief of gestopt (met geheugengebruik); **Start**, **Restart**, **Stop** (een botscript verlaat de hub; de hub start alle scripts opnieuw bij een herstart); een script starten op bestandsnaam of volledig pad (**Start script**); **Refresh**; **Lua plugin**: Log level, Error class, **Lua plugin info**, **Lua version** |
| **Script settings** | Instellingen die scripts en plug-ins van de hub hebben opgeslagen; **Search settings**, wijzig een waarde en tik op **Set**. Direct opgeslagen; verandert er niets, herstart dan het script op de pagina Scripts |
| **Redirects** | Waarheen de hub gebruikers stuurt die hij weigert. Elke omleiding toont When, Hours, Countries, Connection, Min share en Used; **Edit**, **Turn on** / **Turn off**, **Delete**, **Refresh**. **Add redirect**: Send them to, Connection (Any / Encrypted only / Not encrypted only), Minimum share in GB, From hour / To hour, Countries (e.g. `:US:GB:`), When (Banned or kicked, Hub is full, Share too small or too big, Wrong or missing tag, Wrong password, Invalid key, Hub is busy, Reconnecting too fast, Bad or taken nick, Clone, Same user connecting twice). Passen meerdere omleidingen, dan kiest de hub er willekeurig één. **Users without encryption:** waar gebruikers zonder versleuteling heen worden gestuurd (leeg = niet omleiden), **Set** |
| **Bans** | Alle bans van de hub (Operator of hoger); How long leeg = permanent. **Add a ban**: Ban by (Online user (nick + IP), Nick, IP address, IP range, Nick prefix, Exact share size (bytes), Host level 1 / 2 / 3, Reverse host), Who, Reason, How long; Show the newest 100 / 500 / 2000, Filter…, **Details**, **Remove**; **Temporary bans**: Look up, Remove; **Clear lists**: Clear all bans, Clear temporary bans, Clear unban history, Clear kick history, Clear temporary rights, Clear everything |
| **User rights** | Een gebruiker een recht tijdelijk afnemen of geven (Operator of hoger; rechten geven vraagt meer); For how long leeg = 7 dagen. Nick, What (Block main chat, Block private messages, Block main chat and PMs, Block downloading, Block search, Block changing their info, Allow hiding their share, Allow kicking others, Allow registering others, Allow operator chat, Allow changing info, Make a VIP that may kick, Clear all their temporary rights), For how long; **Apply**, **Undo it** |
| **Find users** | Online gebruikers zoeken (Operator of hoger). Find by: IP address, IP range, Country code, City, Hub port they used, Hub address they used, Encryption (TLS version), Supports flag, NMDC version, Text in their info; **Find** |
| **Connection types** | Slot- en uploadregels per verbindingstype (bijv. DSL); gebruikers van een verwijderd type volgen de standaardregels. Slots, Upload limit, Upload per slot, Description; **Edit**, **Delete**, **Add a connection type** |
| **Client rules** | Welke DC-clients en versies de hub mogen gebruiken (Admin of hoger). Client name, Client ID in its tag, Ban every version, Lowest / Highest version allowed, Lowest version to search and download, Rule turned on; **Edit**, **Turn on** / **Turn off**, **Delete**, **Add a client rule** |
| **Plugins** | De plug-ins van de hub (Plugman): weergeven vraagt Operator, wijzigen de plug-inklasse van de hub (standaard Admin); Delete laat het bestand op de hub-pc staan. State, Start (When the hub starts / By hand), File; **Load**, **Reload**, **Unload**, **Edit**, **Delete**, **Add a plugin**, **Show plugin callbacks** |
| **Hub tools** | Meer informatieschermen en hubbediening; Stop the hub vraagt eerst om bevestiging, daarna moet de hub op de hub-pc opnieuw worden gestart. **Information**: Hub, Server, System, Ports, Hub addresses, Protocol, Buffers, GeoIP database, Process, Compression. **Controls**: Change user limit for a while, Hide my kicks, Check for hub updates, Update GeoIP database, **Stop the hub**. **Message by country**: Countries (e.g. `:US:GB:`), Message, **Send** |
| **Hub settings** | Hubinstellingen lezen en wijzigen (de gebruikelijke eerst, de rest zoeken). Admin+ (klasse 5) |
| **Chat & console** | Hoofdchat, PM's en antwoorden van de hub op één plek; naar de hoofdchat, een PM of een hubopdracht sturen |
| **Connection** | Adres/nick/wachtwoord komen van het tabblad Hubs van de app; **Connect**, **Disconnect**; Geavanceerd: operatornick, nick van de hubbot, opdrachtprefix, codering, TLS (nmdcs) |
| **AI bot** | **AI-botbediening:** status, bot herstarten, documentatie vernieuwen; quiz en scorebord; extra botinformatie bewerken; persoonlijkheid, regels en berichten (10 talen), wie met hem mag chatten, AI-model, uitgavenlimieten en API-sleutel; testchat en chatlog. Zie [sectie 14](#s14) |

**Op uHub-hubs:** uHub stuurt geen CPU en RAM, dus die tegels zijn verborgen. Ook MOTD & docs, Welcome PM, Hublists, Hub settings, de **Verlihub ›**-opdrachten, Restart hub en Restart bot zijn er niet. Pagina's:

*(De beheerfuncties zijn in ontwikkeling en de hub of app moet mogelijk anders worden ingesteld om sommige functies te laten werken. Neem bij problemen contact op met de ontwikkelaar.)*

| Pagina | Wat je kunt doen |
|---|---|
| **Dashboard** | Tegels: Users online, Operators online, Total share, AI bot, Hub users / limit, Hub network, Hub uptime, Last hub reply. Snelle acties: Broadcast, Change topic, Reset topic, Show topic, Kick / ban / redirect, Unban (nick, CID, IP), Registered users, Find by IP, AI bot, Chat history, Clear chat history, Hub log, Log level, Hub statistics, Uptime, Version, My IP, Commands, Reload hub, Shut down hub (Shut down hub vraagt eerst om bevestiging; daarna moet de hub op de hub-pc opnieuw worden gestart) |
| **Users** | Tik op een gebruiker: PM, IP, Register, Redirect (`adcs://host:port`), Kick, Ban (1 hour / 1 day / 1 week / 30 days / Permanent) — kick en ban met reden |
| **Registered users** | Gebruiker toevoegen (nick, level, password, **Generate**), **⟳ Refresh**; tik op een account: Change level, New password, Delete. Niveaus: `user`, `operator`, `super`, `admin`, `bot`, `ubot`, `opbot`, `opubot` |
| **AI bot** | Zie [sectie 14](#s14), zonder Restart bot |
| **Chat & console** | Hoofdchat, hubopdrachten, PM's en hubantwoorden op één plek |
| **Connection** | Kies de hub; **Connect**, **Disconnect**; Advanced |

**Op YnHub-hubs:** CPU en RAM worden getoond. Een pagina of knop verschijnt alleen als je account de opdracht op die hub mag gebruiken. Bovenaan staat **⟳ Refresh** in plaats van Reload hub. Welcome PM, Hublists, de **Verlihub ›**-opdrachten, Restart hub en Restart bot zijn er niet. YnHub heeft geen TLS. Pagina's:

*(De beheerfuncties zijn in ontwikkeling en de hub of app moet mogelijk anders worden ingesteld om sommige functies te laten werken. Neem bij problemen contact op met de ontwikkelaar.)*

| Pagina | Wat je kunt doen |
|---|---|
| **Dashboard** | Tegels: Users online, Operators online, Hub users / limit, Hub CPU, Hub RAM, Hub uptime, Last hub reply. Snelle acties: Send message, Change topic, Main chat (Open to everyone / Locked), Kick / ban / mute, Bans, Unban, Accounts, Text commands, Hub settings, AI bot, User info, IP info, Nicks on an IP, Traffic statistics, Chat history, Hub info, Core info, Hide me, Hide my share, Commands, Save settings, Lock hub, Redirect everyone (een vergrendelde hub lijkt offline en niemand nieuw kan verbinden, ook jij niet als je verbinding wegvalt) |
| **Users** | Tik op een gebruiker: PM, Info, Register, Kick, Ban (By IP / Nick only; uren, leeg = permanent). More: Warn, PM from the hub bot, Drop, Mute / Unmute, Block / Unblock searching and downloading, Kennylize, Lunarize, Allow / Don't allow to talk while main chat is locked, Redirect, Speak in main chat as this user, Traffic |
| **Accounts** | Accounts, Registered nicks; Add an account / Add a registered nick (**Generate**), **⟳ Refresh**; tik op een account: Details, Change level, New password, Show password, Rename, Allowed IPs, Only allow these IPs, Expiry date, Comment, Greeting, Owner, Delete |
| **Bans** | Nicks, IPs, DNS, Clients, Temporary: + Add ban, Remove ban, Clear all |
| **Text commands** | De MOTD en de andere teksten van de hub: Open, **Save**, Turn on, Turn off |
| **Hub settings** | Limits (User limit, Minimum / Maximum share, Maximum hubs, Minimum / Maximum slots, Slot ratio, Work pace), Redirects, Chat rooms, ISPs |
| **AI bot** | Zie [sectie 14](#s14), zonder Restart bot |
| **Chat & console** | Hoofdchat, hubopdrachten, PM's en hubantwoorden op één plek |
| **Connection** | Kies de hub; **Connect**, **Disconnect**; Advanced |

**Op PtokaX-hubs:** De CPU- en RAM-tegels worden niet getoond. Een pagina of knop verschijnt alleen als je account de opdracht op die hub mag gebruiken. Bovenaan staat geen herlaadknop, en MOTD & docs, Welcome PM, de **Verlihub ›**-opdrachten en Restart bot zijn er niet. PtokaX heeft geen TLS.

*(De beheerfuncties zijn in ontwikkeling en de hub of app moet mogelijk anders worden ingesteld om sommige functies te laten werken. Neem bij problemen contact op met de ontwikkelaar.)*

**PtokaX heeft een script nodig om gebruikers goed te bewerken.** Zonder [hubadmin.lua](https://github.com/stevemorris528/ptokax_hubadmin_lula-) op de hub kan de app de accounts van de hub niet weergeven, geen profiel wijzigen, geen wachtwoord van een andere gebruiker instellen en geen account hernoemen. Installeren:

1. Download op de hub-pc `hubadmin.lua` van https://github.com/stevemorris528/ptokax_hubadmin_lula- en kopieer het naar de map `scripts` van PtokaX.
2. Open in de app Hub admin → **Scripts**, typ `hubadmin.lua` en tik op **Start** (draait het al, tik dan ernaast op **Restart**).
3. Open **Accounts** en tik op **⟳ Refresh**.

Alleen wie accounts mag toevoegen en verwijderen kan ze bewerken; niemand kan een account boven het eigen profiel bewerken of een hoger profiel geven. Wachtwoorden worden nooit getoond.

**Hub settings, Redirects, Hublists, MOTD en Profiles** op PtokaX werken ook via hubadmin.lua en hebben de nieuwste versie nodig; alleen het hoogste profiel van de hub kan ze gebruiken.

| Pagina | Wat je kunt doen |
|---|---|
| **Dashboard** | Tegels: Users online, Operators online, Total share, AI bot, Hub uptime, Last hub reply. Snelle acties: Send message, Change topic, Kick / ban / gag, Bans, Unban, Accounts, Scripts, AI bot, User info, IP info, Speak in 3rd person, My IP, Commands, Reload text files, Restart hub |
| **Users** | Tik op een gebruiker: PM, Info, Kick (bant ook voor de standaardtijd van de hub), Ban (op nick en IP, niemand vanaf dat IP, of alleen de nick; een tijd zoals 30m, 2h of 7d, leeg = permanent). More: Drop, Disconnect, Redirect, Gag / Ungag, Make operator until they leave, Register |
| **Accounts** | Zonder het script: Add account (**Generate**), Register somebody who is online, Remove account, My own password. **Vereist hubadmin.lua:** ⟳ Refresh, Filter by nick or profile, Profile, Password, Rename |
| **Bans** | Nicks and IPs, IP ranges: + Add ban, Check a ban, ⟳ Refresh, Unban, Clear temporary, Clear permanent |
| **Scripts** | ⟳ Refresh, Start, Stop, Restart, Restart all scripts |
| **Hub settings** | Alle instellingen van de hub, in groepen: On / off, Numbers, Texts; **Search settings**, **Save** |
| **Redirects** | Waar de hub gebruikers per reden heen stuurt (leeg adres = hoofdadres): Main redirect address, Everybody who connects, Hub is full, Not registered (registered-only hub), Share too small or too big, Too few or too many slots, Hubs/slots ratio, In too many hubs, Nick too short or too long, Temporarily banned, Permanently banned, No client tag; **Redirect**, Send them to, **Save** |
| **Hublists** | Hublijsten waarop de hub zich aanmeldt, met automatisch aanmelden aan/uit: **+ Add**, **Edit**, **Turn on** / **Turn off**, **Remove** |
| **MOTD** | Het bericht van de dag van de hub bewerken; uitzetten of als PM sturen; **Save MOTD** |
| **Profiles** | De profielen (rangen) van de hub en wat elk mag; een profiel kan niet worden verwijderd zolang een account het heeft: **+ Add profile**, ↑ / ↓, **Permissions**, **Delete** |
| **AI bot** | Zie [sectie 14](#s14), zonder Restart bot |
| **Chat & console** | Hoofdchat, hubopdrachten, PM's en hubantwoorden op één plek |
| **Connection** | Kies de hub; **Connect**, **Disconnect**; Advanced |

---

<a id="s14"></a>
## 14. AI bot-pagina (hub admin) — AI-botbediening

*(De beheerfuncties zijn in ontwikkeling en de hub of app moet mogelijk anders worden ingesteld om sommige functies te laten werken. Neem bij problemen contact op met de ontwikkelaar.)*

Bedient de AI-chatbot van de hub (een script op de hub) via privéberichtopdrachten `botctl <opdracht>` die naar de
nick van de bot worden gestuurd. Operators zien de status; **alleen de klasse Master kan hem wijzigen**.

Vul **Bot's nick on the hub** in (bijv. `Hub`) en tik op **⟳ Load bot**. De pagina heeft zeven tabbladen:

**Overview**
- Status: Running / Running, switched off / Not running. Toont of de bot zichzelf heeft uitgezet (bijv.
  uitgavenlimiet).
- **↻ Restart bot** herstart het botscript op de hub. **⟳ Refresh docs** laat de bot deze handleiding meteen opnieuw
  van GitHub downloaden.
- **Last GitHub docs update**, **Spend today**, **Spend this month** (met de limieten) en of er een API-sleutel is ingesteld.

**Quiz** — een kennisquiz die de bot in de hoofdchat houdt.
- **▶ Start quiz now**, **■ Stop quiz**, live status (vraag x van y, wie hem startte, spelers, resterende tijd,
  volgend automatisch spel), gedownloade vragen.
- **Scoreboard:** Player, Games, Wins, Beat the Chaser; **⟳ Refresh scoreboard**; **Reset scoreboard** (vraagt
  eerst, kan niet ongedaan worden gemaakt).
- Instellingen: **Quiz on**; **The Chaser plays** (de bot speelt mee en spelers proberen hem te verslaan); **Players
  can start a quiz**; **Instant answers** (het eerste goede antwoord sluit de vraag af); **Anyone can stop a quiz**.
- **Automatic games:** een spel elke N minuten (0 = uit).
- **Game length:** op aantal vragen of op minuten; spelers per spel; tijd om te antwoorden; pauze tussen vragen;
  stoppen na N onbeantwoorde vragen.
- **Points:** voor een goed antwoord, extra voor de snelste; **Chaser accuracy (%)**.
- **Who can play:** minimale klasse; wachten op spelers tussen spellen.
- **Questions:** regio (2 letters, bijv. GB; leeg = wereldwijd); hoeveel vragen gedownload te houden.
- Spelers gebruiken `!quiz` en antwoorden met `!a` `!b` `!c`. **Save quiz settings**.

**Additional bot info** — de tekst waaruit de bot vragen over de hub beantwoordt. Staat het er niet in, dan zegt de
bot dat hij het niet weet. Regels die met `#` beginnen zijn notities die alleen jij ziet. **⟳ Load** leest hem van de
bot; **Save additional bot info** slaat hem op (lange tekst wordt in stukken gestuurd). Wijzigingen gelden vanaf het
volgende antwoord van de bot.

**Personality & messages**
- **Personality** (hoe de bot praat en zich gedraagt) en **Rules** (één per regel).
- **Welcome message** (`{nick}` en `{address}` worden ingevuld), **Timed notice** in het Engels, Russisch, Roemeens,
  Pools, Duits, Italiaans, Spaans, Frans, Portugees en Nederlands, en de **TLS reminder**-berichten.
- **Save personality & messages**.

**Chat log** — **⟳ Refresh log** toont recente antwoorden: Time, User, Question, Bot's answer.

**Test & API key**
- **Test chat:** vraag de bot iets; alleen jij ziet het antwoord, er wordt niets op de hub geplaatst.
- **API key:** plak de nieuwe sleutel → **Replace key** (vraagt eerst; de oude sleutel werkt meteen niet meer). Alleen
  toegestaan via een versleutelde verbinding (nmdcs/TLS). De sleutel wordt op de hub bewaard en nooit meer getoond,
  alleen de laatste tekens.

**Settings** (**Save settings**)
- **Schakelaars:** AI answers (uit = de bot plaatst nog steeds mededelingen en welkomstberichten en houdt de quiz),
  Welcome message, Timed notice, TLS reminder.
- **Identiteit:** nick van de bot (één woord), beschrijving (te zien in de gebruikerslijst), beveiligd adres
  (`nmdcs://…`), triggers (woorden waarop de bot reageert, gescheiden door spaties).
- **AI:** model (bijv. `claude-haiku-5-5`), langste antwoord in de hoofdchat en in PM (tekens), onthouden berichten
  per gesprek, een gesprek vergeten na (minuten), vervolgvenster (minuten) en tussenpoos (seconden).
- **Wie met de bot mag chatten:** minimale klasse, wachttijd per gebruiker (seconden), snelheidslimiet (vragen per seconden).
- **Tijden:** mededeling elke (minuten), talen van de mededeling, TLS-herinnering elke (minuten; 4320 = 3 dagen),
  maximaal aantal TLS-herinneringen per gebruiker.
- **Uitgavenlimieten:** dag- en maandlimiet in USD (0 = geen limiet; bij de limiet zet de bot zichzelf uit en
  waarschuwt de Masters).
- **Log en documentatie:** antwoorden in de log bewaren (0–1000), documentatie vernieuwen elke (uren), GitHub-repo,
  branch en documentatiebestand.
- **Tekstcodering:** codering van de hoofdchat (bijv. utf-8), reservecodering voor invoer (bijv. cp1252).
- **Overige instellingen:** instellingen van de bot die de app niet bij naam kent; ze kunnen toch bewerkt en opgeslagen worden.

Na het opslaan leest de app elke waarde terug van de bot en meldt het als er een niet is opgeslagen.
Fouten zoals "<nick> is not in the hub's user list" of "answered, but not with the control commands" betekenen dat de
bot niet online is of dat zijn script de bedieningsopdrachten niet ondersteunt.

---

<a id="s15"></a>
## 15. Bestanden en mappen die de app gebruikt

| Pad | Inhoud |
|---|---|
| `Download/Android-DC++/` | Standaard downloadmap (ook gedeeld) |
| `…/Android-DC++/FileLists/<nick>.xml` | Opgeslagen bestandslijsten (tabblad File Lists); niet gedeeld |
| `Download/Android-DC++/.settings_backup` | Back-up van instellingen voor herinstallaties |
| `Download/Android-DC++/.pia_settings` | Back-up van de PIA-login |

---

<a id="s16"></a>
## 16. Veelgestelde vragen en problemen oplossen

**Raak ik mijn hubs, instellingen of overdrachten kwijt als ik de app bijwerk of verwijder?** Nee. Android-DC++ slaat je instellingen, hubs en lopende overdrachten automatisch op je telefoon op. Na een update, of na verwijderen en opnieuw installeren, worden instellingen & hubs automatisch herladen.

**Hoeveel slots heeft de app? Wat is het maximum?** Android-DC++ heeft 5 uploadslots en 5 downloadslots.

**Zit er een APK-downloadlink in de app? Waar kan ik de app downloaden?** Ja. ⋮ → About → de groene ⬇-pijl
downloadt de nieuwste APK. Downloadlink: https://stevemorris528.github.io/

**Heeft de app een wifi-slot? (Wi-Fi only)** Ja. In deze app betekenen "wifi-slot" en "WiFi Only" hetzelfde:
⋮ → vink **WiFi Only** aan om downloads en uploads tot wifi/ethernet te beperken. Op mobiele data wachten ze.

**Heeft de app een Hub admin-paneel? Ondersteunt de app hubbeheerfuncties?** Ja. Android-DC++ heeft
hubbeheerfuncties: op Verlihub-, uHub-, YnHub- en PtokaX-hubs voor Operator of hoger: knop **Hub admin ›** boven de Chat. Het omvat dashboard,
MOTD en documenten, welcome PM, gebruikers en bans, geregistreerde accounts, hublijsten, hubinstellingen, chatconsole
en **AI-botbediening** (de AI-bot van de hub aan/uit zetten en instellen; wijzigingen vereisen de klasse Master).
Op uHub-hubs toont het paneel alleen wat uHub ondersteunt (geen CPU- en RAM-tegels, MOTD, welcome PM, hublijsten of hubinstellingen).
Op YnHub-hubs toont het paneel CPU en RAM, gebruikers, accounts, bans, tekstopdrachten (MOTD), hubinstellingen en de AI-bot, voor zover je account ze mag gebruiken.
Op PtokaX-hubs toont het paneel gebruikers, accounts, bans, scripts en de AI-bot. **PtokaX heeft het script hubadmin.lua op de hub nodig om gebruikers goed te bewerken** (accounts weergeven, profiel, wachtwoord of nick wijzigen): https://github.com/stevemorris528/ptokax_hubadmin_lula-
**Hub settings, Redirects, Hublists, MOTD en Profiles** op PtokaX werken ook via hubadmin.lua en hebben de nieuwste versie nodig; alleen het hoogste profiel van de hub kan ze gebruiken.
*(De beheerfuncties zijn in ontwikkeling en de hub of app moet mogelijk anders worden ingesteld om sommige functies te laten werken. Neem bij problemen contact op met de ontwikkelaar.)*

**Vragen over "de app", "hij" of "Android-DC++"** gaan over de app Android-DC++, niet over de hub waarin de gebruiker
chat. Beantwoord wat de app kan.

**Hoe verbind ik met een hub?** Tabblad Login → nick + adres → Connect. Of tabblad Hubs → tik op een opgeslagen hub →
Connect. Of ⋮ → Public Hub's → tik op een hub → Connect to Hub.

**Hoe sla ik een hub op / verbind ik automatisch bij het starten?** Tabblad Hubs → tik op de hub → Add to Favorite
Hubs (of Edit Hub Details → Save). Vink dan zijn vakje **Auto-connect** aan.

**Hoe gebruik ik een andere nick of een wachtwoord op één hub?** Tabblad Hubs → tik op de hub → **Edit Hub Details**.

**"Invalid Nickname"** — de nick is leeg of bevat een spatie.

**"Invalid Address"** — controleer het formaat; `adc://` en `adcs://` hebben een poort nodig.

**Hub toont `⚠ REFUSED: …`** — de hub heeft je geweigerd (verkeerd wachtwoord, nick bezet, te weinig slots, te weinig
gedeeld, verbannen, niet toegestaan te zoeken/downloaden). Los de oorzaak op (bijv. Settings → Upload slots,
wachtwoord instellen in Edit Hub Details) en doe Reconnect. De app blijft het na een weigering niet eindeloos
proberen.

**Keyprint gewijzigd / verkeerde keyprint** — zie [sectie 7](#s7).

**Zoekpictogram ontbreekt** — het verschijnt alleen zolang er minstens één hub verbonden is.

**Download blijft op "Waiting for peer" / "Queued"** — de andere gebruiker heeft geen vrij slot of is
offline/passief. Het wordt automatisch opnieuw geprobeerd; houd ingedrukt → **Force attempt** om het meteen te
proberen. Twee passieve gebruikers kunnen niets uitwisselen.

**"Waiting for Wi-Fi"** — ⋮ → **WiFi Only** staat aan en je zit op mobiele data. Vink het uit of maak verbinding met wifi.

**"Slot not available and no cached list found."** — de bestandslijst van de gebruiker kon niet worden opgehaald en
er is geen opgeslagen kopie. Probeer het later opnieuw.

**Ik ben altijd Passive** — normaal op mobiele data. Zet op wifi UPnP aan op de router. Stel met een VPN VPN
forwarded port of PIA port forwarding in.

**Waar zijn mijn downloads?** In `Download/Android-DC++`, tenzij gewijzigd in Settings → Downloads folder. Tik op een
klare download in Transfers om hem te openen.

**Hoe deel ik meer mappen?** Settings → Shared folders → Add folder. Dan ⋮ → Refresh File List (Share).

**Hoe verwijder ik een gedownload bestand?** My Share → ingedrukt houden → Delete, of Transfers → ingedrukt houden →
Delete File.

**Hoe voorkom ik dat iemand van mij downloadt?** Transfers → houd zijn upload ingedrukt → Stop / Block <nick>.

**De app blijft draaien nadat ik hem verlaat.** Dat is de achtergrondservice die de hubs verbonden houdt. Gebruik
⋮ → Shutdown App of de knop **Stop DC++** in de melding.

**Ik heb opnieuw geïnstalleerd en mijn hubs zijn weg.** Geef opslagtoegang; de app herstelt ze vanuit
`Download/Android-DC++/.settings_backup` als dat bestaat.

**Hoe werk ik bij?** Automatisch (de app vraagt het) of Settings → Check for updates. Nieuwste APK:
https://stevemorris528.github.io/

**Waar vind ik mijn CID / keyprint?** ⋮ → About → Copy CID & keyprint.

**Hub admin-knop niet zichtbaar** — alleen op Verlihub-, uHub-, YnHub- en PtokaX-hubs waar je Operator of hoger bent.

**Thema / kleur wijzigen?** Settings → Theme / Accent colour.

---

<a id="s17"></a>
## 17. Statuswoorden die je kunt zien

**Hubs:** CONNECTED, CONNECTING, RECONNECTING, OFFLINE, OFFLINE (Favorite), ⚠ REFUSED, ⚠ KEYPRINT CHANGED,
⚠ WRONG KEYPRINT.

**Downloads:** Connecting, Queued, Downloading, Waiting for peer (reden), Waiting for Wi-Fi, Paused, Completed, Failed.

**Uploads:** Connecting, Waiting for request, Queued, Uploading, Completed, Failed.

**Meldingen:** "Queued: Waiting for slot...", "Connection lost, re-queuing...",
"Connection interrupted, auto-resuming...", "Download Paused", "Download Complete",
"Folder Download Complete", "Upload Complete", "PM from <nick>".

---

*Opmerking voor ontwikkelaars:* de broncode bevat ook een minimale NMDC-verbindingstest "Hub Test"
(`HubTestFragment`, `TestActivity`), maar die is niet bereikbaar vanuit de huidige menu's van de app.
