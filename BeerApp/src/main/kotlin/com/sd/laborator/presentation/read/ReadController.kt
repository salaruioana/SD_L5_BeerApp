package com.sd.laborator.presentation.read

import com.sd.laborator.business.interfaces.IBeerService
import com.sd.laborator.models.Beer
import org.springframework.amqp.core.AmqpTemplate
import org.springframework.amqp.rabbit.annotation.RabbitListener
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Component

@Component
class ReadController {
    @Autowired private lateinit var _beerService: IBeerService
    @Autowired private lateinit var amqpTemplate: AmqpTemplate

    @RabbitListener(queues = ["\${beerapp.rabbitmq.read.queue}"])
    fun handleRead(msg: String) {
        val (operation, parameters) = msg.split('~')
        val response = when(operation) {
            "getBeers" -> _beerService.getBeers()
            "getBeerByName" -> {
                val name = parameters.split("=")[1]
                _beerService.getBeerByName(name) ?: "Nu s-a gasit berea."
            }
            "getBeerByPrice" -> {
                val price = parameters.split("=")[1].toFloat()
                _beerService.getBeerByPrice(price)
            }
            else -> "Operatie de citire necunoscuta."
        }
        amqpTemplate.convertAndSend("cli.response.queue", response)
    }
}