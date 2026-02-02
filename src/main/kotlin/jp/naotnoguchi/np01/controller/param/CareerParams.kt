package jp.naotnoguchi.np01.controller.param

import jp.naotnoguchi.np01.enums.CareerCategory
import java.time.LocalDate

data class CareerParams(
    val category: CareerCategory,
    val title: String,
    val subTitle: String?,
    val roleName: String?,
    val comment: String?,
    val termFrom: LocalDate,
    val termTo: LocalDate?
)
