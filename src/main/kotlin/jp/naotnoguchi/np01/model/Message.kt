package jp.naotnoguchi.np01.model

import jakarta.persistence.*

@Entity
@Table(name = "messages")
data class Message(
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sender_id")
    var sender: User,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "receiver_id")
    var receiver: User,

    @Column(name = "content")
    var content: String
) : BaseEntity() {
    constructor() : this(User(), User(), "")
}
