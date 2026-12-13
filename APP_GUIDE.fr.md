# Android DC++ (2026) — Fonctions de l'appli et guide d'utilisation

Langues : [English](APP_GUIDE.md) · [Română](APP_GUIDE.ro.md) · [Polski](APP_GUIDE.pl.md) · [Русский](APP_GUIDE.ru.md) · [Deutsch](APP_GUIDE.de.md) ·
[Italiano](APP_GUIDE.it.md) · [Español](APP_GUIDE.es.md) · **Français** · [Português](APP_GUIDE.pt.md) · [Nederlands](APP_GUIDE.nl.md) · [Magyar](APP_GUIDE.hu.md)

**Installer l'appli :** voir [12.1 Installer l'APK](#apk) (passer Google Play Protect).

Les noms des boutons, onglets et menus restent en anglais, comme dans l'appli.

Guide pour les utilisateurs, rédigé à partir du code source de l'appli, version **2.1.0** (affichée dans About sous la forme `2.1.0.<build>`).

- **Ce que c'est :** un client Direct Connect (DC++) pour Android. Vous vous connectez à des hubs, discutez, voyez
  les autres utilisateurs, parcourez leurs fichiers partagés, téléchargez et envoyez des fichiers, et envoyez des
  messages privés.
- **Basé sur :** le projet open source d'origine AnDCpp (Anish Shankar, Lakshminarayanan Srinivasan,
  Madhavan Malolan). Développement ultérieur par stevemorris528 (PuffingMad).
- **Licence :** GNU GPL v3.0.
- **Accueil:** https://stevemorris528.github.io/
- **Sauvegarde automatique :** vos réglages, hubs et transferts en cours sont enregistrés automatiquement sur le téléphone. Après mise à jour de l'appli, ou désinstallation puis réinstallation, réglages & hubs sont rechargés automatiquement. Voir [section 12](#s12).
- **Nécessite :** Android 4.1 ou plus récent. Les transferts chiffrés entre utilisateurs nécessitent Android 5 ou plus récent.

---

## Sommaire

