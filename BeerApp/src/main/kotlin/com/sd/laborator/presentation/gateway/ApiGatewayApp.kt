package com.sd.laborator.presentation.gateway

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication(scanBasePackages = ["com.sd.laborator"]) // <--- Obligatoriu scanBasePackages!
open class ApiGatewayApp

fun main(args: Array<String>) {
    runApplication<ApiGatewayApp>(*args)
}