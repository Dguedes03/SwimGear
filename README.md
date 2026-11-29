# SwimGear · Equipamentos de natação

Aplicativo Android desenvolvido em **Kotlin** para organizar os equipamentos de natação e preparar a mochila de treino.

O SwimGear permite cadastrar, consultar, editar, excluir e organizar equipamentos, facilitando a preparação para os treinos e evitando o esquecimento de materiais.

A interface é desenvolvida integralmente em **Jetpack Compose**, utilizando uma única Activity, Navigation 3 e armazenamento local com Room.

## Pré-requisitos

- Android Studio compatível com Android Gradle Plugin 8.13.1.
- JDK 17 ou 21.
- Android SDK Platform 36.
- Android SDK Build Tools 35.0.0 ou versão solicitada pelo Gradle.
- Emulador ou dispositivo físico com Android 8.0 (API 26) ou superior.
- Conexão com a internet para o download inicial das dependências.

Não são necessárias contas, chaves de API, servidores externos ou credenciais de banco de dados.

## Abrir e executar no Android Studio

1. Abra o Android Studio e escolha **Open**.
2. Selecione a pasta raiz do projeto SwimGear, que contém o arquivo `settings.gradle.kts`.
3. Aguarde a sincronização do Gradle.
4. Caso o Android Studio solicite componentes do SDK ou licenças, realize a instalação pelo **SDK Manager**.
5. Acesse **Settings > Build, Execution, Deployment > Build Tools > Gradle**.
6. Configure o **Gradle JDK** para utilizar Java 17 ou 21.
7. Abra o **Device Manager** e inicie um emulador Android ou conecte um dispositivo físico.
8. Selecione a configuração **app** na barra superior.
9. Clique em **Run** para executar o aplicativo.

O projeto não necessita de alterações no código-fonte para sua execução.

O arquivo `local.properties` é específico de cada computador e é gerado localmente pelo Android Studio.

## Versões fixadas

| Componente | Versão |
|---|---|
| Android Gradle Plugin | 8.13.1 |
| Gradle Wrapper | 8.14 |
| Kotlin e plugin Compose | 2.2.20 |
| KSP | 2.2.20-2.0.4 |
| compileSdk | 36 |
| targetSdk | 36 |
| minSdk | 26 |
| JVM | 17 |
| Compose BOM | 2025.12.00 |
| Material 3 | Resolvida pelo Compose BOM |
| Activity | 1.12.2 |
| Lifecycle | 2.10.0 |
| Navigation 3 | 1.0.0 |
| Room | 2.8.4 |
| Espresso | 3.7.0 |

As versões das dependências foram fixadas para preservar a compatibilidade e permitir a reprodução da compilação no ambiente de desenvolvimento.

Não é necessário aceitar as sugestões de atualização das dependências para executar o aplicativo.

## Funcionalidades

- Cadastro de equipamentos de natação.
- Listagem de equipamentos cadastrados.
- Consulta dos detalhes de cada equipamento.
- Edição de informações.
- Exclusão com confirmação.
- Pesquisa por nome, marca ou tipo de equipamento.
- Filtros de equipamentos pendentes e prontos para o treino.
- Controle dos equipamentos que já estão na mochila.
- Validação dos campos obrigatórios.
- Tratamento de campos opcionais.
- Compartilhamento de equipamentos em formato JSON.
- Armazenamento local com Room.
- Funcionamento offline.
- Preservação do estado durante recriações da interface.
- Suporte aos temas claro e escuro.

No primeiro acesso, seis equipamentos fictícios são importados automaticamente uma única vez, permitindo explorar as funcionalidades do aplicativo.

Esses equipamentos podem ser editados ou excluídos normalmente.

Caso todos sejam excluídos, a lista permanece vazia mesmo após reiniciar o aplicativo. Também existe uma opção para adicionar novamente os equipamentos de exemplo.

A quantidade representa unidades cadastradas. Um par de nadadeiras, por exemplo, pode ser cadastrado como uma unidade.

## Telas do aplicativo

### Listagem de equipamentos

Apresenta os equipamentos cadastrados, o progresso de preparação da mochila, os filtros e o campo de pesquisa.

Utiliza `LazyColumn` para a listagem dos equipamentos e `LazyRow` para os filtros.

### Detalhes do equipamento

Apresenta as informações do equipamento selecionado e permite:

- Alterar sua situação na mochila.
- Editar suas informações.
- Compartilhar os dados em JSON.
- Excluir o equipamento mediante confirmação.

### Formulário de cadastro e edição

