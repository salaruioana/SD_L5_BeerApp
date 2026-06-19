package com.sd.laborator.presentation.delete

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication(scanBasePackages = ["com.sd.laborator"])
open class DeleteApp

fun main(args: Array<String>) {
    runApplication<DeleteApp>(*args)
}