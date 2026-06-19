package com.sd.laborator.presentation.delete

import com.sd.laborator.business.interfaces.IBeerService
import com.sd.laborator.models.Beer
import org.springframework.amqp.core.AmqpTemplate
import org.springframework.amqp.rabbit.annotation.RabbitListener
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Component


@Component
class DeleteController {
    @Autowired private lateinit var _beerService: IBeerService
    @Autowired private lateinit var amqpTemplate: AmqpTemplate

    @RabbitListener(queues = ["\${beerapp.rabbitmq.delete.queue}"])
    fun handleDelete(msg: String) {
        val (_, parameters) = msg.split('~')
        val name = parameters.split("=")[1]
        _beerService.deleteBeer(name)
        amqpTemplate.convertAndSend("cli.response.queue", "S-a executat stergerea pentru elementul cu numele: $name")
    }
}