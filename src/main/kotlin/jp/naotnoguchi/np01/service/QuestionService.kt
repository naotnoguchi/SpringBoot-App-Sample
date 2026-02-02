package jp.naotnoguchi.np01.service

import jp.naotnoguchi.np01.dto.EntityDTOConverter
import jp.naotnoguchi.np01.dto.QuestionDTO
import jp.naotnoguchi.np01.dto.QuestionSearchResultDTO
import jp.naotnoguchi.np01.enums.QuestionStatus
import jp.naotnoguchi.np01.exception.QuestionNotFoundException
import jp.naotnoguchi.np01.model.*
import jp.naotnoguchi.np01.persistence.BookmarkRepository
import jp.naotnoguchi.np01.persistence.QuestionRepository
import jp.naotnoguchi.np01.persistence.QuestionSpecification
import org.slf4j.LoggerFactory
import org.springframework.data.domain.PageRequest
import org.springframework.data.domain.Sort
import org.springframework.stereotype.Service

@Service
class QuestionService(
    private val questionRepository: QuestionRepository,
    private val bookmarkRepository: BookmarkRepository
) {
    private val logger = LoggerFactory.getLogger(javaClass)
    private val converter = EntityDTOConverter()

    fun searchQuestions(categoryId: Long?, subCategoryId: Long?, status: QuestionStatus?, page: Int?, size: Int?): QuestionSearchResultDTO {
        val pageable = PageRequest.of(page?.minus(1) ?: 0, size ?: 10, Sort.by(Sort.Direction.DESC, "createdDate"))
        val questionPage = questionRepository.findAll(QuestionSpecification.filter(categoryId, subCategoryId, status), pageable)
        val content = questionPage.content.map { q ->
            converter.convertQuestionDTO(q)
        }
        return QuestionSearchResultDTO(
            content = content,
            totalPages = questionPage.totalPages,
            totalElements = questionPage.totalElements.toInt(),
            currentPage = page ?: 1,
            pageSize = size ?: 10
        )
        // val bookmarkCounts = bookmarkRepository.countByQuestion()
        // val bookmarkCountMap = bookmarkCounts.associate { it[0] as Long to it[1] as Long }
        // return questions.map { converter.convertQuestionDTO(it, bookmarkCountMap[it.id] ?: 0L) }
        // return questions.map { converter.convertQuestionDTO(it) }
    }

    fun getQuestionDTOById(id: Long, user: User?): QuestionDTO {
        val question = questionRepository.findById(id).orElseThrow {
            QuestionNotFoundException("質問を取得できませんでした。questionId=$id")
        }
        val questionDTO = converter.convertQuestionDTO(question)
        user?.let {
            questionDTO.bookmarked = bookmarkRepository.existsByQuestionIdAndUserId(id, it.id)
        }
        return questionDTO
    }

    fun getQuestionEntityById(id: Long): Question =
        questionRepository.findById(id).orElseThrow {
            QuestionNotFoundException("質問を取得できませんでした。questionId=$id")
        }

    fun createQuestion(
        title: String,
        description: String,
        imageUrls: List<String>,
        category: QuestionCategory,
        subCategory: QuestionSubCategory,
        user: User,
        hashtags: List<Hashtag>
    ): Question {
        val newQuestion = Question(title, description, imageUrls, category, subCategory, user, QuestionStatus.NEW)
        newQuestion.hashtags.addAll(hashtags)
        return questionRepository.save(newQuestion)
    }

    fun updateQuestion(
        question: Question,
        title: String,
        description: String,
        imageUrls: List<String>,
        category: QuestionCategory,
        subCategory: QuestionSubCategory,
        hashtags: List<Hashtag>
    ): QuestionDTO {
        question.title = title
        question.description = description
        question.imageUrls = imageUrls
        question.category = category
        question.subCategory = subCategory
        question.hashtags.removeAll(hashtags)
        question.hashtags.addAll(hashtags)
        return converter.convertQuestionDTO(questionRepository.save(question))
    }

    fun updateQuestionStatusToAnswered(id: Long): Question {
        val target = questionRepository.findById(id).orElseThrow {
            QuestionNotFoundException("質問を取得できませんでした。questionId=$id")
        }
        target.status = QuestionStatus.ANSWERED
        return questionRepository.save(target)
    }

    fun getQuestionDTOsByUser(user: User): List<QuestionDTO> =
        questionRepository.findQuestionsByUserId(user.id).map { converter.convertQuestionDTO(it) }

    fun updateQuestionStatus(id: Long, newStatus: QuestionStatus) {
        val target = questionRepository.findById(id).orElseThrow {
            QuestionNotFoundException("Question not found. questionId=$id")
        }
        target.status = newStatus
        questionRepository.save(target)
    }

    fun updateQuestionVisible(id: Long, isVisible: Boolean) {
        val target = questionRepository.findById(id).orElseThrow {
            QuestionNotFoundException("Question not found. questionId=$id")
        }
        target.isVisible = isVisible
        questionRepository.save(target)
    }
}
