package jp.naotnoguchi.np01.persistence

import jp.naotnoguchi.np01.model.Question
import org.springframework.data.jpa.repository.EntityGraph
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.JpaSpecificationExecutor
import org.springframework.data.jpa.repository.Query
import java.util.Optional

interface QuestionRepository : JpaRepository<Question, Long>, JpaSpecificationExecutor<Question> {

    // @EntityGraph(attributePaths = ["bookmarks"])
    // fun findAllWithBookmarks(): List<Question>

    fun findAllByIsVisibleTrue(): List<Question>

    @EntityGraph(attributePaths = ["category", "subCategory", "user", "hashtags", "bookmarks"])
    override fun findById(id: Long): Optional<Question>

    @EntityGraph(attributePaths = ["category", "subCategory"])
    fun findQuestionsByUserId(userId: Long): List<Question>

    @Query("SELECT q, COUNT(b) FROM Question q LEFT JOIN q.bookmarks b GROUP BY q.id")
    fun findAllWithBookmarkCount(): List<Array<Any>>

    @Query("SELECT q, COUNT(b) FROM Question q LEFT JOIN q.bookmarks b WHERE q.id = :questionId GROUP BY q.id")
    fun findWithBookmarkCount(questionId: Long): List<Array<Any>>
}
