# 🪨 Huga Buga Hotel · App Android

Aplicativo Android do **Huga Buga Hotel** (projeto de conclusão de curso). Consome a API REST do backend ([Backend-Huga-Buga](../Backend-Huga-Buga)): busca de cavernas, reserva com checkout em 3 passos, pagamento simulado, voucher, atividades, restaurante O Banquete, avaliações com fotos e a conta do visitante.

> Tudo o que o app mostra vem da API: reservas, agendamentos e pagamentos não são simulados no aparelho. A referência completa das rotas está no Swagger do backend (`/api/v1/docs`).

---

## 🦖 Funcionalidades

1. **Cavernas:** catálogo e busca por datas e tribo (só aparecem cavernas com toca livre), filtros, detalhe com fotos e comodidades, cotação da estadia e favoritos (com conta).
2. **Conta:** login, cadastro (nome, e-mail, celular, CPF), "esqueci a senha", renovação automática do token, perfil, membros da tribo, idioma (português ou inglês, sincronizado com o perfil) e histórico de pagamentos.
3. **Reserva e checkout:**
   - Passo 1: responsável (nome, e-mail, celular, CPF) e idade das crianças.
   - Passo 2: extras e **combo quarto + Banquete** (jantar todas as noites, no horário escolhido).
   - Passo 3: cartão (aprovação/recusa na hora), **Pix** (código gerado pela API, 10 min, consulta a cada 3 s) ou pagamento na chegada.
   - Voucher com QR (código da reserva), PDF ("tábua"), compartilhar e check-in online.
   - Reserva **sem conta**: o e-mail do responsável é pedido e enviado no header `X-Responsavel-Email`.
4. **Minhas reservas:** abas Próximas / Passadas / Canceladas com contagem, cancelamento (com reembolso/multa calculados pela API) e **avaliação** da estadia (nota, comentário e até 5 fotos de até 25 MB).
5. **Experiências:** catálogo, horários com vagas por dia da estadia, agendamento para N pessoas, cancelamento (até 4 h antes) e aviso de vaga. O valor vai para a conta da toca (pago no hotel).
6. **O Banquete:** turnos, cardápio por aba e reserva de mesa — de hóspede (com desconto) ou de visitante de fora — com horários LIVRE/LOTADO (salão de 50 lugares).
7. **Ajuda e Bugão:** tópicos de ajuda e chat com o Bugão, o assistente do hotel, por texto ou voz (gravação m4a de até 2 min). O app fala só com o backend (`/api/v1/chat`), que repassa para o chatbot; ao fechar a tela, a conversa é apagada.

## 🛠️ Tecnologias

- Kotlin, Views + ViewBinding, Material Components, RecyclerView
- Retrofit + Gson, OkHttp (renovação de token com `Authenticator`)
- Coroutines (`lifecycleScope`), Coil (imagens), ZXing (QR code)
- R8/ProGuard no release (`isMinifyEnabled`, `isShrinkResources`)

## 🚀 Como executar

1. Suba o backend. Para ter também o Bugão e o site, use o **ambiente completo** (um comando, no README do [Backend-Huga-Buga](../Backend-Huga-Buga)). Só banco + API: `docker compose up -d` no repositório do backend. Confira em http://localhost:8080/api/v1/health → `{"status":"UP"}`.
2. Abra este projeto no **Android Studio** e sincronize o Gradle.
3. Rode no **emulador** (API 26+). No debug o app usa `http://10.0.2.2:8080/api/v1/`, que é o `localhost` do seu computador visto pelo emulador.

> **Confira o aparelho antes do ▶.** Com um celular no USB, o Android Studio pode escolher ele em vez do emulador. No celular o endereço `10.0.2.2` não existe: nada carrega e nenhuma ação funciona. Escolha o emulador na lista ao lado do ▶ ou siga uma das opções de celular abaixo.

### Celular físico na mesma rede Wi-Fi

