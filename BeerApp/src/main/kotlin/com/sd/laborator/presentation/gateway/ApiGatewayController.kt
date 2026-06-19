package com.sd.laborator.presentation.gateway

import org.springframework.amqp.core.AmqpTemplate
import org.springframework.amqp.rabbit.annotation.RabbitListener
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Component

@Component
class ApiGatewayController {

    @Autowired
    private lateinit var amqpTemplate: AmqpTemplate

    @RabbitListener(queues = ["\${beerapp.rabbitmq.gateway.queue}"])
    fun routeMessage(msg: String) {
        val operation = msg.split('~')[0]

        // Rutarea inteligentă în funcție de operație către cozile dedicate
        val targetQueue = when (operation) {
            "createBeerTable", "addBeer" -> "beer.create.queue"
            "getBeers", "getBeerByName", "getBeerByPrice" -> "beer.read.queue"
            "updateBeer" -> "beer.update.queue"
            "deleteBeer" -> "beer.delete.queue"
            else -> null
        }

        if (targetQueue != null) {
            println("Gateway: Redirectionez [$operation] catre coada $targetQueue")
            amqpTemplate.convertAndSend(targetQueue, msg)
        } else {
            amqpTemplate.convertAndSend("cli.response.queue", "Eroare: Operatie invalida in Gateway.")
        }
    }
}