package jp.naotnoguchi.np01.persistence

import jp.naotnoguchi.np01.model.QuestionCategory
import org.springframework.data.jpa.repository.JpaRepository

interface QuestionCategoryRepository : JpaRepository<QuestionCategory, Long>
