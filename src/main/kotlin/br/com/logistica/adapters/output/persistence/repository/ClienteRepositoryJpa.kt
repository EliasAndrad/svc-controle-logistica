package br.com.logistica.adapters.output.persistence.repository

import br.com.logistica.adapters.output.persistence.entity.ClienteEntity
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface ClienteRepositoryJpa: JpaRepository<ClienteEntity, UUID> {

    fun findByDocumento(cpf : String): ClienteEntity?
}