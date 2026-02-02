package jp.naotnoguchi.np01.service

import jp.naotnoguchi.np01.exception.CustomException
import org.springframework.http.HttpEntity
import org.springframework.http.HttpHeaders
import org.springframework.http.HttpMethod
import org.springframework.http.MediaType
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.stereotype.Service
import org.springframework.web.client.HttpClientErrorException
import org.springframework.web.client.HttpServerErrorException
import org.springframework.web.client.RestTemplate
import org.springframework.web.client.exchange

@Service
class AuthService(
    private val restTemplate: RestTemplate
) {
    val domain = "np01-dev.jp.auth0.com"

    fun getAuthId(): String = SecurityContextHolder.getContext().authentication.name

    fun getManagementApiToken(): String {
        val url = "https://$domain/oauth/token"
        val headers = HttpHeaders().apply {
            contentType = MediaType.APPLICATION_JSON
        }
        val requestBody = mapOf(
            "client_id" to "j4QtEF0CgCTK1q0HpnQ8XGYP3cyifRwu",
            "client_secret" to "5fd3FnqU9AjoywBxCmYCepf2V1jHrKMpYgsUjAR1lnnWB_YuIcUkIEm9icIQFD0N",
            "audience" to "https://np01-dev.jp.auth0.com/api/v2/",
            "grant_type" to "client_credentials"
        )
        val entity = HttpEntity(requestBody, headers)
        val response = restTemplate.exchange<Map<String, Any>>(url, HttpMethod.POST, entity)

        return response.body?.get("access_token") as String
    }

    fun deleteUser(userId: String) {
        val managementApiToken = getManagementApiToken()
        val url = "https://$domain/api/v2/users/$userId"
        val headers = HttpHeaders().apply {
            set("Authorization", "Bearer $managementApiToken")
        }
        val entity = HttpEntity<String>(headers)
        try {
            restTemplate.exchange(url, HttpMethod.DELETE, entity, String::class.java)
        } catch (e: HttpClientErrorException) {
            // 4xx クライアントエラー
            throw CustomException("Client error during API call: ${e.message}", e)
        } catch (e: HttpServerErrorException) {
            // 5xx サーバーエラー
            throw CustomException("Server error during API call: ${e.message}", e)
        } catch (e: Exception) {
            // その他のエラー
            throw CustomException("Unexpected error during API call: ${e.message}", e)
        }
    }
}
