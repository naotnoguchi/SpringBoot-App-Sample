package jp.naotnoguchi.np01.dto

data class SkillSubCategoryDTO(
    val id: Long,
    val subCategoryName: String,
    val sortNumber: Int,
    val skills: List<SkillDTO>
)
