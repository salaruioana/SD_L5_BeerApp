package com.sd.laborator.presentation.read

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication(scanBasePackages = ["com.sd.laborator"])
open class ReadApp

fun main(args: Array<String>) {
    runApplication<ReadApp>(*args)
}