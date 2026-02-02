package jp.naotnoguchi.np01.model

import jakarta.persistence.*

@Entity
@Table(name = "follows")
data class Follow(

    @ManyToOne
    @JoinColumn(name = "user_id")
    var user: User,

    @ManyToOne
    @JoinColumn(name = "followee_id")
    var followee: User

) : BaseEntity() {

    constructor() : this(User(), User())
}
