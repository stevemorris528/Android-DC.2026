# Android DC++ (2026) — Funkcje aplikacji i instrukcja obsługi

Języki: [English](APP_GUIDE.md) · [Română](APP_GUIDE.ro.md) · **Polski** · [Русский](APP_GUIDE.ru.md) · [Deutsch](APP_GUIDE.de.md) ·
[Italiano](APP_GUIDE.it.md) · [Español](APP_GUIDE.es.md) · [Français](APP_GUIDE.fr.md) · [Português](APP_GUIDE.pt.md) · [Nederlands](APP_GUIDE.nl.md) · [Magyar](APP_GUIDE.hu.md)

**Instalacja aplikacji:** zobacz [12.1 Instalacja APK](#apk) (jak ominąć Google Play Protect).

Nazwy przycisków, kart i menu są po angielsku, tak jak w aplikacji.

Instrukcja dla użytkowników, napisana na podstawie kodu źródłowego, wersja **2.1.0** (widoczna w About jako `2.1.0.<build>`).

- **Co to jest:** klient Direct Connect (DC++) na Androida. Łączysz się z hubami, czatujesz, widzisz innych
  użytkowników, przeglądasz ich udostępnione pliki, pobierasz i wysyłasz oraz piszesz prywatne wiadomości.
- **Na bazie:** oryginalnego projektu open-source AnDCpp (Anish Shankar, Lakshminarayanan Srinivasan,
  Madhavan Malolan). Dalszy rozwój: stevemorris528 (PuffingMad).
- **Licencja:** GNU GPL v3.0.
- **Strona główna:** https://stevemorris528.github.io/
- **Automatyczny zapis:** ustawienia, huby i trwające transfery są automatycznie zapisywane w telefonie. Po aktualizacji aplikacji albo odinstalowaniu i ponownej instalacji ustawienia i huby są automatycznie wczytywane ponownie. Zobacz [sekcję 12](#s12).
- **Wymaga:** Androida 4.1 lub nowszego. Szyfrowane transfery między użytkownikami wymagają Androida 5 lub nowszego.

---

## Spis treści

1. [Szybki start](#s1)
2. [Układ ekranu: karty i menu ⋮](#s2)
3. [Karty po kolei](#s3)
4. [Menu ⋮](#s4)
5. [Ekran Settings](#s5)
6. [Adresy hubów i protokoły](#s6)
7. [Bezpieczne huby i keyprinty](#s7)
8. [Pobieranie](#s8)
9. [Wysyłanie i twój udział](#s9)
10. [Tryb aktywny i pasywny, VPN i PIA](#s10)
11. [Praca w tle, powiadomienia i wyłączanie](#s11)
12. [Kopia zapasowa, ponowna instalacja i aktualizacje](#s12)
13. [Panel Hub admin (operatorzy)](#s13)
14. [Strona AI bot (hub admin) — sterowanie botem AI](#s14)
15. [Pliki i foldery używane przez aplikację](#s15)
16. [FAQ i rozwiązywanie problemów](#s16)
17. [Komunikaty stanu, które możesz zobaczyć](#s17)

---

<a id="s1"></a>
## 1. Szybki start

1. Otwórz aplikację. Zezwól na **dostęp do pamięci** (potrzebny do pobierania i przywracania ustawień) i pozwól jej
   **ignorować optymalizację baterii** (utrzymuje połączenia z hubami w tle).
2. Przejdź do karty **Login**. Wpisz **Nickname** (bez spacji) i **Hub Address**, np. `hub.example.com:411`
   lub `adcs://hub.example.com:2780`.
3. Stuknij **Connect**. Pojawi się okno "Connecting..."; gdy hub działa, przycisk pokaże na chwilę **Connected**
   i otworzy się **Chat** huba.
4. W **Users** zobaczysz, kto jest online; stuknij użytkownika → **Get file list**, aby przeglądać jego pliki,
   przytrzymaj plik → **Download**.
5. Postęp śledzisz w **Transfers**. Gotowe pliki są w `Download/Android-DC++` (można zmienić w Settings).
6. Aby znaleźć huby: menu ⋮ → **Public Hub's**. Aby szukać plików na wszystkich połączonych hubach:
   **ikona 🔍** na górnym pasku (widoczna, gdy połączony jest co najmniej jeden hub).
7. Aby całkowicie zamknąć aplikację: menu ⋮ → **Shutdown App** (przycisk Wstecz nie zatrzymuje połączenia w tle).

Przy pierwszym uruchomieniu dodawany jest domyślny zapisany hub (`nmdcs://bigbuds.servebeer.com:1069`).

---

<a id="s2"></a>
## 2. Układ ekranu: karty i menu ⋮

Górny pasek pokazuje nazwę aplikacji, **ikonę wyszukiwania** (tylko gdy hub jest połączony), **kopertę PM ✉**
(tylko gdy otwarty jest prywatny czat, z plakietką liczącą nieprzeczytane PM; zob. [3.12](#s3-12)) oraz **menu ⋮**.
Poniżej jest rząd **kart**; przesuwaj w lewo/prawo albo stuknij nazwę karty.

Karty po kolei (niektóre pojawiają się tylko w razie potrzeby):

| Karta | Kiedy jest widoczna | Do czego służy |
|---|---|---|
| **Welcome** | Zawsze | Podsumowanie stanu i przyciski skrótów |
| **Login** | Zawsze | Wpisujesz nick + adres huba, łączysz się |
| **Hubs** | Zawsze | Zapisane i połączone huby, opcje każdego huba |
| **Chat** | Gdy hub jest połączony/łączy się | Główny czat huba |
| **Users** | Gdy hub jest połączony/łączy się | Użytkownicy online na tym hubie |
| **Search Results** | Po wyszukiwaniu | Wyniki ze wszystkich połączonych hubów |
| **Transfers** | Zawsze | Pobierania i wysyłania z prędkością i postępem |
| **Network Stats** | Zawsze | Sumy pobrane/wysłane, tryb połączenia |
| **File Lists** | Zawsze | Zapisane listy plików użytkowników (przeglądanie offline) |
| **My Share** | Zawsze | Przeglądanie / usuwanie udostępnianych plików |
| **<nick>'s FileList** / **<nick> (Offline)** | Gdy otworzysz listę plików | Przeglądanie plików użytkownika; każdy folder otwiera się jako nowa strona |
| **PM: <nick>** | Gdy otwarty jest prywatny czat | Prywatne wiadomości (jedna strona na osobę) |

**Przycisk Wstecz:** przechodzi o jedną kartę w lewo. Na pierwszej karcie naciśnij Wstecz dwa razy, aby wyjść z
ekranu ("Please press back again to exit"). Wyjście z ekranu **nie** rozłącza hubów; użyj **Shutdown App**.

---

<a id="s3"></a>
## 3. Karty po kolei

### 3.1 Welcome
Pokazuje jedno z:
- "Connected to <hub>" / "Connected to N hubs" z przyciskami **Open <hub>/Open Hubs** i **Connect to another Hub**.
- "You have N saved hubs." z **View Saved Hubs** i **Connect to new Hub**.
- "No hubs added yet." z **Add and Connect to a Hub**.

Przyciski przenoszą do karty Hubs lub Login.

### 3.2 Login
Pola:
- **Nickname** — nie może być pusty i nie może zawierać spacji.
- **Hub Address (IP:Port)** — dowolna forma z [sekcji 6](#s6).
- **Description** (opcjonalnie) — widoczny obok twojego nicka. Używany na każdym hubie, który nie ma własnego opisu
  (ustaw osobny dla huba w Hubs → Edit Hub Details).
- Pole **Active Mode (Requires Open Port)** — zezwala na tryb aktywny; aplikacja i tak sama sprawdza, czy naprawdę
  może być aktywna, i w razie potrzeby przechodzi na pasywny ([sekcja 10](#s10)).
- **Download Folder** — pokazuje, gdzie zapisywane są pliki (zmiana w Settings).
- Przycisk **Connect**.

Wpisany nick i adres są zapamiętywane. Możesz połączyć kilka hubów naraz: wpisz inny adres i ponownie stuknij
Connect. Błędy: "Invalid Nickname", "Invalid Address", "Please connect to the internet!".

### 3.3 Hubs
Lista wszystkich **zapisanych** i **połączonych** hubów, posortowana A–Z według adresu.

Każdy wiersz pokazuje:
- Nazwę huba (lub adres) z zielonym **✓**, jeśli to zapisany/ulubiony hub.
- Adres, protokół (🔒 dla bezpiecznego) i stan: `CONNECTED`, `CONNECTING`, `RECONNECTING`, `OFFLINE`,
  `⚠ REFUSED: <powód>`, `⚠ KEYPRINT CHANGED`, `⚠ WRONG KEYPRINT`.
- `Users: N | Tag: <tag twojego klienta>` przy połączeniu albo `Protocol: …` offline.
- Pole **Auto-connect** (tylko zapisane huby) — zaznacz, aby hub łączył się automatycznie przy starcie aplikacji.
  Nowe zapisane huby są niezaznaczone.
- Przycisk **Open** (przy połączeniu/łączeniu) — otwiera Chat tego huba.

**Stuknij lub przytrzymaj hub**, aby otworzyć menu opcji:

| Opcja | Widoczna gdy | Co robi |
|---|---|---|
| Keyprint warning… | Bezpieczny hub miał problem z keyprintem | Ponownie pokazuje ostrzeżenie z Trust new / Cancel |
| Connect | Nie połączony | Łączy z nickiem zapisanym dla tego huba, inaczej z nickiem z Login |
| Reconnect | Połączony / łączy się | Zrywa i ponownie otwiera połączenie |
| Disconnect Hub | Połączony / łączy się | Opuszcza hub; zostaje on na liście |
| Delete Hub | Zawsze | Rozłącza i usuwa go z zapisanych hubów |
| Add to Favorite Hubs | Jeszcze nie zapisany | Zapisuje hub |
| Edit Hub Details | Zawsze | Edycja **adresu**, **nicka dla tego huba**, **hasła huba** (zarejestrowane nicki), **opisu** (widocznego obok twojego nicka) i **połączenia** (twoje łącze internetowe, np. Cable, DSL, 100; widoczne na hubie po twoim tagu; gdy hub jest połączony, zmiana jest wysyłana od razu). Każde pole ma etykietę nad sobą: Hub address, Nick, Password, Description, Connection. Save zapisuje też hub. |
| Hub details | Zawsze | Adres, protokół, nazwa, stan, oprogramowanie huba, keyprinty. Przycisk **Copy**. |

Jeśli dla huba nie ustawiono nicka (tu ani w Login), Connect najpierw otwiera Edit Hub Details.

### 3.4 Chat (główny czat huba)
- Pokazuje główny czat wybranego huba (przy kilku połączonych hubach zostaje na tym, który wybrałeś).
- Pisz w **Type a message...** i stuknij **Send** (albo Send/Enter na klawiaturze). `/me` działa na hubach ADC.
- Przycisk **Hub admin ›** pojawia się nad czatem **tylko na hubach Verlihub, uHub, YnHub i PtokaX, gdzie jesteś Operatorem lub wyżej**
  ([sekcja 13](#s13)).

### 3.5 Users
Nagłówek "Connected Users: N". Każdy wiersz: nick (operatorzy oznaczeni), rozmiar udziału, e-mail, opis
(komentarz) i tag, a po nim jego połączenie.

**Stuknij lub przytrzymaj użytkownika**, aby otworzyć menu:
1. **Get file list** — pobiera i otwiera jego listę plików (gdy się nie uda, używa zapisanej kopii).
2. **Send private message** — otwiera kartę PM.
3. **Hub commands** — tylko jeśli hub przysłał polecenia menu kontekstowego (oraz polecenia dodatku Verlihub dla
   twojej rangi). Podmenu są oznaczone `›`; polecenia wymagające danych pytają o każdą wartość (**Next** / **Send**).
4. **Copy** → Nick, Comment, Ip, Share, Tag, Email lub **All**.

### 3.6 Wyszukiwanie (🔍 na górnym pasku) i Search Results
- Stuknij 🔍, wpisz, zatwierdź. Wyszukiwanie trafia do **wszystkich połączonych hubów**. ("Connect to a hub to
  search", jeśli żaden nie jest połączony.)
- Otwiera się karta **Search Results (N)**: każdy wiersz to `nick: nazwapliku` z rozmiarem; foldery jako `[Folder] nazwa`.
- **Stuknij plik** → okno potwierdzenia (rozmiar, od kogo, dokąd) → **Download**. Jeśli masz już cały plik, zostanie otwarty.
- **Stuknij folder w wynikach** → otwiera listę plików tego użytkownika, by pobrać folder stamtąd.
- Przycisk **Clear** czyści wyniki.

### 3.7 Lista plików (pliki użytkownika)
Otwiera się jako **<nick>'s FileList** (użytkownik online) albo **<nick> (Offline)** (zapisana kopia, użytkownik offline).
- **Stuknij folder** → otwiera się jako nowa strona po prawej (przesuń wstecz, aby wrócić wyżej).
- **Stuknij plik** → potwierdzenie pobrania (albo otwarcie, jeśli masz już cały plik).
- **Przytrzymaj plik** → okno "Download File": **Download** (do folderu pobierania), **Download to...** (wybór
  folderu), **Cancel**.
- **Przytrzymaj folder** → "Download Folder": pobiera cały folder z zawartością (**Download** / **Download to...** / **Cancel**).
- Ikony plików odpowiadają typowi (wideo, muzyka, obraz, dokumenty, pdf, exe, iso, web, tekst, archiwa).

**Wybór folderu Download to...:** wybierz pamięć (Internal storage / SD card / USB), otwieraj foldery, `.. (up)`,
**New folder**, potem **Download here**.

### 3.8 File Lists (zapisane listy)
- Każda otwarta lista plików jest tu zapisywana, A–Z, z rozmiarem. Twoja własna lista to "My File List".
- **Stuknij**, aby ją przeglądać (działa offline; do pobierania użytkownik musi być online na połączonym hubie).
- **Przytrzymaj** → **Delete Saved List**.

### 3.9 My Share
Przeglądasz, co udostępniasz: folder pobierania plus dodatkowe udostępnione foldery (`[nazwa] shared folder`).
Foldery pokazują rozmiar i liczbę plików.
- **Stuknij folder**, aby go otworzyć, `.. (up)`, aby wrócić.
- **Przytrzymaj plik/folder** → **Delete** (usuwa go z telefonu; pobierania zapisujące do niego są usuwane z
  Transfers, a twój udział jest aktualizowany).
- **Przytrzymaj dodatkowy udostępniony folder** → **Stop sharing** (pliki nie są usuwane).

### 3.10 Transfers
Na górze: łączna **⬇ prędkość pobierania**, **⬆ prędkość wysyłania**, `DL: sesja (łącznie)`, `UL: sesja (łącznie)`,
**Mode: Active/Passive (…)** i podsumowanie `Active | Queued | Total | Done | Failed`. **Clear Finished** usuwa
ukończone pozycje.

**Lista pobierań** (najszybsze pierwsze). Każdy wiersz: nazwa pliku (lub "(Folder)"),
`From: nick | stan | % (pobrano / rozmiar)`, prędkość i pozostały czas. **Stuknij ukończone pobieranie**, aby
otworzyć plik. **Przytrzymaj**, aby zobaczyć opcje:

| Opcja | Co robi |
|---|---|
| Pause | Wstrzymuje pobieranie |
| Resume | Wznawia wstrzymane/nieudane pobieranie (kontynuuje od miejsca przerwania) |
| Force attempt | Ponawia czekające pobieranie od razu, zamiast po opóźnieniu |
| Open File | Otwiera ukończony plik |
| Open hub (<hub>) | Otwiera czat huba, przez który idzie pobieranie |
| Remove Download | Usuwa z listy (plik zostaje) |
| Delete File | Usuwa z listy i kasuje plik(i) (pyta o potwierdzenie) |

**Lista wysyłań** ("No uploads running", gdy pusta). Każdy wiersz: plik, `To: nick | stan | postęp`, prędkość,
pozostały czas. **Przytrzymaj** wysyłanie: **Stop Upload**, **Stop All Uploads to <nick>**,
**Block <nick> (until app restart)** / **Unblock**, **Stop All Uploads**, **Open hub**.

### 3.11 Network Stats
- **Connection:** bieżący tryb, np. `Active (UPnP, 1.2.3.4)` lub `Passive (powód)`.
- **All Time** i **This Session:** sumy DL i UL (sumy całkowite zostają po ponownym uruchomieniu).
- **Uploads / Downloads (This Session):** ukończone, nieudane, aktywne, w kolejce, wstrzymane, nieudane handshake,
  błędy połączenia.

<a id="s3-12"></a>
### 3.12 PM: <nick> (prywatny czat)
- Jedna strona na osobę; przesuwaj między nimi. Pokazuje hub, do którego należy.
- **Send**, **Get File List** (pliki tego użytkownika), **Close** (zamyka kartę; wiadomości zostają, jeśli otworzysz ją ponownie).
- Przychodzące PM dodają kartę po cichu, bez zmiany ekranu. Gdy aplikacja działa w tle, dostajesz powiadomienie
  "PM from <nick>"; stuknij je, aby otworzyć czat.

**Koperta PM ✉ (górny pasek).** Widoczna, gdy otwarty jest co najmniej jeden PM. Plakietka na niej to łączna liczba
nieprzeczytanych PM (99+ powyżej 99). Stuknij ją, aby otworzyć listę PM:
- Plakietka liczy każdy nowy PM, także w PM już otwartym na ekranie, i aktualizuje się podczas pisania bez
  zamykania klawiatury.
- Każdy otwarty PM i pokój czatu, najnowsze pierwsze, z ostatnią wiadomością jako podglądem i własną liczbą
  nieprzeczytanych.
- Osoby mają swoje inicjały; **pokoje czatu** mają ikonę grupy i liczbę członków, którzy tam pisali.
  W pokoju podgląd pokazuje, kto napisał (`nick: wiadomość`), a twoja ostatnia wiadomość pojawia się jako `You: …`.
- Stuknij wiersz, aby przejść do tego PM. **×** w wierszu zamyka ten PM.
- **⊘** (czerwony) w wierszu **blokuje PM od tego użytkownika na tym hubie** — np. bota huba, który ciągle wysyła
  tę samą wiadomość. PM się zamyka i pojawia się "PMs from <nick> are blocked.". Od tej chwili jego PM są
  ignorowane: brak karty, wiersza, plakietki i powiadomienia. Blokada jest zapisana i zostaje po restarcie aplikacji.
- **Mark all read** zeruje wszystkie liczniki nieprzeczytanych. **Close all** zamyka wszystkie PM.
- Główny czat huba nigdy nie jest na liście. Długie listy przewijają się wewnątrz listy.
- Otwarcie PM zeruje jego licznik nieprzeczytanych.

---

<a id="s4"></a>
## 4. Menu ⋮

| Pozycja | Co robi |
|---|---|
| **Public Hub's** | Otwiera publiczną listę hubów ([4.1](#s4-1)) |
| **Refresh File List (Share)** | Od razu skanuje udostępnione foldery i liczy hashe nowych/zmienionych plików |
| **WiFi Only** (zaznaczenie), nazywane też **blokadą Wi-Fi** | To jest blokada Wi-Fi aplikacji. Gdy zaznaczone, pobieranie **i** wysyłanie działają tylko przez Wi-Fi/Ethernet; na danych komórkowych czekają ("Waiting for Wi-Fi") |
| **Settings** | Otwiera ekran Settings ([sekcja 5](#s5)) |
| **About** | Wersja i data kompilacji, autorzy, **link do pobrania APK** (zielona strzałka ⬇: stuknij, aby pobrać najnowszy APK), **twój ADC CID** i **twój keyprint TLS**; przycisk **Copy CID & keyprint** |
| **License (GNU GPLv3)** | Pokazuje streszczenie licencji |
| **Shutdown App** | Wstrzymuje transfery, zapisuje stan, rozłącza wszystkie huby i całkowicie zamyka aplikację ("Closing transfers please wait :-)") |

<a id="s4-1"></a>
### 4.1 Public Hubs
- Pobiera publiczną listę hubów (domyślnie `http://hublist.pwiam.com/hublist.xml.bz2`; także `dchublist.org`).
  Obsługiwane są skompresowane listy `.bz2`.
- Wybierz **Source** listy, **Add URL**, **Edit URLs** (edycja lub usunięcie; ostatniego URL nie można usunąć), **Refresh**.
- Każdy hub pokazuje nazwę, opis, adres (🔒 dla bezpiecznego i drugi bezpieczny adres, jeśli hub go ma),
  użytkowników, łączny udział i kraj.
- **Stuknij hub:** **Connect to Hub**, **Add to Favorite Hubs**, **Copy Address**; jeśli hub ma bezpieczny adres,
  także **Connect (Secure)**, **Add Secure to Favorite Hubs**, **Copy Secure Address**.
- Łączenie stąd wymaga najpierw nicka w karcie Login.

---

<a id="s5"></a>
## 5. Ekran Settings

| Sekcja | Ustawienie | Uwagi |
|---|---|---|
| Appearance | **Theme** | Light mode / Dark mode (domyślnie dark) |
| Appearance | **Accent colour** | Teal (domyślny), Blue, Green, Orange, Purple |
| Transfers | **Downloads folder** | Wpisz nową ścieżkę. Domyślnie `Download/Android-DC++` |
| Transfers | **Shared folders** | Folder pobierania jest zawsze udostępniony. **Add folder** udostępnia więcej folderów (każdy widoczny jako folder w twoim udziale); stuknij jeden, aby **Stop sharing**. Nowe pliki są hashowane, co może trochę potrwać |
| Transfers | **Upload slots** | Ile wysyłań jednocześnie. **Maksimum 5, minimum 3** |
| Transfers | **Download slots** | Ile pobierań jednocześnie: **5** |
| Connection | **VPN forwarded port** | Jeśli twój VPN przekierowuje port na telefon, wpisz go (1024–65535). Gdy VPN jest włączony, aplikacja na nim nasłuchuje i przechodzi w tryb aktywny. Niektóre VPN zmieniają port przy każdym ponownym połączeniu |
| Connection | **PiA port forwarding** | Off / On. Z Private Internet Access aplikacja automatycznie dostaje przekierowany port |
| Connection | **PiA login** | Nazwa użytkownika PIA (p1234567) i hasło; używane tylko do pobrania tokena przekierowania portu PIA, przechowywane prywatnie na telefonie, wysyłane tylko do PIA. Sprawdzane zaraz po zapisaniu |
| About | **Check for updates** | Pokazuje zainstalowaną wersję; sprawdza na GitHubie nowszy APK |

---

<a id="s6"></a>
## 6. Adresy hubów i protokoły

| Wpisujesz | Protokół | Uwagi |
|---|---|---|
| `host` lub `host:port` lub `dchub://host:port` | NMDC | Klasyczny DC. Port 411, jeśli nie podano |
| `nmdcs://host:port` | NMDC przez TLS | Szyfrowane połączenie z hubem |
| `adc://host:port` | ADC | Nowszy protokół DC. **Port wymagany** |
| `adcs://host:port` | ADC przez TLS | Szyfrowany. Opcjonalnie `/?kp=SHA256/<base32>` przypina keyprint huba |

Na hubach ADC/ADCS aplikacja obsługuje: logowanie (także zarejestrowany nick + hasło), listę użytkowników, główny
czat i `/me`, PM, wyszukiwanie i odpowiadanie na wyszukiwania, listy plików, pobieranie po TTH ze wznawianiem,
wysyłanie, tryb aktywny i pasywny, szyfrowane transfery (ADCS/0.10, TLS 1.2/1.3), rozszerzenie BLOM, menu
kontekstowe huba, czytelne komunikaty odmowy.

Połączenie tego samego huba drugim protokołem (zwykłym vs bezpiecznym) zastępuje stare połączenie.

---

<a id="s7"></a>
## 7. Bezpieczne huby i keyprinty

- Przy pierwszym połączeniu z hubem `nmdcs://` lub `adcs://` jego **keyprint** (odcisk certyfikatu) jest zapamiętywany.
- Jeśli później się zmieni, aplikacja pokaże **"Keyprint changed: <hub>"** z **Trust new** (zapamiętaj nowy i
  połącz ponownie) lub **Cancel** (pozostań rozłączony). Ufaj tylko, jeśli wiesz, że hub zmienił certyfikat.
- Jeśli adres zawiera `?kp=` i keyprint huba się nie zgadza, dostaniesz **"Wrong keyprint"** i aplikacja odmówi
  połączenia. Popraw lub usuń część `?kp=` z adresu.
- Karta Hubs → hub → **Hub details** pokazuje keyprint tego połączenia, ten z adresu i zaufany.
- Twoja tożsamość: **About** pokazuje twój **ADC CID** i **TLS keyprint**; oba przetrwają ponowną instalację dzięki
  kopii zapasowej ustawień.

---

<a id="s8"></a>
## 8. Pobieranie

- Zaczynasz z listy plików (stuknięcie/przytrzymanie), z Search Results albo pobierasz całe foldery.
- Pliki trafiają do folderu pobierania, chyba że użyłeś **Download to...**. Jeśli nazwa istnieje, dodawane jest
  ` (1)`, ` (2)`.
- Pobierania **wznawiają się** po przerwach, ponownych połączeniach, zmianach sieci i restartach aplikacji (kolejka
  jest zapisywana i przywracana jako wstrzymana po Shutdown lub ponownej instalacji).
- Jeśli użytkownik nie ma wolnego slotu, pobieranie czeka i ponawia ("Queued: Waiting for slot..." /
  "Waiting for peer"). Użyj **Force attempt**, aby spróbować od razu.
- Jeśli użytkownik nie ma już pliku: "Failed: file not available on <nick>" (bez ponawiania, dopóki nie stukniesz Resume).
- Pobieranie folderów pokazuje jedno powiadomienie "Downloading Folder: <nazwa>" z `Downloaded x/y files`.
- Przy włączonym **WiFi Only** pobierania na danych komórkowych czekają ("Waiting for Wi-Fi").

---

<a id="s9"></a>
## 9. Wysyłanie i twój udział

- Inni mogą pobierać to, co udostępniasz: folder pobierania plus dodatkowe foldery (Settings → Shared folders).
  Folder `FileLists` nigdy nie jest udostępniany.
- Udział jest odbudowywany przy każdym otwarciu aplikacji; hashe są zapamiętywane, więc liczone są tylko dla
  nowych/zmienionych plików. Użyj ⋮ → **Refresh File List (Share)**, aby zrobić to od razu.
- Trwającymi wysyłaniami zarządzasz w **Transfers** (zatrzymanie, zatrzymanie wszystkich do użytkownika,
  zablokowanie użytkownika do restartu).
- Przy włączonym **WiFi Only** wysyłanie zatrzymuje się na danych komórkowych (stan "UL paused: Wi-Fi only, on mobile data").

---

<a id="s10"></a>
## 10. Tryb aktywny i pasywny, VPN i PIA

- **Aktywny** = inni użytkownicy mogą łączyć się z tobą (szybciej, działa z użytkownikami pasywnymi). **Pasywny** =
  możesz tylko łączyć się na zewnątrz; dwóch pasywnych użytkowników nie może wymieniać plików.
- Aplikacja ustala to sama (gdy "Active Mode" w Login jest zaznaczone):
  1. Publiczny IP na telefonie → aktywny ("public IP").
  2. Wi-Fi za routerem → prosi router o mapowanie portu (UPnP / NAT-PMP) → aktywny ("UPnP").
  3. W przeciwnym razie pasywny (NAT operatora komórkowego, wyłączony UPnP, podwójny NAT…).
- Na VPN: ustaw **VPN forwarded port** albo włącz **PiA port forwarding** + **PiA login** dla Private Internet Access.
- Tryb jest sprawdzany przy każdej zmianie sieci; huby łączą się ponownie z nowym trybem. Przy starcie
  automatyczne łączenie czeka (maks. 30 s), aż tryb będzie znany ("Checking connection mode before reconnecting hubs…").
- Bieżący tryb: **Transfers** (Mode: …) i **Network Stats** (Connection).

---

<a id="s11"></a>
## 11. Praca w tle, powiadomienia i wyłączanie

- Połączenia z hubami działają w usłudze w tle ze stałym powiadomieniem
  "Android DC++ Client — N active hub connections" i przyciskiem **Stop DC++**.
- Automatyczne ponowne łączenie po zerwaniu i zmianach sieci. Jeśli hub każe nie wracać (np. za mało slotów,
  ban), aplikacja **nie** łączy się w kółko i pokazuje `⚠ REFUSED: <powód>`.
- Inne powiadomienia: postęp/ukończenie/wstrzymanie pobierania, ukończone wysyłanie, PM from <nick>, dostępna aktualizacja.
- **Shutdown App** (⋮) to właściwy sposób na zatrzymanie wszystkiego; wstrzymuje i zapisuje pobierania i usuwa
  mapowania portów z routera.

---

<a id="s12"></a>
## 12. Kopia zapasowa, ponowna instalacja i aktualizacje

- **Automatyczna kopia w telefonie:** aplikacja automatycznie zapisuje ustawienia, zapisane huby, nicki, hasła hubów, porty, folder pobierania, udostępnione foldery, zaznaczenia auto-connect, twoją tożsamość ADC i trwające transfery do `Download/Android-DC++/.settings_backup`. Nie musisz nic robić. Po **aktualizacji aplikacji** albo po **odinstalowaniu i ponownej instalacji** ustawienia i huby są automatycznie wczytywane ponownie, gdy dasz dostęp do pamięci ("Restored saved hubs and settings"), a ekran uruchamia się ponownie. Login PIA ma własną kopię (`.pia_settings`). Nieukończone pobierania też są przywracane. (Hasła w kopii są zaciemnione, a nie mocno zaszyfrowane.)
- **Samoaktualizacja:** przy starcie i co 30 minut aplikacja sprawdza wydania na GitHubie
  `stevemorris528/Android-DC.2026` w poszukiwaniu nowszego APK. Jeśli znajdzie, pyta o instalację (okno w aplikacji
  lub powiadomienie). Po instalacji aplikacja sama się uruchamia ponownie. Ręcznie: Settings → **Check for updates**.

<a id="apk"></a>
### 12.1 Instalacja APK (Android blokuje aplikacje spoza Google Play)

Android-DC++ nie jest w Google Play, więc Android pokazuje ostrzeżenia przy instalacji. To normalne dla każdej
aplikacji spoza Play. Wykonaj te kroki na **telefonie**.

**1. Pobierz APK**
- Otwórz **https://stevemorris528.github.io/** w przeglądarce telefonu (np. Chrome).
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

---

<a id="s13"></a>
## 13. Panel Hub admin (operatorzy)

*(Funkcje administracyjne są w trakcie rozwoju i do działania niektórych z nich może być potrzebna zmiana konfiguracji huba lub aplikacji. W razie problemów skontaktuj się z deweloperem.)*

Dla hubów **Verlihub** (NMDC), **uHub** (ADC), **YnHub** (NMDC) i **PtokaX** (NMDC). Aplikacja rozpoznaje oprogramowanie każdego huba i automatycznie wybiera właściwy Hub admin, od huba do huba. Wszystko jest wysyłane przez połączenie
aplikacji z hubem jako zwykłe polecenia operatora; nic nie trafia do innych hubów.

### 13.1 Twoja ranga — Verlihub
Po połączeniu aplikacja po cichu wysyła `+myinfo` i odczytuje twoją klasę. Klasy: Guest, Registered, VIP, Operator,
Cheef, Admin, Master. Jeśli nieznana, przyjmuje Operator, gdy jesteś na liście operatorów, inaczej Guest. Tryb
dodatku dla huba: **Auto (only on Verlihub hubs)**, **Always on**, **Off**. Rangę możesz też ustawić ręcznie
(tylko swój poziom lub niższy).

### 13.2 Polecenia huba (karta Users → użytkownik → Hub commands) — Verlihub
Polecenia dozwolone dla twojej rangi są pod **Verlihub ›**, na przykład:
- Wszyscy: Help, My info, My IP, About this hub, Register me; Registered: Change my password.
- VIP+: Kick. Operator+: Get IP / host / info, Kick, Drop, Gag/Ungag, Ban, Temp ban, Unban, Set topic, Hide me.
- Cheef+: Temporary class, wiadomości do klas/wszystkich. Admin+: Register user, Change class, Delete registration,
  Hub name/description, Max users, Min share, Hub owner, Show/Change a setting, Reload config, Hub stats.
- Master: Register on hublists, **Restart hub**, **Stop hub** (oba pytają o potwierdzenie; zatrzymanego huba nie
  można uruchomić z aplikacji).

### 13.3 Panel Hub admin
Otwierany przyciskiem **Hub admin ›** nad Chat (Operator lub wyżej na hubie Verlihub, uHub, YnHub lub PtokaX). Pełnoekranowy panel
"Hub admin" z szufladą **☰**, kropką stanu (Online / Connecting… / Offline / Error) i **⟳ Reload hub**.
Zawiera **sterowanie botem AI** (strona AI bot, sekcja 14). Strony:

Każde oprogramowanie huba ma inne funkcje; panel pokazuje tylko strony i kafelki, które dany hub obsługuje.

**Na hubach Verlihub:**

*(Funkcje administracyjne są w trakcie rozwoju i do działania niektórych z nich może być potrzebna zmiana konfiguracji huba lub aplikacji. W razie problemów skontaktuj się z deweloperem.)*

| Strona | Co możesz zrobić |
|---|---|
| **Dashboard** | Użytkownicy online, operatorzy online, łączny udział, info o hubie, ostatnia odpowiedź huba; szybkie akcje: Broadcast, Change topic, Kick/ban, Unban, Edit MOTD, Edit rules, Welcome PM, Reload hub, Restart hub, Broadcast to hublists, stan bota AI |
| **MOTD & docs** | Lista dokumentów huba (MOTD, regulamin, pomoc…); **+ New doc**; edycja tekstu, kto go dostaje (klasa od/do), wysyłanie jako PM, wysyłanie przy logowaniu, widoczność w +help, nick nadawcy; **Save**, **Reload from hub**, **Delete** |
| **Welcome PM** | Włączanie/wyłączanie PM wysyłanego przy każdym połączeniu, jego treść (np. `Welcome %[NICK]!`), **Save welcome PM**; podgląd innych wiadomości wysyłanych przy logowaniu |
| **Users** | Użytkownicy online z filtrem (nick, opis, IP); Info, PM, Kick, Ban (1 godzina / 1 dzień / 1 tydzień / 30 dni / Permanent, z powodem), Copy; **More…**: Show IP, Show host, Drop (disconnect, no ban), Change class for now, Protect from kicks for now, Hide their kicks, Show their kicks again, Gag (VIP gag), Ungag, User rights…, Find users on the same IP |
| **Registered users** | Konta na hubie, filtr po nicku/klasie; **Register user** (nick, klasa, hasło z **Generate**); zmiana klasy, ustawienie hasła, zmiana nazwy, włączenie/wyłączenie, usunięcie konta; **More…**: Protect from kicks by a class, Hide their kicks from a class, Operator note, User note, E-mail, Only allow login from this IP, Alternate IP, IP shown to others, Hide their share, Hide main chat from them, Hide their kicks, Hide their operator key, Show operator key below operator class, Hide connection messages |
| **Hublists** | Adresy hublist, na których rejestruje się hub; **+ Add**, Remove, **⟳ Check which are live**, **⌖ Register now (!hublist)**; rejestracja ręczna lub automatyczna z interwałem; opcje (port, wysyłanie min. udziału, wysyłanie adresu huba). Admin+ |
| **Scripts** | Skrypty `.lua` w folderze skryptów huba, uruchomione lub zatrzymane (z użyciem pamięci); **Start**, **Restart**, **Stop** (skrypt bota opuszcza huba; hub uruchamia wszystkie skrypty ponownie po restarcie); uruchom skrypt po nazwie pliku lub pełnej ścieżce (**Start script**); **Refresh**; **Lua plugin**: Log level, Error class, **Lua plugin info**, **Lua version** |
| **Script settings** | Ustawienia zapisane przez skrypty i wtyczki huba; **Search settings**, zmień wartość i stuknij **Set**. Zapisywane od razu; jeśli nic się nie zmienia, zrestartuj skrypt na stronie Scripts |
| **Redirects** | Dokąd hub wysyła odrzuconych użytkowników. Każde przekierowanie pokazuje When, Hours, Countries, Connection, Min share i Used; **Edit**, **Turn on** / **Turn off**, **Delete**, **Refresh**. **Add redirect**: Send them to, Connection (Any / Encrypted only / Not encrypted only), Minimum share in GB, From hour / To hour, Countries (e.g. `:US:GB:`), When (Banned or kicked, Hub is full, Share too small or too big, Wrong or missing tag, Wrong password, Invalid key, Hub is busy, Reconnecting too fast, Bad or taken nick, Clone, Same user connecting twice). Jeśli pasuje kilka przekierowań, hub wybiera jedno losowo. **Users without encryption:** dokąd trafiają użytkownicy łączący się bez szyfrowania (puste = bez przekierowania), **Set** |
| **Bans** | Wszystkie bany huba (Operator lub wyżej); How long puste = na stałe. **Add a ban**: Ban by (Online user (nick + IP), Nick, IP address, IP range, Nick prefix, Exact share size (bytes), Host level 1 / 2 / 3, Reverse host), Who, Reason, How long; Show the newest 100 / 500 / 2000, Filter…, **Details**, **Remove**; **Temporary bans**: Look up, Remove; **Clear lists**: Clear all bans, Clear temporary bans, Clear unban history, Clear kick history, Clear temporary rights, Clear everything |
| **User rights** | Odebranie lub nadanie użytkownikowi prawa na pewien czas (Operator lub wyżej; nadawanie praw wymaga więcej); For how long puste = 7 dni. Nick, What (Block main chat, Block private messages, Block main chat and PMs, Block downloading, Block search, Block changing their info, Allow hiding their share, Allow kicking others, Allow registering others, Allow operator chat, Allow changing info, Make a VIP that may kick, Clear all their temporary rights), For how long; **Apply**, **Undo it** |
| **Find users** | Szukanie użytkowników online (Operator lub wyżej). Find by: IP address, IP range, Country code, City, Hub port they used, Hub address they used, Encryption (TLS version), Supports flag, NMDC version, Text in their info; **Find** |
| **Connection types** | Zasady slotów i wysyłania dla każdego typu połączenia (np. DSL); użytkownicy usuniętego typu podlegają zasadom domyślnym. Slots, Upload limit, Upload per slot, Description; **Edit**, **Delete**, **Add a connection type** |
| **Client rules** | Które klienty DC i wersje mogą korzystać z huba (Admin lub wyżej). Client name, Client ID in its tag, Ban every version, Lowest / Highest version allowed, Lowest version to search and download, Rule turned on; **Edit**, **Turn on** / **Turn off**, **Delete**, **Add a client rule** |
| **Plugins** | Wtyczki huba (Plugman): lista wymaga Operatora, zmiany klasy wtyczek huba (domyślnie Admin); Delete zostawia plik na komputerze huba. State, Start (When the hub starts / By hand), File; **Load**, **Reload**, **Unload**, **Edit**, **Delete**, **Add a plugin**, **Show plugin callbacks** |
| **Hub tools** | Dodatkowe ekrany informacji i sterowanie hubem; Stop the hub najpierw pyta, potem huba trzeba uruchomić ponownie na jego komputerze. **Information**: Hub, Server, System, Ports, Hub addresses, Protocol, Buffers, GeoIP database, Process, Compression. **Controls**: Change user limit for a while, Hide my kicks, Check for hub updates, Update GeoIP database, **Stop the hub**. **Message by country**: Countries (e.g. `:US:GB:`), Message, **Send** |
| **Hub settings** | Odczyt i zmiana ustawień huba (najpierw popularne, wyszukiwanie pozostałych). Admin+ (klasa 5) |
| **Chat & console** | Główny czat, PM i odpowiedzi huba w jednym miejscu; wysyłanie do głównego czatu, PM lub polecenia huba |
| **Connection** | Adres/nick/hasło pochodzą z karty Hubs aplikacji; **Connect**, **Disconnect**; Zaawansowane: nick operatora, nick bota huba, prefiks poleceń, kodowanie, TLS (nmdcs) |
| **AI bot** | **Sterowanie botem AI:** stan, restart bota, odświeżenie dokumentacji; quiz i tabela wyników; edycja dodatkowych informacji bota; osobowość, zasady i wiadomości (10 języków), kto może z nim rozmawiać, model AI, limity wydatków i klucz API; czat testowy i dziennik czatu. Zob. [sekcja 14](#s14) |

**Na hubach uHub:** uHub nie wysyła CPU i RAM, więc te kafelki są ukryte. Nie ma tam też MOTD & docs, Welcome PM, Hublists, Hub settings, poleceń **Verlihub ›**, Restart hub ani Restart bot. Strony:

*(Funkcje administracyjne są w trakcie rozwoju i do działania niektórych z nich może być potrzebna zmiana konfiguracji huba lub aplikacji. W razie problemów skontaktuj się z deweloperem.)*

| Strona | Co możesz zrobić |
|---|---|
| **Dashboard** | Kafelki: Users online, Operators online, Total share, AI bot, Hub users / limit, Hub network, Hub uptime, Last hub reply. Szybkie akcje: Broadcast, Change topic, Reset topic, Show topic, Kick / ban / redirect, Unban (nick, CID, IP), Registered users, Find by IP, AI bot, Chat history, Clear chat history, Hub log, Log level, Hub statistics, Uptime, Version, My IP, Commands, Reload hub, Shut down hub (Shut down hub najpierw pyta; potem hub trzeba uruchomić ponownie na jego komputerze) |
| **Users** | Stuknij użytkownika: PM, IP, Register, Redirect (`adcs://host:port`), Kick, Ban (1 hour / 1 day / 1 week / 30 days / Permanent) — kick i ban z powodem |
| **Registered users** | Dodawanie użytkownika (nick, level, password, **Generate**), **⟳ Refresh**; stuknij konto: Change level, New password, Delete. Poziomy: `user`, `operator`, `super`, `admin`, `bot`, `ubot`, `opbot`, `opubot` |
| **AI bot** | Zobacz [sekcję 14](#s14), bez Restart bot |
| **Chat & console** | Główny czat, polecenia huba, PM i odpowiedzi huba w jednym miejscu |
| **Connection** | Wybór huba; **Connect**, **Disconnect**; Advanced |

**Na hubach YnHub:** CPU i RAM są pokazywane. Strona lub przycisk pojawia się tylko wtedy, gdy Twoje konto może użyć danego polecenia na tym hubie. U góry jest **⟳ Refresh** zamiast Reload hub. Nie ma Welcome PM, Hublists, poleceń **Verlihub ›**, Restart hub ani Restart bot. YnHub nie ma TLS. Strony:

*(Funkcje administracyjne są w trakcie rozwoju i do działania niektórych z nich może być potrzebna zmiana konfiguracji huba lub aplikacji. W razie problemów skontaktuj się z deweloperem.)*

| Strona | Co możesz zrobić |
|---|---|
| **Dashboard** | Kafelki: Users online, Operators online, Hub users / limit, Hub CPU, Hub RAM, Hub uptime, Last hub reply. Szybkie akcje: Send message, Change topic, Main chat (Open to everyone / Locked), Kick / ban / mute, Bans, Unban, Accounts, Text commands, Hub settings, AI bot, User info, IP info, Nicks on an IP, Traffic statistics, Chat history, Hub info, Core info, Hide me, Hide my share, Commands, Save settings, Lock hub, Redirect everyone (zablokowany hub wygląda na wyłączony i nikt nowy się nie połączy, Ty też nie, jeśli stracisz połączenie) |
| **Users** | Stuknij użytkownika: PM, Info, Register, Kick, Ban (By IP / Nick only; godziny, puste = na stałe). More: Warn, PM from the hub bot, Drop, Mute / Unmute, Block / Unblock searching and downloading, Kennylize, Lunarize, Allow / Don't allow to talk while main chat is locked, Redirect, Speak in main chat as this user, Traffic |
| **Accounts** | Accounts, Registered nicks; Add an account / Add a registered nick (**Generate**), **⟳ Refresh**; stuknij konto: Details, Change level, New password, Show password, Rename, Allowed IPs, Only allow these IPs, Expiry date, Comment, Greeting, Owner, Delete |
| **Bans** | Nicks, IPs, DNS, Clients, Temporary: + Add ban, Remove ban, Clear all |
| **Text commands** | MOTD i inne teksty huba: Open, **Save**, Turn on, Turn off |
| **Hub settings** | Limits (User limit, Minimum / Maximum share, Maximum hubs, Minimum / Maximum slots, Slot ratio, Work pace), Redirects, Chat rooms, ISPs |
| **AI bot** | Zobacz [sekcję 14](#s14), bez Restart bot |
| **Chat & console** | Główny czat, polecenia huba, PM i odpowiedzi huba w jednym miejscu |
| **Connection** | Wybór huba; **Connect**, **Disconnect**; Advanced |

**Na hubach PtokaX:** Kafelki CPU i RAM nie są pokazywane. Strona lub przycisk pojawia się tylko wtedy, gdy Twoje konto może użyć danego polecenia na tym hubie. U góry nie ma przycisku odświeżania, nie ma też MOTD & docs, Welcome PM, poleceń **Verlihub ›** ani Restart bot. PtokaX nie ma TLS.

*(Funkcje administracyjne są w trakcie rozwoju i do działania niektórych z nich może być potrzebna zmiana konfiguracji huba lub aplikacji. W razie problemów skontaktuj się z deweloperem.)*

**PtokaX wymaga skryptu, aby poprawnie edytować użytkowników.** Bez [hubadmin.lua](https://github.com/stevemorris528/ptokax_hubadmin_lula-) na hubie aplikacja nie może wyświetlić kont huba, zmienić profilu, ustawić hasła innego użytkownika ani zmienić nazwy konta. Instalacja:

1. Na komputerze huba pobierz `hubadmin.lua` z https://github.com/stevemorris528/ptokax_hubadmin_lula- i skopiuj do folderu `scripts` PtokaX.
2. W aplikacji otwórz Hub admin → **Scripts**, wpisz `hubadmin.lua` i stuknij **Start** (jeśli już działa, stuknij obok **Restart**).
3. Otwórz **Accounts** i stuknij **⟳ Refresh**.

Edytować mogą tylko osoby uprawnione do dodawania i usuwania kont; nikt nie może edytować konta powyżej własnego profilu ani nadać wyższego. Hasła nigdy nie są pokazywane.

**Hub settings, Redirects, Hublists, MOTD i Profiles** na PtokaX także działają przez hubadmin.lua i wymagają jego najnowszej wersji; używać ich może tylko najwyższy profil huba.

| Strona | Co możesz zrobić |
|---|---|
| **Dashboard** | Kafelki: Users online, Operators online, Total share, AI bot, Hub uptime, Last hub reply. Szybkie akcje: Send message, Change topic, Kick / ban / gag, Bans, Unban, Accounts, Scripts, AI bot, User info, IP info, Speak in 3rd person, My IP, Commands, Reload text files, Restart hub |
| **Users** | Stuknij użytkownika: PM, Info, Kick (także banuje na domyślny czas huba), Ban (po nicku i IP, nikt z tego IP lub tylko nick; czas, np. 30m, 2h lub 7d, puste = na stałe). More: Drop, Disconnect, Redirect, Gag / Ungag, Make operator until they leave, Register |
| **Accounts** | Bez skryptu: Add account (**Generate**), Register somebody who is online, Remove account, My own password. **Wymaga hubadmin.lua:** ⟳ Refresh, Filter by nick or profile, Profile, Password, Rename |
| **Bans** | Nicks and IPs, IP ranges: + Add ban, Check a ban, ⟳ Refresh, Unban, Clear temporary, Clear permanent |
| **Scripts** | ⟳ Refresh, Start, Stop, Restart, Restart all scripts |
| **Hub settings** | Wszystkie ustawienia huba, w grupach: On / off, Numbers, Texts; **Search settings**, **Save** |
| **Redirects** | Dokąd hub wysyła użytkowników z danego powodu (pusty adres = adres główny): Main redirect address, Everybody who connects, Hub is full, Not registered (registered-only hub), Share too small or too big, Too few or too many slots, Hubs/slots ratio, In too many hubs, Nick too short or too long, Temporarily banned, Permanently banned, No client tag; **Redirect**, Send them to, **Save** |
| **Hublists** | Hublisty, na których hub się rejestruje, z automatyczną rejestracją wł./wył.: **+ Add**, **Edit**, **Turn on** / **Turn off**, **Remove** |
| **MOTD** | Edycja wiadomości dnia huba; wyłączenie lub wysyłanie jako PM; **Save MOTD** |
| **Profiles** | Profile (rangi) huba i co każdy może; profilu nie da się usunąć, dopóki ma go jakieś konto: **+ Add profile**, ↑ / ↓, **Permissions**, **Delete** |
| **AI bot** | Zobacz [sekcję 14](#s14), bez Restart bot |
| **Chat & console** | Główny czat, polecenia huba, PM i odpowiedzi huba w jednym miejscu |
| **Connection** | Wybór huba; **Connect**, **Disconnect**; Advanced |

---

<a id="s14"></a>
## 14. Strona AI bot (hub admin) — sterowanie botem AI

*(Funkcje administracyjne są w trakcie rozwoju i do działania niektórych z nich może być potrzebna zmiana konfiguracji huba lub aplikacji. W razie problemów skontaktuj się z deweloperem.)*

Steruje botem czatu AI huba (skrypt po stronie huba) przez polecenia w prywatnej wiadomości `botctl <polecenie>`
wysyłane do nicka bota. Operatorzy widzą jego stan; **zmieniać go może tylko klasa Master**.

Wpisz **Bot's nick on the hub** (np. `Hub`) i stuknij **⟳ Load bot**. Strona ma siedem kart:

**Overview**
- Stan: Running / Running, switched off / Not running. Pokazuje, czy bot sam się wyłączył (np. limit wydatków).
- **↻ Restart bot** uruchamia ponownie skrypt bota na hubie. **⟳ Refresh docs** sprawia, że bot od razu ponownie
  pobiera tę instrukcję z GitHuba.
- **Last GitHub docs update**, **Spend today**, **Spend this month** (z limitami) oraz czy ustawiony jest klucz API.

**Quiz** — quiz wiedzy, który bot prowadzi na głównym czacie.
- **▶ Start quiz now**, **■ Stop quiz**, stan na żywo (pytanie x z y, kto zaczął, gracze, pozostały czas, następna
  gra automatyczna), pobrane pytania.
- **Scoreboard:** Player, Games, Wins, Beat the Chaser; **⟳ Refresh scoreboard**; **Reset scoreboard** (pyta
  najpierw, nie można cofnąć).
- Ustawienia: **Quiz on**; **The Chaser plays** (bot gra razem, a gracze próbują go pokonać); **Players can start
  a quiz**; **Instant answers** (pierwsza dobra odpowiedź kończy pytanie); **Anyone can stop a quiz**.
- **Automatic games:** gra co N minut (0 = wyłączone).
- **Game length:** według liczby pytań lub minut; gracze na grę; czas na odpowiedź; przerwa między pytaniami;
  zatrzymanie po N pytaniach bez odpowiedzi.
- **Points:** za dobrą odpowiedź, dodatkowe dla najszybszego; **Chaser accuracy (%)**.
- **Who can play:** minimalna klasa; czekanie między grami na graczy.
- **Questions:** region (2 litery, np. GB; puste = cały świat); ile pytań trzymać pobranych.
- Gracze używają `!quiz` i odpowiadają `!a` `!b` `!c`. **Save quiz settings**.

**Additional bot info** — tekst, z którego bot odpowiada na pytania o hub. Jeśli czegoś tu nie ma, bot mówi, że nie
wie. Wiersze zaczynające się od `#` to notatki widoczne tylko dla ciebie. **⟳ Load** wczytuje go od bota;
**Save additional bot info** zapisuje (długi tekst jest wysyłany w częściach). Zmiany działają od następnej
odpowiedzi bota.

**Personality & messages**
- **Personality** (jak bot mówi i się zachowuje) i **Rules** (jedna na wiersz).
- **Welcome message** (`{nick}` i `{address}` są wstawiane automatycznie), **Timed notice** po angielsku, rosyjsku,
  rumuńsku, polsku, niemiecku, włosku, hiszpańsku, francusku, portugalsku i niderlandzku oraz wiadomości **TLS reminder**.
- **Save personality & messages**.

**Chat log** — **⟳ Refresh log** pokazuje ostatnie odpowiedzi: Time, User, Question, Bot's answer.

**Test & API key**
- **Test chat:** zapytaj bota o coś; tylko ty widzisz odpowiedź, nic nie jest publikowane na hubie.
- **API key:** wklej nowy klucz → **Replace key** (pyta najpierw; stary klucz od razu przestaje działać). Dozwolone
  tylko przez szyfrowane połączenie (nmdcs/TLS). Klucz jest przechowywany na hubie i nigdy więcej nie jest
  pokazywany, tylko jego ostatnie znaki.

**Settings** (**Save settings**)
- **Przełączniki:** AI answers (wyłączone = bot nadal wysyła ogłoszenia i powitania i prowadzi quiz), Welcome
  message, Timed notice, TLS reminder.
- **Tożsamość:** nick bota (jedno słowo), opis (widoczny na liście użytkowników), bezpieczny adres (`nmdcs://…`),
  wyzwalacze (słowa, na które bot odpowiada, oddzielone spacjami).
- **AI:** model (np. `claude-haiku-5-5`), najdłuższa odpowiedź na głównym czacie i w PM (znaki), wiadomości
  pamiętane na rozmowę, zapominanie rozmowy po (minuty), okno kontynuacji (minuty) i odstęp (sekundy).
- **Kto może rozmawiać z botem:** minimalna klasa, odstęp na użytkownika (sekundy), limit (pytań na sekundy).
- **Czas:** ogłoszenie co (minuty), języki ogłoszeń, przypomnienie TLS co (minuty; 4320 = 3 dni), maks.
  przypomnień TLS na użytkownika.
- **Limity wydatków:** dzienny i miesięczny limit w USD (0 = bez limitu; po osiągnięciu bot sam się wyłącza i
  informuje Masterów).
- **Dziennik i dokumentacja:** odpowiedzi trzymane w dzienniku (0–1000), odświeżanie dokumentacji co (godziny),
  repozytorium GitHub, gałąź i plik dokumentacji.
- **Kodowanie tekstu:** kodowanie głównego czatu (np. utf-8), zapasowe kodowanie wejścia (np. cp1252).
- **Inne ustawienia:** ustawienia bota, których aplikacja nie zna z nazwy; nadal można je edytować i zapisywać.

Po zapisaniu aplikacja odczytuje każdą wartość z powrotem od bota i informuje, jeśli któraś się nie zapisała.
Błędy typu "<nick> is not in the hub's user list" lub "answered, but not with the control commands" oznaczają, że
bot nie jest online albo jego skrypt nie obsługuje poleceń sterujących.

---

<a id="s15"></a>
## 15. Pliki i foldery używane przez aplikację

| Ścieżka | Zawartość |
|---|---|
| `Download/Android-DC++/` | Domyślny folder pobierania (także udostępniony) |
| `…/Android-DC++/FileLists/<nick>.xml` | Zapisane listy plików (karta File Lists); nieudostępniane |
| `Download/Android-DC++/.settings_backup` | Kopia ustawień na potrzeby ponownej instalacji |
| `Download/Android-DC++/.pia_settings` | Kopia loginu PIA |

---

<a id="s16"></a>
## 16. FAQ i rozwiązywanie problemów

**Czy stracę huby, ustawienia lub transfery, gdy zaktualizuję lub odinstaluję aplikację?** Nie. Android-DC++ automatycznie zapisuje w telefonie ustawienia, huby i trwające transfery. Po aktualizacji albo po odinstalowaniu i ponownej instalacji ustawienia i huby są automatycznie wczytywane ponownie.

**Ile slotów ma aplikacja? Jakie jest maksimum?** Android-DC++ ma 5 slotów wysyłania i 5 slotów pobierania.

**Czy w aplikacji jest link do pobrania APK? Gdzie mogę pobrać aplikację?** Tak. ⋮ → About → zielona strzałka ⬇
pobiera najnowszy APK. Link do pobrania: https://stevemorris528.github.io/

**Czy aplikacja ma blokadę Wi-Fi? (Wi-Fi only)** Tak. W tej aplikacji „blokada Wi-Fi” i „WiFi Only” oznaczają to
samo: ⋮ → zaznacz **WiFi Only**, aby ograniczyć pobieranie i wysyłanie do Wi-Fi/Ethernetu. Na danych komórkowych czekają.

**Czy aplikacja ma panel Hub admin? Czy aplikacja obsługuje funkcje administracji hubem?** Tak. Android-DC++ ma
funkcje administracji hubem: na hubach Verlihub, uHub, YnHub i PtokaX dla Operatora lub wyżej: przycisk **Hub admin ›** nad Chat.
Obejmuje dashboard, MOTD i dokumenty, welcome PM, użytkowników i bany, zarejestrowane konta, hublisty, ustawienia
huba, konsolę czatu i **sterowanie botem AI** (włączanie/wyłączanie bota AI huba i jego konfiguracja; zmiany
wymagają klasy Master).
Na hubach uHub panel pokazuje tylko to, co obsługuje uHub (bez kafelków CPU i RAM, MOTD, welcome PM, hublist i ustawień huba).
Na hubach YnHub panel pokazuje CPU i RAM, użytkowników, konta, bany, polecenia tekstowe (MOTD), ustawienia huba i bota AI, w zakresie dostępnym dla Twojego konta.
Na hubach PtokaX panel pokazuje użytkowników, konta, bany, skrypty i bota AI. **PtokaX wymaga skryptu hubadmin.lua na hubie, aby poprawnie edytować użytkowników** (lista kont, zmiana profilu, hasła lub nicku): https://github.com/stevemorris528/ptokax_hubadmin_lula-
**Hub settings, Redirects, Hublists, MOTD i Profiles** na PtokaX także działają przez hubadmin.lua i wymagają jego najnowszej wersji; używać ich może tylko najwyższy profil huba.
*(Funkcje administracyjne są w trakcie rozwoju i do działania niektórych z nich może być potrzebna zmiana konfiguracji huba lub aplikacji. W razie problemów skontaktuj się z deweloperem.)*

**Pytania o „aplikację”, „ją” lub „Android-DC++”** dotyczą aplikacji Android-DC++, a nie huba, na którym czatuje
użytkownik. Odpowiadaj, co potrafi aplikacja.

**Jak połączyć się z hubem?** Karta Login → nick + adres → Connect. Albo karta Hubs → stuknij zapisany hub →
Connect. Albo ⋮ → Public Hub's → stuknij hub → Connect to Hub.

**Jak zapisać hub / łączyć się automatycznie przy starcie?** Karta Hubs → stuknij hub → Add to Favorite Hubs (albo
Edit Hub Details → Save). Potem zaznacz jego pole **Auto-connect**.

**Jak używać innego nicka lub hasła na jednym hubie?** Karta Hubs → stuknij hub → **Edit Hub Details**.

**"Invalid Nickname"** — nick jest pusty lub zawiera spację.

**"Invalid Address"** — sprawdź format; `adc://` i `adcs://` wymagają portu.

**Hub pokazuje `⚠ REFUSED: …`** — hub cię odrzucił (złe hasło, zajęty nick, za mało slotów, za mały udział, ban,
brak zgody na wyszukiwanie/pobieranie). Usuń przyczynę (np. Settings → Upload slots, ustaw hasło w Edit Hub Details) i stuknij Reconnect. Aplikacja nie ponawia w nieskończoność po odmowie.

**Keyprint zmieniony / zły keyprint** — zob. [sekcja 7](#s7).

**Brak ikony wyszukiwania** — jest widoczna tylko, gdy połączony jest co najmniej jeden hub.

**Pobieranie stoi na "Waiting for peer" / "Queued"** — drugi użytkownik nie ma wolnego slotu albo jest
offline/pasywny. Ponawia się samo; przytrzymaj → **Force attempt**, aby spróbować od razu. Dwóch pasywnych
użytkowników nie może wymieniać plików.

**"Waiting for Wi-Fi"** — ⋮ → **WiFi Only** jest zaznaczone, a jesteś na danych komórkowych. Odznacz je lub połącz się z Wi-Fi.

**"Slot not available and no cached list found."** — nie udało się pobrać listy plików użytkownika i nie ma
zapisanej kopii. Spróbuj później.

**Zawsze jestem Passive** — normalne na danych komórkowych. Na Wi-Fi włącz UPnP w routerze. Na VPN ustaw VPN
forwarded port lub PIA port forwarding.

**Gdzie są moje pobrane pliki?** W `Download/Android-DC++`, chyba że zmieniono w Settings → Downloads folder.
Stuknij ukończone pobieranie w Transfers, aby je otworzyć.

**Jak udostępnić więcej folderów?** Settings → Shared folders → Add folder. Potem ⋮ → Refresh File List (Share).

**Jak usunąć pobrany plik?** My Share → przytrzymaj → Delete albo Transfers → przytrzymaj → Delete File.

**Jak zatrzymać kogoś, kto pobiera ode mnie?** Transfers → przytrzymaj jego wysyłanie → Stop / Block <nick>.

**Aplikacja działa dalej, gdy z niej wyjdę.** To usługa w tle utrzymująca połączenia z hubami. Użyj
⋮ → Shutdown App albo przycisku **Stop DC++** w powiadomieniu.

**Zainstalowałem ponownie i straciłem huby.** Daj dostęp do pamięci; aplikacja przywraca je z
`Download/Android-DC++/.settings_backup`, jeśli istnieje.

**Jak zaktualizować?** Automatycznie (aplikacja pyta) albo Settings → Check for updates. Najnowszy APK:
https://stevemorris528.github.io/

**Gdzie znajdę mój CID / keyprint?** ⋮ → About → Copy CID & keyprint.

**Nie widać przycisku Hub admin** — tylko na hubach Verlihub, uHub, YnHub i PtokaX, gdzie jesteś Operatorem lub wyżej.

**Zmiana motywu / koloru?** Settings → Theme / Accent colour.

---

<a id="s17"></a>
## 17. Komunikaty stanu, które możesz zobaczyć

**Huby:** CONNECTED, CONNECTING, RECONNECTING, OFFLINE, OFFLINE (Favorite), ⚠ REFUSED, ⚠ KEYPRINT CHANGED,
⚠ WRONG KEYPRINT.

**Pobierania:** Connecting, Queued, Downloading, Waiting for peer (powód), Waiting for Wi-Fi, Paused, Completed, Failed.

**Wysyłania:** Connecting, Waiting for request, Queued, Uploading, Completed, Failed.

**Powiadomienia:** "Queued: Waiting for slot...", "Connection lost, re-queuing...",
"Connection interrupted, auto-resuming...", "Download Paused", "Download Complete",
"Folder Download Complete", "Upload Complete", "PM from <nick>".

---

*Uwaga dla programistów:* źródła zawierają też minimalny test połączenia NMDC "Hub Test" (`HubTestFragment`,
`TestActivity`), ale nie jest on dostępny z obecnych menu aplikacji.
