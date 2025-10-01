package br.com.logistica.adapters.output.persistence.impl

import br.com.logistica.adapters.output.persistence.entity.ClienteEntity
import br.com.logistica.adapters.output.persistence.repository.ClienteRepositoryJpa
import br.com.logistica.application.port.ClienteRepositoryPort
import br.com.logistica.domain.model.Cliente
import org.modelmapper.ModelMapper
import org.springframework.stereotype.Component

@Component
class ClienteRepositoryImpl(
    private val clienteRepository: ClienteRepositoryJpa,
    private val modelMapper: ModelMapper
) : ClienteRepositoryPort {

    override fun buscarPorCpf(cpf: String): Cliente? {
        return clienteRepository.findByDocumento(cpf)
            ?.let { entity ->
                modelMapper.map(entity, Cliente::class.java)
            }
    }

    override fun salvarCliente(cliente: Cliente): Cliente {
        val entity = modelMapper.map(
            cliente, ClienteEntity::class.java
        )

        val salvar = clienteRepository.save(entity)
        val retorno = modelMapper.map(salvar, Cliente::class.java)

        return retorno
    }


}