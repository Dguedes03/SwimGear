package com.swimgear.app

import com.swimgear.app.model.Equipamento
import com.swimgear.app.model.TipoEquipamento
import kotlinx.serialization.encodeToString
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class SerializacaoEquipamentoTest {
    @Test fun `equipamento preserva identidade tipo e opcionais em JSON`() {
        val original = Equipamento("sn-1", "Snorkel frontal", tipo = TipoEquipamento.SNORKEL)
        val json = Json.encodeToString(original)
        val restaurado = Json.decodeFromString<Equipamento>(json)
        assertEquals(original, restaurado)
        assertNull(restaurado.marca)
        assertNull(restaurado.descricao)
    }
}
