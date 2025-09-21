package io.tygia.dnse

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class DnseMcpApiApplication

fun main(args: Array<String>) {
    runApplication<DnseMcpApiApplication>(*args)
}