Permite cadastrar novos equipamentos ou editar equipamentos existentes.

Possui validação de nome e quantidade, tratamento de campos opcionais e preservação do rascunho durante recriações da interface.

## Requisitos da entrega final

| Requisito | Implementação |
|---|---|
| Pelo menos três telas conectadas | Listagem, detalhes e formulário em Jetpack Compose. |
| LazyRow ou LazyColumn | Listagem de equipamentos e filtros. |
| ViewModel | Gerenciamento do estado e das ações do usuário. |
| Operações assíncronas | Coroutines e operações suspend do Room. |
| Feedback das operações assíncronas | Estados de carregamento, erro, sucesso e lista vazia. |
| Navigation 3 | Navegação entre telas utilizando uma única Activity. |
| Valores opcionais | Tratamento de valores nulos nos campos opcionais e identificadores de navegação. |
| kotlinx.serialization | Serialização das rotas e dos equipamentos em JSON. |
| Segurança no versionamento | Arquivos locais e possíveis credenciais protegidos pelo .gitignore. |
| Segurança nos logs | Ausência de chamadas de log com dados sensíveis do usuário no código do aplicativo. |

## Correções da entrega parcial

As seguintes melhorias foram realizadas com base nas observações da entrega parcial:

- Remoção das Activities e dos layouts XML antigos.
- Interface integralmente desenvolvida em Jetpack Compose.
- Navegação utilizando uma única Activity.
- Passagem somente dos identificadores entre as telas.
- Revisão da modelagem de equipamentos.
- Distinção entre Equipamento e TipoEquipamento.
- Correção da nomenclatura JVM na documentação.
- Correção dos warnings identificados no código.
- Remoção de recursos não utilizados nos temas claro e escuro.

Os avisos relacionados à disponibilidade de versões mais recentes das dependências foram mantidos para preservar a compatibilidade do ambiente testado.

## Modelagem

`Equipamento` é a entidade de domínio utilizada para representar os equipamentos cadastrados.

Cada equipamento possui seu próprio identificador, nome, marca, tipo, quantidade, descrição e situação de preparação para o treino.

`TipoEquipamento` é um enum utilizado exclusivamente para classificação dos equipamentos, pesquisa e apresentação dos ícones correspondentes.

Um snorkel frontal da Arena, por exemplo, é representado por uma instância de `Equipamento`, cujo tipo é `SNORKEL`.

Dois equipamentos podem possuir o mesmo tipo, mas apresentam identificadores próprios.

A coluna `categoria` do Room foi mantida para preservar a compatibilidade com o banco de dados da entrega parcial.

## Navegação

A navegação é implementada com **Navigation 3**, utilizando uma única `MainActivity`.

As rotas de detalhes e edição recebem somente o identificador do equipamento, evitando a transferência desnecessária de objetos completos entre as telas.

O ViewModel consulta o repositório utilizando esse identificador.

A rota de cadastro aceita um identificador nulo, permitindo distinguir a criação de um novo equipamento da edição de um registro existente.

As rotas são serializáveis e utilizam os recursos de gerenciamento de estado do Navigation 3.

## Arquitetura

O aplicativo utiliza uma arquitetura com separação de responsabilidades entre interface, ViewModel, repositório e persistência de dados.

```text
Compose / MainActivity
          |
          | Eventos do usuário
          v
ViewModel + StateFlow + SavedStateHandle
          |
          | Operações suspend / Flow
          v
EquipamentoRepository
          |
          v
RoomEquipamentoRepository
          |
          v
EquipamentoDao
          |
          v
SQLite / Room
```

A classe `SwimGearApplication` é responsável pela construção do banco de dados e pela injeção manual do repositório.

As telas observam os estados dos ViewModels utilizando `collectAsStateWithLifecycle`, respeitando o ciclo de vida do Android.

Cada destino possui seu próprio ViewModel, mantido pelo decorador de ViewModels do Navigation 3 e descartado quando sua entrada deixa a pilha de navegação.

## Operações assíncronas

As operações de leitura, cadastro, edição e exclusão utilizam Kotlin Coroutines.

As coroutines são executadas no `viewModelScope`, permitindo o cancelamento das operações quando o ViewModel é encerrado.

As operações suspend do Room não bloqueiam a thread principal da interface.

O aplicativo apresenta feedback para os seguintes estados:

| Estado | Comportamento |
|---|---|
| Loading | Indicadores de carregamento durante as operações. |
| Error | Mensagens de erro e possibilidade de nova tentativa, quando aplicável. |
| Success | Atualização da interface e confirmação das operações realizadas. |
| Empty | Mensagem informativa quando não existem equipamentos ou resultados para a pesquisa. |

