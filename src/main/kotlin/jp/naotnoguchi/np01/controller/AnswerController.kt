package jp.naotnoguchi.np01.controller

import jp.naotnoguchi.np01.service.AnswerService
import jp.naotnoguchi.np01.service.LikeService
import jp.naotnoguchi.np01.service.UserService
import org.jetbrains.annotations.NotNull
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/answers")
class AnswerController(
    private val answerService: AnswerService,
    private val userService: UserService,
    private val likeService: LikeService
) {
    @PostMapping("/{answerId}/likes")
    fun like(
        @PathVariable @NotNull
        answerId: Long
    ): ResponseEntity<Any> {
        try {
            val user = userService.getLoginUserEntity()
            val answer = answerService.getAnswer(answerId)
            likeService.like(user, answer)
            return ResponseEntity.status(HttpStatus.CREATED).build()
        } catch (e: RuntimeException) {
            return ResponseEntity.badRequest().body(e.message)
        }
    }

    @DeleteMapping("/{answerId}/likes")
    fun removeLike(
        @PathVariable @NotNull
        answerId: Long
    ): ResponseEntity<Any> {
        val user = userService.getLoginUserEntity()
        val answer = answerService.getAnswer(answerId)
        likeService.delete(user, answer)
        return ResponseEntity.noContent().build()
    }
}
