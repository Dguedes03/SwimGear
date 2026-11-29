# Mapa dos requisitos

Todos os caminhos abaixo são relativos à raiz do projeto. A base Kotlin é `app/src/main/java/com/swimgear/app/`.

## Final — Jetpack Compose (7 pontos)

| Requisito | Onde verificar |
|---|---|
| Três telas Compose (1 ponto) | Lista, detalhes e formulário, conectados em `SwimGearNav.kt`. Nenhum layout XML. |
| Lista Lazy (0,5 ponto) | `ListaScreen.kt`: LazyColumn e LazyRow. |
| ViewModel (1 ponto) | Três ViewModels, StateFlow e eventos da UI. |
| Coroutines (1 ponto) | Operações Room suspend e Flow, executadas pelo viewModelScope. |
| Feedback assíncrono (1 ponto) | Carregamento, conteúdo, vazio, erro, retry e progresso de gravação. |
| Navigation 3 (1 ponto) | MainActivity única; rotas NavKey com ID, NavDisplay. |
| Opcionais (0,5 ponto) | Marca, descrição, ID do formulário e conversão toIntOrNull; sem !! no código de produção. |
| kotlinx.serialization (1 ponto) | Rotas e Equipamento serializáveis; botão Compartilhar em JSON; teste de round-trip. |
| Segurança obrigatória | Sem credenciais necessárias, sem logs de dados, secrets.properties ignorado. Histórico remoto deve ser conferido separadamente. |

## Detalhes da implementação

| Requisito | Onde verificar |
|---|---|
| Tema e fluxo coerentes | Lista → detalhes → status / lista → cadastro → gravação → lista. |
| Acessibilidade | Material 3, descrição das ações, texto para status além da cor, campos com rótulos/erros, alvos de ao menos 48dp e telas roláveis. |
| Navigation 3 | `ui/navigation/SwimGearNav.kt`: `NavKey`, `@Serializable`, `rememberNavBackStack`, `entryProvider`, `NavDisplay`, argumento ID e decoradores. |
| Lista LazyColumn/LazyRow | `ui/lista/ListaScreen.kt`: equipamentos e filtros. |
| Formulário e validação | `ui/formulario/FormularioScreen.kt`, `model/ValidacaoEquipamento.kt`. |
| ViewModel + StateFlow + UiState | Classes em `viewmodel/`; telas usam `collectAsStateWithLifecycle`. |
| Fluxo unidirecional | UI envia eventos para o ViewModel; observa estados imutáveis; não acessa DAO. |
| Carregamento, conteúdo, vazio e erro | `ListaUiState`/`Fase` e `ListaScreen`; erros de operação em Snackbar e opção de tentar novamente. |
| Estado após recriação | `SavedStateHandle` de busca/filtro/rascunho; back stack serializada; estado Room; rolagem Compose. |
| Repository | Interface e implementação em `repository/`. |
| Operação assíncrona relevante | Consultar, gravar, editar e excluir no Room; coroutines em `viewModelScope`; cancelamento propagado. |
| Persistência local reativa | Room e SQLite em `data/local/`; DAO expõe `Flow`; esquema exportado em `app/schemas/`. |
| Ausência de secrets | Não usa conta, credenciais, API externa nem `.env`; `.gitignore` exclui arquivos locais e chaves. |
| Fluxo completo persistente | Cadastrar → listar → abrir detalhes → marcar pronto → reabrir o app e conferir. |
| README e bibliotecas | `README.md`. |

## Opcionais implementados

- Testes de regras de negócio, ViewModel, persistência Room e interface Compose.
- Injeção manual, interface do Repository e fake de testes.
- Operação offline com banco local; nenhuma conexão necessária durante o uso.
- Tema escuro, conteúdo com largura limitada em tablets, textos ajustáveis e rolagem.
- Compartilhamento nativo pelo seletor do Android.

Cache de API, sincronização por WorkManager, login, fotos e backend não fazem parte deste fluxo local e não são necessários para os requisitos obrigatórios. Os estados de erro são tratados para falhas reais de leitura/gravação; a simulação determinística deles está nos testes com fake.
