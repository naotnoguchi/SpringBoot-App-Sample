package jp.naotnoguchi.np01.dto

data class QuestionCategoryWithSubCategoryDTO(
    val id: Long?,
    val categoryName: String,
    val sortNumber: Int,
    val subCategories: List<QuestionSubCategoryDTO>
)
