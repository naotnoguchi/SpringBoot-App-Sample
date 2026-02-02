package jp.naotnoguchi.np01.security

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.http.HttpMethod
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity
import org.springframework.security.config.web.server.ServerHttpSecurity.http
import org.springframework.security.web.SecurityFilterChain
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter

@Configuration
@EnableWebSecurity
class SecurityConfig(
    private val firebaseTokenFilter: FirebaseTokenFilter
) {

    @Bean
    fun filterChain(http: HttpSecurity): SecurityFilterChain {
        http.csrf {
            it.disable()
        }
            .authorizeHttpRequests {
                // it.requestMatchers(HttpMethod.GET, "/users/me").authenticated()
                it.requestMatchers(HttpMethod.POST).authenticated()
                it.requestMatchers(HttpMethod.PUT).authenticated()
                it.requestMatchers(HttpMethod.PATCH).authenticated()
                it.requestMatchers(HttpMethod.DELETE).authenticated()
                it.anyRequest().permitAll()
            }
            .addFilterBefore(firebaseTokenFilter, UsernamePasswordAuthenticationFilter::class.java)
        // http {
        //    //.csrf {
        //    //    disable()
        //    //}
        //    authorizeHttpRequests {
        //        authorize("/public/**", permitAll)
        //        authorize(anyRequest, authenticated)
        //    }
        //    // 追加設定があればここに
        // }
        return http.build()
    }

    // @Value("\${auth0.audience}")
    // private val audience: String = String()

    // @Value("\${spring.security.oauth2.resourceserver.jwt.issuer-uri}")
    // private val issuer: String = String()

    // @Bean
    // fun jwtDecoder(): JwtDecoder {
    //    println("jwtDecoder")
    //    val jwtDecoder = JwtDecoders.fromOidcIssuerLocation(issuer) as NimbusJwtDecoder
    //    val audienceValidator: OAuth2TokenValidator<Jwt> = AudienceValidator(audience)
    //    val withIssuer: OAuth2TokenValidator<Jwt> = JwtValidators.createDefaultWithIssuer(issuer)
    //    val withAudience: OAuth2TokenValidator<Jwt> = DelegatingOAuth2TokenValidator(withIssuer, audienceValidator)
    //    jwtDecoder.setJwtValidator(withAudience)
    //    return jwtDecoder
    // }

    // @Bean
    // @Throws(Exception::class)
    // fun securityFilterChain(http: HttpSecurity): SecurityFilterChain {
    //    http
    //        .authorizeHttpRequests {
    //            it.requestMatchers(HttpMethod.GET, "/users/me").authenticated()
    //            it.requestMatchers(HttpMethod.POST).authenticated()
    //            it.requestMatchers(HttpMethod.PUT).authenticated()
    //            it.requestMatchers(HttpMethod.PATCH).authenticated()
    //            it.requestMatchers(HttpMethod.DELETE).authenticated()
    //            it.anyRequest().permitAll()
    //    }
    //    http.oauth2ResourceServer {
    //        it.jwt {  }
    //    }
    //    return http.build()
    // }
}
