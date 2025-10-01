package br.com.logistica.domain.service

import br.com.logistica.adapters.input.dtos.ClienteDtoRequest
import br.com.logistica.domain.model.Cliente
import org.springframework.stereotype.Service
import java.time.LocalDate


@Service
class ClienteService() {

    fun validaDadosCliente(clienteExistente: Cliente, dadosCliente: ClienteDtoRequest){

        if (clienteExistente.documento == dadosCliente.documento)
            throw IllegalArgumentException ("Cliente ja cadastrado ")
    }


    fun cadastraCliente(dadosCliente: ClienteDtoRequest): Cliente{
        return Cliente(
            nome = dadosCliente.nome,
            endereco = dadosCliente.endereco,
            documento = dadosCliente.documento,
            email = dadosCliente.email,
            telefone = dadosCliente.telefone,
            dataCadastro = LocalDate.now()

        )
    }
}