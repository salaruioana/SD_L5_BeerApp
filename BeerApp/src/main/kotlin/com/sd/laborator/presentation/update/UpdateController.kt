package com.sd.laborator.presentation.update

import com.sd.laborator.business.interfaces.IBeerService
import com.sd.laborator.models.Beer
import org.springframework.amqp.core.AmqpTemplate
import org.springframework.amqp.rabbit.annotation.RabbitListener
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Component

@Component
class UpdateController {
    @Autowired private lateinit var _beerService: IBeerService
    @Autowired private lateinit var amqpTemplate: AmqpTemplate

    @RabbitListener(queues = ["\${beerapp.rabbitmq.update.queue}"])
    fun handleUpdate(msg: String) {
        val (_, parameters) = msg.split('~')
        val params = parameters.split(';')
        val beer = Beer(
            params[0].split('=')[1].toInt(),
            params[1].split('=')[1],
            params[2].split('=')[1].toFloat()
        )
        _beerService.updateBeer(beer)
        amqpTemplate.convertAndSend("cli.response.queue", "Actualizare realizata cu succes pentru ID: ${beer.beerID}")
    }
}