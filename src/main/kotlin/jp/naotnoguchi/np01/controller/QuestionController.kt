package jp.naotnoguchi.np01.controller

import jakarta.validation.constraints.NotNull
import jp.naotnoguchi.np01.controller.param.AnswerCreateRequest
import jp.naotnoguchi.np01.controller.param.QuestionCreateRequest
import jp.naotnoguchi.np01.controller.param.QuestionStatusParams
import jp.naotnoguchi.np01.controller.param.QuestionVisibleRequest
import jp.naotnoguchi.np01.dto.AnswerDTO
import jp.naotnoguchi.np01.dto.EntityDTOConverter
import jp.naotnoguchi.np01.dto.QuestionDTO
import jp.naotnoguchi.np01.dto.QuestionSearchResultDTO
import jp.naotnoguchi.np01.enums.QuestionStatus
import jp.naotnoguchi.np01.model.User
import jp.naotnoguchi.np01.service.*
import org.slf4j.LoggerFactory
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestHeader
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.servlet.support.ServletUriComponentsBuilder

@RestController
@RequestMapping("/questions")
class QuestionController(
    private val userService: UserService,
    private val questionService: QuestionService,
    private val answerService: AnswerService,
    private val hashtagService: HashtagService,
    private val questionCategoryService: QuestionCategoryService,
    private val questionSubCategoryService: QuestionSubCategoryService,
    private val bookmarkService: BookmarkService,
    private val firebaseAuthService: FirebaseAuthService
) {
    private val logger = LoggerFactory.getLogger(javaClass)
    private val converter = EntityDTOConverter()

    @GetMapping
    fun index(
        @RequestParam categoryId: Long?,
        @RequestParam subCategoryId: Long?,
        @RequestParam status: QuestionStatus?,
        @RequestParam page: Int?,
        @RequestParam size: Int?
    ): ResponseEntity<QuestionSearchResultDTO> {
        val questionSearchResultDTO = questionService.searchQuestions(categoryId, subCategoryId, status, page, size)
        return ResponseEntity.ok(questionSearchResultDTO)
    }

    @GetMapping("/{questionId}")
    fun getQuestion(
        @PathVariable @NotNull
        questionId: Long,
        @RequestHeader(value = "Authorization", required = false) authorizationHeader: String?
    ): ResponseEntity<QuestionDTO> {
        var user: User? = null
        logger.info(" ##### authorizationHeader: {}", authorizationHeader)
        if (authorizationHeader != null) {
            user = userService.getLoginUserEntity()
        }
        val questionDTO = questionService.getQuestionDTOById(questionId, user)
        logger.info("##### user: {} user?.id: {}, questionDTO.user?.id: {}", user, user?.id, questionDTO.user?.id)
        if (user === null && !questionDTO.isVisible) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build()
        }
        return ResponseEntity.ok(questionDTO)
    }

    @PostMapping
    fun createQuestion(@RequestBody params: QuestionCreateRequest): ResponseEntity<QuestionDTO> {
        val category = questionCategoryService.getQuestionCategory(params.categoryId)
        val subCategory = questionSubCategoryService.getQuestionSubCategory((params.subCategoryId))
        val hashtags = hashtagService.findOrCreateHashtags(params.hashtags)
        val user = userService.getLoginUserEntity()
        val newQuestion = questionService.createQuestion(params.title, params.description, params.imageUrls, category, subCategory, user, hashtags)
        val location = ServletUriComponentsBuilder
            .fromCurrentRequest()
            .path("/questions/{id}")
            .buildAndExpand(newQuestion.id)
            .toUri()
        return ResponseEntity.created(location).body(converter.convertQuestionDTO(newQuestion))
    }

    @PatchMapping("/{questionId}")
    fun updateQuestion(
        @PathVariable @NotNull
        questionId: Long,
        @RequestBody params: QuestionCreateRequest
    ): ResponseEntity<QuestionDTO> {
        val targetQuestion = questionService.getQuestionEntityById(questionId)
        val loginUser = userService.getLoginUserEntity()
        if (targetQuestion.user.id != loginUser.id) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build()
        }
        val category = questionCategoryService.getQuestionCategory(params.categoryId)
        val subCategory = questionSubCategoryService.getQuestionSubCategory(params.subCategoryId)
        val hashtags = hashtagService.findOrCreateHashtags(params.hashtags)
        val updatedQuestion = questionService.updateQuestion(targetQuestion, params.title, params.description, params.imageUrls, category, subCategory, hashtags)
        return ResponseEntity.status(HttpStatus.CREATED).body(updatedQuestion)
    }

    @GetMapping("/{questionId}/answers")
    fun getAnswers(
        @PathVariable @NotNull
        questionId: Long,
        @RequestHeader(value = "Authorization", required = false) authorizationHeader: String?
    ): ResponseEntity<List<AnswerDTO>> {
        var user: User? = null
        logger.info(" ##### authorizationHeader: {}", authorizationHeader)
        if (authorizationHeader != null) {
            user = userService.getLoginUserEntity()
        }
        return ResponseEntity.ok(answerService.findAnswerDTOsByQuestionId(questionId, user))
    }

    @PostMapping("/{questionId}/answers")
    fun answer(
        @PathVariable @NotNull
        questionId: Long,
        @RequestBody params: AnswerCreateRequest
    ): ResponseEntity<AnswerDTO> {
        val question = questionService.getQuestionEntityById(questionId)
        val user = userService.getLoginUserEntity()
        val registered = answerService.answer(params.description, params.imageUrls, question, user)
        questionService.updateQuestionStatusToAnswered(questionId)
        val location = ServletUriComponentsBuilder
            .fromCurrentRequest()
            .path("/answer/{id}")
            .buildAndExpand(registered.id)
            .toUri()
        return ResponseEntity.created(location).body(converter.convertAnswerDTO(registered))
    }

    @PostMapping("/{questionId}/bookmarks")
    fun bookmark(
        @PathVariable @NotNull
        questionId: Long
    ): ResponseEntity<Any> {
        val user = userService.getLoginUserEntity()
        val question = questionService.getQuestionEntityById(questionId)
        bookmarkService.bookmark(user, question)
        return ResponseEntity.status(HttpStatus.CREATED).build()
    }

    @DeleteMapping("/{questionId}/bookmarks")
    fun removeBookmark(
        @PathVariable @NotNull
        questionId: Long
    ): ResponseEntity<Any> {
        val user = userService.getLoginUserEntity()
        val question = questionService.getQuestionEntityById(questionId)
        bookmarkService.delete(user, question)
        return ResponseEntity.noContent().build()
    }

    @PatchMapping("/{id}/status")
    fun updateStatus(
        @PathVariable id: Long,
        @RequestBody params: QuestionStatusParams
    ): ResponseEntity<Unit> {
        questionService.updateQuestionStatus(id, params.status)
        return ResponseEntity.ok(Unit)
    }

    @PatchMapping("/{id}/visible")
    fun updateVisible(
        @PathVariable id: Long,
        @RequestBody params: QuestionVisibleRequest
    ): ResponseEntity<Unit> {
        questionService.updateQuestionVisible(id, params.isVisible)
        return ResponseEntity.ok().build()
    }

    @GetMapping("/{questionId}/bookmark-status")
    fun isQuestionBookmark(
        @PathVariable questionId: Long
    ): ResponseEntity<Boolean> {
        val user = userService.getLoginUserEntity()
        val isBookmarked = bookmarkService.isBookmarked(user.id, questionId)
        return ResponseEntity.ok(isBookmarked)
    }
}
