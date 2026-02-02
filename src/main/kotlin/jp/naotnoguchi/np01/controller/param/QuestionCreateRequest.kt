package jp.naotnoguchi.np01.controller.param

data class QuestionCreateRequest(
    val title: String,
    val description: String,
    val imageUrls: List<String>,
    val categoryId: Long,
    val subCategoryId: Long,
    val hashtags: List<String>
)
