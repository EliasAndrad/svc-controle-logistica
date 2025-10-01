package br.com.logistica.domain.model


import java.time.LocalDate

data class Cliente(

    var nome: String? = null,

    var endereco: String? = null,

    var telefone: String? = null,

    var email : String? = null,

    var dataCadastro: LocalDate? = null,

    var documento: String? = null
)
