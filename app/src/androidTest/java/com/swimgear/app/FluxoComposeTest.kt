package com.swimgear.app

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import androidx.compose.ui.semantics.SemanticsActions

@RunWith(AndroidJUnit4::class)
class FluxoComposeTest {

    @get:Rule
    val compose = createAndroidComposeRule<MainActivity>()

    private fun aguardarTexto(texto: String) {
        compose.waitUntil(timeoutMillis = 15_000) {
            compose.onAllNodesWithText(texto)
                .fetchSemanticsNodes()
                .isNotEmpty()
        }
    }

    private fun aguardarDescricao(descricao: String) {
        compose.waitUntil(timeoutMillis = 15_000) {
            compose.onAllNodesWithContentDescription(descricao)
                .fetchSemanticsNodes()
                .isNotEmpty()
        }
    }

    @Test
    fun cadastrarRecriarAbrirMarcarEditarEExcluir() {

        val nome = "Touca teste ${System.nanoTime()}"

        // Aguarda a tela inicial.
        compose.waitUntil(timeoutMillis = 15_000) {
            compose.onAllNodesWithTag("btnAdicionarEquipamento")
                .fetchSemanticsNodes()
                .isNotEmpty()
        }

        compose.onNodeWithTag("btnAdicionarEquipamento")
            .assertIsDisplayed()
            .performClick()

        // Valida os campos obrigatórios.
        aguardarTexto("Salvar equipamento")

        compose.onNodeWithText("Salvar equipamento")
            .performScrollTo()
            .performClick()

        aguardarTexto("Informe um nome com pelo menos 2 caracteres.")

        compose.onNodeWithText(
            "Informe um nome com pelo menos 2 caracteres."
        ).assertExists()

        // Preenche o formulário.
        compose.onNodeWithText("Nome do equipamento *")
            .performScrollTo()
            .performTextInput(nome)

        // Verifica a preservação do rascunho.
        compose.activityRule.scenario.recreate()

        aguardarTexto(nome)
        compose.onNodeWithText(nome).assertExists()

        // Salva o equipamento.
        compose.onNodeWithText("Salvar equipamento")
            .performScrollTo()
            .performClick()

        aguardarTexto("Buscar equipamento ou marca")

        compose.onNodeWithText("Buscar equipamento ou marca")
            .performTextInput(nome)

        // Abre os detalhes do equipamento cadastrado.
        val cardEquipamento = hasText(nome) and
                hasClickAction() and
                !hasSetTextAction()

        compose.waitUntil(timeoutMillis = 15_000) {
            compose.onAllNodes(cardEquipamento)
                .fetchSemanticsNodes()
                .size == 1
        }

        compose.onNode(cardEquipamento)
            .assertIsDisplayed()
            .performClick()

        // Marca como pronto para o treino.
        aguardarDescricao("Pronto para o treino")

        compose.onNodeWithContentDescription("Pronto para o treino")
            .performScrollTo()
            .performClick()

        compose.waitUntil(timeoutMillis = 15_000) {
            compose.onAllNodes(
                hasContentDescription("Pronto para o treino")
                        and isOn()
            ).fetchSemanticsNodes().isNotEmpty()
        }

        compose.activityRule.scenario.recreate()

        aguardarDescricao("Pronto para o treino")

        compose.onNodeWithContentDescription("Pronto para o treino")
            .assertIsOn()

        // Edita o equipamento.
        aguardarTexto("Editar equipamento")

        compose.onNodeWithText("Editar equipamento")
            .performScrollTo()
            .performClick()

        aguardarTexto("Nome do equipamento *")

        compose.onNodeWithText("Nome do equipamento *")
            .performScrollTo()
            .performTextReplacement("$nome editada")

        compose.onNodeWithText("Salvar equipamento")
            .performScrollTo()
            .performClick()

        aguardarTexto("$nome editada")

        // Exclui o equipamento.
        compose.waitUntil(timeoutMillis = 15_000) {
            compose.onAllNodes(
                hasTestTag("btnExcluirEquipamento") and isEnabled()
            ).fetchSemanticsNodes().size == 1
        }

        compose.onNodeWithTag("btnExcluirEquipamento")
            .performScrollTo()
            .assertIsEnabled()
            .performSemanticsAction(SemanticsActions.OnClick)

        // Aguarda a janela de confirmação.
        compose.waitUntil(timeoutMillis = 15_000) {
            compose.onAllNodesWithTag("btnConfirmarExclusao")
                .fetchSemanticsNodes()
                .size == 1
        }

        compose.onNodeWithTag("btnConfirmarExclusao")
            .assertIsDisplayed()
            .performSemanticsAction(SemanticsActions.OnClick)

        // Confirma a atualização da lista.
        aguardarTexto("Nenhum item por aqui")

        compose.onNodeWithText("Nenhum item por aqui")
            .assertExists()
    }
}