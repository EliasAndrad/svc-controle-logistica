package br.com.logistica.application.port

import br.com.logistica.domain.model.Cliente

interface ClienteRepositoryPort {

        fun buscarPorCpf(cpf: String): Cliente?

        fun salvarCliente(cliente: Cliente): Cliente
}