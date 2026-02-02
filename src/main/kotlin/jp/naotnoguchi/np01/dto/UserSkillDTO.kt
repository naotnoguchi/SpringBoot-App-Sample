package jp.naotnoguchi.np01.dto

data class UserSkillDTO(
    val id: Long,
    val categoryId: Long,
    val categoryName: String,
    val categorySortNumber: Int,
    val subCategoryId: Long,
    val subCategoryName: String,
    val subCategorySortNumber: Int,
    val skillId: Long,
    val skillName: String,
    val skillSortNumber: Int,
    val comment: String
)
