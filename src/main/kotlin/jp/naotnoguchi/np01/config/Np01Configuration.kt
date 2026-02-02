package jp.naotnoguchi.np01.config

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter
import org.springframework.web.client.RestTemplate

@Configuration
class Np01Configuration {

    @Bean
    fun restTemplate(): RestTemplate {
        return RestTemplate().apply {
            messageConverters = listOf(MappingJackson2HttpMessageConverter())
        }
    }
}
