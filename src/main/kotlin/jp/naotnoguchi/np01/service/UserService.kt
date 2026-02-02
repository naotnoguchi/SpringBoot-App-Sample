package jp.naotnoguchi.np01.service

import jp.naotnoguchi.np01.controller.param.UserPatchParams
import jp.naotnoguchi.np01.controller.param.UserPostParams
import jp.naotnoguchi.np01.dto.EntityDTOConverter
import jp.naotnoguchi.np01.dto.UserDTO
import jp.naotnoguchi.np01.exception.UserNotFoundException
import jp.naotnoguchi.np01.model.User
import jp.naotnoguchi.np01.model.UsernameStatus
import jp.naotnoguchi.np01.persistence.UserRepository
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime
import java.util.Optional

@Service
class UserService(
    private val userRepository: UserRepository,
    private val firebaseAuthService: FirebaseAuthService
) {
    private val logger = LoggerFactory.getLogger(javaClass)
    private val converter = EntityDTOConverter()

    fun findUsers(): List<UserDTO> {
        val userEntities = userRepository.findByIsDeletedFalse()
        return userEntities.map { createUserDTO(it) }
    }

    private fun createUserDTO(user: User): UserDTO {
        val userDTO = converter.convertUserDTO(user)
        var likeCount = 0
        user.answers.map { likeCount += it.likes.size }
        userDTO.likeCount = likeCount
        return userDTO
    }

    fun getUserDTOByFirebaseUid(firebaseUid: String): UserDTO? {
        val userEntity = userRepository.findByFirebaseUid(firebaseUid).orElseThrow {
            UserNotFoundException("ユーザ情報を取得できませんでした。firebaseUid=$firebaseUid")
        }
        if (userEntity.isDeleted) throw UserNotFoundException("ユーザ情報が削除済みです")
        return createUserDTO(userEntity)
    }

    fun getUserEntityByFirebaseUid(firebaseUid: String): User =
        userRepository.findByFirebaseUid(firebaseUid).orElseThrow {
            UserNotFoundException("ユーザ情報を取得できませんでした。firebaseUid=$firebaseUid")
        }

    fun register(firebaseUid: String, params: UserPostParams): User {
        if (!isUsernameAllowed(params.username)) {
            throw IllegalArgumentException("このユーザー名は使用できません")
        }
        val newUser = User(firebaseUid, params.email, params.username, params.displayName, "user", params.job, params.location, params.introduction, null, false, null)
        return userRepository.save(newUser)
    }

    fun update(firebaseUid: String, params: UserPatchParams): User {
        val existing: User = userRepository.findByFirebaseUid(firebaseUid).orElseThrow {
            UserNotFoundException("ユーザ情報を取得できませんでした。firebaseUid=$firebaseUid")
        }
        // TODO:必要に応じてバリデーションロジックを挿入.
        existing.displayName = params.displayName
        existing.job = params.job
        existing.location = params.location
        existing.introduction = params.introduction
        return userRepository.save(existing)
    }

    @Transactional
    fun delete(firebaseUid: String) {
        val user = userRepository.findByFirebaseUid(firebaseUid).orElseThrow {
            UserNotFoundException("ユーザ情報を取得できませんでした。firebaseUid=$firebaseUid")
        }
        user.email = ""
        user.displayName = ""
        user.job = ""
        user.location = ""
        user.introduction = ""
        user.isDeleted = true
        user.deletedAt = LocalDateTime.now()
        userRepository.save(user)
        firebaseAuthService.deleteUser(firebaseUid)
    }

    fun getUserEntityByUsername(username: String): User =
        userRepository.findByUsername(username).orElseThrow {
            UserNotFoundException("ユーザ情報を取得できませんでした。username=$username")
        }

    fun getUserDTOByUsername(username: String): UserDTO {
        val userEntity = userRepository.findByUsername(username).orElseThrow {
            UserNotFoundException("ユーザ情報を取得できませんでした。username=$username")
        }
        return createUserDTO(userEntity)
    }

    fun <T : Any> Optional<out T>.toList(): List<T> =
        if (isPresent) listOf(get()) else emptyList()

    fun checkUseNameStatus(username: String): UsernameStatus {
        // "me"は"users/me"エンドポイントと重複するためfalseを返却する.
        if (username === "me") return UsernameStatus(false)
        return UsernameStatus(!userRepository.existsByUsername(username))
    }

    val forbiddenUsernames = listOf(
        "admin", "support", "root", "null", "me", "about", "api", "auth", "login", "you"
    )

    fun isUsernameAllowed(username: String): Boolean {
        return forbiddenUsernames.none { it.equals(username, ignoreCase = true) }
    }

    fun getLoginUserEntity(): User {
        val firebaseUid = firebaseAuthService.getFirebaseUid()
        logger.info("##### getLoginUserEntity firebaseUid: {}", firebaseUid)
        return getUserEntityByFirebaseUid(firebaseUid)
    }

    fun updateProfileImageUrl(profileImageUrl: String?) {
        val user = getLoginUserEntity()
        user.profileImageUrl = if (profileImageUrl.isNullOrBlank()) null else profileImageUrl
        userRepository.save(user)
    }
}
