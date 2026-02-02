package jp.naotnoguchi.np01.dto

data class QuestionSearchResultDTO(
    val content: List<QuestionDTO>,
    val totalPages: Int,
    val totalElements: Int,
    val currentPage: Int,
    val pageSize: Int
)
