package jp.naotnoguchi.np01.component

import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Component
import org.springframework.web.servlet.HandlerInterceptor
import java.lang.Exception

@Component
class LoggingInterceptor : HandlerInterceptor {
    private val logger = LoggerFactory.getLogger(LoggingInterceptor::class.java)
    override fun preHandle(request: HttpServletRequest, response: HttpServletResponse, handler: Any): Boolean {
        logger.info("Incoming request: method=${request.method}, uri=${request.requestURI}, headers=${getHeaders(request)}")
        return true
    }

    override fun afterCompletion(request: HttpServletRequest, response: HttpServletResponse, handler: Any, ex: Exception?) {
        logger.info("Outgoing response: status=${response.status}, headers=${getHeaders(response)}")
    }

    private fun getHeaders(request: HttpServletRequest): Map<String, String> {
        return request.headerNames.asSequence().associateWith { request.getHeader(it) }
    }

    private fun getHeaders(response: HttpServletResponse): Map<String, String> {
        return response.headerNames.associateWith { response.getHeader(it) }
    }
}
