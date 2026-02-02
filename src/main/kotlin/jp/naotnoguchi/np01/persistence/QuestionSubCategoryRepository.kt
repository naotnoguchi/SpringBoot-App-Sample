package jp.naotnoguchi.np01.persistence

import jp.naotnoguchi.np01.model.QuestionSubCategory
import org.springframework.data.jpa.repository.JpaRepository

interface QuestionSubCategoryRepository : JpaRepository<QuestionSubCategory, Long>
