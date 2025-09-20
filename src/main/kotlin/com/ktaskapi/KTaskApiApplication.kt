package com.ktaskapi

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class KTaskApiApplication

fun main(args: Array<String>) {
    runApplication<KTaskApiApplication>(*args)
}
