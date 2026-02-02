package jp.naotnoguchi.np01.controller

import jakarta.validation.Valid
import jp.naotnoguchi.np01.controller.param.MessageCreateRequest
import jp.naotnoguchi.np01.controller.param.ProfileImageUpdateRequest
import jp.naotnoguchi.np01.controller.param.UserPatchParams
import jp.naotnoguchi.np01.controller.param.UserPostParams
import jp.naotnoguchi.np01.dto.*
import jp.naotnoguchi.np01.service.*
import org.jetbrains.annotations.NotNull
import org.slf4j.LoggerFactory
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.servlet.support.ServletUriComponentsBuilder

@RestController
@RequestMapping("/users")
class UserController(
    private val userService: UserService,
    private val firebaseAuthService: FirebaseAuthService,
    private val careerService: CareerService,
    private val userSkillService: UserSkillService,
    private val questionService: QuestionService,
    private val bookmarkService: BookmarkService,
    private val followService: FollowService,
    private val messageService: MessageService
) {
    private val logger = LoggerFactory.getLogger(javaClass)
    private val converter = EntityDTOConverter()

    @GetMapping
    fun findUsers(): ResponseEntity<List<UserDTO>> =
        ResponseEntity.ok(userService.findUsers())

    @GetMapping("/me")
    fun getMe(): ResponseEntity<UserDTO> {
        val firebaseUid = firebaseAuthService.getFirebaseUid()
        logger.info("##### getMe firebaseUid: {}", firebaseUid)
        val userDTO = userService.getUserDTOByFirebaseUid(firebaseUid)
        return ResponseEntity.ok(userDTO)
    }

    @PostMapping
    fun register(
        @Valid @RequestBody
        params: UserPostParams
    ): ResponseEntity<UserDTO> {
        val registered = userService.register(firebaseAuthService.getFirebaseUid(), params)
        val location = ServletUriComponentsBuilder
            .fromCurrentRequest()
            .path("/{username}")
            .buildAndExpand(registered.username)
            .toUri()
        return ResponseEntity.created(location).body(converter.convertUserDTO(registered))
    }

    @PatchMapping("/me")
    fun update(@RequestBody params: UserPatchParams): ResponseEntity<UserDTO> =
        ResponseEntity.ok(converter.convertUserDTO(userService.update(firebaseAuthService.getFirebaseUid(), params)))

    @DeleteMapping("/me")
    fun withdraw(): ResponseEntity<String> {
        return try {
            userService.delete(firebaseAuthService.getFirebaseUid())
            ResponseEntity.ok("User deleted successfully.")
        } catch (e: Exception) {
            e.printStackTrace()
            ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Failed to delete user: ${e.message}")
        }
    }

    @GetMapping("/{username}")
    fun getUser(
        @PathVariable @NotNull
        username: String
    ): ResponseEntity<UserDTO> =
        ResponseEntity.ok(userService.getUserDTOByUsername(username))

    @GetMapping("/{username}/careers")
    fun getCareers(
        @PathVariable @NotNull
        username: String
    ): ResponseEntity<List<CareerDTO>> {
        val user = userService.getUserEntityByUsername(username)
        return ResponseEntity.ok(careerService.getCareersByUser(user))
    }

    @GetMapping("/{username}/user-skills")
    fun getUserSkills(
        @PathVariable @NotNull
        username: String
    ): ResponseEntity<List<UserSkillDTO>> {
        val user = userService.getUserEntityByUsername(username)
        return ResponseEntity.ok(userSkillService.getUserSkills(user))
    }

    @GetMapping("/me/questions")
    fun getMyQuestions(): ResponseEntity<List<QuestionDTO>> {
        val user = userService.getLoginUserEntity()
        val questionDTOs = questionService.getQuestionDTOsByUser(user)
        return ResponseEntity.ok(questionDTOs)
    }

    @GetMapping("/me/bookmarks")
    fun getMyBookmarks(): ResponseEntity<List<BookmarkDTO>> {
        val user = userService.getLoginUserEntity()
        val bookmarks = bookmarkService.fetchByUserId(user.id)
        val bookmarkDTOs = bookmarks.map { converter.convertBookmarkDTO(it) }
        return ResponseEntity.ok(bookmarkDTOs)
    }

    @GetMapping("/me/careers")
    fun getMyCareers(): ResponseEntity<List<CareerDTO>> {
        val user = userService.getLoginUserEntity()
        val careerDTOs = careerService.getCareersByUser(user)
        return ResponseEntity.ok(careerDTOs)
    }

    @GetMapping("/me/user-skills")
    fun getMySkills(): ResponseEntity<List<UserSkillDTO>> {
        val user = userService.getLoginUserEntity()
        val userSkillDTOs = userSkillService.getUserSkills(user)
        return ResponseEntity.ok(userSkillDTOs)
    }

    @PatchMapping("/me/profile-image")
    fun updateProfileImage(
        @RequestBody request: ProfileImageUpdateRequest
    ): ResponseEntity<Unit> {
        userService.updateProfileImageUrl(request.profileImageUrl)
        return ResponseEntity.ok().build()
    }

    @GetMapping("/me/followees")
    fun getMyFollowees(): ResponseEntity<List<UserDTO>> {
        val me = userService.getLoginUserEntity()
        val followees = followService.findFollowsByUserId(me).map { converter.convertUserDTO(it.followee) }
        return ResponseEntity.ok(followees)
    }

    @GetMapping("/me/followers")
    fun getMyFollowers(): ResponseEntity<List<UserDTO>> {
        val me = userService.getLoginUserEntity()
        val followers = followService.findFollowsByFolloweeId(me).map { converter.convertUserDTO(it.user) }
        return ResponseEntity.ok(followers)
    }

    @GetMapping("/{username}/followees")
    fun getFolloweesByUsername(
        @PathVariable username: String
    ): ResponseEntity<List<UserDTO>> {
        val user = userService.getUserEntityByUsername(username)
        val followees = followService.findFollowsByUserId(user).map { converter.convertUserDTO(it.followee) }
        return ResponseEntity.ok(followees)
    }

    @GetMapping("/{username}/followers")
    fun getFollowersByUsername(
        @PathVariable username: String
    ): ResponseEntity<List<UserDTO>> {
        val user = userService.getUserEntityByUsername(username)
        val followers = followService.findFollowsByFolloweeId(user).map { converter.convertUserDTO(it.user) }
        return ResponseEntity.ok(followers)
    }

    @PostMapping("/{username}/follows")
    fun follow(
        @PathVariable username: String
    ): ResponseEntity<Unit> {
        val loginUser = userService.getLoginUserEntity()
        val followee = userService.getUserEntityByUsername(username)
        followService.follow(loginUser, followee)
        return ResponseEntity.ok().build()
    }

    @DeleteMapping("/{username}/follows")
    fun unfollow(
        @PathVariable username: String
    ): ResponseEntity<Unit> {
        val loginUser = userService.getLoginUserEntity()
        val followee = userService.getUserEntityByUsername(username)
        followService.unfollow(loginUser, followee)
        return ResponseEntity.ok().build()
    }

    @GetMapping("/{username}/follows/status")
    fun checkFollowStatus(
        @PathVariable username: String
    ): ResponseEntity<Boolean> {
        val loginUser = userService.getLoginUserEntity()
        val followee = userService.getUserEntityByUsername(username)
        val isFollowing = followService.checkFollowStatus(loginUser.id, followee.id)
        return ResponseEntity.ok(isFollowing)
    }

    @PostMapping("/{username}/messages")
    fun sendMessage(
        @PathVariable @jakarta.validation.constraints.NotNull
        username: String,
        @RequestBody params: MessageCreateRequest
    ): ResponseEntity<Unit> {
        val sender = userService.getLoginUserEntity()
        val receiver = userService.getUserEntityByUsername(username)

        if (!followService.checkFollowStatus(sender.id, receiver.id)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build()
        }

        messageService.sendMessage(sender, receiver, params.content)
        return ResponseEntity.ok().build()
    }

    @GetMapping("/{username}/messages")
    fun getMessages(
        @PathVariable @jakarta.validation.constraints.NotNull
        username: String
    ): ResponseEntity<List<MessageDTO>> {
        val sender = userService.getLoginUserEntity()
        val receiver = userService.getUserEntityByUsername(username)
        val messages = messageService.getConversation(sender.id, receiver.id)
        return ResponseEntity.ok(messages)
    }

    @GetMapping("/me/messages")
    fun getConversations(): ResponseEntity<List<MessagePreviewDTO>> {
        val sender = userService.getLoginUserEntity()
        val messages = messageService.getMyConversations(sender)
        return ResponseEntity.ok(messages)
    }
}