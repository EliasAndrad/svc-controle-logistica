package br.com.logistica.adapters.input.controllers

import br.com.logistica.adapters.input.dtos.ClienteDtoRequest
import br.com.logistica.adapters.input.dtos.ClienteDtoResponse
import br.com.logistica.application.port.ClientePort
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping
class ClienteController (private val clientePort: ClientePort){

    @PostMapping("/clientes")
    fun cadastraClientes(@Valid @RequestBody dadosCliente: ClienteDtoRequest): ResponseEntity<Any> {


        //val clienteCore = clientePort.cadastroCliente(dadosCliente)

        return try {
            val clienteCore = clientePort.cadastroCliente(dadosCliente)

            val resposta = ClienteDtoResponse(
                mensagem = "Cliente cadastrado com sucesso"
            )
            ResponseEntity.status(HttpStatus.CREATED).body(resposta)
        }catch(e: IllegalArgumentException){
            ResponseEntity.status(HttpStatus.CONFLICT).body("erro" to e.message)
        }

    }

    @GetMapping("/busca-cliente")
    fun buscaCliente(@RequestParam documento: String ): ResponseEntity<Any>{

        return try {

            val consultaCliente = clientePort.consultaCliente(documento)

            ResponseEntity.ok(consultaCliente)

        }catch (e: IllegalArgumentException){
            ResponseEntity.status(HttpStatus.NOT_FOUND).body("error" to e.message)
        }
    }


}