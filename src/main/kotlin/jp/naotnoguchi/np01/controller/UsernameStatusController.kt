package jp.naotnoguchi.np01.controller

import jp.naotnoguchi.np01.model.UsernameStatus
import jp.naotnoguchi.np01.service.UserService
import org.jetbrains.annotations.NotNull
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/username")
class UsernameStatusController(
    private val userService: UserService
) {
    @GetMapping("/{username}/status")
    fun checkStatus(
        @PathVariable @NotNull
        username: String
    ): ResponseEntity<UsernameStatus> =
        ResponseEntity.ok(userService.checkUseNameStatus(username))
}
