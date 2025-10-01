package br.com.logistica.adapters.output.persistence.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import java.time.LocalDate
import java.util.UUID

@Entity(name = "pedidos")
class PedidoEntity (){

    @Id
    @GeneratedValue (strategy = GenerationType.UUID)
    @Column(name = "id")
    val id: UUID? = null

    @Column(name = "cliente_id")
    val clienteID: UUID? = null

    @Column(name = "origem_id")
    val origemId: UUID? = null

    @Column(name = "destino")
    val destino: UUID? = null

    @Column(name = "peso_total")
    val pesoTotal: Int? = null

    @Column(name = "volume_total")
    val volumeTotal: Int? = null

    @Column(name = "status")
    val status: String? = null

    @Column(name = "data_criacao")
    val dataCriacao: LocalDate? = null

    @Column(name = "data_entrega_prevista")
    val dataEntregaPrevista: LocalDate? = null

    @Column(name = "data_entrega_efetiva")
    val dataEntregaEfetiva: LocalDate? = null


}