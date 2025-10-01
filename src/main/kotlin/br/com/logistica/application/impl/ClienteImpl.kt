package br.com.logistica.application.impl

import br.com.logistica.adapters.input.dtos.ClienteDtoRequest
import br.com.logistica.application.port.ClientePort
import br.com.logistica.application.port.ClienteRepositoryPort
import br.com.logistica.domain.model.Cliente
import br.com.logistica.domain.service.ClienteService
import org.springframework.stereotype.Component

@Component
class ClienteImpl(
    private val clienteRepositoryPort: ClienteRepositoryPort,
    private val clienteService: ClienteService,
) : ClientePort {

    override fun cadastroCliente(dadosCliente: ClienteDtoRequest): Cliente? {
        val buscaPorCliente = clienteRepositoryPort.buscarPorCpf(dadosCliente.documento)

        return if (buscaPorCliente != null){
            clienteService.validaDadosCliente(buscaPorCliente, dadosCliente)
            null
        }else{
            val novoCliente = clienteService.cadastraCliente(dadosCliente)
            clienteRepositoryPort.salvarCliente(novoCliente)

            novoCliente
        }
    }

    override fun consultaCliente(cpf: String): Cliente? {

        val consultaCpfCliente = clienteRepositoryPort.buscarPorCpf(cpf)

        return consultaCpfCliente ?: throw IllegalArgumentException("Cliente não encontrado!")


    }
}