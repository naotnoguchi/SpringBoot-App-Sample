package jp.naotnoguchi.np01.model

import jakarta.persistence.Entity
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table

@Entity
@Table(name = "user_skills")
data class UserSkill(

    @ManyToOne
    @JoinColumn(name = "user_id")
    var user: User,

    @ManyToOne
    @JoinColumn(name = "skill_id")
    var skill: Skill,

    var comment: String

) : BaseEntity() {

    constructor() : this(User(), Skill(), "")
}
