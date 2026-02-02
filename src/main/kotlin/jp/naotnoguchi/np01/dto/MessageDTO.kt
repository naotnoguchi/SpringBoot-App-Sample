package jp.naotnoguchi.np01.dto

import java.time.LocalDateTime

data class MessageDTO(
    val id: Long,
    val sender: UserDTO,
    val receiver: UserDTO,
    val content: String,
    val createdDate: LocalDateTime
)
