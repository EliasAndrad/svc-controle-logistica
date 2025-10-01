package br.com.logistica.domain.model

import java.time.LocalDate
import java.util.UUID

data class Pedido (
    val id: UUID,
    val destino: String,
    val pesoTotal: Int,
    val volumeTotal: Int,
    val status: String,
    val dataCriacao: LocalDate,
    val dataEntregaPrevista: LocalDate,
    val dataEntregaEfetiva: LocalDate
)