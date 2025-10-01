package br.com.logistica.application.port
import br.com.logistica.adapters.input.dtos.ClienteDtoRequest
import br.com.logistica.domain.model.Cliente

interface ClientePort {

    fun cadastroCliente(dadosCliente: ClienteDtoRequest): Cliente?

    fun consultaCliente(cpf: String): Cliente?


}

