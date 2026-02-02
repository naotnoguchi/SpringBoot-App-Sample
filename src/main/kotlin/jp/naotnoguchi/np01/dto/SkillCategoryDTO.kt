package jp.naotnoguchi.np01.dto

data class SkillCategoryDTO(
    val id: Long,
    val categoryName: String,
    val sortNumber: Int,
    val subCategories: List<SkillSubCategoryDTO>
)
