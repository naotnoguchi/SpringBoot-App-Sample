package jp.naotnoguchi.np01.model

import jakarta.persistence.*
import jp.naotnoguchi.np01.enums.CareerCategory
import java.time.LocalDate

@Entity
@Table(name = "careers")
data class Career(

    @Enumerated(EnumType.STRING)
    var category: CareerCategory,

    var title: String,

    var subTitle: String?,

    var roleName: String?,

    var comment: String?,

    var termFrom: LocalDate,

    var termTo: LocalDate?,

    @ManyToOne
    @JoinColumn(name = "user_id")
    var user: User

) : BaseEntity() {

    constructor() : this(CareerCategory.WORKPLACE, "", "", "", "", LocalDate.now(), LocalDate.now(), User())
}
