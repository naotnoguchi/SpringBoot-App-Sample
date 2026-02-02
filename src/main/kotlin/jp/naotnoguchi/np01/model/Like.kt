package jp.naotnoguchi.np01.model

import jakarta.persistence.*

@Entity
@Table(name = "likes")
data class Like(

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    var user: User,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "answer_id")
    var answer: Answer

) : BaseEntity() {

    constructor() : this(User(), Answer())
}
