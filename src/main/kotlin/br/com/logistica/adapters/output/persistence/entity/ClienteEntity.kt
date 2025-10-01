package br.com.logistica.adapters.output.persistence.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import org.springframework.context.annotation.Primary
import java.time.LocalDate
import java.util.Date
import java.util.UUID

@Entity(name = "clientes")
class ClienteEntity() {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    var id :UUID? = null

    @Column(name = "nome")
    var nome: String? = null

    @Column(name = "endereco")
    var endereco: String? = null

    @Column(name = "telefone")
    var telefone: String? = null

    @Column(name = "email")
    var email : String? = null

    @Column(name = "data_cadastro")
    var dataCadastro: LocalDate? = null

    @Column(name = "documento")
    var documento : String? = null
}