package com.swimgear.app.model

import kotlinx.serialization.Serializable

/** Classificacao fechada; nao representa um item fisico nem tem identidade propria. */
@Serializable
enum class TipoEquipamento(val titulo: String) {
    OCULOS("Óculos"), TOUCA("Touca"), NADADEIRA("Nadadeira"), PRANCHA("Prancha"),
    SNORKEL("Snorkel"), PULL_BUOY("Pull buoy"), PALMAR("Palmar"), OUTROS("Outros");

    companion object {
        fun fromStorage(value: String): TipoEquipamento = entries.find { it.name == value } ?: OUTROS
    }
}

/** Modelo de domínio imutável; os campos opcionais realmente podem ser nulos. */
@Serializable
data class Equipamento(
    val id: String,
    val nome: String,
    val marca: String? = null,
    val descricao: String? = null,
    val tipo: TipoEquipamento = TipoEquipamento.OUTROS,
    val quantidade: Int = 1,
    val prontoParaTreino: Boolean = false,
)
