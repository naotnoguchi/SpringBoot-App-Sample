package jp.naotnoguchi.np01.model

import jakarta.persistence.*

@Entity
@Table(name = "skills")
data class Skill(
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sub_category_id")
    var subCategory: SkillSubCategory,

    var skillName: String,

    var sortNumber: Int,

    @OneToMany(mappedBy = "skill", fetch = FetchType.LAZY, cascade = [CascadeType.ALL])
    var userSkills: MutableList<UserSkill> = mutableListOf()
) : BaseEntity() {
    constructor() : this(SkillSubCategory(), "", 0)
}