package jp.naotnoguchi.np01.dto

import java.time.LocalDateTime

data class UserDTO(
    val id: Long?,
    val createdDate: LocalDateTime?,
    val lastModifiedDate: LocalDateTime?,
    val username: String?,
    val displayName: String?,
    val job: String?,
    val location: String?,
    val introduction: String?,
    val profileImageUrl: String?,
    val isDeleted: Boolean,
    var likeCount: Int,
    val followCount: Int,
    val followerCount: Int
)