1. [Démarrage rapide](#s1)
2. [Disposition de l'écran : onglets et menu ⋮](#s2)
3. [Les onglets, un par un](#s3)
4. [Le menu ⋮](#s4)
5. [L'écran Settings](#s5)
6. [Adresses de hub et protocoles](#s6)
7. [Hubs sécurisés et keyprints](#s7)
8. [Téléchargements](#s8)
9. [Envois et votre partage](#s9)
10. [Mode actif et passif, VPN et PIA](#s10)
11. [Fonctionnement en arrière-plan, notifications et arrêt](#s11)
12. [Sauvegarde, réinstallation et mises à jour](#s12)
13. [Panneau Hub admin (opérateurs)](#s13)
14. [Page AI bot (hub admin) — contrôle du bot IA](#s14)
15. [Fichiers et dossiers utilisés par l'appli](#s15)
16. [FAQ et dépannage](#s16)
17. [Mots d'état que vous pouvez voir](#s17)

---

<a id="s1"></a>
## 1. Démarrage rapide

1. Ouvrez l'appli. Autorisez l'**accès au stockage** (nécessaire pour télécharger et restaurer vos réglages) et
   autorisez-la à **ignorer l'optimisation de la batterie** (garde les connexions aux hubs en arrière-plan).
2. Allez dans l'onglet **Login**. Saisissez un **Nickname** (sans espaces) et une **Hub Address**, par ex.
   `hub.example.com:411` ou `adcs://hub.example.com:2780`.
3. Appuyez sur **Connect**. Une fenêtre "Connecting..." apparaît ; quand le hub est connecté, le bouton affiche
   brièvement **Connected** et le **Chat** du hub s'ouvre.
4. Dans **Users**, voyez qui est en ligne ; appuyez sur un utilisateur → **Get file list** pour parcourir ses
   fichiers, appuyez longuement sur un fichier → **Download**.
5. Suivez la progression dans **Transfers**. Les fichiers terminés sont dans `Download/Android-DC++` (modifiable dans Settings).
6. Pour trouver des hubs : menu ⋮ → **Public Hub's**. Pour chercher des fichiers sur tous les hubs connectés :
   l'**icône 🔍** de la barre du haut (visible tant qu'au moins un hub est connecté).
7. Pour fermer complètement l'appli : menu ⋮ → **Shutdown App** (Retour n'arrête pas la connexion en arrière-plan).

Au premier démarrage, un hub enregistré par défaut est ajouté (`nmdcs://bigbuds.servebeer.com:1069`).

---

<a id="s2"></a>
## 2. Disposition de l'écran : onglets et menu ⋮

La barre du haut affiche le titre de l'appli, l'**icône de recherche** (seulement quand un hub est connecté),
l'**enveloppe MP ✉** (seulement quand une discussion privée est ouverte, avec un badge qui compte les MP non lus ;
voir [3.12](#s3-12)) et le **menu ⋮**. En dessous se trouve une rangée d'**onglets** ; balayez à gauche/droite ou
appuyez sur le nom d'un onglet.

Onglets, dans l'ordre (certains n'apparaissent que si besoin) :

| Onglet | Quand il apparaît | À quoi il sert |
|---|---|---|
| **Welcome** | Toujours | Résumé de l'état et boutons de raccourci |
| **Login** | Toujours | Saisir pseudo + adresse du hub, se connecter |
| **Hubs** | Toujours | Hubs enregistrés et connectés, options par hub |
| **Chat** | Quand un hub est connecté/en connexion | Le chat principal du hub |
| **Users** | Quand un hub est connecté/en connexion | Utilisateurs en ligne sur ce hub |
| **Search Results** | Après une recherche | Résultats de tous les hubs connectés |
| **Transfers** | Toujours | Téléchargements et envois avec vitesse et progression |
| **Network Stats** | Toujours | Totaux téléchargés/envoyés, mode de connexion |
| **File Lists** | Toujours | Listes de fichiers enregistrées des utilisateurs (consultables hors ligne) |
| **My Share** | Toujours | Parcourir / supprimer les fichiers que vous partagez |
| **<nick>'s FileList** / **<nick> (Offline)** | Quand vous ouvrez une liste de fichiers | Parcourir les fichiers d'un utilisateur ; chaque dossier s'ouvre dans une nouvelle page |
| **PM: <nick>** | Quand une discussion privée est ouverte | Messages privés (une page par personne) |

**Bouton Retour :** passe à l'onglet de gauche. Sur le premier onglet, appuyez deux fois sur Retour pour quitter
l'écran ("Please press back again to exit"). Quitter l'écran **ne** déconnecte **pas** les hubs ; utilisez **Shutdown App**.

---

<a id="s3"></a>
## 3. Les onglets, un par un

### 3.1 Welcome
Affiche l'un de ces messages :
- "Connected to <hub>" / "Connected to N hubs" avec les boutons **Open <hub>/Open Hubs** et **Connect to another Hub**.
- "You have N saved hubs." avec **View Saved Hubs** et **Connect to new Hub**.
- "No hubs added yet." avec **Add and Connect to a Hub**.

Les boutons mènent à l'onglet Hubs ou Login.

### 3.2 Login
Champs :
- **Nickname** — ne doit pas être vide ni contenir d'espaces.
- **Hub Address (IP:Port)** — toute forme de la [section 6](#s6).
- **Description** (facultative) — affichée à côté de votre pseudo. Utilisée sur chaque hub qui n'a pas sa propre
  description (une par hub dans Hubs → Edit Hub Details).
- Case **Active Mode (Requires Open Port)** — autorise le mode actif ; l'appli vérifie quand même seule si elle peut
  vraiment être active et repasse sinon en passif ([section 10](#s10)).
- **Download Folder** — indique où les fichiers sont enregistrés (à changer dans Settings).
- Bouton **Connect**.

Le pseudo et l'adresse saisis sont mémorisés. Vous pouvez connecter plusieurs hubs à la fois : saisissez une autre
adresse et appuyez de nouveau sur Connect. Erreurs : "Invalid Nickname", "Invalid Address", "Please connect to the internet!".

### 3.3 Hubs
Liste chaque hub **enregistré** et chaque hub **connecté**, triés de A à Z par adresse.

Chaque ligne affiche :
- Le nom du hub (ou l'adresse) avec une **✓** verte si c'est un hub enregistré/favori.
- L'adresse, le protocole (🔒 si sécurisé) et l'état : `CONNECTED`, `CONNECTING`, `RECONNECTING`, `OFFLINE`,
  `⚠ REFUSED: <raison>`, `⚠ KEYPRINT CHANGED`, `⚠ WRONG KEYPRINT`.
- `Users: N | Tag: <le tag de votre client>` une fois connecté, ou `Protocol: …` hors ligne.
- Case **Auto-connect** (hubs enregistrés seulement) — cochez-la pour que le hub se connecte automatiquement au
  démarrage de l'appli. Les nouveaux hubs enregistrés sont décochés.
- Bouton **Open** (connecté/en connexion) — ouvre le Chat de ce hub.

**Appuyez ou appuyez longuement sur un hub** pour le menu d'options :

| Option | Visible quand | Ce qu'elle fait |
|---|---|---|
| Keyprint warning… | Le hub sécurisé a eu un problème de keyprint | Réaffiche l'avertissement avec Trust new / Cancel |
| Connect | Pas connecté | Se connecte avec le pseudo enregistré pour ce hub, sinon celui du Login |
| Reconnect | Connecté / en connexion | Coupe puis rouvre la connexion |
| Disconnect Hub | Connecté / en connexion | Quitte le hub ; il reste dans la liste |
| Delete Hub | Toujours | Déconnecte et le retire des hubs enregistrés |
| Add to Favorite Hubs | Pas encore enregistré | Enregistre le hub |
| Edit Hub Details | Toujours | Modifier l'**adresse**, le **pseudo pour ce hub**, le **mot de passe du hub** (pseudos enregistrés), la **description** (affichée à côté de votre pseudo) et la **connexion** (votre connexion internet, p. ex. Cable, DSL, 100 ; affichée dans le hub après votre tag ; si le hub est connecté, un changement est envoyé aussitôt). Chaque champ a une étiquette au-dessus : Hub address, Nick, Password, Description, Connection. Save enregistre aussi le hub. |
| Hub details | Toujours | Adresse, protocole, nom, état, logiciel du hub, keyprints. Bouton **Copy**. |

Si aucun pseudo n'est défini pour un hub (ici ou dans Login), Connect ouvre d'abord Edit Hub Details.

### 3.4 Chat (chat principal du hub)
- Affiche le chat principal du hub choisi (avec plusieurs hubs connectés, il reste sur celui que vous avez choisi).
- Écrivez dans **Type a message...** et appuyez sur **Send** (ou Envoyer/Entrée du clavier). `/me` fonctionne sur
  les hubs ADC.
- Un bouton **Hub admin ›** apparaît au-dessus du chat **seulement sur les hubs Verlihub, uHub, YnHub et PtokaX où vous êtes Operator ou
  plus** ([section 13](#s13)).

### 3.5 Users
En-tête "Connected Users: N". Chaque ligne : pseudo (opérateurs marqués), taille du partage, e-mail, description
(commentaire) et tag, suivi de sa connexion.

**Appuyez ou appuyez longuement sur un utilisateur** pour le menu :
1. **Get file list** — télécharge et ouvre sa liste de fichiers (en cas d'échec, une copie enregistrée).
2. **Send private message** — ouvre un onglet MP.
3. **Hub commands** — seulement si le hub a envoyé des commandes de menu contextuel (et les commandes du module
   Verlihub pour votre rang). Les sous-menus sont marqués `›` ; les commandes qui demandent des données demandent
   chaque valeur (**Next** / **Send**).
4. **Copy** → Nick, Comment, Ip, Share, Tag, Email ou **All**.

### 3.6 Recherche (🔍 en haut) et Search Results
- Appuyez sur 🔍, tapez, validez. La recherche va à **tous les hubs connectés**. ("Connect to a hub to search" s'il
  n'y en a aucun.)
- L'onglet **Search Results (N)** s'ouvre : chaque ligne est `pseudo: nomdefichier` avec la taille ; les dossiers
  s'affichent `[Folder] nom`.
- **Appuyez sur un fichier** → fenêtre de confirmation (taille, de, vers) → **Download**. Si vous avez déjà le fichier
  complet, il s'ouvre.
- **Appuyez sur un dossier dans les résultats** → ouvre la liste de fichiers de cet utilisateur pour télécharger le
  dossier depuis là.
- Le bouton **Clear** vide les résultats.

### 3.7 Liste de fichiers (les fichiers d'un utilisateur)
S'ouvre sous le nom **<nick>'s FileList** (utilisateur en ligne) ou **<nick> (Offline)** (copie enregistrée,
utilisateur hors ligne).
- **Appuyez sur un dossier** → il s'ouvre dans une nouvelle page à droite (balayez en arrière pour remonter).
- **Appuyez sur un fichier** → confirmation du téléchargement (ou ouverture si vous l'avez déjà en entier).
- **Appui long sur un fichier** → fenêtre "Download File" : **Download** (dans votre dossier de téléchargement),
  **Download to...** (choisir un dossier), **Cancel**.
- **Appui long sur un dossier** → "Download Folder" : télécharge tout le dossier et son contenu
  (**Download** / **Download to...** / **Cancel**).
- Les icônes suivent le type (vidéo, musique, image, documents, pdf, exe, iso, web, texte, archives).

**Sélecteur de dossier Download to... :** choisissez un stockage (Internal storage / SD card / USB), ouvrez des
dossiers, `.. (up)`, **New folder**, puis **Download here**.

### 3.8 File Lists (listes enregistrées)
- Chaque liste de fichiers ouverte est enregistrée ici, de A à Z, avec sa taille. Votre propre liste s'appelle "My File List".
- **Appuyez** pour la parcourir (fonctionne hors ligne ; pour télécharger, l'utilisateur doit être en ligne sur un hub connecté).
- **Appui long** → **Delete Saved List**.

### 3.9 My Share
Parcourez ce que vous partagez : le dossier de téléchargement plus les dossiers partagés supplémentaires
(`[nom] shared folder`). Les dossiers affichent leur taille et leur nombre de fichiers.
- **Appuyez sur un dossier** pour l'ouvrir, `.. (up)` pour revenir.
- **Appui long sur un fichier/dossier** → **Delete** (le supprime du téléphone ; les téléchargements qui y
  enregistraient sont retirés de Transfers et votre partage est mis à jour).
- **Appui long sur un dossier partagé supplémentaire** → **Stop sharing** (les fichiers ne sont pas supprimés).

### 3.10 Transfers
En haut : **⬇ vitesse de téléchargement** totale, **⬆ vitesse d'envoi**, `DL: session (total)`, `UL: session (total)`,
**Mode: Active/Passive (…)** et un résumé `Active | Queued | Total | Done | Failed`. **Clear Finished** retire les
éléments terminés.

**Liste des téléchargements** (les plus rapides d'abord). Chaque ligne : nom du fichier (ou "(Folder)"),
`From: pseudo | état | % (fait / taille)`, vitesse et temps restant. **Appuyez sur un téléchargement terminé** pour
ouvrir le fichier. **Appui long** pour les options :

| Option | Ce qu'elle fait |
|---|---|
| Pause | Met le téléchargement en pause |
| Resume | Reprend un téléchargement en pause/échoué (reprend là où il s'était arrêté) |
| Force attempt | Réessaie tout de suite un téléchargement en attente au lieu d'attendre le délai |
| Open File | Ouvre un fichier terminé |
| Open hub (<hub>) | Ouvre le chat du hub par lequel passe le téléchargement |
| Remove Download | Le retire de la liste (le fichier reste) |
| Delete File | Le retire et supprime le ou les fichiers (demande confirmation) |

**Liste des envois** ("No uploads running" si vide). Chaque ligne : fichier, `To: pseudo | état | progression`,
vitesse, temps restant. **Appui long** sur un envoi : **Stop Upload**, **Stop All Uploads to <nick>**,
**Block <nick> (until app restart)** / **Unblock**, **Stop All Uploads**, **Open hub**.

### 3.11 Network Stats
- **Connection :** votre mode actuel, par ex. `Active (UPnP, 1.2.3.4)` ou `Passive (raison)`.
- **All Time** et **This Session :** totaux DL et UL (les totaux cumulés sont conservés après redémarrage).
- **Uploads / Downloads (This Session) :** terminés, échoués, actifs, en file, en pause, échecs de handshake,
  erreurs de connexion.

<a id="s3-12"></a>
### 3.12 PM: <nick> (discussion privée)
- Une page par personne ; balayez de l'une à l'autre. Indique le hub concerné.
- **Send**, **Get File List** (les fichiers de cet utilisateur), **Close** (ferme l'onglet ; les messages sont
  conservés si vous le rouvrez).
- Les MP reçus ajoutent un onglet discrètement, sans changer d'écran. Quand l'appli est en arrière-plan, vous recevez
  la notification "PM from <nick>" ; appuyez dessus pour ouvrir la discussion.

**Enveloppe MP ✉ (barre du haut).** Visible tant qu'au moins un MP est ouvert. Le badge indique le nombre total de MP
non lus (99+ au-delà de 99). Appuyez dessus pour la liste des MP :
- Le badge compte chaque nouveau MP, même dans un MP déjà ouvert à l'écran, et se met à jour pendant la saisie
  sans fermer le clavier.
- Chaque MP et salon de discussion ouvert, les plus récents d'abord, avec le dernier message en aperçu et son propre
  nombre de non lus.
- Les personnes affichent leurs initiales ; les **salons** une icône de groupe et le nombre de membres qui y ont écrit.
  Dans un salon, l'aperçu indique qui a écrit (`pseudo: message`), et votre dernier message s'affiche `You: …`.
- Appuyez sur une ligne pour aller à ce MP. **×** sur une ligne ferme ce MP.
- **⊘** (rouge) sur une ligne **bloque les MP de cet utilisateur sur ce hub** — p. ex. un bot du hub qui envoie
  sans cesse le même message. Le MP se ferme et « PMs from <nick> are blocked. » s'affiche. Ensuite ses MP sont
  ignorés : pas d'onglet, de ligne, de badge ni de notification. Le blocage est enregistré et reste après un
  redémarrage de l'app.
- **Mark all read** remet à zéro tous les non lus. **Close all** ferme tous les MP.
- Le chat principal du hub n'est jamais dans la liste. Les longues listes défilent à l'intérieur.
- Ouvrir un MP remet à zéro ses non lus.

---

<a id="s4"></a>
## 4. Le menu ⋮

| Élément | Ce qu'il fait |
|---|---|
| **Public Hub's** | Ouvre la liste publique des hubs ([4.1](#s4-1)) |
| **Refresh File List (Share)** | Réanalyse tout de suite vos dossiers partagés et calcule le hash des fichiers nouveaux/modifiés |
| **WiFi Only** (case), aussi appelé **verrou Wi-Fi** | C'est le verrou Wi-Fi de l'appli. Coché, les téléchargements **et** les envois passent uniquement par Wi-Fi/Ethernet ; en données mobiles ils attendent ("Waiting for Wi-Fi") |
| **Settings** | Ouvre l'écran Settings ([section 5](#s5)) |
| **About** | Version et date de compilation, crédits, **lien de téléchargement de l'APK** (flèche verte ⬇ : appuyez pour télécharger le dernier APK), **votre ADC CID** et **votre keyprint TLS** ; bouton **Copy CID & keyprint** |
| **License (GNU GPLv3)** | Affiche le résumé de la licence |
| **Shutdown App** | Met les transferts en pause, enregistre l'état, déconnecte tous les hubs et ferme complètement l'appli ("Closing transfers please wait :-)") |

<a id="s4-1"></a>
### 4.1 Public Hubs
- Télécharge une liste publique de hubs (par défaut `http://hublist.pwiam.com/hublist.xml.bz2` ; aussi
  `dchublist.org`). Les listes compressées `.bz2` sont prises en charge.
- Choisissez la **Source** de la liste, **Add URL**, **Edit URLs** (modifier ou supprimer ; la dernière URL ne peut
  pas être supprimée), **Refresh**.
- Chaque hub affiche nom, description, adresse (🔒 si sécurisé, et une seconde adresse sécurisée s'il en a une),
  utilisateurs, total partagé et pays.
- **Appuyez sur un hub :** **Connect to Hub**, **Add to Favorite Hubs**, **Copy Address** ; si le hub a une adresse
  sécurisée, aussi **Connect (Secure)**, **Add Secure to Favorite Hubs**, **Copy Secure Address**.
- Pour se connecter d'ici, il faut d'abord un pseudo dans l'onglet Login.

---

<a id="s5"></a>
## 5. L'écran Settings

| Section | Réglage | Remarques |
|---|---|---|
| Appearance | **Theme** | Light mode / Dark mode (sombre par défaut) |
| Appearance | **Accent colour** | Teal (par défaut), Blue, Green, Orange, Purple |
| Transfers | **Downloads folder** | Saisissez un nouveau chemin. Par défaut `Download/Android-DC++` |
| Transfers | **Shared folders** | Le dossier de téléchargement est toujours partagé. **Add folder** partage d'autres dossiers (chacun apparaît comme un dossier dans votre partage) ; appuyez sur l'un d'eux pour **Stop sharing**. Les nouveaux fichiers sont hashés, ce qui peut prendre du temps |
| Transfers | **Upload slots** | Combien d'envois en même temps. **Maximum 5, minimum 3** |
| Transfers | **Download slots** | Combien de téléchargements en même temps : **5** |
| Connection | **VPN forwarded port** | Si votre VPN redirige un port vers le téléphone, saisissez-le (1024–65535). Tant que le VPN est actif, l'appli écoute dessus et passe en actif. Certains VPN changent de port à chaque reconnexion |
| Connection | **PiA port forwarding** | Off / On. Avec Private Internet Access, l'appli obtient automatiquement un port redirigé |
| Connection | **PiA login** | Nom d'utilisateur PIA (p1234567) et mot de passe ; servent uniquement à obtenir un jeton de redirection de port PIA, conservés en privé sur le téléphone, envoyés uniquement à PIA. Vérifiés juste après l'enregistrement |
| About | **Check for updates** | Affiche la version installée ; cherche sur GitHub un APK plus récent |

---

<a id="s6"></a>
## 6. Adresses de hub et protocoles

| Vous tapez | Protocole | Remarques |
|---|---|---|
| `host` ou `host:port` ou `dchub://host:port` | NMDC | DC classique. Port 411 si aucun n'est donné |
| `nmdcs://host:port` | NMDC sur TLS | Liaison chiffrée avec le hub |
| `adc://host:port` | ADC | Protocole DC plus récent. **Port obligatoire** |
| `adcs://host:port` | ADC sur TLS | Chiffré. `/?kp=SHA256/<base32>` facultatif fixe le keyprint du hub |

Sur les hubs ADC/ADCS, l'appli prend en charge : connexion (y compris pseudo enregistré + mot de passe), liste des
utilisateurs, chat principal et `/me`, MP, recherches et réponses aux recherches, listes de fichiers,
téléchargements par TTH avec reprise, envois, actif et passif, transferts chiffrés (ADCS/0.10, TLS 1.2/1.3),
l'extension BLOM, les menus contextuels du hub, des messages de refus lisibles.

Connecter le même hub avec l'autre protocole (normal ou sécurisé) remplace l'ancienne connexion.

---

<a id="s7"></a>
## 7. Hubs sécurisés et keyprints

- La première fois que vous vous connectez à un hub `nmdcs://` ou `adcs://`, son **keyprint** (empreinte du
  certificat) est mémorisé.
- S'il change plus tard, l'appli affiche **"Keyprint changed: <hub>"** avec **Trust new** (mémoriser le nouveau et
  se reconnecter) ou **Cancel** (rester déconnecté). Ne faites confiance que si vous savez que le hub a changé de certificat.
- Si l'adresse contient `?kp=` et que le keyprint du hub ne correspond pas, vous obtenez **"Wrong keyprint"** et
  l'appli refuse de se connecter. Corrigez ou retirez la partie `?kp=` de l'adresse.
- Onglet Hubs → hub → **Hub details** affiche le keyprint de cette connexion, celui de l'adresse et celui de confiance.
- Votre identité : **About** affiche votre **ADC CID** et votre **TLS keyprint** ; les deux survivent à une
  réinstallation grâce à la sauvegarde des réglages.

---

<a id="s8"></a>
## 8. Téléchargements

- Partez d'une liste de fichiers (appui/appui long), de Search Results, ou téléchargez des dossiers entiers.
- Les fichiers vont dans le dossier de téléchargement, sauf si vous avez utilisé **Download to...**. Si le nom
  existe, ` (1)`, ` (2)` est ajouté.
- Les téléchargements **reprennent** après coupures, reconnexions, changements de réseau et redémarrages de l'appli
  (la file est enregistrée et restaurée en pause après un Shutdown ou une réinstallation).
- Si l'utilisateur n'a pas de slot libre, le téléchargement attend et réessaie ("Queued: Waiting for slot..." /
  "Waiting for peer"). Utilisez **Force attempt** pour essayer tout de suite.
- Si l'utilisateur n'a plus le fichier : "Failed: file not available on <nick>" (pas de nouvel essai tant que vous
  n'appuyez pas sur Resume).
- Les téléchargements de dossiers affichent une seule notification "Downloading Folder: <nom>" avec `Downloaded x/y files`.
- Avec **WiFi Only** activé, les téléchargements en données mobiles attendent ("Waiting for Wi-Fi").

---

<a id="s9"></a>
## 9. Envois et votre partage

- Les autres peuvent télécharger ce que vous partagez : votre dossier de téléchargement plus les dossiers
  supplémentaires (Settings → Shared folders). Le dossier `FileLists` n'est jamais partagé.
- Votre partage est reconstruit à chaque ouverture de l'appli ; les hashs sont gardés en cache, donc seuls les
  fichiers nouveaux/modifiés sont hashés. Utilisez ⋮ → **Refresh File List (Share)** pour le faire tout de suite.
- Gérez les envois en cours depuis **Transfers** (arrêter, arrêter tous ceux vers un utilisateur, bloquer un
  utilisateur jusqu'au redémarrage).
- Avec **WiFi Only** activé, les envois s'arrêtent en données mobiles (l'état affiche "UL paused: Wi-Fi only, on mobile data").

---

<a id="s10"></a>
## 10. Mode actif et passif, VPN et PIA

- **Actif** = les autres utilisateurs peuvent se connecter à vous (plus rapide, fonctionne avec les utilisateurs
  passifs). **Passif** = vous ne pouvez que vous connecter vous-même ; deux utilisateurs passifs ne peuvent pas
  échanger de fichiers.
- L'appli le détermine seule (quand "Active Mode" est coché dans Login) :
  1. Une IP publique sur le téléphone → actif ("public IP").
  2. En Wi-Fi derrière un routeur → demande au routeur une redirection de port (UPnP / NAT-PMP) → actif ("UPnP").
  3. Sinon passif (NAT de l'opérateur mobile, UPnP désactivé, double NAT…).
- Avec un VPN : réglez **VPN forwarded port**, ou activez **PiA port forwarding** + **PiA login** pour Private
  Internet Access.
- Le mode est revérifié à chaque changement de réseau ; les hubs se reconnectent avec le nouveau mode. Au démarrage,
  la connexion automatique attend (30 s max.) que le mode soit connu ("Checking connection mode before reconnecting hubs…").
- Mode actuel : **Transfers** (Mode: …) et **Network Stats** (Connection).

---

<a id="s11"></a>
## 11. Fonctionnement en arrière-plan, notifications et arrêt

- Les connexions aux hubs tournent dans un service en arrière-plan avec une notification permanente
  "Android DC++ Client — N active hub connections" et un bouton **Stop DC++**.
- Reconnexion automatique après coupures et changements de réseau. Si un hub dit de ne pas revenir (par ex. trop peu
  de slots, banni), l'appli **ne** se reconnecte **pas** en boucle et affiche `⚠ REFUSED: <raison>`.
- Autres notifications : progression/fin/pause de téléchargement, envoi terminé, PM from <nick>, mise à jour disponible.
- **Shutdown App** (⋮) est la bonne façon de tout arrêter ; met en pause et enregistre les téléchargements et
  supprime les redirections de port du routeur.

---

<a id="s12"></a>
## 12. Sauvegarde, réinstallation et mises à jour

- **Sauvegarde automatique sur le téléphone :** l'appli enregistre automatiquement vos réglages, hubs enregistrés, pseudos, mots de passe des hubs, ports, dossier de téléchargement, dossiers partagés, cases auto-connect, votre identité ADC et les transferts en cours dans `Download/Android-DC++/.settings_backup`. Vous n'avez rien à faire. Après une **mise à jour de l'appli**, ou une **désinstallation puis réinstallation**, réglages & hubs sont rechargés automatiquement une fois l'accès au stockage accordé ("Restored saved hubs and settings") et l'écran redémarre. Le login PIA a sa propre sauvegarde (`.pia_settings`). Les téléchargements non terminés sont aussi restaurés. (Les mots de passe de la sauvegarde sont brouillés, pas fortement chiffrés.)
- **Mise à jour automatique :** au démarrage et toutes les 30 minutes, l'appli vérifie les versions GitHub de
  `stevemorris528/Android-DC.2026` pour un APK plus récent. Si elle en trouve un, elle vous propose de l'installer
  (fenêtre dans l'appli ou notification). Après l'installation, l'appli redémarre d'elle-même. Vérification manuelle :
  Settings → **Check for updates**.

<a id="apk"></a>
### 12.1 Installer l'APK (Android bloque les applis hors de Google Play)

Android-DC++ n'est pas sur Google Play, donc Android affiche des avertissements à l'installation. C'est normal
pour toute appli installée hors de Play. Suivez ces étapes sur le **téléphone**.

**1. Télécharger l'APK**
- Ouvrez **https://stevemorris528.github.io/** dans le navigateur du téléphone (par ex. Chrome).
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

---

<a id="s13"></a>
## 13. Panneau Hub admin (opérateurs)

*(Les fonctions d'administration sont en développement ; le hub ou l'appli peut nécessiter une reconfiguration pour que certaines fonctionnent. Veuillez contacter le développeur en cas de problème.)*

Pour les hubs **Verlihub** (NMDC), **uHub** (ADC), **YnHub** (NMDC) et **PtokaX** (NMDC). L'appli détecte le logiciel de chaque hub et choisit automatiquement le bon Hub admin, d'un hub à l'autre. Tout est envoyé par la connexion de l'appli au
hub sous forme de commandes d'opérateur normales ; rien n'est envoyé à d'autres hubs.

### 13.1 Votre rang — Verlihub
À la connexion, l'appli envoie discrètement `+myinfo` et lit votre classe. Classes : Guest, Registered, VIP,
Operator, Cheef, Admin, Master. Si elle est inconnue, Operator est utilisé quand vous êtes dans la liste des
opérateurs, sinon Guest. Mode du module par hub : **Auto (only on Verlihub hubs)**, **Always on**, **Off**. Vous
pouvez aussi fixer votre rang à la main (votre niveau ou inférieur seulement).

### 13.2 Commandes du hub (onglet Users → utilisateur → Hub commands) — Verlihub
Les commandes autorisées par votre rang sont sous **Verlihub ›**, par exemple :
- Tous : Help, My info, My IP, About this hub, Register me ; Registered : Change my password.
- VIP+ : Kick. Operator+ : Get IP / host / info, Kick, Drop, Gag/Ungag, Ban, Temp ban, Unban, Set topic, Hide me.
- Cheef+ : Temporary class, messages aux classes/à tous. Admin+ : Register user, Change class, Delete registration,
  Hub name/description, Max users, Min share, Hub owner, Show/Change a setting, Reload config, Hub stats.
- Master : Register on hublists, **Restart hub**, **Stop hub** (les deux demandent confirmation ; un hub arrêté ne
  peut pas être redémarré depuis l'appli).

### 13.3 Panneau Hub admin
S'ouvre avec le bouton **Hub admin ›** au-dessus du Chat (Operator ou plus sur un hub Verlihub, uHub, YnHub ou PtokaX). Un panneau plein
écran "Hub admin" avec un tiroir **☰**, un point d'état (Online / Connecting… / Offline / Error) et
**⟳ Reload hub**. Il comprend le **contrôle du bot IA** (la page AI bot, section 14). Pages :

Chaque logiciel de hub a des fonctions différentes ; le panneau n'affiche que les pages et tuiles prises en charge par ce hub.

**Sur les hubs Verlihub :**

*(Les fonctions d'administration sont en développement ; le hub ou l'appli peut nécessiter une reconfiguration pour que certaines fonctionnent. Veuillez contacter le développeur en cas de problème.)*

| Page | Ce que vous pouvez faire |
|---|---|
| **Dashboard** | Utilisateurs en ligne, opérateurs en ligne, partage total, infos du hub, dernière réponse du hub ; actions rapides : Broadcast, Change topic, Kick/ban, Unban, Edit MOTD, Edit rules, Welcome PM, Reload hub, Restart hub, Broadcast to hublists, état du bot IA |
| **MOTD & docs** | Liste des documents du hub (MOTD, règles, aide…) ; **+ New doc** ; modifier le texte, qui le reçoit (classe de/à), envoi en MP, envoi à la connexion, affichage dans +help, pseudo de l'expéditeur ; **Save**, **Reload from hub**, **Delete** |
| **Welcome PM** | Activer/désactiver le MP envoyé à chaque connexion, l'écrire (par ex. `Welcome %[NICK]!`), **Save welcome PM** ; voir les autres messages envoyés à la connexion |
| **Users** | Utilisateurs en ligne avec filtre (pseudo, description, IP) ; Info, PM, Kick, Ban (1 heure / 1 jour / 1 semaine / 30 jours / Permanent, avec raison), Copy; **More…**: Show IP, Show host, Drop (disconnect, no ban), Change class for now, Protect from kicks for now, Hide their kicks, Show their kicks again, Gag (VIP gag), Ungag, User rights…, Find users on the same IP |
| **Registered users** | Comptes du hub, filtre par pseudo/classe ; **Register user** (pseudo, classe, mot de passe avec **Generate**) ; changer de classe, définir le mot de passe, renommer, activer/désactiver, supprimer le compte; **More…**: Protect from kicks by a class, Hide their kicks from a class, Operator note, User note, E-mail, Only allow login from this IP, Alternate IP, IP shown to others, Hide their share, Hide main chat from them, Hide their kicks, Hide their operator key, Show operator key below operator class, Hide connection messages |
| **Hublists** | Adresses des hublists où le hub s'enregistre ; **+ Add**, Remove, **⟳ Check which are live**, **⌖ Register now (!hublist)** ; enregistrement manuel ou automatique avec intervalle ; options (port, envoyer le partage minimum, envoyer l'adresse du hub). Admin+ |
| **Scripts** | Les scripts `.lua` du dossier de scripts du hub, en cours ou arrêtés (avec la mémoire utilisée) ; **Start**, **Restart**, **Stop** (un script de bot quitte le hub ; le hub relance tous les scripts à son redémarrage) ; lancer un script par nom de fichier ou chemin complet (**Start script**) ; **Refresh**; **Lua plugin**: Log level, Error class, **Lua plugin info**, **Lua version** |
| **Script settings** | Réglages enregistrés par les scripts et plugins du hub ; **Search settings**, modifiez une valeur et appuyez sur **Set**. Enregistré aussitôt ; si rien ne change, redémarrez le script sur la page Scripts |
| **Redirects** | Où le hub envoie les utilisateurs qu'il refuse. Chaque redirection affiche When, Hours, Countries, Connection, Min share et Used ; **Edit**, **Turn on** / **Turn off**, **Delete**, **Refresh**. **Add redirect**: Send them to, Connection (Any / Encrypted only / Not encrypted only), Minimum share in GB, From hour / To hour, Countries (e.g. `:US:GB:`), When (Banned or kicked, Hub is full, Share too small or too big, Wrong or missing tag, Wrong password, Invalid key, Hub is busy, Reconnecting too fast, Bad or taken nick, Clone, Same user connecting twice). Si plusieurs redirections conviennent, le hub en choisit une au hasard. **Users without encryption:** où sont envoyés les utilisateurs qui se connectent sans chiffrement (vide = pas de redirection), **Set** |
| **Bans** | Tous les bans du hub (Operator ou plus) ; How long vide = permanent. **Add a ban**: Ban by (Online user (nick + IP), Nick, IP address, IP range, Nick prefix, Exact share size (bytes), Host level 1 / 2 / 3, Reverse host), Who, Reason, How long; Show the newest 100 / 500 / 2000, Filter…, **Details**, **Remove**; **Temporary bans**: Look up, Remove; **Clear lists**: Clear all bans, Clear temporary bans, Clear unban history, Clear kick history, Clear temporary rights, Clear everything |
| **User rights** | Retirer ou donner un droit à un utilisateur pour un temps (Operator ou plus ; donner des droits demande plus) ; For how long vide = 7 jours. Nick, What (Block main chat, Block private messages, Block main chat and PMs, Block downloading, Block search, Block changing their info, Allow hiding their share, Allow kicking others, Allow registering others, Allow operator chat, Allow changing info, Make a VIP that may kick, Clear all their temporary rights), For how long; **Apply**, **Undo it** |
| **Find users** | Trouver des utilisateurs en ligne (Operator ou plus). Find by: IP address, IP range, Country code, City, Hub port they used, Hub address they used, Encryption (TLS version), Supports flag, NMDC version, Text in their info; **Find** |
| **Connection types** | Règles de slots et d'envoi par type de connexion (ex. DSL) ; les utilisateurs d'un type supprimé suivent les règles par défaut. Slots, Upload limit, Upload per slot, Description; **Edit**, **Delete**, **Add a connection type** |
| **Client rules** | Quels clients DC et versions peuvent utiliser le hub (Admin ou plus). Client name, Client ID in its tag, Ban every version, Lowest / Highest version allowed, Lowest version to search and download, Rule turned on; **Edit**, **Turn on** / **Turn off**, **Delete**, **Add a client rule** |
| **Plugins** | Les plugins du hub (Plugman) : les lister demande Operator, les modifier la classe plugins du hub (Admin par défaut) ; Delete laisse le fichier sur le PC du hub. State, Start (When the hub starts / By hand), File; **Load**, **Reload**, **Unload**, **Edit**, **Delete**, **Add a plugin**, **Show plugin callbacks** |
| **Hub tools** | Autres écrans d'information et commandes du hub ; Stop the hub demande confirmation, puis le hub doit être relancé sur son PC. **Information**: Hub, Server, System, Ports, Hub addresses, Protocol, Buffers, GeoIP database, Process, Compression. **Controls**: Change user limit for a while, Hide my kicks, Check for hub updates, Update GeoIP database, **Stop the hub**. **Message by country**: Countries (e.g. `:US:GB:`), Message, **Send** |
| **Hub settings** | Lire et modifier les réglages du hub (les courants d'abord, recherche des autres). Admin+ (classe 5) |
| **Chat & console** | Chat principal, MP et réponses du hub au même endroit ; envoyer au chat principal, un MP ou une commande du hub |
| **Connection** | Adresse/pseudo/mot de passe viennent de l'onglet Hubs de l'appli ; **Connect**, **Disconnect** ; Avancé : pseudo d'opérateur, pseudo du bot du hub, préfixe des commandes, encodage, TLS (nmdcs) |
| **AI bot** | **Contrôle du bot IA :** état, redémarrer le bot, actualiser la documentation ; quiz et classement ; modifier les infos supplémentaires du bot ; personnalité, règles et messages (10 langues), qui peut lui parler, modèle d'IA, plafonds de dépenses et clé API ; chat de test et journal du chat. Voir [section 14](#s14) |

**Sur les hubs uHub :** uHub n'envoie ni CPU ni RAM, ces tuiles sont donc masquées. MOTD & docs, Welcome PM, Hublists, Hub settings, les commandes **Verlihub ›**, Restart hub et Restart bot n'y sont pas non plus. Pages :

*(Les fonctions d'administration sont en développement ; le hub ou l'appli peut nécessiter une reconfiguration pour que certaines fonctionnent. Veuillez contacter le développeur en cas de problème.)*

| Page | Ce que vous pouvez faire |
|---|---|
| **Dashboard** | Tuiles: Users online, Operators online, Total share, AI bot, Hub users / limit, Hub network, Hub uptime, Last hub reply. Actions rapides: Broadcast, Change topic, Reset topic, Show topic, Kick / ban / redirect, Unban (nick, CID, IP), Registered users, Find by IP, AI bot, Chat history, Clear chat history, Hub log, Log level, Hub statistics, Uptime, Version, My IP, Commands, Reload hub, Shut down hub (Shut down hub demande confirmation ; le hub doit ensuite être relancé sur son PC) |
| **Users** | Appuyez sur un utilisateur: PM, IP, Register, Redirect (`adcs://host:port`), Kick, Ban (1 hour / 1 day / 1 week / 30 days / Permanent) — kick et ban avec motif |
| **Registered users** | Ajouter un utilisateur (nick, level, password, **Generate**), **⟳ Refresh**; appuyez sur un compte: Change level, New password, Delete. Niveaux: `user`, `operator`, `super`, `admin`, `bot`, `ubot`, `opbot`, `opubot` |
| **AI bot** | Voir [section 14](#s14), sans Restart bot |
| **Chat & console** | Chat principal, commandes du hub, MP et réponses du hub au même endroit |
| **Connection** | Choisir le hub ; **Connect**, **Disconnect** ; Advanced |

**Sur les hubs YnHub :** le CPU et la RAM sont affichés. Une page ou un bouton n'apparaît que si votre compte peut utiliser sa commande sur ce hub. En haut, **⟳ Refresh** remplace Reload hub. Welcome PM, Hublists, les commandes **Verlihub ›**, Restart hub et Restart bot n'y sont pas. YnHub n'a pas de TLS. Pages :

*(Les fonctions d'administration sont en développement ; le hub ou l'appli peut nécessiter une reconfiguration pour que certaines fonctionnent. Veuillez contacter le développeur en cas de problème.)*

| Page | Ce que vous pouvez faire |
|---|---|
| **Dashboard** | Tuiles: Users online, Operators online, Hub users / limit, Hub CPU, Hub RAM, Hub uptime, Last hub reply. Actions rapides: Send message, Change topic, Main chat (Open to everyone / Locked), Kick / ban / mute, Bans, Unban, Accounts, Text commands, Hub settings, AI bot, User info, IP info, Nicks on an IP, Traffic statistics, Chat history, Hub info, Core info, Hide me, Hide my share, Commands, Save settings, Lock hub, Redirect everyone (un hub verrouillé paraît hors ligne et personne de nouveau ne peut se connecter, vous non plus si vous êtes déconnecté) |
| **Users** | Appuyez sur un utilisateur: PM, Info, Register, Kick, Ban (By IP / Nick only; heures, vide = permanent). More: Warn, PM from the hub bot, Drop, Mute / Unmute, Block / Unblock searching and downloading, Kennylize, Lunarize, Allow / Don't allow to talk while main chat is locked, Redirect, Speak in main chat as this user, Traffic |
| **Accounts** | Accounts, Registered nicks; Add an account / Add a registered nick (**Generate**), **⟳ Refresh**; appuyez sur un compte: Details, Change level, New password, Show password, Rename, Allowed IPs, Only allow these IPs, Expiry date, Comment, Greeting, Owner, Delete |
| **Bans** | Nicks, IPs, DNS, Clients, Temporary: + Add ban, Remove ban, Clear all |
| **Text commands** | Le MOTD et les autres textes du hub: Open, **Save**, Turn on, Turn off |
| **Hub settings** | Limits (User limit, Minimum / Maximum share, Maximum hubs, Minimum / Maximum slots, Slot ratio, Work pace), Redirects, Chat rooms, ISPs |
| **AI bot** | Voir [section 14](#s14), sans Restart bot |
| **Chat & console** | Chat principal, commandes du hub, MP et réponses du hub au même endroit |
| **Connection** | Choisir le hub ; **Connect**, **Disconnect** ; Advanced |

**Sur les hubs PtokaX :** Les tuiles CPU et RAM ne sont pas affichées. Une page ou un bouton n'apparaît que si votre compte peut utiliser sa commande sur ce hub. Il n'y a pas de bouton de rechargement en haut, ni MOTD & docs, Welcome PM, commandes **Verlihub ›** ou Restart bot. PtokaX n'a pas de TLS.

*(Les fonctions d'administration sont en développement ; le hub ou l'appli peut nécessiter une reconfiguration pour que certaines fonctionnent. Veuillez contacter le développeur en cas de problème.)*

**PtokaX a besoin d'un script pour modifier correctement les utilisateurs.** Sans [hubadmin.lua](https://github.com/stevemorris528/ptokax_hubadmin_lula-) sur le hub, l'appli ne peut pas lister les comptes du hub, changer un profil, définir le mot de passe d'un autre utilisateur ni renommer un compte. Pour l'installer :

1. Sur le PC du hub, téléchargez `hubadmin.lua` depuis https://github.com/stevemorris528/ptokax_hubadmin_lula- et copiez-le dans le dossier `scripts` de PtokaX.
2. Dans l'appli, ouvrez Hub admin → **Scripts**, saisissez `hubadmin.lua` et appuyez sur **Start** (s'il tourne déjà, appuyez sur **Restart** à côté).
3. Ouvrez **Accounts** et appuyez sur **⟳ Refresh**.

Seules les personnes autorisées à ajouter et supprimer des comptes peuvent les modifier ; personne ne peut modifier un compte au-dessus de son propre profil ni en attribuer un plus élevé. Les mots de passe ne sont jamais affichés.

**Hub settings, Redirects, Hublists, MOTD et Profiles** sur PtokaX passent aussi par hubadmin.lua et demandent sa dernière version ; seul le profil le plus élevé du hub peut les utiliser.

| Page | Ce que vous pouvez faire |
|---|---|
| **Dashboard** | Tuiles: Users online, Operators online, Total share, AI bot, Hub uptime, Last hub reply. Actions rapides: Send message, Change topic, Kick / ban / gag, Bans, Unban, Accounts, Scripts, AI bot, User info, IP info, Speak in 3rd person, My IP, Commands, Reload text files, Restart hub |
| **Users** | Appuyez sur un utilisateur: PM, Info, Kick (bannit aussi pour la durée par défaut du hub), Ban (par nick et IP, personne depuis cette IP, ou le nick seul ; une durée comme 30m, 2h ou 7d, vide = permanent). More: Drop, Disconnect, Redirect, Gag / Ungag, Make operator until they leave, Register |
| **Accounts** | Sans le script: Add account (**Generate**), Register somebody who is online, Remove account, My own password. **Nécessite hubadmin.lua:** ⟳ Refresh, Filter by nick or profile, Profile, Password, Rename |
| **Bans** | Nicks and IPs, IP ranges: + Add ban, Check a ban, ⟳ Refresh, Unban, Clear temporary, Clear permanent |
| **Scripts** | ⟳ Refresh, Start, Stop, Restart, Restart all scripts |
| **Hub settings** | Tous les réglages du hub, par groupes: On / off, Numbers, Texts; **Search settings**, **Save** |
| **Redirects** | Où le hub envoie les utilisateurs selon la raison (adresse vide = adresse principale): Main redirect address, Everybody who connects, Hub is full, Not registered (registered-only hub), Share too small or too big, Too few or too many slots, Hubs/slots ratio, In too many hubs, Nick too short or too long, Temporarily banned, Permanently banned, No client tag; **Redirect**, Send them to, **Save** |
| **Hublists** | Hublists où le hub s'inscrit, avec inscription automatique activée/désactivée: **+ Add**, **Edit**, **Turn on** / **Turn off**, **Remove** |
| **MOTD** | Modifier le message du jour du hub ; le désactiver ou l'envoyer en MP; **Save MOTD** |
| **Profiles** | Les profils (rangs) du hub et ce que chacun peut faire ; un profil ne peut pas être supprimé tant qu'un compte l'a: **+ Add profile**, ↑ / ↓, **Permissions**, **Delete** |
| **AI bot** | Voir [section 14](#s14), sans Restart bot |
| **Chat & console** | Chat principal, commandes du hub, MP et réponses du hub au même endroit |
| **Connection** | Choisir le hub ; **Connect**, **Disconnect** ; Advanced |

---

<a id="s14"></a>
## 14. Page AI bot (hub admin) — contrôle du bot IA

*(Les fonctions d'administration sont en développement ; le hub ou l'appli peut nécessiter une reconfiguration pour que certaines fonctionnent. Veuillez contacter le développeur en cas de problème.)*

Contrôle le bot de chat IA du hub (un script côté hub) par des commandes en message privé `botctl <commande>`
envoyées au pseudo du bot. Les opérateurs voient son état ; **seule la classe Master peut le modifier**.

Saisissez **Bot's nick on the hub** (par ex. `Hub`) et appuyez sur **⟳ Load bot**. La page a sept onglets :

**Overview**
- État : Running / Running, switched off / Not running. Indique si le bot s'est arrêté de lui-même (par ex. plafond
  de dépenses).
- **↻ Restart bot** redémarre le script du bot sur le hub. **⟳ Refresh docs** fait retélécharger tout de suite ce
  guide depuis GitHub par le bot.
- **Last GitHub docs update**, **Spend today**, **Spend this month** (avec les plafonds) et si une clé API est définie.

**Quiz** — un quiz de culture générale que le bot anime dans le chat principal.
- **▶ Start quiz now**, **■ Stop quiz**, état en direct (question x sur y, qui l'a lancé, joueurs, temps restant,
  prochaine partie automatique), questions téléchargées.
- **Scoreboard :** Player, Games, Wins, Beat the Chaser ; **⟳ Refresh scoreboard** ; **Reset scoreboard** (demande
  d'abord, irréversible).
- Réglages : **Quiz on** ; **The Chaser plays** (le bot joue aussi et les joueurs essaient de le battre) ; **Players
  can start a quiz** ; **Instant answers** (la première bonne réponse clôt la question) ; **Anyone can stop a quiz**.
- **Automatic games :** une partie toutes les N minutes (0 = désactivé).
- **Game length :** par nombre de questions ou par minutes ; joueurs par partie ; temps de réponse ; pause entre les
  questions ; arrêt après N questions sans réponse.
- **Points :** pour une bonne réponse, bonus pour le plus rapide ; **Chaser accuracy (%)**.
- **Who can play :** classe minimale ; attente des joueurs entre les parties.
- **Questions :** région (2 lettres, par ex. GB ; vide = monde entier) ; combien de questions garder téléchargées.
- Les joueurs utilisent `!quiz` et répondent avec `!a` `!b` `!c`. **Save quiz settings**.

**Additional bot info** — le texte à partir duquel le bot répond aux questions sur le hub. Si ce n'est pas dedans, le
bot dit qu'il ne sait pas. Les lignes commençant par `#` sont des notes visibles par vous seul. **⟳ Load** le lit
depuis le bot ; **Save additional bot info** l'enregistre (un long texte est envoyé en plusieurs morceaux). Les
changements s'appliquent dès la réponse suivante du bot.

**Personality & messages**
- **Personality** (comment le bot parle et se comporte) et **Rules** (une par ligne).
- **Welcome message** (`{nick}` et `{address}` sont remplis), **Timed notice** en anglais, russe, roumain, polonais,
  allemand, italien, espagnol, français, portugais et néerlandais, et les messages **TLS reminder**.
- **Save personality & messages**.

**Chat log** — **⟳ Refresh log** affiche les réponses récentes : Time, User, Question, Bot's answer.

**Test & API key**
- **Test chat :** posez une question au bot ; vous seul voyez la réponse, rien n'est publié sur le hub.
- **API key :** collez la nouvelle clé → **Replace key** (demande d'abord ; l'ancienne clé cesse de fonctionner
  immédiatement). Autorisé uniquement via une connexion chiffrée (nmdcs/TLS). La clé est stockée sur le hub et n'est
  plus jamais affichée, seulement ses derniers caractères.

**Settings** (**Save settings**)
- **Interrupteurs :** AI answers (désactivé = le bot publie toujours annonces et bienvenues et anime le quiz),
  Welcome message, Timed notice, TLS reminder.
- **Identité :** pseudo du bot (un mot), description (affichée dans la liste des utilisateurs), adresse sécurisée
  (`nmdcs://…`), déclencheurs (mots qui font répondre le bot, séparés par des espaces).
- **IA :** modèle (par ex. `claude-haiku-5-5`), réponse la plus longue dans le chat principal et en MP (caractères),
  messages retenus par conversation, oublier une conversation après (minutes), fenêtre de suivi (minutes) et
  intervalle (secondes).
- **Qui peut parler au bot :** classe minimale, délai par utilisateur (secondes), limite de fréquence (questions par
  secondes).
- **Minutage :** annonce toutes les (minutes), langues des annonces, rappel TLS toutes les (minutes ; 4320 = 3 jours),
  nombre maximal de rappels TLS par utilisateur.
- **Plafonds de dépenses :** plafond quotidien et mensuel en USD (0 = pas de plafond ; une fois atteint, le bot
  s'arrête de lui-même et prévient les Masters).
- **Journal et documentation :** réponses à garder dans le journal (0–1000), actualiser la documentation toutes les
  (heures), dépôt GitHub, branche et fichier de documentation.
- **Encodage du texte :** encodage du chat principal (par ex. utf-8), encodage d'entrée de secours (par ex. cp1252).
- **Autres réglages :** réglages du bot que l'appli ne connaît pas par leur nom ; on peut quand même les modifier et
  les enregistrer.

Après l'enregistrement, l'appli relit chaque valeur auprès du bot et vous signale si l'une n'a pas été enregistrée.
Des erreurs comme "<nick> is not in the hub's user list" ou "answered, but not with the control commands" signifient
que le bot n'est pas en ligne ou que son script ne prend pas en charge les commandes de contrôle.

---

<a id="s15"></a>
## 15. Fichiers et dossiers utilisés par l'appli

| Chemin | Contenu |
|---|---|
| `Download/Android-DC++/` | Dossier de téléchargement par défaut (aussi partagé) |
| `…/Android-DC++/FileLists/<nick>.xml` | Listes de fichiers enregistrées (onglet File Lists) ; non partagées |
| `Download/Android-DC++/.settings_backup` | Sauvegarde des réglages pour les réinstallations |
| `Download/Android-DC++/.pia_settings` | Sauvegarde du login PIA |

---

<a id="s16"></a>
## 16. FAQ et dépannage

**Est-ce que je perds mes hubs, réglages ou transferts quand je mets à jour ou désinstalle l'appli ?** Non. Android-DC++ enregistre automatiquement sur le téléphone vos réglages, hubs et transferts en cours. Après une mise à jour, ou une désinstallation puis réinstallation, réglages & hubs sont rechargés automatiquement.

**Combien de slots a l'appli ? Quel est le maximum ?** Android-DC++ a 5 slots d'envoi et 5 slots de téléchargement.

**Y a-t-il un lien de téléchargement de l'APK dans l'appli ? Où télécharger l'appli ?** Oui. ⋮ → About → la flèche
verte ⬇ télécharge le dernier APK. Lien de téléchargement : https://stevemorris528.github.io/

**L'appli a-t-elle un verrou Wi-Fi ? (Wi-Fi only)** Oui. Dans cette appli, « verrou Wi-Fi » et « WiFi Only » veulent
dire la même chose : ⋮ → cochez **WiFi Only** pour limiter téléchargements et envois au Wi-Fi/Ethernet. En données
mobiles, ils attendent.

**L'appli a-t-elle un panneau Hub admin ? L'appli prend-elle en charge des fonctions d'administration de hub ?** Oui.
Android-DC++ a des fonctions d'administration de hub : sur les hubs Verlihub, uHub, YnHub et PtokaX pour Operator ou plus : bouton
**Hub admin ›** au-dessus du Chat. Il couvre le tableau de bord, MOTD et documents, welcome PM, utilisateurs et
bannissements, comptes enregistrés, hublists, réglages du hub, console de chat et **contrôle du bot IA**
(activer/désactiver le bot IA du hub et le configurer ; les modifications nécessitent la classe Master).
Sur les hubs uHub, le panneau n'affiche que ce que uHub prend en charge (pas de tuiles CPU et RAM, MOTD, welcome PM, hublists ni réglages du hub).
Sur les hubs YnHub, le panneau affiche le CPU et la RAM, les utilisateurs, les comptes, les bans, les commandes de texte (MOTD), les réglages du hub et le bot IA, selon ce que votre compte peut utiliser.
Sur les hubs PtokaX, le panneau affiche les utilisateurs, les comptes, les bans, les scripts et le bot IA. **PtokaX a besoin du script hubadmin.lua sur le hub pour modifier correctement les utilisateurs** (lister les comptes, changer le profil, le mot de passe ou le nick) : https://github.com/stevemorris528/ptokax_hubadmin_lula-
**Hub settings, Redirects, Hublists, MOTD et Profiles** sur PtokaX passent aussi par hubadmin.lua et demandent sa dernière version ; seul le profil le plus élevé du hub peut les utiliser.
*(Les fonctions d'administration sont en développement ; le hub ou l'appli peut nécessiter une reconfiguration pour que certaines fonctionnent. Veuillez contacter le développeur en cas de problème.)*

**Les questions sur « l'appli », « elle » ou « Android-DC++ »** portent sur l'appli Android-DC++, pas sur le hub où
discute l'utilisateur. Répondez sur ce que l'appli sait faire.

**Comment me connecter à un hub ?** Onglet Login → pseudo + adresse → Connect. Ou onglet Hubs → appuyez sur un hub
enregistré → Connect. Ou ⋮ → Public Hub's → appuyez sur un hub → Connect to Hub.

**Comment enregistrer un hub / me connecter automatiquement au démarrage ?** Onglet Hubs → appuyez sur le hub → Add
to Favorite Hubs (ou Edit Hub Details → Save). Puis cochez sa case **Auto-connect**.

**Comment utiliser un autre pseudo ou un mot de passe sur un hub ?** Onglet Hubs → appuyez sur le hub →
**Edit Hub Details**.

**"Invalid Nickname"** — le pseudo est vide ou contient un espace.

**"Invalid Address"** — vérifiez le format ; `adc://` et `adcs://` nécessitent un port.

**Le hub affiche `⚠ REFUSED: …`** — le hub vous a refusé (mauvais mot de passe, pseudo pris, trop peu de slots,
partage trop petit, banni, pas le droit de chercher/télécharger). Corrigez la cause (par ex. Settings → Upload
slots, définissez le mot de passe dans Edit Hub Details) puis Reconnect. L'appli ne réessaie pas sans fin après
un refus.

**Keyprint changé / mauvais keyprint** — voir [section 7](#s7).

**L'icône de recherche manque** — elle n'apparaît que tant qu'au moins un hub est connecté.

**Téléchargement bloqué sur "Waiting for peer" / "Queued"** — l'autre utilisateur n'a pas de slot libre ou est hors
ligne/passif. L'appli réessaie seule ; appui long → **Force attempt** pour essayer tout de suite. Deux utilisateurs
passifs ne peuvent pas échanger.

**"Waiting for Wi-Fi"** — ⋮ → **WiFi Only** est coché et vous êtes en données mobiles. Décochez-le ou connectez-vous au Wi-Fi.

**"Slot not available and no cached list found."** — impossible d'obtenir la liste de fichiers de l'utilisateur et
il n'y a pas de copie enregistrée. Réessayez plus tard.

**Je suis toujours en Passive** — normal en données mobiles. En Wi-Fi, activez UPnP sur le routeur. Avec un VPN,
réglez VPN forwarded port ou PIA port forwarding.

**Où sont mes téléchargements ?** Dans `Download/Android-DC++`, sauf modification dans Settings → Downloads folder.
Appuyez sur un téléchargement terminé dans Transfers pour l'ouvrir.

**Comment partager plus de dossiers ?** Settings → Shared folders → Add folder. Puis ⋮ → Refresh File List (Share).

**Comment supprimer un fichier téléchargé ?** My Share → appui long → Delete, ou Transfers → appui long → Delete File.

**Comment empêcher quelqu'un de télécharger chez moi ?** Transfers → appui long sur son envoi → Stop / Block <nick>.

**L'appli continue de tourner après que je l'ai quittée.** C'est le service en arrière-plan qui garde les hubs
connectés. Utilisez ⋮ → Shutdown App ou le bouton **Stop DC++** de la notification.

**J'ai réinstallé et perdu mes hubs.** Accordez l'accès au stockage ; l'appli les restaure depuis
`Download/Android-DC++/.settings_backup` s'il existe.

**Comment mettre à jour ?** Automatiquement (l'appli demande) ou Settings → Check for updates. Dernier APK :
https://stevemorris528.github.io/

**Où trouver mon CID / keyprint ?** ⋮ → About → Copy CID & keyprint.

**Le bouton Hub admin n'apparaît pas** — seulement sur les hubs Verlihub, uHub, YnHub et PtokaX où vous êtes Operator ou plus.

**Changer de thème / couleur ?** Settings → Theme / Accent colour.

---

<a id="s17"></a>
## 17. Mots d'état que vous pouvez voir

**Hubs :** CONNECTED, CONNECTING, RECONNECTING, OFFLINE, OFFLINE (Favorite), ⚠ REFUSED, ⚠ KEYPRINT CHANGED,
⚠ WRONG KEYPRINT.

**Téléchargements :** Connecting, Queued, Downloading, Waiting for peer (raison), Waiting for Wi-Fi, Paused, Completed, Failed.

**Envois :** Connecting, Waiting for request, Queued, Uploading, Completed, Failed.

**Notifications :** "Queued: Waiting for slot...", "Connection lost, re-queuing...",
"Connection interrupted, auto-resuming...", "Download Paused", "Download Complete",
"Folder Download Complete", "Upload Complete", "PM from <nick>".

---

*Note pour les développeurs :* le code source contient aussi un test minimal de connexion NMDC "Hub Test"
(`HubTestFragment`, `TestActivity`), mais il n'est pas accessible depuis les menus actuels de l'appli.
