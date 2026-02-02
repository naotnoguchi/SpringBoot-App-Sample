package jp.naotnoguchi.np01.model

import jakarta.persistence.*

@Entity
@Table(name = "skill_sub_categories")
data class SkillSubCategory(

    var subCategoryName: String,

    var sortNumber: Int,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    var category: SkillCategory,

    @OneToMany(mappedBy = "subCategory", fetch = FetchType.LAZY, cascade = [CascadeType.ALL])
    var skills: MutableList<Skill> = mutableListOf()

) : BaseEntity() {

    constructor() : this("", 0, SkillCategory())
}