package jp.naotnoguchi.np01.dto

import jp.naotnoguchi.np01.enums.CareerCategory
import java.time.LocalDate

data class CareerDTO(
    val id: Long?,
    val category: CareerCategory,
    val title: String,
    val subTitle: String?,
    val roleName: String?,
    val comment: String?,
    val termFrom: LocalDate,
    val termTo: LocalDate?
)
