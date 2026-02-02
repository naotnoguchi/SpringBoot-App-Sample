package jp.naotnoguchi.np01.dto

import java.time.LocalDateTime

data class MessagePreviewDTO(
    val partnerId: Long,
    val partnerUsername: String,
    val partnerDisplayName: String,
    val partnerProfileImageUrl: String?,
    val lastMessageContent: String,
    val lastMessageTime: LocalDateTime
)