Descubra o IP do computador (ex.: `192.168.0.10`) e gere o debug com:

```bash
./gradlew installDebug -Phugabuga.apiUrlDebug=http://192.168.0.10:8080/api/v1/
```

### Celular físico pelo cabo USB

Redirecione a porta do celular para o computador e use `localhost`:

```bash
adb reverse tcp:8080 tcp:8080
./gradlew installDebug -Phugabuga.apiUrlDebug=http://localhost:8080/api/v1/
```

Abra o app pelo ícone, não pelo ▶ do Studio (ele reinstala a versão do emulador). Se desplugar o cabo, rode o `adb reverse` de novo.

> Para não digitar o `-P` toda vez, coloque `hugabuga.apiUrlDebug=...` no **seu** `~/.gradle/gradle.properties`.
> Não coloque no `gradle.properties` do projeto: ele é versionado e quebraria o emulador dos colegas.

### Build de produção (AWS)

O release só aceita **HTTPS** (`usesCleartextTraffic=false`). Informe a URL pública da API:

```bash
./gradlew assembleRelease -Phugabuga.apiUrl=https://api.seudominio.com.br/api/v1/
```

Ou deixe fixo em `~/.gradle/gradle.properties` (`hugabuga.apiUrl=...`). O APK sai sem assinatura; para instalar/publicar, assine com a sua keystore (Android Studio → *Build → Generate Signed App Bundle / APK*).

### Nada carrega ou as fotos não aparecem?

| Verifique | Como |
|---|---|
| A API está no ar? | http://localhost:8080/api/v1/health no computador |
| É a API do Huga Buga na porta 8080? | `docker ps`: quem publica a 8080 deve ser o `hugabuga-api`, não outro projeto |
| O app está no emulador? | veja o aviso acima; no celular, use uma das opções próprias |
| Para onde o app está chamando? | Logcat, filtro `okhttp` (mostra a URL e o erro) |

## 🧪 Dados de teste (seed do backend)

| Item | Valor |
|---|---|
| Visitante | `marina.souza@example.com` / `Uga!Buga2026` |
| CPF da Marina (pedido no checkout) | `123.456.789-09` |
| Cartão aprovado | `4111 1111 1111 1111`, validade `12/30`, CVV `123` |
| Cartão recusado | final `0002` (saldo) ou `0069` (vencido) |
| Cupom | `UGABUGA10` |
| Pix | no perfil `dev` do backend é aprovado sozinho após ~20 s |

## 📁 Estrutura

```
app/src/main/java/com/example/hugabugahotel/
├── data/api/     ApiClient (URL por build, token, refresh), HugaBugaApi (rotas), ApiErrors, SessionManager
├── data/model/   DTOs espelhando os records do backend (centavos e datas ISO)
├── ui/           Telas por área: home, caverns, checkout, account, experiences, banquet, states, auth
└── util/         Formatos (R$ e datas), Fotos e Urls (fotos da API), Uploads (fotos da avaliação), LanguageManager e Idiomas, QrCodeUtils, AppScope
app/src/main/res-*/  Recursos separados por área (home, caverns, checkout, account, experiences, states)
```

## 🖼️ Fotos

As fotos das cavernas, das atividades e do hotel são as mesmas do site e vêm da API com caminho relativo (`/fotos/...`). `ApiClient.urlArquivo()` monta a URL completa e `ImageView.carregarFoto()` (`util/Fotos.kt`) carrega com o Coil, mantendo o placeholder enquanto a foto não chega ou se ela falhar. Créditos em `CREDITOS-FOTOS.md`, no repositório do backend.

## ⏳ Pendências conhecidas

- **Onboarding e telas de aviso** (`ui/states`): existem no projeto, mas nenhuma tela as abre hoje; o app começa no login.

- **Login com Google/Apple:** os botões são só visuais (exigem credenciais OAuth).
- **Notificações:** são locais (ex.: alerta de vaga criado). O backend não tem caixa de notificações nem push.
