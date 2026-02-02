package jp.naotnoguchi.np01.persistence

import jp.naotnoguchi.np01.model.User
import org.springframework.data.jpa.repository.JpaRepository
import java.util.Optional

interface UserRepository : JpaRepository<User, Long> {

    fun findByFirebaseUid(firebaseUid: String): Optional<User>

    fun findByUsername(username: String): Optional<User>

    fun existsByUsername(username: String): Boolean

    fun findByIsDeletedFalse(): List<User>
}
