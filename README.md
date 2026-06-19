How to Run
- E DE LA LAB 6 !!!!!!!!
- Deschide RabbitMQ pe localhost:5672 (interfața de administrare pe http://localhost:15672)

- Creează exchange beerapp.direct (Type: direct)

- Creează coada gateway.queue

- Creează coada beer.create.queue

- Creează coada beer.read.queue

- Creează coada beer.update.queue

- Creează coada beer.delete.queue

- Creează coada cli.response.queue

- Adaugă binding în exchange beerapp.direct: gateway.queue cu routing key beerapp.routingkey1

- Adaugă binding în exchange beerapp.direct: cli.response.queue cu routing key beerapp.routingkey

- Deschide în IntelliJ proiectul Kotlin:

    - Porniești din ApiGatewayApp.kt pe verde fun main

    - Porniești din CreateApp.kt pe verde fun main

    - Porniești din ReadApp.kt pe verde fun main

    - Porniești din UpdateApp.kt pe verde fun main

    - Porniești din DeleteApp.kt pe verde fun main

- Deschide în PyCharm clientul Python – pornești din beer_app_cli.py