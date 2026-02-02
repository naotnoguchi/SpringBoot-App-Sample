package jp.naotnoguchi.np01.persistence

import jp.naotnoguchi.np01.model.Answer
import org.springframework.data.jpa.repository.EntityGraph
import org.springframework.data.jpa.repository.JpaRepository

interface AnswerRepository : JpaRepository<Answer, Long> {

    @EntityGraph(attributePaths = ["user", "likes", "likes.user"])
    fun findAnswersByQuestionId(questionId: Long): List<Answer>
}
