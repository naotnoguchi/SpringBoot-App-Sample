package jp.naotnoguchi.np01.persistence

import jp.naotnoguchi.np01.model.Skill
import org.springframework.data.jpa.repository.JpaRepository

interface SkillRepository : JpaRepository<Skill, Long>
