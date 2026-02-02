package jp.naotnoguchi.np01.controller.param

data class AnswerCreateRequest(
    val description: String,
    val imageUrls: List<String>
)