Durante uma operação de gravação, toques repetidos no botão de salvar são bloqueados, evitando gravações duplicadas.

O formulário utiliza `SavedStateHandle` para preservar os dados e um identificador estável para o rascunho.

A gravação utiliza `@Upsert`, evitando duplicações quando um mesmo rascunho é retomado.

O estado salvo do Android permite restaurar informações durante rotações e recriações realizadas pelo sistema, quando o estado foi registrado.

## Persistência de dados

O aplicativo utiliza Room como camada de persistência sobre o SQLite.

Os equipamentos permanecem armazenados localmente após o encerramento ou reinicialização do aplicativo.

Os dados são removidos somente mediante exclusão, limpeza dos dados do aplicativo ou desinstalação.

Não é necessária conexão com a internet para consultar ou modificar os equipamentos.

Os dados não são sincronizados entre dispositivos.

## Serialização de dados

A biblioteca `kotlinx.serialization` é utilizada para serializar as rotas de navegação e os equipamentos.

Na tela de detalhes, a opção **Compartilhar em JSON** converte os dados do equipamento para JSON e abre o compartilhamento nativo do Android.

Exemplo de equipamento serializado:

```json
{
  "id": "equipamento-exemplo",
  "nome": "Snorkel frontal",
  "marca": "Arena",
  "descricao": "Equipamento para treino",
  "tipo": "SNORKEL",
  "quantidade": 1,
  "prontoParaTreino": true
}
```

O conteúdo é disponibilizado ao seletor de compartilhamento do Android mediante ação do usuário e não é registrado em logs pelo aplicativo.

## Estrutura do projeto

```text
app/src/main/java/com/swimgear/app/
├── MainActivity.kt
├── SwimGearApplication.kt
├── model/
│   ├── Equipamento.kt
│   └── ValidacaoEquipamento.kt
├── data/
│   ├── EquipamentoMock.kt
│   └── local/
├── repository/
├── viewmodel/
└── ui/
    ├── navigation/
    ├── lista/
    ├── detalhes/
    ├── formulario/
    ├── components/
    └── theme/

app/src/test/
app/src/androidTest/
app/schemas/
docs/
gradle/wrapper/
```

| Diretório | Responsabilidade |
|---|---|
| model | Modelagem e validação dos equipamentos. |
| data | Configuração do banco e acesso aos dados. |
| repository | Interface e implementação do repositório. |
| viewmodel | Gerenciamento de estados e operações. |
| ui | Telas e componentes Jetpack Compose. |
| test | Testes unitários. |
| androidTest | Testes instrumentados de interface e persistência. |
| schemas | Esquemas versionados do Room. |
| docs | Documentação complementar do projeto. |

## Bibliotecas utilizadas

| Biblioteca | Finalidade |
|---|---|
| AndroidX Core / Activity | Integração com o sistema Android. |
| Jetpack Compose | Construção declarativa da interface. |
| Material 3 | Componentes visuais e identidade do aplicativo. |
| Material Icons Core | Ícones de navegação e ações. |
| Lifecycle / ViewModel | Gerenciamento do estado da interface. |
| SavedStateHandle | Preservação dos estados durante recriações. |
| Navigation 3 | Navegação entre as telas. |
| kotlinx.coroutines | Operações assíncronas. |
| kotlinx.serialization | Serialização e compartilhamento de dados. |
| Room | Persistência local utilizando SQLite. |
| KSP | Processamento de código utilizado pelo Room. |
| JUnit | Execução dos testes unitários. |
| coroutines-test | Testes de operações assíncronas. |
| AndroidX Test | Execução dos testes instrumentados. |
| Compose UI Test | Testes automatizados da interface Compose. |
| Espresso | Infraestrutura de interação e sincronização dos testes de interface. |

## Segurança

O aplicativo funciona localmente e não utiliza autenticação, APIs externas ou servidores remotos.

Não são necessárias senhas, tokens ou chaves de API para sua execução.

O arquivo `.gitignore` protege arquivos locais e possíveis informações sensíveis, incluindo:

- `local.properties`
- `secrets.properties`
- `.env`
- `.env.*`
- Arquivos de assinatura `.jks` e `.keystore`
- Diretórios de configuração local e compilação.

Foram realizadas verificações no código-fonte e no histórico Git em busca de possíveis credenciais.

Nenhuma credencial foi identificada nas buscas realizadas.

