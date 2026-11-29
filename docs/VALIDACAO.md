# Registro de validação — versão final

## Ambiente de testes

- Data: 28/11/2026
- Sistema operacional: Windows 11
- IDE: Android Studio
- Gradle: 8.14
- Android Gradle Plugin: 8.13.1
- Emulador: Medium Phone API 36.1
- Android: 16

## Compilação e testes automatizados

| Verificação | Resultado |
|---|---|
| assembleDebug | Aprovado |
| testDebugUnitTest | Aprovado |
| lintDebug | Aprovado |
| connectedDebugAndroidTest | Aprovado |
| RoomPersistenceTest | Aprovado |
| FluxoComposeTest | Aprovado |
| Instalação no emulador | Aprovado |
| Compilação no repositório clonado | Aprovado |

Todos os comandos foram executados conjuntamente,
apresentando o resultado BUILD SUCCESSFUL.

## Testes funcionais

| Funcionalidade | Resultado |
|---|---|
| Inicialização do aplicativo | Aprovado |
| Estado de carregamento | Aprovado |
| Cadastro de equipamentos | Aprovado |
| Campos opcionais vazios | Aprovado |
| Validação de nome obrigatório | Aprovado |
| Validação de quantidade igual a zero | Aprovado |
| Navegação entre as três telas | Aprovado |
| Listagem de equipamentos | Aprovado |
| Edição de equipamentos | Aprovado |
| Filtro de equipamentos pendentes | Aprovado |
| Filtro de equipamentos na mochila | Aprovado |
| Pesquisa por nome parcial | Aprovado |
| Pesquisa sem resultados | Aprovado |
| Compartilhamento em JSON | Aprovado |
| Persistência após reiniciar o aplicativo | Aprovado |
| Preservação do rascunho após recriação | Aprovado |
| Cancelamento da exclusão | Aprovado |
| Exclusão de equipamentos | Aprovado |

## Análise estática

O relatório de Lint apresentou 0 erros e 17 warnings
antes dos ajustes finais dos testes instrumentados.

Os avisos estavam relacionados à disponibilidade de
versões mais recentes do Gradle e das dependências.

As versões foram mantidas para preservar a
compatibilidade do ambiente testado.

Foram corrigidos os recursos de cores não utilizados
nos temas claro e escuro e a criação repetitiva de
instâncias de Json.

A execução final do lintDebug também foi concluída
com sucesso.

## Correções da entrega parcial

- Interface integralmente em Jetpack Compose.
- Remoção das Activities e dos layouts XML antigos.
- Navigation 3 em uma única Activity.
- Passagem somente dos identificadores entre as telas.
- Distinção entre Equipamento e TipoEquipamento.
- Correção da nomenclatura JVM no README.
- Correção dos warnings identificados no código.
- Serialização de equipamentos com kotlinx.serialization.

## Ajustes nos testes instrumentados

Foi adicionada a dependência Espresso 3.7.0 para
corrigir a incompatibilidade identificada durante
a execução dos testes no Android 16.

Também foram realizados ajustes na sincronização
dos testes e na identificação dos componentes
por meio de testTag e ações semânticas do Compose.

Os testes instrumentados de interface e persistência
foram executados com sucesso.

## Segurança

O aplicativo utiliza armazenamento local com Room
e não necessita de contas, senhas, chaves de API
ou servidores externos.

Foram realizadas as seguintes verificações:

- Configuração do .gitignore.
- Busca por possíveis credenciais no código-fonte.
- Busca por arquivos sensíveis no histórico Git.
- Busca por possíveis credenciais no histórico Git.
- Busca por instruções de log no código-fonte.

Nenhuma credencial foi identificada nas buscas realizadas.

A conferência do Logcat foi realizada durante as
operações do aplicativo. Não foram identificados
dados sensíveis nos logs observados.

## Reprodução dos testes

Execute os comandos abaixo a partir da raiz do projeto,
com o JDK e o Android SDK configurados:

```powershell
.\gradlew.bat assembleDebug testDebugUnitTest lintDebug
.\gradlew.bat connectedDebugAndroidTest
```

Os testes instrumentados exigem um emulador ou
dispositivo Android conectado.

O relatório do Lint está disponível em:

`app/build/reports/lint-results-debug.html`

O relatório dos testes instrumentados está disponível em:

`app/build/reports/androidTests/connected/debug/index.html`

## Conclusão

Os cenários de falhas assíncronas foram verificados
por meio dos testes unitários dos ViewModels, incluindo
erro de leitura, recuperação, erro de escrita,
preservação do rascunho e cancelamento de operações.

Todos os testes automatizados foram executados
com sucesso no ambiente de desenvolvimento.
