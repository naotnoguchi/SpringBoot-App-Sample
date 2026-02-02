package jp.naotnoguchi.np01.persistence

import jakarta.persistence.criteria.Predicate
import jp.naotnoguchi.np01.enums.QuestionStatus
import jp.naotnoguchi.np01.model.Question
import jp.naotnoguchi.np01.model.QuestionCategory
import jp.naotnoguchi.np01.model.QuestionSubCategory
import org.springframework.data.jpa.domain.Specification

object QuestionSpecification {
    fun filter(categoryId: Long?, subCategoryId: Long?, status: QuestionStatus?): Specification<Question> {
        return Specification { root, _, criteriaBuilder ->
            val predicates = mutableListOf<Predicate>()

            categoryId?.let {
                predicates.add(criteriaBuilder.equal(root.get<QuestionCategory>("category").get<Long>("id"), it))
            }

            subCategoryId?.let {
                predicates.add(criteriaBuilder.equal(root.get<QuestionSubCategory>("subCategory").get<Long>("id"), it))
            }

            status?.let {
                predicates.add(criteriaBuilder.equal(root.get<QuestionStatus>("status"), it))
            }

            predicates.add(criteriaBuilder.equal(root.get<Boolean>("isVisible"), true))

            criteriaBuilder.and(*predicates.toTypedArray())
        }
    }
}