O aplicativo não possui chamadas de log com dados sensíveis do usuário.

O backup automático dos dados está desativado.

## Compilar e testar pelo terminal

### Windows

Com o JDK e o Android SDK configurados, execute os comandos a partir da pasta raiz do projeto.

Compilar o aplicativo:

```powershell
.\gradlew.bat assembleDebug
```

Executar os testes unitários:

```powershell
.\gradlew.bat testDebugUnitTest
```

Executar a análise estática:

```powershell
.\gradlew.bat lintDebug
```

Executar os testes instrumentados:

```powershell
.\gradlew.bat connectedDebugAndroidTest
```

Os testes instrumentados exigem um emulador ou dispositivo Android conectado.

Para executar todas as verificações conjuntamente:

```powershell
.\gradlew.bat assembleDebug testDebugUnitTest lintDebug connectedDebugAndroidTest
```

### Linux e macOS

Caso necessário, conceda permissão de execução ao Gradle Wrapper:

```bash
chmod +x gradlew
```

Execute:

```bash
./gradlew assembleDebug testDebugUnitTest lintDebug connectedDebugAndroidTest
```

O APK de desenvolvimento é gerado em:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## Validação e testes

O aplicativo foi validado em ambiente Windows, utilizando Android Studio e um emulador Android 16 (API 36.1).

| Verificação | Resultado |
|---|---|
| Compilação do aplicativo | Aprovado |
| Testes unitários | Aprovado |
| Testes instrumentados | Aprovado |
| Teste de persistência Room | Aprovado |
| Teste de fluxo Jetpack Compose | Aprovado |
| Testes funcionais manuais | Aprovado |
| Execução do Android Lint | Aprovado |

Os testes unitários verificam:

- Validação dos campos.
- Busca e filtros.
- Erros de leitura e recuperação.
- Erros de escrita.
- Preservação do rascunho.
- Prevenção de gravações duplicadas.
- Cancelamento de operações.
- Serialização dos equipamentos.

Os testes instrumentados verificam a persistência do banco de dados e o fluxo de cadastro, recriação, edição, alteração de status e exclusão de equipamentos.

Os detalhes dos testes realizados estão disponíveis no [registro de validação](docs/VALIDACAO.md).

## Solução de possíveis problemas

### Projeto não reconhecido

Abra a pasta raiz do projeto, que contém o arquivo `settings.gradle.kts`.

Não abra somente o diretório `app`.

### JDK incompatível

Selecione o JDK 17 ou 21 nas configurações do Gradle no Android Studio.

### SDK location not found

Configure o caminho do Android SDK pelo Android Studio.

O arquivo `local.properties` é gerado localmente e não deve ser versionado.

### SDK 36 ausente

Instale o Android SDK Platform 36 e os componentes solicitados pelo Gradle por meio do SDK Manager.

### Falha ao baixar dependências

Verifique a conexão com a internet e as configurações de proxy.

Desative o Gradle Offline Mode durante a primeira sincronização.

### No connected devices

Inicie um emulador pelo Device Manager ou conecte um dispositivo Android antes de executar os testes instrumentados.

### Pouca memória

Feche emuladores e programas desnecessários.

Caso necessário, limite a quantidade de workers do Gradle:

```powershell
.\gradlew.bat assembleDebug --max-workers 1
```

### Sugestões de atualização do Gradle e das bibliotecas

Não é necessário atualizar as dependências para executar o projeto.

As versões utilizadas foram fixadas e validadas durante o desenvolvimento.

## Documentação complementar

- [Requisitos do projeto](docs/REQUISITOS.md)
- [Roteiro de apresentação](docs/ROTEIRO.md)
- [Registro de validação e testes](docs/VALIDACAO.md)

## Referências oficiais

- [Jetpack Compose](https://developer.android.com/compose)
- [Navigation 3 — Conceitos e navegação](https://developer.android.com/guide/navigation/navigation-3/basics)
- [Navigation 3 — Preservação de estado](https://developer.android.com/guide/navigation/navigation-3/save-state)
- [ViewModel](https://developer.android.com/topic/libraries/architecture/viewmodel)
- [Room](https://developer.android.com/training/data-storage/room)
- [Kotlin Coroutines](https://kotlinlang.org/docs/coroutines-overview.html)
- [Kotlin Serialization](https://kotlinlang.org/docs/serialization.html)
- [Android Gradle Plugin](https://developer.android.com/build/releases/about-agp)

As referências orientam a arquitetura e as decisões técnicas. As versões realmente utilizadas estão fixadas nos arquivos Gradle deste projeto.
