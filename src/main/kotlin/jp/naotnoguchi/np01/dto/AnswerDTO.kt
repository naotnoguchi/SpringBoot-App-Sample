package jp.naotnoguchi.np01.dto

import java.time.LocalDateTime

data class AnswerDTO(
    val id: Long?,
    val description: String?,
    val imageUrls: List<String>,
    val createdDate: LocalDateTime?,
    val user: UserDTO?,
    val likeCount: Long,
    var liked: Boolean
)
