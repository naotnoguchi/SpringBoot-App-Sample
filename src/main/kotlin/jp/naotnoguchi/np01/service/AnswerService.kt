package jp.naotnoguchi.np01.service

import jp.naotnoguchi.np01.dto.AnswerDTO
import jp.naotnoguchi.np01.dto.EntityDTOConverter
import jp.naotnoguchi.np01.exception.AnswerNotFoundException
import jp.naotnoguchi.np01.model.Answer
import jp.naotnoguchi.np01.model.Question
import jp.naotnoguchi.np01.model.User
import jp.naotnoguchi.np01.persistence.AnswerRepository
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service

@Service
class AnswerService(private val answerRepository: AnswerRepository) {
    private val logger = LoggerFactory.getLogger(javaClass)

    private val converter = EntityDTOConverter()

    fun getAnswer(answerId: Long): Answer =
        answerRepository.findById(answerId).orElseThrow {
            AnswerNotFoundException("回答を取得できませんでした。answerId=$answerId")
        }

    fun findAnswerDTOsByQuestionId(questionId: Long, user: User?): List<AnswerDTO> {
        logger.debug("##### findAnswerDTOsByQuestionId questionId: {}, user: {}", questionId, user)
        val answers = answerRepository.findAnswersByQuestionId(questionId)
        val likedAnswerIds: List<Long> = mutableListOf()
        answers.map { it.likes.map { if (it.user.id == user?.id) likedAnswerIds.addLast(it.answer.id) } }
        val answerDTOs = answers.map { converter.convertAnswerDTO(it) }
        answerDTOs.map { if (likedAnswerIds.contains(it.id)) it.liked = true }
        return answerDTOs
    }

    fun answer(
        description: String,
        imageUrls: List<String>,
        question: Question,
        user: User
    ): Answer {
        val newAnswer = Answer(description, imageUrls, user, question)
        return answerRepository.save(newAnswer)
    }
}
