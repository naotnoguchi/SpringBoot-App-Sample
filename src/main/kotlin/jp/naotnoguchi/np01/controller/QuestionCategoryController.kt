package jp.naotnoguchi.np01.controller

import jp.naotnoguchi.np01.dto.EntityDTOConverter
import jp.naotnoguchi.np01.dto.QuestionCategoryWithSubCategoryDTO
import jp.naotnoguchi.np01.service.QuestionCategoryService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/question-categories")
class QuestionCategoryController(
    private val questionCategoryService: QuestionCategoryService
) {
    private val converter = EntityDTOConverter()

    @GetMapping
    fun index(): ResponseEntity<List<QuestionCategoryWithSubCategoryDTO>> =
        ResponseEntity.ok(questionCategoryService.fetchQuestionCategories().map { converter.convertQuestionCategoryWithSubCategoryDTO(it) })
}
