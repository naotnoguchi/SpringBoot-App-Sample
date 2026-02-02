package jp.naotnoguchi.np01.persistence

import jp.naotnoguchi.np01.model.SkillCategory
import org.springframework.data.jpa.repository.JpaRepository

interface SkillCategoryRepository : JpaRepository<SkillCategory, Long>
