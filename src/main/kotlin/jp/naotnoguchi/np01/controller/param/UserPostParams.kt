package jp.naotnoguchi.np01.controller.param

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Pattern
import jakarta.validation.constraints.Size

data class UserPostParams(
    val email: String,
    @field:NotBlank
    @field:Size(min = 3, max = 30)
    @field:Pattern(
        regexp = "^[a-zA-Z0-9](?!.*[._]{2})[a-zA-Z0-9._]{1,30}[a-zA-Z0-9]$",
        message = "使用できない文字または形式です"
    )
    val username: String,
    val displayName: String,
    val job: String,
    val location: String,
    val introduction: String
)
