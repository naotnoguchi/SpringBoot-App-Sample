package jp.naotnoguchi.np01.model

import jakarta.persistence.*

@Entity
@Table(name = "bookmarks")
data class Bookmark(

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    var user: User,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "question_id")
    var question: Question

) : BaseEntity() {

    constructor() : this(User(), Question())
}
