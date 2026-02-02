package jp.naotnoguchi.np01.model

import jakarta.persistence.*

@Entity
@Table(name = "hashtags")
data class Hashtag(
    @Column(nullable = false, unique = true, length = 50)
    var hashtagName: String,
    
    @ManyToMany(mappedBy = "hashtags", fetch = FetchType.LAZY)
    var questions: MutableSet<Question> = mutableSetOf()
) : BaseEntity() {
    constructor() : this("")
}