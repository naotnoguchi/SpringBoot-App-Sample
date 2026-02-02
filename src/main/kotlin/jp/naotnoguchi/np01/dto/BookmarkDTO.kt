package jp.naotnoguchi.np01.dto

import java.time.LocalDateTime

data class BookmarkDTO(
    val id: Long,
    val createdDate: LocalDateTime,
    val lastModifiedDate: LocalDateTime,
    val question: QuestionDTO
)
