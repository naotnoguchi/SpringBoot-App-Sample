package jp.naotnoguchi.np01.controller.param

data class UserPatchParams(
    val displayName: String,
    val job: String,
    val location: String,
    val introduction: String
)
