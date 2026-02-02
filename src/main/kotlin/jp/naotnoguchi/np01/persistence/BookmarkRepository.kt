package jp.naotnoguchi.np01.persistence

import jp.naotnoguchi.np01.model.Bookmark
import org.springframework.data.jpa.repository.EntityGraph
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import java.util.Optional

interface BookmarkRepository : JpaRepository<Bookmark, Long> {
    fun findByUserIdAndQuestionId(userId: Long, questionId: Long): Optional<Bookmark>

    @EntityGraph(attributePaths = ["question", "question.subCategory", "question.user", "question.hashtags", "question.bookmarks"])
    fun findByUserId(userId: Long): List<Bookmark>

    fun countByQuestionId(questionId: Long): Long

    @Query("SELECT b.question.id, COUNT(b) FROM Bookmark b GROUP BY b.question.id")
    fun countByQuestion(): List<Array<Any>>

    fun existsByQuestionIdAndUserId(questionId: Long, userId: Long): Boolean
}
