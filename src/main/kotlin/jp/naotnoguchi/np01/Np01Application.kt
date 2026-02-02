package jp.naotnoguchi.np01

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.data.jpa.repository.config.EnableJpaAuditing

@SpringBootApplication
@EnableJpaAuditing
class Np01Application

fun main(args: Array<String>) {
    runApplication<Np01Application>(*args)
}
