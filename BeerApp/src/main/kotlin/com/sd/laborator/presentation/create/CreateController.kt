package com.sd.laborator.presentation.create

import com.sd.laborator.business.interfaces.IBeerService
import com.sd.laborator.models.Beer
import org.springframework.amqp.core.AmqpTemplate
import org.springframework.amqp.rabbit.annotation.RabbitListener
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Component

@Component
class CreateController {
    @Autowired
    private lateinit var _beerService: IBeerService
    @Autowired
    private lateinit var amqpTemplate: AmqpTemplate

    @RabbitListener(queues = ["\${beerapp.rabbitmq.create.queue}"])
    fun handleCreate(msg: String) {
        val (operation, parameters) = msg.split('~')
        if (operation == "createBeerTable") {
            _beerService.createBeerTable()
            amqpTemplate.convertAndSend("cli.response.queue", "Tabela beers a fost creata cu succes.")
        } else if (operation == "addBeer") {
            val params = parameters.split(';')
            val beer = Beer(-1, params[1].split('=')[1], params[2].split('=')[1].toFloat())
            _beerService.addBeer(beer)
            amqpTemplate.convertAndSend("cli.response.queue", "Cartea/Bere adaugata cu succes.")
        }
    }
}
