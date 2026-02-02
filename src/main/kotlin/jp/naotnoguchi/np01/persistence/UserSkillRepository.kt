package jp.naotnoguchi.np01.persistence

import jp.naotnoguchi.np01.model.UserSkill
import org.springframework.data.jpa.repository.EntityGraph
import org.springframework.data.jpa.repository.JpaRepository

interface UserSkillRepository : JpaRepository<UserSkill, Long> {

    @EntityGraph(attributePaths = ["skill", "skill.subCategory", "skill.subCategory.category"])
    fun findByUserId(userId: Long): List<UserSkill>
}
