package jp.naotnoguchi.np01.persistence

import jp.naotnoguchi.np01.model.Follow
import org.springframework.data.jpa.repository.JpaRepository
import java.util.Optional

interface FollowRepository : JpaRepository<Follow, Long> {
    fun existsByUserIdAndFolloweeId(userId: Long, followeeId: Long): Boolean
    fun findByUserIdAndFolloweeId(userId: Long, followeeId: Long): Optional<List<Follow>>
    fun findByUserId(userId: Long): List<Follow>
    fun findByFolloweeId(followeeId: Long): List<Follow>
}
