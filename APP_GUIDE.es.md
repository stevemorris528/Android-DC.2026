# Android DC++ (2026) — Funciones de la app y guía de usuario

Idiomas: [English](APP_GUIDE.md) · [Română](APP_GUIDE.ro.md) · [Polski](APP_GUIDE.pl.md) · [Русский](APP_GUIDE.ru.md) · [Deutsch](APP_GUIDE.de.md) ·
[Italiano](APP_GUIDE.it.md) · **Español** · [Français](APP_GUIDE.fr.md) · [Português](APP_GUIDE.pt.md) · [Nederlands](APP_GUIDE.nl.md) · [Magyar](APP_GUIDE.hu.md)

**Instalar la app:** ver [12.1 Instalar el APK](#apk) (cómo pasar Google Play Protect).

Los nombres de botones, pestañas y menús se dejan en inglés, tal como aparecen en la app.

Guía para usuarios, escrita a partir del código fuente de la app, versión **2.1.0** (se muestra en About como `2.1.0.<build>`).

- **Qué es:** un cliente Direct Connect (DC++) para Android. Te conectas a hubs, chateas, ves a otros usuarios,
  exploras sus archivos compartidos, descargas y subes, y envías mensajes privados.
- **Basado en:** el proyecto open-source original AnDCpp (Anish Shankar, Lakshminarayanan Srinivasan,
  Madhavan Malolan). Desarrollo posterior de stevemorris528 (PuffingMad).
- **Licencia:** GNU GPL v3.0.
- **Inicio:** https://stevemorris528.github.io/
- **Guardado automático:** tus ajustes, hubs y transferencias en curso se guardan automáticamente en el teléfono. Tras actualizar la app, o desinstalar y reinstalar, los ajustes y hubs se recargan automáticamente. Ver [sección 12](#s12).
- **Requiere:** Android 4.1 o posterior. Las transferencias cifradas entre usuarios requieren Android 5 o posterior.

---

## Índice

1. [Inicio rápido](#s1)
2. [Diseño de la pantalla: pestañas y el menú ⋮](#s2)
3. [Las pestañas, una por una](#s3)
4. [El menú ⋮](#s4)
5. [La pantalla Settings](#s5)
6. [Direcciones de hub y protocolos](#s6)
7. [Hubs seguros y keyprints](#s7)
8. [Descargas](#s8)
9. [Subidas y lo que compartes](#s9)
10. [Modo activo y pasivo, VPN y PIA](#s10)
11. [Funcionamiento en segundo plano, notificaciones y cierre](#s11)
12. [Copia de seguridad, reinstalación y actualizaciones](#s12)
13. [Panel Hub admin (operadores)](#s13)
14. [Página AI bot (hub admin) — control del bot de IA](#s14)
15. [Archivos y carpetas que usa la app](#s15)
16. [Preguntas frecuentes y solución de problemas](#s16)
17. [Palabras de estado que puedes ver](#s17)

---

<a id="s1"></a>
## 1. Inicio rápido

1. Abre la app. Permite el **acceso al almacenamiento** (necesario para descargar y para restaurar tus ajustes) y
   permítele **ignorar la optimización de batería** (mantiene las conexiones a los hubs en segundo plano).
2. Ve a la pestaña **Login**. Escribe un **Nickname** (sin espacios) y una **Hub Address**, p. ej. `hub.example.com:411`
   o `adcs://hub.example.com:2780`.
3. Toca **Connect**. Aparece una ventana "Connecting..."; cuando el hub está conectado, el botón muestra un momento
   **Connected** y se abre el **Chat** del hub.
4. En **Users** ves quién está en línea; toca un usuario → **Get file list** para ver sus archivos, mantén pulsado un
   archivo → **Download**.
5. Sigue el progreso en **Transfers**. Los archivos terminados están en `Download/Android-DC++` (se puede cambiar en Settings).
6. Para encontrar hubs: menú ⋮ → **Public Hub's**. Para buscar archivos en todos los hubs conectados: el **icono 🔍**
   de la barra superior (visible mientras haya al menos un hub conectado).
7. Para cerrar la app por completo: menú ⋮ → **Shutdown App** (Atrás no detiene la conexión en segundo plano).

En el primer inicio se añade un hub guardado por defecto (`nmdcs://bigbuds.servebeer.com:1069`).

---

<a id="s2"></a>
## 2. Diseño de la pantalla: pestañas y el menú ⋮

La barra superior muestra el título de la app, el **icono de búsqueda** (solo con un hub conectado), el **sobre de
PM ✉** (solo con un chat privado abierto, con una insignia que cuenta los PM sin leer; ver [3.12](#s3-12)) y el
**menú ⋮**. Debajo hay una fila de **pestañas**; desliza a izquierda/derecha o toca el nombre de una pestaña.

Pestañas, en orden (algunas aparecen solo cuando hacen falta):

| Pestaña | Cuándo aparece | Para qué sirve |
|---|---|---|
| **Welcome** | Siempre | Resumen del estado y botones rápidos |
| **Login** | Siempre | Escribes nick + dirección del hub, conectas |
| **Hubs** | Siempre | Hubs guardados y conectados, opciones por hub |
| **Chat** | Con un hub conectado/conectando | El chat principal del hub |
| **Users** | Con un hub conectado/conectando | Usuarios en línea en ese hub |
| **Search Results** | Tras una búsqueda | Resultados de todos los hubs conectados |
| **Transfers** | Siempre | Descargas y subidas con velocidad y progreso |
| **Network Stats** | Siempre | Totales descargados/subidos, modo de conexión |
| **File Lists** | Siempre | Listas de archivos guardadas de usuarios (consulta sin conexión) |
| **My Share** | Siempre | Ver / borrar los archivos que compartes |
| **<nick>'s FileList** / **<nick> (Offline)** | Al abrir una lista de archivos | Explorar los archivos de un usuario; cada carpeta se abre como página nueva |
| **PM: <nick>** | Con un chat privado abierto | Mensajes privados (una página por persona) |

**Botón Atrás:** se mueve una pestaña a la izquierda. En la primera pestaña, pulsa Atrás dos veces para salir de la
pantalla ("Please press back again to exit"). Salir de la pantalla **no** desconecta los hubs; usa **Shutdown App**.

---

<a id="s3"></a>
## 3. Las pestañas, una por una

### 3.1 Welcome
Muestra una de estas:
- "Connected to <hub>" / "Connected to N hubs" con los botones **Open <hub>/Open Hubs** y **Connect to another Hub**.
- "You have N saved hubs." con **View Saved Hubs** y **Connect to new Hub**.
- "No hubs added yet." con **Add and Connect to a Hub**.

Los botones llevan a la pestaña Hubs o Login.

### 3.2 Login
Campos:
- **Nickname** — no puede estar vacío ni contener espacios.
- **Hub Address (IP:Port)** — cualquier forma de la [sección 6](#s6).
- **Description** (opcional) — se muestra junto a tu nick. Se usa en cada hub que no tenga descripción propia
  (pon una por hub en Hubs → Edit Hub Details).
- Casilla **Active Mode (Requires Open Port)** — permite el modo activo; la app comprueba de todas formas si de verdad
  puede ser activa y si no pasa a pasivo ([sección 10](#s10)).
- **Download Folder** — muestra dónde se guardan los archivos (se cambia en Settings).
- Botón **Connect**.

El nick y la dirección se recuerdan. Puedes conectar varios hubs a la vez: escribe otra dirección y toca Connect otra
vez. Errores: "Invalid Nickname", "Invalid Address", "Please connect to the internet!".

### 3.3 Hubs
Lista todos los hubs **guardados** y **conectados**, ordenados de la A a la Z por dirección.

Cada fila muestra:
- Nombre del hub (o dirección) con una **✓** verde si es un hub guardado/favorito.
- Dirección, protocolo (🔒 si es seguro) y estado: `CONNECTED`, `CONNECTING`, `RECONNECTING`, `OFFLINE`,
  `⚠ REFUSED: <motivo>`, `⚠ KEYPRINT CHANGED`, `⚠ WRONG KEYPRINT`.
- `Users: N | Tag: <la etiqueta de tu cliente>` mientras está conectado, o `Protocol: …` sin conexión.
- Casilla **Auto-connect** (solo hubs guardados) — márcala para que el hub se conecte solo al iniciar la app. Los
  hubs guardados nuevos empiezan sin marcar.
- Botón **Open** (conectado/conectando) — abre el Chat de ese hub.

**Toca o mantén pulsado un hub** para ver el menú de opciones:

| Opción | Aparece cuando | Qué hace |
|---|---|---|
| Keyprint warning… | El hub seguro tuvo un problema de keyprint | Vuelve a mostrar el aviso con Trust new / Cancel |
| Connect | No conectado | Conecta con el nick guardado para este hub, si no con el del Login |
| Reconnect | Conectado / conectando | Corta y vuelve a abrir la conexión |
| Disconnect Hub | Conectado / conectando | Sale del hub; sigue en la lista |
| Delete Hub | Siempre | Desconecta y lo quita de los hubs guardados |
| Add to Favorite Hubs | Aún no guardado | Guarda el hub |
| Edit Hub Details | Siempre | Edita **dirección**, **nick para este hub**, **contraseña del hub** (nicks registrados), **descripción** (se muestra junto a tu nick) y **conexión** (tu conexión a internet, p. ej. Cable, DSL, 100; se muestra en el hub después de tu etiqueta; si el hub está conectado, el cambio se envía al momento). Cada campo tiene una etiqueta encima: Hub address, Nick, Password, Description, Connection. Save también guarda el hub. |
| Hub details | Siempre | Dirección, protocolo, nombre, estado, software del hub, keyprints. Botón **Copy**. |

Si el hub no tiene nick (aquí ni en Login), Connect abre primero Edit Hub Details.

### 3.4 Chat (chat principal del hub)
- Muestra el chat principal del hub elegido (con varios hubs conectados se queda en el que elegiste).
- Escribe en **Type a message...** y toca **Send** (o Enviar/Intro del teclado). `/me` funciona en hubs ADC.
- Un botón **Hub admin ›** aparece sobre el chat **solo en hubs Verlihub, uHub, YnHub y PtokaX donde eres Operator o superior**
  ([sección 13](#s13)).

### 3.5 Users
Cabecera "Connected Users: N". Cada fila: nick (operadores marcados), tamaño compartido, email, descripción
(comentario) y etiqueta, seguida de su conexión.

**Toca o mantén pulsado un usuario** para el menú:
1. **Get file list** — descarga y abre su lista de archivos (si falla, usa una copia guardada).
2. **Send private message** — abre una pestaña de PM.
3. **Hub commands** — solo si el hub envió comandos de menú contextual (y los del complemento Verlihub para tu rango).
   Los submenús llevan `›`; los comandos que piden datos preguntan cada valor (**Next** / **Send**).
4. **Copy** → Nick, Comment, Ip, Share, Tag, Email o **All**.

### 3.6 Búsqueda (🔍 arriba) y Search Results
- Toca 🔍, escribe, envía. La búsqueda va a **todos los hubs conectados**. ("Connect to a hub to search" si no hay ninguno.)
- Se abre la pestaña **Search Results (N)**: cada línea es `nick: nombrearchivo` con el tamaño; las carpetas como
  `[Folder] nombre`.
- **Toca un archivo** → ventana de confirmación (tamaño, de, a) → **Download**. Si ya tienes el archivo completo, se abre.
- **Toca una carpeta en los resultados** → abre la lista de archivos de ese usuario para descargar la carpeta desde allí.
- El botón **Clear** vacía los resultados.

### 3.7 Lista de archivos (los archivos de un usuario)
Se abre como **<nick>'s FileList** (usuario en línea) o **<nick> (Offline)** (copia guardada, usuario desconectado).
- **Toca una carpeta** → se abre como página nueva a la derecha (desliza atrás para subir).
- **Toca un archivo** → confirmar descarga (o se abre si ya lo tienes completo).
- **Mantén pulsado un archivo** → ventana "Download File": **Download** (a tu carpeta de descargas),
  **Download to...** (eliges carpeta), **Cancel**.
- **Mantén pulsada una carpeta** → "Download Folder": descarga la carpeta entera con todo su contenido
  (**Download** / **Download to...** / **Cancel**).
- Los iconos siguen el tipo (vídeo, música, imagen, documentos, pdf, exe, iso, web, texto, archivos comprimidos).

**Selector de carpeta Download to...:** eliges almacenamiento (Internal storage / SD card / USB), abres carpetas,
`.. (up)`, **New folder**, y luego **Download here**.

### 3.8 File Lists (listas guardadas)
- Cada lista de archivos que abres se guarda aquí, A–Z, con su tamaño. Tu propia lista aparece como "My File List".
- **Toca** para explorarla (funciona sin conexión; para descargar, el usuario debe estar en línea en un hub conectado).
- **Mantén pulsado** → **Delete Saved List**.

### 3.9 My Share
Ves lo que compartes: la carpeta de descargas más las carpetas compartidas extra (`[nombre] shared folder`).
Las carpetas muestran tamaño y número de archivos.
- **Toca una carpeta** para abrirla, `.. (up)` para volver.
- **Mantén pulsado un archivo/carpeta** → **Delete** (lo borra del teléfono; las descargas que guardaban allí se
  quitan de Transfers y tu compartido se actualiza).
- **Mantén pulsada una carpeta compartida extra** → **Stop sharing** (los archivos no se borran).

### 3.10 Transfers
Arriba: **⬇ velocidad de descarga** total, **⬆ velocidad de subida**, `DL: sesión (total)`, `UL: sesión (total)`,
**Mode: Active/Passive (…)** y un resumen `Active | Queued | Total | Done | Failed`. **Clear Finished** quita los
elementos terminados.

**Lista de descargas** (las más rápidas primero). Cada fila: nombre del archivo (o "(Folder)"),
`From: nick | estado | % (hecho / tamaño)`, velocidad y tiempo restante. **Toca una descarga terminada** para abrir
el archivo. **Mantén pulsado** para las opciones:

| Opción | Qué hace |
|---|---|
| Pause | Pausa la descarga |
| Resume | Reanuda una descarga pausada/fallida (sigue donde se quedó) |
| Force attempt | Reintenta ya una descarga en espera en lugar de esperar el retraso |
| Open File | Abre un archivo terminado |
| Open hub (<hub>) | Abre el chat del hub por el que va la descarga |
| Remove Download | La quita de la lista (el archivo se queda) |
| Delete File | La quita y borra el archivo o archivos (pide confirmación) |

**Lista de subidas** ("No uploads running" si está vacía). Cada fila: archivo, `To: nick | estado | progreso`,
velocidad, tiempo restante. **Mantén pulsada** una subida: **Stop Upload**, **Stop All Uploads to <nick>**,
**Block <nick> (until app restart)** / **Unblock**, **Stop All Uploads**, **Open hub**.

### 3.11 Network Stats
- **Connection:** tu modo actual, p. ej. `Active (UPnP, 1.2.3.4)` o `Passive (motivo)`.
- **All Time** y **This Session:** totales DL y UL (los totales históricos se mantienen tras reiniciar).
- **Uploads / Downloads (This Session):** completadas, fallidas, activas, en cola, pausadas, fallos de handshake,
  errores de conexión.

<a id="s3-12"></a>
### 3.12 PM: <nick> (chat privado)
- Una página por persona; desliza entre ellas. Muestra el hub al que pertenece.
- **Send**, **Get File List** (los archivos de ese usuario), **Close** (cierra la pestaña; los mensajes se conservan
  si la vuelves a abrir).
- Los PM entrantes añaden una pestaña sin cambiar de pantalla. Con la app en segundo plano recibes la notificación
  "PM from <nick>"; tócala para abrir el chat.

**Sobre de PM ✉ (barra superior).** Visible mientras haya al menos un PM abierto. La insignia es el total de PM sin
leer (99+ por encima de 99). Tócalo para ver la lista de PM:
- La insignia cuenta cada PM nuevo, también en un PM ya abierto en pantalla, y se actualiza mientras escribes sin
  cerrar el teclado.
- Cada PM y sala de chat abierta, los más nuevos primero, con el último mensaje como vista previa y su propio número
  de no leídos.
- Las personas muestran sus iniciales; las **salas de chat** un icono de grupo y cuántos miembros han escrito allí.
  En una sala la vista previa muestra quién escribió (`nick: mensaje`), y tu último mensaje aparece como `You: …`.
- Toca una fila para ir a ese PM. **×** en una fila cierra ese PM.
- **⊘** (rojo) en una fila **bloquea los PM de ese usuario en ese hub** — p. ej. un bot del hub que envía el mismo
  mensaje una y otra vez. El PM se cierra y aparece "PMs from <nick> are blocked.". Desde entonces sus PM se
  ignoran: sin pestaña, fila, insignia ni notificación. El bloqueo se guarda y sigue tras reiniciar la app.
- **Mark all read** pone a cero todos los no leídos. **Close all** cierra todos los PM.
- El chat principal del hub nunca está en la lista. Las listas largas se desplazan dentro.
- Abrir un PM pone a cero sus no leídos.

---

<a id="s4"></a>
## 4. El menú ⋮

| Elemento | Qué hace |
|---|---|
| **Public Hub's** | Abre la lista pública de hubs ([4.1](#s4-1)) |
| **Refresh File List (Share)** | Vuelve a escanear ya tus carpetas compartidas y calcula el hash de los archivos nuevos/cambiados |
| **WiFi Only** (casilla), también llamado **bloqueo Wi-Fi** | Es el bloqueo Wi-Fi de la app. Marcado, las descargas **y** subidas solo van por Wi-Fi/Ethernet; con datos móviles esperan ("Waiting for Wi-Fi") |
| **Settings** | Abre la pantalla Settings ([sección 5](#s5)) |
| **About** | Versión y fecha de compilación, créditos, **enlace de descarga del APK** (flecha verde ⬇: tócala para descargar el APK más reciente), **tu ADC CID** y **tu keyprint TLS**; botón **Copy CID & keyprint** |
| **License (GNU GPLv3)** | Muestra el resumen de la licencia |
| **Shutdown App** | Pausa las transferencias, guarda el estado, desconecta todos los hubs y cierra la app por completo ("Closing transfers please wait :-)") |

<a id="s4-1"></a>
### 4.1 Public Hubs
- Descarga una lista pública de hubs (por defecto `http://hublist.pwiam.com/hublist.xml.bz2`; también `dchublist.org`).
  Se admiten listas comprimidas `.bz2`.
- Elige la **Source** de la lista, **Add URL**, **Edit URLs** (editar o borrar; la última URL no se puede borrar),
  **Refresh**.
- Cada hub muestra nombre, descripción, dirección (🔒 si es seguro, y una segunda dirección segura si la tiene),
  usuarios, total compartido y país.
- **Toca un hub:** **Connect to Hub**, **Add to Favorite Hubs**, **Copy Address**; si el hub tiene dirección segura,
  también **Connect (Secure)**, **Add Secure to Favorite Hubs**, **Copy Secure Address**.
- Para conectar desde aquí hace falta primero un nick en la pestaña Login.

---

<a id="s5"></a>
## 5. La pantalla Settings

| Sección | Ajuste | Notas |
|---|---|---|
| Appearance | **Theme** | Light mode / Dark mode (oscuro por defecto) |
| Appearance | **Accent colour** | Teal (por defecto), Blue, Green, Orange, Purple |
| Transfers | **Downloads folder** | Escribe una ruta nueva. Por defecto `Download/Android-DC++` |
| Transfers | **Shared folders** | La carpeta de descargas siempre se comparte. **Add folder** comparte más carpetas (cada una aparece como carpeta en tu compartido); toca una para **Stop sharing**. A los archivos nuevos se les calcula el hash, lo que puede tardar |
| Transfers | **Upload slots** | Cuántas subidas a la vez. **Máximo 5, mínimo 3** |
| Transfers | **Download slots** | Cuántas descargas a la vez: **5** |
| Connection | **VPN forwarded port** | Si tu VPN redirige un puerto al teléfono, escríbelo (1024–65535). Con la VPN activa, la app escucha en él y pasa a activo. Algunas VPN cambian el puerto en cada reconexión |
| Connection | **PiA port forwarding** | Off / On. Con Private Internet Access, la app obtiene un puerto redirigido automáticamente |
| Connection | **PiA login** | Usuario de PIA (p1234567) y contraseña; solo para obtener un token de redirección de puertos de PIA, guardados en privado en el teléfono, enviados solo a PIA. Se comprueban justo después de guardar |
| About | **Check for updates** | Muestra la compilación instalada; busca en GitHub un APK más nuevo |

---

<a id="s6"></a>
## 6. Direcciones de hub y protocolos

| Escribes | Protocolo | Notas |
|---|---|---|
| `host` o `host:port` o `dchub://host:port` | NMDC | DC clásico. Puerto 411 si no se indica |
| `nmdcs://host:port` | NMDC sobre TLS | Conexión cifrada con el hub |
| `adc://host:port` | ADC | Protocolo DC más nuevo. **Puerto obligatorio** |
| `adcs://host:port` | ADC sobre TLS | Cifrado. Opcional `/?kp=SHA256/<base32>` fija el keyprint del hub |

En hubs ADC/ADCS la app admite: inicio de sesión (incluido nick registrado + contraseña), lista de usuarios, chat
principal y `/me`, PM, buscar y responder búsquedas, listas de archivos, descargas por TTH con reanudación, subidas,
activo y pasivo, transferencias cifradas (ADCS/0.10, TLS 1.2/1.3), la extensión BLOM, menús contextuales del hub,
mensajes de rechazo legibles.

Conectar el mismo hub con el otro protocolo (normal o seguro) sustituye la conexión anterior.

---

<a id="s7"></a>
## 7. Hubs seguros y keyprints

- La primera vez que te conectas a un hub `nmdcs://` o `adcs://`, se recuerda su **keyprint** (huella del certificado).
- Si cambia después, la app muestra **"Keyprint changed: <hub>"** con **Trust new** (recordar el nuevo y reconectar)
  o **Cancel** (seguir desconectado). Confía solo si sabes que el hub cambió su certificado.
- Si la dirección contiene `?kp=` y el keyprint del hub no coincide, aparece **"Wrong keyprint"** y la app se niega a
  conectar. Corrige o quita la parte `?kp=` de la dirección.
- Pestaña Hubs → hub → **Hub details** muestra el keyprint de esta conexión, el de la dirección y el de confianza.
- Tu identidad: **About** muestra tu **ADC CID** y tu **TLS keyprint**; ambos se conservan tras reinstalar gracias a
  la copia de seguridad de los ajustes.

---

<a id="s8"></a>
## 8. Descargas

- Empieza desde una lista de archivos (tocar/mantener pulsado), desde Search Results, o descarga carpetas enteras.
- Los archivos van a la carpeta de descargas salvo que uses **Download to...**. Si el nombre ya existe, se añade
  ` (1)`, ` (2)`.
- Las descargas **se reanudan** tras cortes, reconexiones, cambios de red y reinicios de la app (la cola se guarda y
  se restaura en pausa tras un Shutdown o una reinstalación).
- Si el usuario no tiene ningún slot libre, la descarga espera y reintenta ("Queued: Waiting for slot..." /
  "Waiting for peer"). Usa **Force attempt** para intentarlo ya.
- Si el usuario ya no tiene el archivo: "Failed: file not available on <nick>" (no se reintenta hasta que toques Resume).
- Las descargas de carpetas muestran una sola notificación "Downloading Folder: <nombre>" con `Downloaded x/y files`.
- Con **WiFi Only** activado, las descargas con datos móviles esperan ("Waiting for Wi-Fi").

---

<a id="s9"></a>
## 9. Subidas y lo que compartes

- Otros pueden descargar lo que compartes: tu carpeta de descargas más las carpetas extra (Settings → Shared folders).
  La carpeta `FileLists` nunca se comparte.
- Tu compartido se reconstruye cada vez que abres la app; los hashes se guardan, así que solo se procesan los archivos
  nuevos/cambiados. Usa ⋮ → **Refresh File List (Share)** para hacerlo ya.
- Gestiona las subidas en curso desde **Transfers** (parar, parar todas a un usuario, bloquear a un usuario hasta reiniciar).
- Con **WiFi Only** activado, las subidas se detienen con datos móviles (el estado muestra "UL paused: Wi-Fi only, on mobile data").

---

<a id="s10"></a>
## 10. Modo activo y pasivo, VPN y PIA

- **Activo** = otros usuarios pueden conectarse a ti (más rápido, funciona con usuarios pasivos). **Pasivo** = solo
  puedes conectarte tú; dos usuarios pasivos no pueden transferir entre sí.
- La app lo averigua sola (cuando "Active Mode" en Login está marcado):
  1. Una IP pública en el teléfono → activo ("public IP").
  2. En Wi-Fi detrás de un router → pide al router una asignación de puerto (UPnP / NAT-PMP) → activo ("UPnP").
  3. Si no, pasivo (NAT del operador móvil, UPnP desactivado, doble NAT…).
- Con VPN: configura **VPN forwarded port**, o activa **PiA port forwarding** + **PiA login** para Private Internet Access.
- El modo se vuelve a comprobar en cada cambio de red; los hubs se reconectan con el modo nuevo. Al iniciar, la
  conexión automática espera (máx. 30 s) a conocer el modo ("Checking connection mode before reconnecting hubs…").
- Modo actual: **Transfers** (Mode: …) y **Network Stats** (Connection).

---

<a id="s11"></a>
## 11. Funcionamiento en segundo plano, notificaciones y cierre

- Las conexiones a los hubs funcionan en un servicio en segundo plano con una notificación permanente
  "Android DC++ Client — N active hub connections" y un botón **Stop DC++**.
- Reconexión automática tras cortes y cambios de red. Si un hub dice que no vuelvas (p. ej. muy pocos slots, baneado),
  la app **no** sigue reconectando y muestra `⚠ REFUSED: <motivo>`.
- Otras notificaciones: progreso/completada/pausada de descarga, subida completada, PM from <nick>, actualización disponible.
- **Shutdown App** (⋮) es la forma correcta de pararlo todo; pausa y guarda las descargas y quita las asignaciones de
  puertos del router.

---

<a id="s12"></a>
## 12. Copia de seguridad, reinstalación y actualizaciones

- **Copia automática en el teléfono:** la app guarda automáticamente tus ajustes, hubs guardados, nicks, contraseñas de hubs, puertos, carpeta de descargas, carpetas compartidas, casillas de auto-connect, tu identidad ADC y las transferencias en curso en `Download/Android-DC++/.settings_backup`. No tienes que hacer nada. Tras una **actualización de la app**, o tras **desinstalar y reinstalar**, los ajustes y hubs se recargan automáticamente cuando das acceso al almacenamiento ("Restored saved hubs and settings") y la pantalla se reinicia. El login de PIA tiene su propia copia (`.pia_settings`). Las descargas sin terminar también se restauran. (Las contraseñas de la copia están ofuscadas, no cifradas con fuerza.)
- **Actualización automática:** al iniciar y cada 30 minutos la app comprueba las versiones de GitHub de
  `stevemorris528/Android-DC.2026` por si hay un APK más nuevo. Si lo encuentra, te pregunta si quieres instalarlo
  (ventana en la app o notificación). Tras instalar, la app se reinicia sola. Comprobación manual:
  Settings → **Check for updates**.

<a id="apk"></a>
### 12.1 Instalar el APK (Android bloquea las apps de fuera de Google Play)

Android-DC++ no está en Google Play, así que Android muestra avisos al instalarla. Es normal en cualquier app
instalada fuera de Play. Sigue estos pasos en el **teléfono**.

**1. Descarga el APK**
- Abre **https://stevemorris528.github.io/** en el navegador del teléfono (p. ej. Chrome).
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

---

<a id="s13"></a>
## 13. Panel Hub admin (operadores)

*(Las funciones de administración están en desarrollo y puede que haya que reconfigurar el hub o la app para que algunas funcionen. Contacta con el desarrollador si tienes algún problema.)*

Para hubs **Verlihub** (NMDC), **uHub** (ADC), **YnHub** (NMDC) y **PtokaX** (NMDC). La app detecta el software de cada hub y elige automáticamente el Hub admin adecuado, de un hub a otro. Todo se envía por la propia conexión de la app con
el hub como comandos normales de operador; nada se envía a otros hubs.

### 13.1 Tu rango — Verlihub
Al conectar, la app envía en silencio `+myinfo` y lee tu clase. Clases: Guest, Registered, VIP, Operator, Cheef,
Admin, Master. Si es desconocida, usa Operator cuando estás en la lista de operadores, si no Guest. Modo del
complemento por hub: **Auto (only on Verlihub hubs)**, **Always on**, **Off**. También puedes fijar tu rango a mano
(solo tu nivel o inferior).

### 13.2 Comandos del hub (pestaña Users → usuario → Hub commands) — Verlihub
Los comandos que permite tu rango aparecen en **Verlihub ›**, por ejemplo:
- Todos: Help, My info, My IP, About this hub, Register me; Registered: Change my password.
- VIP+: Kick. Operator+: Get IP / host / info, Kick, Drop, Gag/Ungag, Ban, Temp ban, Unban, Set topic, Hide me.
- Cheef+: Temporary class, mensajes a clases/a todos. Admin+: Register user, Change class, Delete registration,
  Hub name/description, Max users, Min share, Hub owner, Show/Change a setting, Reload config, Hub stats.
- Master: Register on hublists, **Restart hub**, **Stop hub** (ambos piden confirmación; un hub detenido no se puede
  iniciar desde la app).

### 13.3 Panel Hub admin
Se abre con el botón **Hub admin ›** sobre el Chat (Operator o superior en un hub Verlihub, uHub, YnHub o PtokaX). Un panel a pantalla
completa "Hub admin" con un cajón **☰**, un punto de estado (Online / Connecting… / Offline / Error) y
**⟳ Reload hub**. Incluye el **control del bot de IA** (la página AI bot, sección 14). Páginas:

Cada software de hub tiene funciones distintas; el panel muestra solo las páginas y tarjetas que ese hub admite.

**En hubs Verlihub:**

*(Las funciones de administración están en desarrollo y puede que haya que reconfigurar el hub o la app para que algunas funcionen. Contacta con el desarrollador si tienes algún problema.)*

| Página | Qué puedes hacer |
|---|---|
| **Dashboard** | Usuarios en línea, operadores en línea, total compartido, info del hub, última respuesta del hub; acciones rápidas: Broadcast, Change topic, Kick/ban, Unban, Edit MOTD, Edit rules, Welcome PM, Reload hub, Restart hub, Broadcast to hublists, estado del bot de IA |
| **MOTD & docs** | Lista de documentos del hub (MOTD, reglas, ayuda…); **+ New doc**; editar texto, quién lo recibe (clase desde/hasta), enviar como PM, enviar al iniciar sesión, listar en +help, nick del remitente; **Save**, **Reload from hub**, **Delete** |
| **Welcome PM** | Activar/desactivar el PM enviado en cada conexión, escribirlo (p. ej. `Welcome %[NICK]!`), **Save welcome PM**; ver otros mensajes enviados al iniciar sesión |
| **Users** | Usuarios en línea con filtro (nick, descripción, IP); Info, PM, Kick, Ban (1 hora / 1 día / 1 semana / 30 días / Permanent, con motivo), Copy; **More…**: Show IP, Show host, Drop (disconnect, no ban), Change class for now, Protect from kicks for now, Hide their kicks, Show their kicks again, Gag (VIP gag), Ungag, User rights…, Find users on the same IP |
| **Registered users** | Cuentas del hub, filtro por nick/clase; **Register user** (nick, clase, contraseña con **Generate**); cambiar clase, poner contraseña, renombrar, activar/desactivar, borrar cuenta; **More…**: Protect from kicks by a class, Hide their kicks from a class, Operator note, User note, E-mail, Only allow login from this IP, Alternate IP, IP shown to others, Hide their share, Hide main chat from them, Hide their kicks, Hide their operator key, Show operator key below operator class, Hide connection messages |
| **Hublists** | Direcciones de hublists donde se registra el hub; **+ Add**, Remove, **⟳ Check which are live**, **⌖ Register now (!hublist)**; registro manual o automático con intervalo; opciones (puerto, enviar compartido mínimo, enviar dirección del hub). Admin+ |
| **Scripts** | Los scripts `.lua` de la carpeta de scripts del hub, en marcha o parados (con la memoria usada); **Start**, **Restart**, **Stop** (un script de bot sale del hub; el hub vuelve a iniciar todos los scripts al reiniciarse); iniciar un script por nombre de archivo o ruta completa (**Start script**); **Refresh**; **Lua plugin**: Log level, Error class, **Lua plugin info**, **Lua version** |
| **Script settings** | Ajustes guardados por los scripts y plugins del hub; **Search settings**, cambia un valor y toca **Set**. Se guarda al instante; si nada cambia, reinicia el script en la página Scripts |
| **Redirects** | Adónde envía el hub a los usuarios que rechaza. Cada redirección muestra When, Hours, Countries, Connection, Min share y Used; **Edit**, **Turn on** / **Turn off**, **Delete**, **Refresh**. **Add redirect**: Send them to, Connection (Any / Encrypted only / Not encrypted only), Minimum share in GB, From hour / To hour, Countries (e.g. `:US:GB:`), When (Banned or kicked, Hub is full, Share too small or too big, Wrong or missing tag, Wrong password, Invalid key, Hub is busy, Reconnecting too fast, Bad or taken nick, Clone, Same user connecting twice). Si encajan varias redirecciones, el hub elige una al azar. **Users without encryption:** adónde se envía a los usuarios que se conectan sin cifrado (vacío = no redirigir), **Set** |
| **Bans** | Todos los bans del hub (Operator o superior); How long vacío = permanente. **Add a ban**: Ban by (Online user (nick + IP), Nick, IP address, IP range, Nick prefix, Exact share size (bytes), Host level 1 / 2 / 3, Reverse host), Who, Reason, How long; Show the newest 100 / 500 / 2000, Filter…, **Details**, **Remove**; **Temporary bans**: Look up, Remove; **Clear lists**: Clear all bans, Clear temporary bans, Clear unban history, Clear kick history, Clear temporary rights, Clear everything |
| **User rights** | Quitar o dar un derecho a un usuario por un tiempo (Operator o superior; dar derechos requiere más); For how long vacío = 7 días. Nick, What (Block main chat, Block private messages, Block main chat and PMs, Block downloading, Block search, Block changing their info, Allow hiding their share, Allow kicking others, Allow registering others, Allow operator chat, Allow changing info, Make a VIP that may kick, Clear all their temporary rights), For how long; **Apply**, **Undo it** |
| **Find users** | Buscar usuarios conectados (Operator o superior). Find by: IP address, IP range, Country code, City, Hub port they used, Hub address they used, Encryption (TLS version), Supports flag, NMDC version, Text in their info; **Find** |
| **Connection types** | Reglas de slots y subida por tipo de conexión (p. ej. DSL); los usuarios de un tipo borrado siguen las reglas por defecto. Slots, Upload limit, Upload per slot, Description; **Edit**, **Delete**, **Add a connection type** |
| **Client rules** | Qué clientes DC y versiones pueden usar el hub (Admin o superior). Client name, Client ID in its tag, Ban every version, Lowest / Highest version allowed, Lowest version to search and download, Rule turned on; **Edit**, **Turn on** / **Turn off**, **Delete**, **Add a client rule** |
| **Plugins** | Los plugins del hub (Plugman): listarlos requiere Operator, cambiarlos la clase de plugins del hub (Admin por defecto); Delete deja el archivo en el PC del hub. State, Start (When the hub starts / By hand), File; **Load**, **Reload**, **Unload**, **Edit**, **Delete**, **Add a plugin**, **Show plugin callbacks** |
| **Hub tools** | Más pantallas de información y controles del hub; Stop the hub pide confirmación y luego hay que volver a iniciar el hub en su PC. **Information**: Hub, Server, System, Ports, Hub addresses, Protocol, Buffers, GeoIP database, Process, Compression. **Controls**: Change user limit for a while, Hide my kicks, Check for hub updates, Update GeoIP database, **Stop the hub**. **Message by country**: Countries (e.g. `:US:GB:`), Message, **Send** |
| **Hub settings** | Leer y cambiar los ajustes del hub (primero los comunes, buscar los demás). Admin+ (clase 5) |
| **Chat & console** | Chat principal, PM y respuestas del hub en un solo sitio; enviar al chat principal, un PM o un comando del hub |
| **Connection** | Dirección/nick/contraseña vienen de la pestaña Hubs de la app; **Connect**, **Disconnect**; Avanzado: nick de operador, nick del bot del hub, prefijo de comandos, codificación, TLS (nmdcs) |
| **AI bot** | **Control del bot de IA:** estado, reiniciar el bot, actualizar la documentación; concurso y marcador; editar la información adicional del bot; personalidad, reglas y mensajes (10 idiomas), quién puede chatear con él, modelo de IA, límites de gasto y clave API; chat de prueba y registro del chat. Ver [sección 14](#s14) |

**En hubs uHub:** uHub no envía CPU ni RAM, así que esas tarjetas están ocultas. Tampoco están MOTD & docs, Welcome PM, Hublists, Hub settings, los comandos **Verlihub ›**, Restart hub ni Restart bot. Páginas:

*(Las funciones de administración están en desarrollo y puede que haya que reconfigurar el hub o la app para que algunas funcionen. Contacta con el desarrollador si tienes algún problema.)*

| Página | Qué puedes hacer |
|---|---|
| **Dashboard** | Tarjetas: Users online, Operators online, Total share, AI bot, Hub users / limit, Hub network, Hub uptime, Last hub reply. Acciones rápidas: Broadcast, Change topic, Reset topic, Show topic, Kick / ban / redirect, Unban (nick, CID, IP), Registered users, Find by IP, AI bot, Chat history, Clear chat history, Hub log, Log level, Hub statistics, Uptime, Version, My IP, Commands, Reload hub, Shut down hub (Shut down hub pide confirmación; después hay que volver a iniciar el hub en su PC) |
| **Users** | Toca un usuario: PM, IP, Register, Redirect (`adcs://host:port`), Kick, Ban (1 hour / 1 day / 1 week / 30 days / Permanent) — kick y ban con motivo |
| **Registered users** | Añadir usuario (nick, level, password, **Generate**), **⟳ Refresh**; toca una cuenta: Change level, New password, Delete. Niveles: `user`, `operator`, `super`, `admin`, `bot`, `ubot`, `opbot`, `opubot` |
| **AI bot** | Ver [sección 14](#s14), sin Restart bot |
| **Chat & console** | Chat principal, comandos del hub, PM y respuestas del hub en un solo lugar |
| **Connection** | Elige el hub; **Connect**, **Disconnect**; Advanced |

**En hubs YnHub:** se muestran CPU y RAM. Una página o un botón aparece solo si tu cuenta puede usar su comando en ese hub. Arriba aparece **⟳ Refresh** en lugar de Reload hub. No están Welcome PM, Hublists, los comandos **Verlihub ›**, Restart hub ni Restart bot. YnHub no tiene TLS. Páginas:

*(Las funciones de administración están en desarrollo y puede que haya que reconfigurar el hub o la app para que algunas funcionen. Contacta con el desarrollador si tienes algún problema.)*

| Página | Qué puedes hacer |
|---|---|
| **Dashboard** | Tarjetas: Users online, Operators online, Hub users / limit, Hub CPU, Hub RAM, Hub uptime, Last hub reply. Acciones rápidas: Send message, Change topic, Main chat (Open to everyone / Locked), Kick / ban / mute, Bans, Unban, Accounts, Text commands, Hub settings, AI bot, User info, IP info, Nicks on an IP, Traffic statistics, Chat history, Hub info, Core info, Hide me, Hide my share, Commands, Save settings, Lock hub, Redirect everyone (un hub bloqueado parece desconectado y nadie nuevo puede entrar, tampoco tú si te desconectas) |
| **Users** | Toca un usuario: PM, Info, Register, Kick, Ban (By IP / Nick only; horas, vacío = permanente). More: Warn, PM from the hub bot, Drop, Mute / Unmute, Block / Unblock searching and downloading, Kennylize, Lunarize, Allow / Don't allow to talk while main chat is locked, Redirect, Speak in main chat as this user, Traffic |
| **Accounts** | Accounts, Registered nicks; Add an account / Add a registered nick (**Generate**), **⟳ Refresh**; toca una cuenta: Details, Change level, New password, Show password, Rename, Allowed IPs, Only allow these IPs, Expiry date, Comment, Greeting, Owner, Delete |
| **Bans** | Nicks, IPs, DNS, Clients, Temporary: + Add ban, Remove ban, Clear all |
| **Text commands** | La MOTD y los demás textos del hub: Open, **Save**, Turn on, Turn off |
| **Hub settings** | Limits (User limit, Minimum / Maximum share, Maximum hubs, Minimum / Maximum slots, Slot ratio, Work pace), Redirects, Chat rooms, ISPs |
| **AI bot** | Ver [sección 14](#s14), sin Restart bot |
| **Chat & console** | Chat principal, comandos del hub, PM y respuestas del hub en un solo lugar |
| **Connection** | Elige el hub; **Connect**, **Disconnect**; Advanced |

**En hubs PtokaX:** Las tarjetas de CPU y RAM no se muestran. Una página o un botón aparece solo si tu cuenta puede usar su comando en ese hub. Arriba no hay botón de recarga, y tampoco están MOTD & docs, Welcome PM, los comandos **Verlihub ›** ni Restart bot. PtokaX no tiene TLS.

*(Las funciones de administración están en desarrollo y puede que haya que reconfigurar el hub o la app para que algunas funcionen. Contacta con el desarrollador si tienes algún problema.)*

**PtokaX necesita un script para editar usuarios correctamente.** Sin [hubadmin.lua](https://github.com/stevemorris528/ptokax_hubadmin_lula-) en el hub, la app no puede listar las cuentas del hub, cambiar un perfil, poner la contraseña de otro usuario ni renombrar una cuenta. Para instalarlo:

1. En el PC del hub, descarga `hubadmin.lua` de https://github.com/stevemorris528/ptokax_hubadmin_lula- y cópialo en la carpeta `scripts` de PtokaX.
2. En la app, abre Hub admin → **Scripts**, escribe `hubadmin.lua` y toca **Start** (si ya está en marcha, toca **Restart** al lado).
3. Abre **Accounts** y toca **⟳ Refresh**.

Solo quien puede añadir y quitar cuentas puede editarlas; nadie puede editar una cuenta por encima de su propio perfil ni dar uno superior. Las contraseñas nunca se muestran.

**Hub settings, Redirects, Hublists, MOTD y Profiles** en PtokaX también funcionan con hubadmin.lua y necesitan su versión más reciente; solo el perfil más alto del hub puede usarlos.

| Página | Qué puedes hacer |
|---|---|
| **Dashboard** | Tarjetas: Users online, Operators online, Total share, AI bot, Hub uptime, Last hub reply. Acciones rápidas: Send message, Change topic, Kick / ban / gag, Bans, Unban, Accounts, Scripts, AI bot, User info, IP info, Speak in 3rd person, My IP, Commands, Reload text files, Restart hub |
| **Users** | Toca un usuario: PM, Info, Kick (también banea durante el tiempo predeterminado del hub), Ban (por nick e IP, nadie desde esa IP o solo el nick; un tiempo como 30m, 2h o 7d, vacío = permanente). More: Drop, Disconnect, Redirect, Gag / Ungag, Make operator until they leave, Register |
| **Accounts** | Sin el script: Add account (**Generate**), Register somebody who is online, Remove account, My own password. **Necesita hubadmin.lua:** ⟳ Refresh, Filter by nick or profile, Profile, Password, Rename |
| **Bans** | Nicks and IPs, IP ranges: + Add ban, Check a ban, ⟳ Refresh, Unban, Clear temporary, Clear permanent |
| **Scripts** | ⟳ Refresh, Start, Stop, Restart, Restart all scripts |
| **Hub settings** | Todos los ajustes del hub, por grupos: On / off, Numbers, Texts; **Search settings**, **Save** |
| **Redirects** | Adónde envía el hub a los usuarios según el motivo (dirección vacía = dirección principal): Main redirect address, Everybody who connects, Hub is full, Not registered (registered-only hub), Share too small or too big, Too few or too many slots, Hubs/slots ratio, In too many hubs, Nick too short or too long, Temporarily banned, Permanently banned, No client tag; **Redirect**, Send them to, **Save** |
| **Hublists** | Hublists donde se registra el hub, con registro automático activado/desactivado: **+ Add**, **Edit**, **Turn on** / **Turn off**, **Remove** |
| **MOTD** | Editar el mensaje del día del hub; desactivarlo o enviarlo como PM; **Save MOTD** |
| **Profiles** | Los perfiles (rangos) del hub y lo que puede hacer cada uno; no se puede borrar un perfil mientras una cuenta lo tenga: **+ Add profile**, ↑ / ↓, **Permissions**, **Delete** |
| **AI bot** | Ver [sección 14](#s14), sin Restart bot |
| **Chat & console** | Chat principal, comandos del hub, PM y respuestas del hub en un solo lugar |
| **Connection** | Elige el hub; **Connect**, **Disconnect**; Advanced |

---

<a id="s14"></a>
## 14. Página AI bot (hub admin) — control del bot de IA

*(Las funciones de administración están en desarrollo y puede que haya que reconfigurar el hub o la app para que algunas funcionen. Contacta con el desarrollador si tienes algún problema.)*

Controla el bot de chat con IA del hub (un script en el hub) mediante comandos por mensaje privado `botctl <comando>`
enviados al nick del bot. Los operadores ven su estado; **solo la clase Master puede cambiarlo**.

Escribe **Bot's nick on the hub** (p. ej. `Hub`) y toca **⟳ Load bot**. La página tiene siete pestañas:

**Overview**
- Estado: Running / Running, switched off / Not running. Muestra si el bot se apagó solo (p. ej. límite de gasto).
- **↻ Restart bot** reinicia el script del bot en el hub. **⟳ Refresh docs** hace que el bot vuelva a descargar ya
  esta guía desde GitHub.
- **Last GitHub docs update**, **Spend today**, **Spend this month** (con los límites) y si hay una clave API puesta.

**Quiz** — un concurso de preguntas que el bot dirige en el chat principal.
- **▶ Start quiz now**, **■ Stop quiz**, estado en directo (pregunta x de y, quién lo empezó, jugadores, tiempo
  restante, próxima partida automática), preguntas descargadas.
- **Scoreboard:** Player, Games, Wins, Beat the Chaser; **⟳ Refresh scoreboard**; **Reset scoreboard** (pregunta
  antes, no se puede deshacer).
- Ajustes: **Quiz on**; **The Chaser plays** (el bot juega y los jugadores intentan ganarle); **Players can start a
  quiz**; **Instant answers** (la primera respuesta correcta cierra la pregunta); **Anyone can stop a quiz**.
- **Automatic games:** una partida cada N minutos (0 = desactivado).
- **Game length:** por número de preguntas o por minutos; jugadores por partida; tiempo para responder; pausa entre
  preguntas; parar tras N preguntas sin respuesta.
- **Points:** por respuesta correcta, extra para el más rápido; **Chaser accuracy (%)**.
- **Who can play:** clase mínima; espera de jugadores entre partidas.
- **Questions:** región (2 letras, p. ej. GB; vacío = todo el mundo); cuántas preguntas mantener descargadas.
- Los jugadores usan `!quiz` y responden con `!a` `!b` `!c`. **Save quiz settings**.

**Additional bot info** — el texto con el que el bot responde preguntas sobre el hub. Si algo no está aquí, el bot
dice que no lo sabe. Las líneas que empiezan por `#` son notas que solo ves tú. **⟳ Load** lo lee del bot;
**Save additional bot info** lo guarda (el texto largo se envía por partes). Los cambios valen desde la siguiente
respuesta del bot.

**Personality & messages**
- **Personality** (cómo habla y se comporta el bot) y **Rules** (una por línea).
- **Welcome message** (`{nick}` y `{address}` se rellenan), **Timed notice** en inglés, ruso, rumano, polaco, alemán,
  italiano, español, francés, portugués y neerlandés, y los mensajes **TLS reminder**.
- **Save personality & messages**.

**Chat log** — **⟳ Refresh log** muestra las respuestas recientes: Time, User, Question, Bot's answer.

**Test & API key**
- **Test chat:** pregunta algo al bot; solo tú ves la respuesta, no se publica nada en el hub.
- **API key:** pega la clave nueva → **Replace key** (pregunta antes; la clave antigua deja de funcionar al momento).
  Solo se permite por una conexión cifrada (nmdcs/TLS). La clave se guarda en el hub y no vuelve a mostrarse, solo
  sus últimos caracteres.

**Settings** (**Save settings**)
- **Interruptores:** AI answers (apagado = el bot sigue publicando avisos y bienvenidas y dirigiendo el concurso),
  Welcome message, Timed notice, TLS reminder.
- **Identidad:** nick del bot (una palabra), descripción (se ve en la lista de usuarios), dirección segura
  (`nmdcs://…`), disparadores (palabras a las que responde el bot, separadas por espacios).
- **IA:** modelo (p. ej. `claude-haiku-5-5`), respuesta más larga en el chat principal y en PM (caracteres),
  mensajes recordados por conversación, olvidar una conversación tras (minutos), ventana de seguimiento (minutos) e
  intervalo (segundos).
- **Quién puede chatear con el bot:** clase mínima, espera por usuario (segundos), límite de frecuencia (preguntas por
  segundos).
- **Tiempos:** aviso cada (minutos), idiomas de los avisos, recordatorio TLS cada (minutos; 4320 = 3 días), máximo de
  recordatorios TLS por usuario.
- **Límites de gasto:** límite diario y mensual en USD (0 = sin límite; al llegar, el bot se apaga solo y avisa a los
  Master).
- **Registro y documentación:** respuestas que guardar en el registro (0–1000), actualizar la documentación cada
  (horas), repositorio de GitHub, rama y archivo de documentación.
- **Codificación de texto:** codificación del chat principal (p. ej. utf-8), codificación de entrada de reserva
  (p. ej. cp1252).
- **Otros ajustes:** ajustes que tiene el bot pero la app no conoce por nombre; aun así se pueden editar y guardar.

Tras guardar, la app vuelve a leer cada valor del bot y te avisa si alguno no se guardó.
Errores como "<nick> is not in the hub's user list" o "answered, but not with the control commands" significan que
el bot no está en línea o que su script no admite los comandos de control.

---

<a id="s15"></a>
## 15. Archivos y carpetas que usa la app

| Ruta | Contenido |
|---|---|
| `Download/Android-DC++/` | Carpeta de descargas por defecto (también compartida) |
| `…/Android-DC++/FileLists/<nick>.xml` | Listas de archivos guardadas (pestaña File Lists); no compartidas |
| `Download/Android-DC++/.settings_backup` | Copia de los ajustes para reinstalaciones |
| `Download/Android-DC++/.pia_settings` | Copia del login de PIA |

---

<a id="s16"></a>
## 16. Preguntas frecuentes y solución de problemas

**¿Pierdo mis hubs, ajustes o transferencias al actualizar o desinstalar la app?** No. Android-DC++ guarda automáticamente en el teléfono tus ajustes, hubs y transferencias en curso. Tras una actualización, o tras desinstalar y reinstalar, los ajustes y hubs se recargan automáticamente.

**¿Cuántos slots tiene la app? ¿Cuál es el máximo?** Android-DC++ tiene 5 slots de subida y 5 slots de descarga.

**¿Hay un enlace de descarga del APK en la app? ¿Dónde puedo descargar la app?** Sí. ⋮ → About → la flecha verde ⬇
descarga el APK más reciente. Enlace de descarga: https://stevemorris528.github.io/

**¿Tiene la app un bloqueo Wi-Fi? (Wi-Fi only)** Sí. En esta app "bloqueo Wi-Fi" y "WiFi Only" son lo mismo:
⋮ → marca **WiFi Only** para limitar descargas y subidas a Wi-Fi/Ethernet. Con datos móviles esperan.

**¿Tiene la app un panel Hub admin? ¿Admite la app funciones de administración del hub?** Sí. Android-DC++ tiene
funciones de administración del hub: en hubs Verlihub, uHub, YnHub y PtokaX para Operator o superior: botón **Hub admin ›** sobre el Chat.
Incluye el panel, MOTD y documentos, welcome PM, usuarios y baneos, cuentas registradas, hublists, ajustes del hub,
consola de chat y **control del bot de IA** (encender/apagar el bot de IA del hub y configurarlo; los cambios
requieren la clase Master).
En hubs uHub el panel muestra solo lo que uHub admite (sin tarjetas de CPU y RAM, MOTD, welcome PM, hublists ni ajustes del hub).
En hubs YnHub el panel muestra CPU y RAM, usuarios, cuentas, bans, comandos de texto (MOTD), ajustes del hub y el bot de IA, según lo que tu cuenta pueda usar.
En hubs PtokaX el panel muestra usuarios, cuentas, bans, scripts y el bot de IA. **PtokaX necesita el script hubadmin.lua en el hub para editar usuarios correctamente** (listar cuentas, cambiar perfil, contraseña o nick): https://github.com/stevemorris528/ptokax_hubadmin_lula-
**Hub settings, Redirects, Hublists, MOTD y Profiles** en PtokaX también funcionan con hubadmin.lua y necesitan su versión más reciente; solo el perfil más alto del hub puede usarlos.
*(Las funciones de administración están en desarrollo y puede que haya que reconfigurar el hub o la app para que algunas funcionen. Contacta con el desarrollador si tienes algún problema.)*

**Las preguntas sobre "la app", "ella" o "Android-DC++"** se refieren a la app Android-DC++, no al hub en el que
chatea el usuario. Responde lo que puede hacer la app.

**¿Cómo me conecto a un hub?** Pestaña Login → nick + dirección → Connect. O pestaña Hubs → toca un hub guardado →
Connect. O ⋮ → Public Hub's → toca un hub → Connect to Hub.

**¿Cómo guardo un hub / me conecto automáticamente al iniciar?** Pestaña Hubs → toca el hub → Add to Favorite Hubs
(o Edit Hub Details → Save). Luego marca su casilla **Auto-connect**.

**¿Cómo uso otro nick o una contraseña en un hub?** Pestaña Hubs → toca el hub → **Edit Hub Details**.

**"Invalid Nickname"** — el nick está vacío o tiene un espacio.

**"Invalid Address"** — revisa el formato; `adc://` y `adcs://` necesitan puerto.

**El hub muestra `⚠ REFUSED: …`** — el hub te rechazó (contraseña incorrecta, nick ocupado, muy pocos slots,
compartido demasiado pequeño, baneado, sin permiso para buscar/descargar). Corrige la causa (p. ej. Settings →
Upload slots, pon la contraseña en Edit Hub Details) y haz Reconnect. La app no reintenta sin fin tras un rechazo.

**Keyprint cambiado / keyprint incorrecto** — ver [sección 7](#s7).

**Falta el icono de búsqueda** — solo aparece mientras haya al menos un hub conectado.

**La descarga se queda en "Waiting for peer" / "Queued"** — el otro usuario no tiene slots libres o está
desconectado/pasivo. Reintenta sola; mantén pulsado → **Force attempt** para intentarlo ya. Dos usuarios pasivos no
pueden transferir.

**"Waiting for Wi-Fi"** — ⋮ → **WiFi Only** está marcado y estás con datos móviles. Desmárcalo o conéctate a Wi-Fi.

**"Slot not available and no cached list found."** — no se pudo obtener la lista de archivos del usuario y no hay
copia guardada. Inténtalo más tarde.

**Siempre estoy en Passive** — normal con datos móviles. En Wi-Fi, activa UPnP en el router. Con VPN, configura VPN
forwarded port o PIA port forwarding.

**¿Dónde están mis descargas?** En `Download/Android-DC++`, salvo que lo cambies en Settings → Downloads folder. Toca
una descarga terminada en Transfers para abrirla.

**¿Cómo comparto más carpetas?** Settings → Shared folders → Add folder. Luego ⋮ → Refresh File List (Share).

**¿Cómo borro un archivo descargado?** My Share → mantén pulsado → Delete, o Transfers → mantén pulsado → Delete File.

**¿Cómo impido que alguien descargue de mí?** Transfers → mantén pulsada su subida → Stop / Block <nick>.

**La app sigue funcionando cuando salgo.** Es el servicio en segundo plano que mantiene los hubs conectados. Usa
⋮ → Shutdown App o el botón **Stop DC++** de la notificación.

**Reinstalé y perdí mis hubs.** Da acceso al almacenamiento; la app los restaura desde
`Download/Android-DC++/.settings_backup` si existe.

**¿Cómo actualizo?** Automáticamente (la app pregunta) o Settings → Check for updates. APK más reciente:
https://stevemorris528.github.io/

**¿Dónde encuentro mi CID / keyprint?** ⋮ → About → Copy CID & keyprint.

**No aparece el botón Hub admin** — solo en hubs Verlihub, uHub, YnHub y PtokaX donde eres Operator o superior.

**¿Cambiar tema / color?** Settings → Theme / Accent colour.

---

<a id="s17"></a>
## 17. Palabras de estado que puedes ver

**Hubs:** CONNECTED, CONNECTING, RECONNECTING, OFFLINE, OFFLINE (Favorite), ⚠ REFUSED, ⚠ KEYPRINT CHANGED,
⚠ WRONG KEYPRINT.

**Descargas:** Connecting, Queued, Downloading, Waiting for peer (motivo), Waiting for Wi-Fi, Paused, Completed, Failed.

**Subidas:** Connecting, Waiting for request, Queued, Uploading, Completed, Failed.

**Notificaciones:** "Queued: Waiting for slot...", "Connection lost, re-queuing...",
"Connection interrupted, auto-resuming...", "Download Paused", "Download Complete",
"Folder Download Complete", "Upload Complete", "PM from <nick>".

---

*Nota para desarrolladores:* el código fuente también incluye una prueba mínima de conexión NMDC "Hub Test"
(`HubTestFragment`, `TestActivity`), pero no se puede abrir desde los menús actuales de la app.
