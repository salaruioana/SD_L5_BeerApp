package com.sd.laborator.presentation.create

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication(scanBasePackages = ["com.sd.laborator"])
open class CreateApp

fun main(args: Array<String>) {
    runApplication<CreateApp>(*args)
}