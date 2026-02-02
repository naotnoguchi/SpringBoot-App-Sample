package jp.naotnoguchi.np01.controller

import jp.naotnoguchi.np01.controller.param.UserSkillEditParams
import jp.naotnoguchi.np01.controller.param.UserSkillParams
import jp.naotnoguchi.np01.service.UserService
import jp.naotnoguchi.np01.service.UserSkillService
import org.jetbrains.annotations.NotNull
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/user-skills")
class UserSkillController(
    private val userSkillService: UserSkillService,
    private val userService: UserService
) {

    @PostMapping
    fun addSkillToUser(@RequestBody params: UserSkillParams): ResponseEntity<Unit> {
        val loginUser = userService.getLoginUserEntity()
        userSkillService.addSkillToUser(loginUser, params.skillId, params.comment)
        return ResponseEntity.status(HttpStatus.CREATED).build()
    }

    @PatchMapping("/{id}")
    fun updateUserSkill(
        @PathVariable @NotNull
        id: Long,
        @RequestBody params: UserSkillEditParams
    ): ResponseEntity<Unit> {
        val loginUser = userService.getLoginUserEntity()
        userSkillService.updateUserSkill(id, loginUser, params.comment)
        return ResponseEntity.ok().build()
    }

    @DeleteMapping("/{id}")
    fun removeSkillFromUser(
        @PathVariable @NotNull
        id: Long
    ): ResponseEntity<Unit> {
        val loginUser = userService.getLoginUserEntity()
        userSkillService.removeSkillFromUser(id, loginUser)
        return ResponseEntity.noContent().build()
    }
}
