package jp.naotnoguchi.np01.persistence

import jp.naotnoguchi.np01.model.Like
import org.springframework.data.jpa.repository.JpaRepository
import java.util.Optional

interface LikeRepository : JpaRepository<Like, Long> {

    fun existsByAnswerIdAndUserId(answerId: Long, userId: Long): Boolean

    fun findByAnswerIdAndUserId(answerId: Long, userId: Long): Optional<Like>
}
