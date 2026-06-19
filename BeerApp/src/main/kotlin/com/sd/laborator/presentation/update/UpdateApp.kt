package com.sd.laborator.presentation.update

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication(scanBasePackages = ["com.sd.laborator"])
open class UpdateApp

fun main(args: Array<String>) {
    runApplication<UpdateApp>(*args)
}