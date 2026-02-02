package jp.naotnoguchi.np01.service

import jp.naotnoguchi.np01.exception.QuestionCategoryNotFoundException
import jp.naotnoguchi.np01.model.QuestionCategory
import jp.naotnoguchi.np01.persistence.QuestionCategoryRepository
import org.springframework.stereotype.Service

@Service
class QuestionCategoryService(
    private val questionCategoryRepository: QuestionCategoryRepository
    // private val questionRepository: QuestionRepository
) {
    fun fetchQuestionCategories(): List<QuestionCategory> =
        questionCategoryRepository.findAll()

    fun getQuestionCategory(categoryId: Long): QuestionCategory =
        questionCategoryRepository.findById(categoryId).orElseThrow {
            QuestionCategoryNotFoundException("指定された質問カテゴリが存在しません。questionCategoryId=$categoryId")
        }
}
