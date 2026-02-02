package jp.naotnoguchi.np01.dto

import jp.naotnoguchi.np01.enums.QuestionStatus
import java.time.LocalDateTime

data class QuestionDTO(
    val id: Long?,
    val createdDate: LocalDateTime?,
    val lastModifiedDate: LocalDateTime?,
    val title: String?,
    val description: String?,
    val imageUrls: List<String>,
    val user: UserDTO?,
    val category: QuestionCategoryDTO,
    val subCategory: QuestionSubCategoryDTO,
    val hashtags: List<HashtagDTO>,
    val status: QuestionStatus,
    val isVisible: Boolean,
    val answerCount: Long,
    val bookmarkCount: Long,
    var bookmarked: Boolean
)
