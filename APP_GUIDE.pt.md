# Android DC++ (2026) — Funções da app e guia do utilizador

Idiomas: [English](APP_GUIDE.md) · [Română](APP_GUIDE.ro.md) · [Polski](APP_GUIDE.pl.md) · [Русский](APP_GUIDE.ru.md) · [Deutsch](APP_GUIDE.de.md) ·
[Italiano](APP_GUIDE.it.md) · [Español](APP_GUIDE.es.md) · [Français](APP_GUIDE.fr.md) · **Português** · [Nederlands](APP_GUIDE.nl.md) · [Magyar](APP_GUIDE.hu.md)

**Instalar a app:** ver [12.1 Instalar o APK](#apk) (como passar o Google Play Protect).

Os nomes de botões, separadores e menus ficam em inglês, tal como aparecem na app.

Guia para utilizadores, escrito a partir do código-fonte da app, versão **2.1.0** (mostrada em About como `2.1.0.<build>`).

- **O que é:** um cliente Direct Connect (DC++) para Android. Liga-se a hubs, conversa no chat, vê outros
  utilizadores, explora os ficheiros/arquivos que partilham, descarrega e envia, e manda mensagens privadas.
- **Baseado em:** o projeto open-source original AnDCpp (Anish Shankar, Lakshminarayanan Srinivasan,
  Madhavan Malolan). Desenvolvimento posterior por stevemorris528 (PuffingMad).
- **Licença:** GNU GPL v3.0.
- **Início:** https://stevemorris528.github.io/
- **Gravação automática:** as suas definições, hubs e transferências em curso são guardados automaticamente no telemóvel/celular. Após atualização da app, ou desinstalar e reinstalar, definições e hubs são recarregados automaticamente. Ver [secção 12](#s12).
- **Requer:** Android 4.1 ou mais recente. As transferências cifradas entre utilizadores requerem Android 5 ou mais recente.

---

## Índice

1. [Início rápido](#s1)
2. [Ecrã/tela: separadores e o menu ⋮](#s2)
3. [Os separadores, um a um](#s3)
4. [O menu ⋮](#s4)
5. [O ecrã Settings](#s5)
6. [Endereços de hub e protocolos](#s6)
7. [Hubs seguros e keyprints](#s7)
8. [Downloads](#s8)
9. [Uploads e a sua partilha](#s9)
10. [Modo ativo e passivo, VPN e PIA](#s10)
11. [Funcionamento em segundo plano, notificações e encerramento](#s11)
12. [Cópia de segurança, reinstalação e atualizações](#s12)
13. [Painel Hub admin (operadores)](#s13)
14. [Página AI bot (hub admin) — controlo do bot de IA](#s14)
15. [Ficheiros e pastas usados pela app](#s15)
16. [Perguntas frequentes e resolução de problemas](#s16)
17. [Palavras de estado que pode ver](#s17)

---

<a id="s1"></a>
## 1. Início rápido

1. Abra a app. Permita o **acesso ao armazenamento** (necessário para descarregar e restaurar as suas definições) e
   permita que **ignore a otimização da bateria** (mantém as ligações aos hubs em segundo plano).
2. Vá ao separador **Login**. Escreva um **Nickname** (sem espaços) e um **Hub Address**, p. ex. `hub.example.com:411`
   ou `adcs://hub.example.com:2780`.
3. Toque em **Connect**. Aparece uma janela "Connecting..."; quando o hub está ligado, o botão mostra por instantes
   **Connected** e abre-se o **Chat** do hub.
4. Em **Users** vê quem está online; toque num utilizador → **Get file list** para ver os ficheiros dele, mantenha
   premido um ficheiro → **Download**.
5. Acompanhe o progresso em **Transfers**. Os ficheiros terminados ficam em `Download/Android-DC++` (pode mudar em Settings).
6. Para encontrar hubs: menu ⋮ → **Public Hub's**. Para procurar ficheiros em todos os hubs ligados: o **ícone 🔍**
   na barra de cima (visível enquanto houver pelo menos um hub ligado).
7. Para fechar a app por completo: menu ⋮ → **Shutdown App** (Voltar não para a ligação em segundo plano).

No primeiro arranque é adicionado um hub guardado por omissão (`nmdcs://bigbuds.servebeer.com:1069`).

---

<a id="s2"></a>
## 2. Ecrã/tela: separadores e o menu ⋮

A barra de cima mostra o título da app, o **ícone de pesquisa** (só com um hub ligado), o **envelope de PM ✉** (só
com um chat privado aberto, com um contador de PMs não lidas; ver [3.12](#s3-12)) e o **menu ⋮**.
Por baixo há uma fila de **separadores/abas**; deslize para a esquerda/direita ou toque no nome de um separador.

Separadores, por ordem (alguns só aparecem quando necessário):

| Separador | Quando aparece | Para que serve |
|---|---|---|
| **Welcome** | Sempre | Resumo do estado e botões de atalho |
| **Login** | Sempre | Escrever nick + endereço do hub, ligar |
| **Hubs** | Sempre | Hubs guardados e ligados, opções por hub |
| **Chat** | Com um hub ligado/a ligar | O chat principal do hub |
| **Users** | Com um hub ligado/a ligar | Utilizadores online nesse hub |
| **Search Results** | Depois de uma pesquisa | Resultados de todos os hubs ligados |
| **Transfers** | Sempre | Downloads e uploads com velocidade e progresso |
| **Network Stats** | Sempre | Totais descarregados/enviados, modo de ligação |
| **File Lists** | Sempre | Listas de ficheiros guardadas de utilizadores (consulta offline) |
| **My Share** | Sempre | Ver / apagar os ficheiros que partilha |
| **<nick>'s FileList** / **<nick> (Offline)** | Ao abrir uma lista de ficheiros | Explorar os ficheiros de um utilizador; cada pasta abre como nova página |
| **PM: <nick>** | Com um chat privado aberto | Mensagens privadas (uma página por pessoa) |

**Botão Voltar:** passa um separador para a esquerda. No primeiro separador, prima Voltar duas vezes para sair do
ecrã ("Please press back again to exit"). Sair do ecrã **não** desliga os hubs; use **Shutdown App**.

---

<a id="s3"></a>
## 3. Os separadores, um a um

### 3.1 Welcome
Mostra uma destas:
- "Connected to <hub>" / "Connected to N hubs" com os botões **Open <hub>/Open Hubs** e **Connect to another Hub**.
- "You have N saved hubs." com **View Saved Hubs** e **Connect to new Hub**.
- "No hubs added yet." com **Add and Connect to a Hub**.

Os botões levam ao separador Hubs ou Login.

### 3.2 Login
Campos:
- **Nickname** — não pode estar vazio nem ter espaços.
- **Hub Address (IP:Port)** — qualquer forma da [secção 6](#s6).
- **Description** (opcional) — aparece junto ao seu nick. Usada em cada hub que não tenha descrição própria
  (defina uma por hub em Hubs → Edit Hub Details).
- Caixa **Active Mode (Requires Open Port)** — permite o modo ativo; a app verifica sozinha se consegue mesmo ser
  ativa e, se não, passa a passivo ([secção 10](#s10)).
- **Download Folder** — mostra onde os ficheiros são guardados (muda-se em Settings).
- Botão **Connect**.

O nick e o endereço ficam memorizados. Pode ligar vários hubs ao mesmo tempo: escreva outro endereço e toque outra
vez em Connect. Erros: "Invalid Nickname", "Invalid Address", "Please connect to the internet!".

### 3.3 Hubs
Lista todos os hubs **guardados** e **ligados**, ordenados de A a Z pelo endereço.

Cada linha mostra:
- Nome do hub (ou endereço) com um **✓** verde se for um hub guardado/favorito.
- Endereço, protocolo (🔒 se seguro) e estado: `CONNECTED`, `CONNECTING`, `RECONNECTING`, `OFFLINE`,
  `⚠ REFUSED: <motivo>`, `⚠ KEYPRINT CHANGED`, `⚠ WRONG KEYPRINT`.
- `Users: N | Tag: <a tag do seu cliente>` quando ligado, ou `Protocol: …` offline.
- Caixa **Auto-connect** (só hubs guardados) — marque para o hub ligar sozinho ao arrancar a app. Os novos hubs
  guardados começam desmarcados.
- Botão **Open** (ligado/a ligar) — abre o Chat desse hub.

**Toque ou mantenha premido um hub** para o menu de opções:

| Opção | Aparece quando | O que faz |
|---|---|---|
| Keyprint warning… | O hub seguro teve um problema de keyprint | Mostra de novo o aviso com Trust new / Cancel |
| Connect | Não ligado | Liga com o nick guardado para este hub, senão com o do Login |
| Reconnect | Ligado / a ligar | Corta e volta a abrir a ligação |
| Disconnect Hub | Ligado / a ligar | Sai do hub; ele fica na lista |
| Delete Hub | Sempre | Desliga e remove-o dos hubs guardados |
| Add to Favorite Hubs | Ainda não guardado | Guarda o hub |
| Edit Hub Details | Sempre | Editar **endereço**, **nick para este hub**, **palavra-passe/senha do hub** (nicks registados), **descrição** (mostrada junto ao seu nick) e **ligação/conexão** (a sua ligação à internet, p. ex. Cable, DSL, 100; mostrada no hub depois do seu tag; se o hub estiver ligado, a alteração é enviada logo). Cada campo tem uma etiqueta por cima: Hub address, Nick, Password, Description, Connection. Save também guarda o hub. |
| Hub details | Sempre | Endereço, protocolo, nome, estado, software do hub, keyprints. Botão **Copy**. |

Se o hub não tiver nick (aqui nem no Login), Connect abre primeiro Edit Hub Details.

### 3.4 Chat (chat principal do hub)
- Mostra o chat principal do hub escolhido (com vários hubs ligados, fica no que escolheu).
- Escreva em **Type a message...** e toque em **Send** (ou Enviar/Enter do teclado). `/me` funciona em hubs ADC.
- Um botão **Hub admin ›** aparece por cima do chat **só em hubs Verlihub, uHub, YnHub e PtokaX onde é Operator ou superior**
  ([secção 13](#s13)).

### 3.5 Users
Cabeçalho "Connected Users: N". Cada linha: nick (operadores marcados), tamanho da partilha, email, descrição
(comentário) e tag, seguido da sua ligação.

**Toque ou mantenha premido um utilizador** para o menu:
1. **Get file list** — descarrega e abre a lista de ficheiros dele (se falhar, usa uma cópia guardada).
2. **Send private message** — abre um separador de PM.
3. **Hub commands** — só se o hub enviou comandos de menu de contexto (e os do extra Verlihub para o seu nível). Os
   submenus têm `›`; os comandos que pedem dados perguntam cada valor (**Next** / **Send**).
4. **Copy** → Nick, Comment, Ip, Share, Tag, Email ou **All**.

### 3.6 Pesquisa (🔍 em cima) e Search Results
- Toque em 🔍, escreva, envie. A pesquisa vai a **todos os hubs ligados**. ("Connect to a hub to search" se não houver nenhum.)
- Abre-se o separador **Search Results (N)**: cada linha é `nick: nomedoficheiro` com o tamanho; as pastas aparecem
  como `[Folder] nome`.
- **Toque num ficheiro** → janela de confirmação (tamanho, de, para) → **Download**. Se já tem o ficheiro completo,
  ele abre.
- **Toque numa pasta nos resultados** → abre a lista de ficheiros desse utilizador para descarregar a pasta dali.
- O botão **Clear** limpa os resultados.

### 3.7 Lista de ficheiros (os ficheiros de um utilizador)
Abre como **<nick>'s FileList** (utilizador online) ou **<nick> (Offline)** (cópia guardada, utilizador offline).
- **Toque numa pasta** → abre como nova página à direita (deslize para trás para subir).
- **Toque num ficheiro** → confirmar download (ou abre, se já o tem completo).
- **Mantenha premido um ficheiro** → janela "Download File": **Download** (para a pasta de downloads),
  **Download to...** (escolher pasta), **Cancel**.
- **Mantenha premida uma pasta** → "Download Folder": descarrega a pasta inteira com tudo o que tem
  (**Download** / **Download to...** / **Cancel**).
- Os ícones seguem o tipo (vídeo, música, imagem, documentos, pdf, exe, iso, web, texto, arquivos comprimidos).

**Seletor de pasta Download to...:** escolha o armazenamento (Internal storage / SD card / USB), abra pastas,
`.. (up)`, **New folder**, depois **Download here**.

### 3.8 File Lists (listas guardadas)
- Cada lista de ficheiros que abre fica guardada aqui, de A a Z, com o tamanho. A sua própria lista aparece como "My File List".
- **Toque** para a explorar (funciona offline; para descarregar, o utilizador tem de estar online num hub ligado).
- **Mantenha premido** → **Delete Saved List**.

### 3.9 My Share
Vê o que partilha: a pasta de downloads mais as pastas partilhadas extra (`[nome] shared folder`).
As pastas mostram o tamanho e o número de ficheiros.
- **Toque numa pasta** para a abrir, `.. (up)` para voltar.
- **Mantenha premido um ficheiro/pasta** → **Delete** (apaga-o do telemóvel/celular; os downloads que guardavam ali
  saem de Transfers e a partilha é atualizada).
- **Mantenha premida uma pasta partilhada extra** → **Stop sharing** (os ficheiros não são apagados).

### 3.10 Transfers
Em cima: **⬇ velocidade de download** total, **⬆ velocidade de upload**, `DL: sessão (total)`, `UL: sessão (total)`,
**Mode: Active/Passive (…)** e um resumo `Active | Queued | Total | Done | Failed`. **Clear Finished** remove os
itens terminados.

**Lista de downloads** (os mais rápidos primeiro). Cada linha: nome do ficheiro (ou "(Folder)"),
`From: nick | estado | % (feito / tamanho)`, velocidade e tempo restante. **Toque num download terminado** para abrir
o ficheiro. **Mantenha premido** para as opções:

| Opção | O que faz |
|---|---|
| Pause | Pausa o download |
| Resume | Retoma um download pausado/falhado (continua de onde parou) |
| Force attempt | Tenta já um download em espera, em vez de esperar o intervalo |
| Open File | Abre um ficheiro terminado |
| Open hub (<hub>) | Abre o chat do hub por onde vai o download |
| Remove Download | Remove-o da lista (o ficheiro fica) |
| Delete File | Remove-o e apaga o ficheiro ou ficheiros (pede confirmação) |

**Lista de uploads** ("No uploads running" se estiver vazia). Cada linha: ficheiro, `To: nick | estado | progresso`,
velocidade, tempo restante. **Mantenha premido** um upload: **Stop Upload**, **Stop All Uploads to <nick>**,
**Block <nick> (until app restart)** / **Unblock**, **Stop All Uploads**, **Open hub**.

### 3.11 Network Stats
- **Connection:** o seu modo atual, p. ex. `Active (UPnP, 1.2.3.4)` ou `Passive (motivo)`.
- **All Time** e **This Session:** totais DL e UL (os totais de sempre mantêm-se após reiniciar).
- **Uploads / Downloads (This Session):** concluídos, falhados, ativos, em fila, pausados, falhas de handshake,
  erros de ligação.

<a id="s3-12"></a>
### 3.12 PM: <nick> (chat privado)
- Uma página por pessoa; deslize entre elas. Mostra o hub a que pertence.
- **Send**, **Get File List** (os ficheiros desse utilizador), **Close** (fecha o separador; as mensagens mantêm-se se
  o reabrir).
- As PMs recebidas acrescentam um separador sem mudar de ecrã. Com a app em segundo plano recebe a notificação
  "PM from <nick>"; toque nela para abrir o chat.

**Envelope de PM ✉ (barra de cima).** Visível enquanto houver pelo menos uma PM aberta. O contador é o total de PMs
não lidas (99+ acima de 99). Toque nele para a lista de PMs:
- O contador conta cada PM nova, também numa PM já aberta no ecrã, e atualiza enquanto escreve sem fechar o
  teclado.
- Cada PM e sala de chat aberta, as mais recentes primeiro, com a última mensagem como pré-visualização e o seu
  próprio número de não lidas.
- As pessoas mostram as iniciais; as **salas de chat** um ícone de grupo e quantos membros escreveram lá.
  Numa sala a pré-visualização mostra quem escreveu (`nick: mensagem`), e a sua última mensagem aparece como `You: …`.
- Toque numa linha para ir para essa PM. **×** numa linha fecha essa PM.
- **⊘** (vermelho) numa linha **bloqueia as PMs desse utilizador nesse hub** — p. ex. um bot do hub que envia a
  mesma mensagem vezes sem conta. A PM fecha e aparece "PMs from <nick> are blocked.". A partir daí as suas PMs
  são ignoradas: sem separador, linha, contador ou notificação. O bloqueio fica guardado após reiniciar a app.
- **Mark all read** põe a zero todas as não lidas. **Close all** fecha todas as PMs.
- O chat principal do hub nunca aparece na lista. As listas longas deslizam por dentro.
- Abrir uma PM põe a zero as suas não lidas.

---

<a id="s4"></a>
## 4. O menu ⋮

| Item | O que faz |
|---|---|
| **Public Hub's** | Abre a lista pública de hubs ([4.1](#s4-1)) |
| **Refresh File List (Share)** | Volta a analisar já as pastas partilhadas e calcula o hash dos ficheiros novos/alterados |
| **WiFi Only** (visto), também chamado **bloqueio Wi-Fi** | É o bloqueio Wi-Fi da app. Marcado, os downloads **e** uploads só correm por Wi-Fi/Ethernet; com dados móveis ficam à espera ("Waiting for Wi-Fi") |
| **Settings** | Abre o ecrã Settings ([secção 5](#s5)) |
| **About** | Versão e data da compilação, créditos, **link de download do APK** (seta verde ⬇: toque para descarregar o APK mais recente), **o seu ADC CID** e **o seu keyprint TLS**; botão **Copy CID & keyprint** |
| **License (GNU GPLv3)** | Mostra o resumo da licença |
| **Shutdown App** | Pausa as transferências, guarda o estado, desliga todos os hubs e fecha a app por completo ("Closing transfers please wait :-)") |

<a id="s4-1"></a>
### 4.1 Public Hubs
- Descarrega uma lista pública de hubs (por omissão `http://hublist.pwiam.com/hublist.xml.bz2`; também
  `dchublist.org`). São suportadas listas comprimidas `.bz2`.
- Escolha a **Source** da lista, **Add URL**, **Edit URLs** (editar ou apagar; o último URL não pode ser apagado),
  **Refresh**.
- Cada hub mostra nome, descrição, endereço (🔒 se seguro, e um segundo endereço seguro se o tiver), utilizadores,
  total partilhado e país.
- **Toque num hub:** **Connect to Hub**, **Add to Favorite Hubs**, **Copy Address**; se o hub tiver endereço seguro,
  também **Connect (Secure)**, **Add Secure to Favorite Hubs**, **Copy Secure Address**.
- Para ligar a partir daqui é preciso primeiro um nick no separador Login.

---

<a id="s5"></a>
## 5. O ecrã Settings

| Secção | Definição | Notas |
|---|---|---|
| Appearance | **Theme** | Light mode / Dark mode (escuro por omissão) |
| Appearance | **Accent colour** | Teal (por omissão), Blue, Green, Orange, Purple |
| Transfers | **Downloads folder** | Escreva um caminho novo. Por omissão `Download/Android-DC++` |
| Transfers | **Shared folders** | A pasta de downloads é sempre partilhada. **Add folder** partilha mais pastas (cada uma aparece como pasta na sua partilha); toque numa para **Stop sharing**. Os ficheiros novos recebem hash, o que pode demorar |
| Transfers | **Upload slots** | Quantos uploads ao mesmo tempo. **Máximo 5, mínimo 3** |
| Transfers | **Download slots** | Quantos downloads ao mesmo tempo: **5** |
| Connection | **VPN forwarded port** | Se a sua VPN reencaminha uma porta para o telemóvel/celular, escreva-a (1024–65535). Com a VPN ligada, a app escuta nela e fica ativa. Algumas VPNs mudam a porta a cada religação |
| Connection | **PiA port forwarding** | Off / On. Com a Private Internet Access, a app obtém automaticamente uma porta reencaminhada |
| Connection | **PiA login** | Utilizador PIA (p1234567) e palavra-passe; usados só para obter um token de reencaminhamento de porta da PIA, guardados em privado no telemóvel, enviados só à PIA. Verificados logo após guardar |
| About | **Check for updates** | Mostra a compilação instalada; procura no GitHub um APK mais recente |

---

<a id="s6"></a>
## 6. Endereços de hub e protocolos

| Escreve | Protocolo | Notas |
|---|---|---|
| `host` ou `host:port` ou `dchub://host:port` | NMDC | DC clássico. Porta 411 se não indicada |
| `nmdcs://host:port` | NMDC sobre TLS | Ligação cifrada ao hub |
| `adc://host:port` | ADC | Protocolo DC mais recente. **Porta obrigatória** |
| `adcs://host:port` | ADC sobre TLS | Cifrado. Opcional `/?kp=SHA256/<base32>` fixa o keyprint do hub |

Em hubs ADC/ADCS a app suporta: login (incluindo nick registado + palavra-passe), lista de utilizadores, chat
principal e `/me`, PMs, pesquisas e respostas a pesquisas, listas de ficheiros, downloads por TTH com retoma,
uploads, ativo e passivo, transferências cifradas (ADCS/0.10, TLS 1.2/1.3), a extensão BLOM, menus de contexto do
hub, mensagens de recusa fáceis de ler.

Ligar o mesmo hub pelo outro protocolo (normal ou seguro) substitui a ligação antiga.

---

<a id="s7"></a>
## 7. Hubs seguros e keyprints

- Na primeira vez que liga a um hub `nmdcs://` ou `adcs://`, o seu **keyprint** (impressão digital do certificado)
  fica memorizado.
- Se mudar depois, a app mostra **"Keyprint changed: <hub>"** com **Trust new** (memorizar o novo e religar) ou
  **Cancel** (ficar desligado). Só confie se souber que o hub mudou de certificado.
- Se o endereço tiver `?kp=` e o keyprint do hub não coincidir, aparece **"Wrong keyprint"** e a app recusa ligar.
  Corrija ou retire a parte `?kp=` do endereço.
- Separador Hubs → hub → **Hub details** mostra o keyprint desta ligação, o do endereço e o de confiança.
- A sua identidade: **About** mostra o seu **ADC CID** e o seu **TLS keyprint**; ambos sobrevivem a uma reinstalação
  graças à cópia das definições.

---

<a id="s8"></a>
## 8. Downloads

- Comece a partir de uma lista de ficheiros (toque/toque longo), de Search Results, ou descarregue pastas inteiras.
- Os ficheiros vão para a pasta de downloads, a não ser que tenha usado **Download to...**. Se o nome já existir,
  junta-se ` (1)`, ` (2)`.
- Os downloads **retomam** após interrupções, religações, mudanças de rede e reinícios da app (a fila é guardada e
  restaurada em pausa após um Shutdown ou reinstalação).
- Se o utilizador não tiver slot livre, o download espera e tenta de novo ("Queued: Waiting for slot..." /
  "Waiting for peer"). Use **Force attempt** para tentar já.
- Se o utilizador já não tiver o ficheiro: "Failed: file not available on <nick>" (sem novas tentativas até tocar em Resume).
- Os downloads de pastas mostram uma só notificação "Downloading Folder: <nome>" com `Downloaded x/y files`.
- Com **WiFi Only** ligado, os downloads com dados móveis ficam à espera ("Waiting for Wi-Fi").

---

<a id="s9"></a>
## 9. Uploads e a sua partilha

- Outros podem descarregar o que partilha: a pasta de downloads mais as pastas extra (Settings → Shared folders).
  A pasta `FileLists` nunca é partilhada.
- A partilha é reconstruída sempre que abre a app; os hashes ficam em cache, por isso só os ficheiros
  novos/alterados são processados. Use ⋮ → **Refresh File List (Share)** para o fazer já.
- Gira os uploads em curso em **Transfers** (parar, parar todos para um utilizador, bloquear um utilizador até reiniciar).
- Com **WiFi Only** ligado, os uploads param com dados móveis (o estado mostra "UL paused: Wi-Fi only, on mobile data").

---

<a id="s10"></a>
## 10. Modo ativo e passivo, VPN e PIA

- **Ativo** = outros utilizadores podem ligar-se a si (mais rápido, funciona com utilizadores passivos). **Passivo** =
  só pode ligar-se para fora; dois utilizadores passivos não conseguem transferir entre si.
- A app descobre sozinha (quando "Active Mode" no Login está marcado):
  1. Um IP público no telemóvel → ativo ("public IP").
  2. Em Wi-Fi atrás de um router → pede ao router um mapeamento de porta (UPnP / NAT-PMP) → ativo ("UPnP").
  3. Caso contrário, passivo (NAT da operadora móvel, UPnP desligado, NAT duplo…).
- Com VPN: defina **VPN forwarded port**, ou ligue **PiA port forwarding** + **PiA login** para a Private Internet Access.
- O modo é verificado de novo a cada mudança de rede; os hubs religam-se com o modo novo. No arranque, a ligação
  automática espera (máx. 30 s) até o modo ser conhecido ("Checking connection mode before reconnecting hubs…").
- Modo atual: **Transfers** (Mode: …) e **Network Stats** (Connection).

---

<a id="s11"></a>
## 11. Funcionamento em segundo plano, notificações e encerramento

- As ligações aos hubs correm num serviço em segundo plano com uma notificação permanente
  "Android DC++ Client — N active hub connections" e um botão **Stop DC++**.
- Religação automática após quebras e mudanças de rede. Se um hub disser para não voltar (p. ex. poucos slots, ban),
  a app **não** fica a religar sem parar e mostra `⚠ REFUSED: <motivo>`.
- Outras notificações: progresso/concluído/pausa de download, upload concluído, PM from <nick>, atualização disponível.
- **Shutdown App** (⋮) é a forma certa de parar tudo; pausa e guarda os downloads e remove os mapeamentos de porta do router.

---

<a id="s12"></a>
## 12. Cópia de segurança, reinstalação e atualizações

- **Cópia automática no telemóvel/celular:** a app guarda automaticamente as definições, hubs guardados, nicks, palavras-passe dos hubs, portas, pasta de downloads, pastas partilhadas, caixas de auto-connect, a sua identidade ADC e as transferências em curso em `Download/Android-DC++/.settings_backup`. Não precisa de fazer nada. Depois de uma **atualização da app**, ou de **desinstalar e reinstalar**, definições e hubs são recarregados automaticamente quando dá acesso ao armazenamento ("Restored saved hubs and settings") e o ecrã reinicia. O login da PIA tem a sua própria cópia (`.pia_settings`). Os downloads por terminar também são restaurados. (As palavras-passe na cópia estão baralhadas, não cifradas de forma forte.)
- **Atualização automática:** ao arrancar e a cada 30 minutos a app verifica as versões do GitHub de
  `stevemorris528/Android-DC.2026` à procura de um APK mais recente. Se encontrar, pergunta se quer instalar (janela
  na app ou notificação). Depois de instalar, a app reinicia sozinha. Verificação manual: Settings → **Check for updates**.

<a id="apk"></a>
### 12.1 Instalar o APK (o Android bloqueia apps de fora do Google Play)

O Android-DC++ não está no Google Play, por isso o Android mostra avisos na instalação. É normal em qualquer app
instalada fora do Play. Siga estes passos no **telemóvel/celular**.

**1. Baixe o APK**
- Abra **https://stevemorris528.github.io/** no navegador do telemóvel/celular (ex.: Chrome).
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

---

<a id="s13"></a>
## 13. Painel Hub admin (operadores)

*(As funções de administração estão em desenvolvimento e pode ser preciso reconfigurar o hub ou a app para que algumas funcionem. Contacte o programador se tiver algum problema.)*

Para hubs **Verlihub** (NMDC), **uHub** (ADC), **YnHub** (NMDC) e **PtokaX** (NMDC). A app deteta o software de cada hub e escolhe automaticamente o Hub admin certo, de hub para hub. Tudo é enviado pela própria ligação da app ao hub como
comandos normais de operador; nada é enviado a outros hubs.

### 13.1 O seu nível — Verlihub
Ao ligar, a app envia discretamente `+myinfo` e lê a sua classe. Classes: Guest, Registered, VIP, Operator, Cheef,
Admin, Master. Se for desconhecida, usa Operator quando está na lista de operadores, senão Guest. Modo do extra por
hub: **Auto (only on Verlihub hubs)**, **Always on**, **Off**. Também pode definir o nível à mão (só o seu ou inferior).

### 13.2 Comandos do hub (separador Users → utilizador → Hub commands) — Verlihub
Os comandos permitidos pelo seu nível aparecem em **Verlihub ›**, por exemplo:
- Todos: Help, My info, My IP, About this hub, Register me; Registered: Change my password.
- VIP+: Kick. Operator+: Get IP / host / info, Kick, Drop, Gag/Ungag, Ban, Temp ban, Unban, Set topic, Hide me.
- Cheef+: Temporary class, mensagens para classes/todos. Admin+: Register user, Change class, Delete registration,
  Hub name/description, Max users, Min share, Hub owner, Show/Change a setting, Reload config, Hub stats.
- Master: Register on hublists, **Restart hub**, **Stop hub** (ambos pedem confirmação; um hub parado não pode ser
  iniciado a partir da app).

### 13.3 Painel Hub admin
Abre-se com o botão **Hub admin ›** por cima do Chat (Operator ou superior num hub Verlihub, uHub, YnHub ou PtokaX). Um painel de ecrã
inteiro "Hub admin" com uma gaveta **☰**, um ponto de estado (Online / Connecting… / Offline / Error) e
**⟳ Reload hub**. Inclui o **controlo do bot de IA** (a página AI bot, secção 14). Páginas:

Cada software de hub tem funções diferentes; o painel mostra apenas as páginas e os blocos que esse hub suporta.

**Em hubs Verlihub:**

*(As funções de administração estão em desenvolvimento e pode ser preciso reconfigurar o hub ou a app para que algumas funcionem. Contacte o programador se tiver algum problema.)*

| Página | O que pode fazer |
|---|---|
| **Dashboard** | Utilizadores online, operadores online, total partilhado, info do hub, última resposta do hub; ações rápidas: Broadcast, Change topic, Kick/ban, Unban, Edit MOTD, Edit rules, Welcome PM, Reload hub, Restart hub, Broadcast to hublists, estado do bot de IA |
| **MOTD & docs** | Lista de documentos do hub (MOTD, regras, ajuda…); **+ New doc**; editar texto, quem o recebe (classe de/até), enviar como PM, enviar ao entrar, listar em +help, nick do remetente; **Save**, **Reload from hub**, **Delete** |
| **Welcome PM** | Ligar/desligar a PM enviada em cada ligação, escrevê-la (p. ex. `Welcome %[NICK]!`), **Save welcome PM**; ver outras mensagens enviadas ao entrar |
| **Users** | Utilizadores online com filtro (nick, descrição, IP); Info, PM, Kick, Ban (1 hora / 1 dia / 1 semana / 30 dias / Permanent, com motivo), Copy; **More…**: Show IP, Show host, Drop (disconnect, no ban), Change class for now, Protect from kicks for now, Hide their kicks, Show their kicks again, Gag (VIP gag), Ungag, User rights…, Find users on the same IP |
| **Registered users** | Contas no hub, filtro por nick/classe; **Register user** (nick, classe, palavra-passe com **Generate**); mudar classe, definir palavra-passe, mudar o nome, ativar/desativar, apagar conta; **More…**: Protect from kicks by a class, Hide their kicks from a class, Operator note, User note, E-mail, Only allow login from this IP, Alternate IP, IP shown to others, Hide their share, Hide main chat from them, Hide their kicks, Hide their operator key, Show operator key below operator class, Hide connection messages |
| **Hublists** | Endereços de hublists onde o hub se regista; **+ Add**, Remove, **⟳ Check which are live**, **⌖ Register now (!hublist)**; registo manual ou automático com intervalo; opções (porta, enviar partilha mínima, enviar endereço do hub). Admin+ |
| **Scripts** | Os scripts `.lua` na pasta de scripts do hub, em execução ou parados (com a memória usada); **Start**, **Restart**, **Stop** (um script de bot sai do hub; o hub volta a iniciar todos os scripts quando reinicia); iniciar um script pelo nome do ficheiro ou caminho completo (**Start script**); **Refresh**; **Lua plugin**: Log level, Error class, **Lua plugin info**, **Lua version** |
| **Script settings** | Definições guardadas pelos scripts e plugins do hub; **Search settings**, altere um valor e toque em **Set**. Guardado de imediato; se nada mudar, reinicie o script na página Scripts |
| **Redirects** | Para onde o hub envia os utilizadores que recusa. Cada redirecionamento mostra When, Hours, Countries, Connection, Min share e Used; **Edit**, **Turn on** / **Turn off**, **Delete**, **Refresh**. **Add redirect**: Send them to, Connection (Any / Encrypted only / Not encrypted only), Minimum share in GB, From hour / To hour, Countries (e.g. `:US:GB:`), When (Banned or kicked, Hub is full, Share too small or too big, Wrong or missing tag, Wrong password, Invalid key, Hub is busy, Reconnecting too fast, Bad or taken nick, Clone, Same user connecting twice). Se vários redirecionamentos servirem, o hub escolhe um ao acaso. **Users without encryption:** para onde vão os utilizadores que se ligam sem encriptação (vazio = não redirecionar), **Set** |
| **Bans** | Todos os bans do hub (Operator ou superior); How long vazio = permanente. **Add a ban**: Ban by (Online user (nick + IP), Nick, IP address, IP range, Nick prefix, Exact share size (bytes), Host level 1 / 2 / 3, Reverse host), Who, Reason, How long; Show the newest 100 / 500 / 2000, Filter…, **Details**, **Remove**; **Temporary bans**: Look up, Remove; **Clear lists**: Clear all bans, Clear temporary bans, Clear unban history, Clear kick history, Clear temporary rights, Clear everything |
| **User rights** | Tirar ou dar um direito a um utilizador por um tempo (Operator ou superior; dar direitos exige mais); For how long vazio = 7 dias. Nick, What (Block main chat, Block private messages, Block main chat and PMs, Block downloading, Block search, Block changing their info, Allow hiding their share, Allow kicking others, Allow registering others, Allow operator chat, Allow changing info, Make a VIP that may kick, Clear all their temporary rights), For how long; **Apply**, **Undo it** |
| **Find users** | Procurar utilizadores online (Operator ou superior). Find by: IP address, IP range, Country code, City, Hub port they used, Hub address they used, Encryption (TLS version), Supports flag, NMDC version, Text in their info; **Find** |
| **Connection types** | Regras de slots e envio por tipo de ligação (ex.: DSL); os utilizadores de um tipo apagado seguem as regras predefinidas. Slots, Upload limit, Upload per slot, Description; **Edit**, **Delete**, **Add a connection type** |
| **Client rules** | Que clientes DC e versões podem usar o hub (Admin ou superior). Client name, Client ID in its tag, Ban every version, Lowest / Highest version allowed, Lowest version to search and download, Rule turned on; **Edit**, **Turn on** / **Turn off**, **Delete**, **Add a client rule** |
| **Plugins** | Os plugins do hub (Plugman): listar exige Operator, alterar exige a classe de plugins do hub (Admin por predefinição); Delete deixa o ficheiro no PC do hub. State, Start (When the hub starts / By hand), File; **Load**, **Reload**, **Unload**, **Edit**, **Delete**, **Add a plugin**, **Show plugin callbacks** |
| **Hub tools** | Mais ecrãs de informação e controlos do hub; Stop the hub pede confirmação e depois o hub tem de ser iniciado de novo no PC do hub. **Information**: Hub, Server, System, Ports, Hub addresses, Protocol, Buffers, GeoIP database, Process, Compression. **Controls**: Change user limit for a while, Hide my kicks, Check for hub updates, Update GeoIP database, **Stop the hub**. **Message by country**: Countries (e.g. `:US:GB:`), Message, **Send** |
| **Hub settings** | Ler e mudar as definições do hub (as comuns primeiro, pesquisar as outras). Admin+ (classe 5) |
| **Chat & console** | Chat principal, PMs e respostas do hub num só sítio; enviar para o chat principal, uma PM ou um comando do hub |
| **Connection** | Endereço/nick/palavra-passe vêm do separador Hubs da app; **Connect**, **Disconnect**; Avançado: nick de operador, nick do bot do hub, prefixo dos comandos, codificação, TLS (nmdcs) |
| **AI bot** | **Controlo do bot de IA:** estado, reiniciar o bot, atualizar a documentação; quiz e classificação; editar a informação adicional do bot; personalidade, regras e mensagens (10 idiomas), quem pode conversar com ele, modelo de IA, limites de gastos e chave API; chat de teste e registo do chat. Ver [secção 14](#s14) |

**Em hubs uHub:** o uHub não envia CPU nem RAM, por isso esses blocos estão ocultos. Também não há MOTD & docs, Welcome PM, Hublists, Hub settings, comandos **Verlihub ›**, Restart hub nem Restart bot. Páginas:

*(As funções de administração estão em desenvolvimento e pode ser preciso reconfigurar o hub ou a app para que algumas funcionem. Contacte o programador se tiver algum problema.)*

| Página | O que pode fazer |
|---|---|
| **Dashboard** | Blocos: Users online, Operators online, Total share, AI bot, Hub users / limit, Hub network, Hub uptime, Last hub reply. Ações rápidas: Broadcast, Change topic, Reset topic, Show topic, Kick / ban / redirect, Unban (nick, CID, IP), Registered users, Find by IP, AI bot, Chat history, Clear chat history, Hub log, Log level, Hub statistics, Uptime, Version, My IP, Commands, Reload hub, Shut down hub (Shut down hub pede confirmação; depois o hub tem de ser iniciado de novo no PC do hub) |
| **Users** | Toque num utilizador: PM, IP, Register, Redirect (`adcs://host:port`), Kick, Ban (1 hour / 1 day / 1 week / 30 days / Permanent) — kick e ban com motivo |
| **Registered users** | Adicionar utilizador (nick, level, password, **Generate**), **⟳ Refresh**; toque numa conta: Change level, New password, Delete. Níveis: `user`, `operator`, `super`, `admin`, `bot`, `ubot`, `opbot`, `opubot` |
| **AI bot** | Ver [secção 14](#s14), sem Restart bot |
| **Chat & console** | Chat principal, comandos do hub, PMs e respostas do hub num só lugar |
| **Connection** | Escolha o hub; **Connect**, **Disconnect**; Advanced |

**Em hubs YnHub:** o CPU e a RAM são mostrados. Uma página ou um botão só aparece se a sua conta puder usar o respetivo comando nesse hub. Em cima está **⟳ Refresh** em vez de Reload hub. Não há Welcome PM, Hublists, comandos **Verlihub ›**, Restart hub nem Restart bot. O YnHub não tem TLS. Páginas:

*(As funções de administração estão em desenvolvimento e pode ser preciso reconfigurar o hub ou a app para que algumas funcionem. Contacte o programador se tiver algum problema.)*

| Página | O que pode fazer |
|---|---|
| **Dashboard** | Blocos: Users online, Operators online, Hub users / limit, Hub CPU, Hub RAM, Hub uptime, Last hub reply. Ações rápidas: Send message, Change topic, Main chat (Open to everyone / Locked), Kick / ban / mute, Bans, Unban, Accounts, Text commands, Hub settings, AI bot, User info, IP info, Nicks on an IP, Traffic statistics, Chat history, Hub info, Core info, Hide me, Hide my share, Commands, Save settings, Lock hub, Redirect everyone (um hub bloqueado parece offline e ninguém novo consegue ligar-se, nem você se a sua ligação cair) |
| **Users** | Toque num utilizador: PM, Info, Register, Kick, Ban (By IP / Nick only; horas, vazio = permanente). More: Warn, PM from the hub bot, Drop, Mute / Unmute, Block / Unblock searching and downloading, Kennylize, Lunarize, Allow / Don't allow to talk while main chat is locked, Redirect, Speak in main chat as this user, Traffic |
| **Accounts** | Accounts, Registered nicks; Add an account / Add a registered nick (**Generate**), **⟳ Refresh**; toque numa conta: Details, Change level, New password, Show password, Rename, Allowed IPs, Only allow these IPs, Expiry date, Comment, Greeting, Owner, Delete |
| **Bans** | Nicks, IPs, DNS, Clients, Temporary: + Add ban, Remove ban, Clear all |
| **Text commands** | A MOTD e os outros textos do hub: Open, **Save**, Turn on, Turn off |
| **Hub settings** | Limits (User limit, Minimum / Maximum share, Maximum hubs, Minimum / Maximum slots, Slot ratio, Work pace), Redirects, Chat rooms, ISPs |
| **AI bot** | Ver [secção 14](#s14), sem Restart bot |
| **Chat & console** | Chat principal, comandos do hub, PMs e respostas do hub num só lugar |
| **Connection** | Escolha o hub; **Connect**, **Disconnect**; Advanced |

**Em hubs PtokaX:** os blocos de CPU e RAM não são mostrados. Uma página ou um botão só aparece se a sua conta puder usar o respetivo comando nesse hub. Em cima não há botão de recarregar, nem há MOTD & docs, Welcome PM, comandos **Verlihub ›** ou Restart bot. O PtokaX não tem TLS.

*(As funções de administração estão em desenvolvimento e pode ser preciso reconfigurar o hub ou a app para que algumas funcionem. Contacte o programador se tiver algum problema.)*

**O PtokaX precisa de um script para editar utilizadores corretamente.** Sem [hubadmin.lua](https://github.com/stevemorris528/ptokax_hubadmin_lula-) no hub, a app não consegue listar as contas do hub, mudar um perfil, definir a palavra-passe de outro utilizador nem mudar o nome de uma conta. Para instalar:

1. No PC do hub, transfira `hubadmin.lua` de https://github.com/stevemorris528/ptokax_hubadmin_lula- e copie-o para a pasta `scripts` do PtokaX.
2. Na app, abra Hub admin → **Scripts**, escreva `hubadmin.lua` e toque em **Start** (se já estiver a funcionar, toque em **Restart** ao lado).
3. Abra **Accounts** e toque em **⟳ Refresh**.

Só quem pode adicionar e remover contas as pode editar; ninguém pode editar uma conta acima do seu próprio perfil nem atribuir um superior. As palavras-passe nunca são mostradas.

**Hub settings, Redirects, Hublists, MOTD e Profiles** no PtokaX também funcionam através do hubadmin.lua e precisam da sua versão mais recente; só o perfil mais alto do hub os pode usar.

| Página | O que pode fazer |
|---|---|
| **Dashboard** | Blocos: Users online, Operators online, Total share, AI bot, Hub uptime, Last hub reply. Ações rápidas: Send message, Change topic, Kick / ban / gag, Bans, Unban, Accounts, Scripts, AI bot, User info, IP info, Speak in 3rd person, My IP, Commands, Reload text files, Restart hub |
| **Users** | Toque num utilizador: PM, Info, Kick (também bane durante o tempo predefinido do hub), Ban (por nick e IP, ninguém desse IP ou só o nick; um tempo como 30m, 2h ou 7d, vazio = permanente). More: Drop, Disconnect, Redirect, Gag / Ungag, Make operator until they leave, Register |
| **Accounts** | Sem o script: Add account (**Generate**), Register somebody who is online, Remove account, My own password. **Precisa de hubadmin.lua:** ⟳ Refresh, Filter by nick or profile, Profile, Password, Rename |
| **Bans** | Nicks and IPs, IP ranges: + Add ban, Check a ban, ⟳ Refresh, Unban, Clear temporary, Clear permanent |
| **Scripts** | ⟳ Refresh, Start, Stop, Restart, Restart all scripts |
| **Hub settings** | Todas as definições do hub, por grupos: On / off, Numbers, Texts; **Search settings**, **Save** |
| **Redirects** | Para onde o hub envia os utilizadores por cada motivo (endereço vazio = endereço principal): Main redirect address, Everybody who connects, Hub is full, Not registered (registered-only hub), Share too small or too big, Too few or too many slots, Hubs/slots ratio, In too many hubs, Nick too short or too long, Temporarily banned, Permanently banned, No client tag; **Redirect**, Send them to, **Save** |
| **Hublists** | Hublists onde o hub se regista, com registo automático ligado/desligado: **+ Add**, **Edit**, **Turn on** / **Turn off**, **Remove** |
| **MOTD** | Editar a mensagem do dia do hub; desligá-la ou enviá-la como PM; **Save MOTD** |
| **Profiles** | Os perfis (níveis) do hub e o que cada um pode fazer; um perfil não pode ser apagado enquanto uma conta o tiver: **+ Add profile**, ↑ / ↓, **Permissions**, **Delete** |
| **AI bot** | Ver [secção 14](#s14), sem Restart bot |
| **Chat & console** | Chat principal, comandos do hub, PMs e respostas do hub num só lugar |
| **Connection** | Escolha o hub; **Connect**, **Disconnect**; Advanced |

---

<a id="s14"></a>
## 14. Página AI bot (hub admin) — controlo do bot de IA

*(As funções de administração estão em desenvolvimento e pode ser preciso reconfigurar o hub ou a app para que algumas funcionem. Contacte o programador se tiver algum problema.)*

Controla o bot de chat com IA do hub (um script no hub) através de comandos por mensagem privada
`botctl <comando>` enviados para o nick do bot. Os operadores veem o estado; **só a classe Master pode alterá-lo**.

Escreva **Bot's nick on the hub** (p. ex. `Hub`) e toque em **⟳ Load bot**. A página tem sete separadores:

**Overview**
- Estado: Running / Running, switched off / Not running. Mostra se o bot se desligou sozinho (p. ex. limite de gastos).
- **↻ Restart bot** reinicia o script do bot no hub. **⟳ Refresh docs** faz o bot descarregar já de novo este guia
  do GitHub.
- **Last GitHub docs update**, **Spend today**, **Spend this month** (com os limites) e se há uma chave API definida.

**Quiz** — um quiz de perguntas que o bot conduz no chat principal.
- **▶ Start quiz now**, **■ Stop quiz**, estado em direto (pergunta x de y, quem começou, jogadores, tempo restante,
  próximo jogo automático), perguntas descarregadas.
- **Scoreboard:** Player, Games, Wins, Beat the Chaser; **⟳ Refresh scoreboard**; **Reset scoreboard** (pergunta
  antes, não se pode desfazer).
- Definições: **Quiz on**; **The Chaser plays** (o bot também joga e os jogadores tentam vencê-lo); **Players can
  start a quiz**; **Instant answers** (a primeira resposta certa fecha a pergunta); **Anyone can stop a quiz**.
- **Automatic games:** um jogo a cada N minutos (0 = desligado).
- **Game length:** por número de perguntas ou por minutos; jogadores por jogo; tempo para responder; pausa entre
  perguntas; parar após N perguntas sem resposta.
- **Points:** por resposta certa, extra para o mais rápido; **Chaser accuracy (%)**.
- **Who can play:** classe mínima; espera por jogadores entre jogos.
- **Questions:** região (2 letras, p. ex. GB; vazio = todo o mundo); quantas perguntas manter descarregadas.
- Os jogadores usam `!quiz` e respondem com `!a` `!b` `!c`. **Save quiz settings**.

**Additional bot info** — o texto a partir do qual o bot responde a perguntas sobre o hub. Se não estiver aqui, o bot
diz que não sabe. As linhas que começam por `#` são notas que só o operador vê. **⟳ Load** lê-o do bot;
**Save additional bot info** guarda-o (o texto longo é enviado por partes). As alterações valem a partir da próxima
resposta do bot.

**Personality & messages**
- **Personality** (como o bot fala e se comporta) e **Rules** (uma por linha).
- **Welcome message** (`{nick}` e `{address}` são preenchidos), **Timed notice** em inglês, russo, romeno, polaco,
  alemão, italiano, espanhol, francês, português e neerlandês, e as mensagens **TLS reminder**.
- **Save personality & messages**.

**Chat log** — **⟳ Refresh log** mostra as respostas recentes: Time, User, Question, Bot's answer.

**Test & API key**
- **Test chat:** pergunte algo ao bot; só o operador vê a resposta, nada é publicado no hub.
- **API key:** cole a chave nova → **Replace key** (pergunta antes; a chave antiga deixa logo de funcionar). Só é
  permitido numa ligação cifrada (nmdcs/TLS). A chave fica guardada no hub e nunca mais é mostrada, só os últimos
  caracteres.

**Settings** (**Save settings**)
- **Interruptores:** AI answers (desligado = o bot continua a publicar avisos e boas-vindas e a conduzir o quiz),
  Welcome message, Timed notice, TLS reminder.
- **Identidade:** nick do bot (uma palavra), descrição (vista na lista de utilizadores), endereço seguro
  (`nmdcs://…`), gatilhos (palavras a que o bot responde, separadas por espaços).
- **IA:** modelo (p. ex. `claude-haiku-5-5`), resposta mais longa no chat principal e em PM (caracteres), mensagens
  lembradas por conversa, esquecer uma conversa após (minutos), janela de seguimento (minutos) e intervalo (segundos).
- **Quem pode conversar com o bot:** classe mínima, espera por utilizador (segundos), limite de frequência
  (perguntas por segundos).
- **Tempos:** aviso a cada (minutos), idiomas dos avisos, lembrete TLS a cada (minutos; 4320 = 3 dias), máximo de
  lembretes TLS por utilizador.
- **Limites de gastos:** limite diário e mensal em USD (0 = sem limite; ao chegar ao limite o bot desliga-se sozinho
  e avisa os Master).
- **Registo e documentação:** respostas a manter no registo (0–1000), atualizar a documentação a cada (horas),
  repositório GitHub, branch e ficheiro da documentação.
- **Codificação de texto:** codificação do chat principal (p. ex. utf-8), codificação de entrada de recurso
  (p. ex. cp1252).
- **Outras definições:** definições que o bot tem mas a app não conhece pelo nome; mesmo assim podem ser editadas e guardadas.

Depois de guardar, a app volta a ler cada valor do bot e avisa se algum não foi guardado.
Erros como "<nick> is not in the hub's user list" ou "answered, but not with the control commands" significam que o
bot não está online ou que o script dele não suporta os comandos de controlo.

---

<a id="s15"></a>
## 15. Ficheiros e pastas usados pela app

| Caminho | Conteúdo |
|---|---|
| `Download/Android-DC++/` | Pasta de downloads por omissão (também partilhada) |
| `…/Android-DC++/FileLists/<nick>.xml` | Listas de ficheiros guardadas (separador File Lists); não partilhadas |
| `Download/Android-DC++/.settings_backup` | Cópia das definições para reinstalações |
| `Download/Android-DC++/.pia_settings` | Cópia do login da PIA |

---

<a id="s16"></a>
## 16. Perguntas frequentes e resolução de problemas

**Perco os meus hubs, definições ou transferências quando atualizo ou desinstalo a app?** Não. O Android-DC++ guarda automaticamente no telemóvel/celular as suas definições, hubs e transferências em curso. Depois de uma atualização, ou de desinstalar e reinstalar, definições e hubs são recarregados automaticamente.

**Quantos slots tem a app? Qual é o máximo?** O Android-DC++ tem 5 slots de upload e 5 slots de download.

**Há um link de download do APK na app? Onde posso descarregar a app?** Sim. ⋮ → About → a seta verde ⬇ descarrega
o APK mais recente. Link de download: https://stevemorris528.github.io/

**A app tem bloqueio Wi-Fi? (Wi-Fi only)** Sim. Nesta app "bloqueio Wi-Fi" e "WiFi Only" são a mesma coisa:
⋮ → marque **WiFi Only** para limitar downloads e uploads a Wi-Fi/Ethernet. Com dados móveis ficam à espera.

**A app tem um painel Hub admin? A app suporta funções de administração do hub?** Sim. O Android-DC++ tem funções de
administração do hub: em hubs Verlihub, uHub, YnHub e PtokaX para Operator ou superior: botão **Hub admin ›** por cima do Chat. Inclui o
painel, MOTD e documentos, welcome PM, utilizadores e bans, contas registadas, hublists, definições do hub, consola
de chat e **controlo do bot de IA** (ligar/desligar o bot de IA do hub e configurá-lo; as alterações requerem a
classe Master).
Em hubs uHub o painel mostra apenas o que o uHub suporta (sem blocos de CPU e RAM, MOTD, welcome PM, hublists ou definições do hub).
Em hubs YnHub o painel mostra CPU e RAM, utilizadores, contas, bans, comandos de texto (MOTD), definições do hub e o bot de IA, conforme o que a sua conta pode usar.
Em hubs PtokaX o painel mostra utilizadores, contas, bans, scripts e o bot de IA. **O PtokaX precisa do script hubadmin.lua no hub para editar utilizadores corretamente** (listar contas, mudar perfil, palavra-passe ou nick): https://github.com/stevemorris528/ptokax_hubadmin_lula-
**Hub settings, Redirects, Hublists, MOTD e Profiles** no PtokaX também funcionam através do hubadmin.lua e precisam da sua versão mais recente; só o perfil mais alto do hub os pode usar.
*(As funções de administração estão em desenvolvimento e pode ser preciso reconfigurar o hub ou a app para que algumas funcionem. Contacte o programador se tiver algum problema.)*

**As perguntas sobre "a app", "ela" ou "Android-DC++"** referem-se à app Android-DC++, não ao hub onde o utilizador
está a conversar. Responda o que a app consegue fazer.

**Como ligo a um hub?** Separador Login → nick + endereço → Connect. Ou separador Hubs → toque num hub guardado →
Connect. Ou ⋮ → Public Hub's → toque num hub → Connect to Hub.

**Como guardo um hub / ligo automaticamente ao arrancar?** Separador Hubs → toque no hub → Add to Favorite Hubs (ou
Edit Hub Details → Save). Depois marque a caixa **Auto-connect** dele.

**Como uso outro nick ou uma palavra-passe num hub?** Separador Hubs → toque no hub → **Edit Hub Details**.

**"Invalid Nickname"** — o nick está vazio ou tem um espaço.

**"Invalid Address"** — verifique o formato; `adc://` e `adcs://` precisam de porta.

**O hub mostra `⚠ REFUSED: …`** — o hub recusou-o (palavra-passe errada, nick ocupado, poucos slots, partilha
pequena demais, ban, sem permissão para pesquisar/descarregar). Corrija a causa (p. ex. Settings → Upload slots,
defina a palavra-passe em Edit Hub Details) e faça Reconnect. A app não tenta sem fim depois de uma recusa.

**Keyprint mudou / keyprint errado** — ver [secção 7](#s7).

**Falta o ícone de pesquisa** — só aparece enquanto houver pelo menos um hub ligado.

**O download fica em "Waiting for peer" / "Queued"** — o outro utilizador não tem slots livres ou está
offline/passivo. Tenta de novo sozinho; toque longo → **Force attempt** para tentar já. Dois utilizadores passivos
não conseguem transferir.

**"Waiting for Wi-Fi"** — ⋮ → **WiFi Only** está marcado e está com dados móveis. Desmarque-o ou ligue-se ao Wi-Fi.

**"Slot not available and no cached list found."** — não foi possível obter a lista de ficheiros do utilizador e não
há cópia guardada. Tente mais tarde.

**Estou sempre em Passive** — normal com dados móveis. Em Wi-Fi, ligue o UPnP no router. Com VPN, defina VPN
forwarded port ou PIA port forwarding.

**Onde estão os meus downloads?** Em `Download/Android-DC++`, a não ser que tenha mudado em Settings → Downloads
folder. Toque num download terminado em Transfers para o abrir.

**Como partilho mais pastas?** Settings → Shared folders → Add folder. Depois ⋮ → Refresh File List (Share).

**Como apago um ficheiro descarregado?** My Share → toque longo → Delete, ou Transfers → toque longo → Delete File.

**Como impeço alguém de descarregar de mim?** Transfers → toque longo no upload dele → Stop / Block <nick>.

**A app continua a correr depois de sair dela.** É o serviço em segundo plano a manter os hubs ligados. Use
⋮ → Shutdown App ou o botão **Stop DC++** da notificação.

**Reinstalei e perdi os meus hubs.** Dê acesso ao armazenamento; a app restaura-os a partir de
`Download/Android-DC++/.settings_backup`, se existir.

**Como atualizo?** Automaticamente (a app pergunta) ou Settings → Check for updates. APK mais recente:
https://stevemorris528.github.io/

**Onde encontro o meu CID / keyprint?** ⋮ → About → Copy CID & keyprint.

**O botão Hub admin não aparece** — só em hubs Verlihub, uHub, YnHub e PtokaX onde é Operator ou superior.

**Mudar tema / cor?** Settings → Theme / Accent colour.

---

<a id="s17"></a>
## 17. Palavras de estado que pode ver

**Hubs:** CONNECTED, CONNECTING, RECONNECTING, OFFLINE, OFFLINE (Favorite), ⚠ REFUSED, ⚠ KEYPRINT CHANGED,
⚠ WRONG KEYPRINT.

**Downloads:** Connecting, Queued, Downloading, Waiting for peer (motivo), Waiting for Wi-Fi, Paused, Completed, Failed.

**Uploads:** Connecting, Waiting for request, Queued, Uploading, Completed, Failed.

**Notificações:** "Queued: Waiting for slot...", "Connection lost, re-queuing...",
"Connection interrupted, auto-resuming...", "Download Paused", "Download Complete",
"Folder Download Complete", "Upload Complete", "PM from <nick>".

---

*Nota para programadores:* o código-fonte também contém um teste mínimo de ligação NMDC "Hub Test"
(`HubTestFragment`, `TestActivity`), mas não é acessível a partir dos menus atuais da app.
