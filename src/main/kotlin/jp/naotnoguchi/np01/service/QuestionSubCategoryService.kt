package jp.naotnoguchi.np01.service

import jp.naotnoguchi.np01.exception.QuestionCategoryNotFoundException
import jp.naotnoguchi.np01.model.QuestionSubCategory
import jp.naotnoguchi.np01.persistence.QuestionSubCategoryRepository
import org.springframework.stereotype.Service

@Service
class QuestionSubCategoryService(
    private val questionSubCategoryRepository: QuestionSubCategoryRepository
) {
    fun getQuestionSubCategory(subCategoryId: Long): QuestionSubCategory =
        questionSubCategoryRepository.findById(subCategoryId).orElseThrow {
            QuestionCategoryNotFoundException("指定された質問カテゴリが存在しません。questionSubCategoryId=$subCategoryId")
        }
}
