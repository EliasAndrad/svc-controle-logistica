package br.com.logistica.adapters.input.dtos

data class PedidoDtoRequest(
    val destino: String,
    val pesoTotal: String,
    val volumeTotal: String,
    val status: String,
    val dataCriacao: String
)
