package jp.naotnoguchi.np01.model

import jakarta.persistence.*

@Entity
@Table(name = "skill_categories")
data class SkillCategory(
    var categoryName: String,

    var sortNumber: Int,

    @OneToMany(mappedBy = "category", fetch = FetchType.LAZY, cascade = [CascadeType.ALL])
    var subCategories: MutableList<SkillSubCategory> = mutableListOf()
) : BaseEntity() {
    constructor() : this("", 0)
}