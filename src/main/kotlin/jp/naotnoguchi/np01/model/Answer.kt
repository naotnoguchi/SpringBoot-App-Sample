package jp.naotnoguchi.np01.model

import jakarta.persistence.*
import jp.naotnoguchi.np01.converter.StringListConverter

@Entity
@Table(name = "answers")
data class Answer(

    var description: String,

    @Convert(converter = StringListConverter::class)
    @Column(name = "image_urls")
    var imageUrls: List<String> = emptyList(),

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    var user: User,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "question_id")
    var question: Question,

    @OneToMany(mappedBy = "answer", fetch = FetchType.LAZY, cascade = [CascadeType.ALL])
    var likes: MutableList<Like> = mutableListOf()

) : BaseEntity() {

    constructor() : this("", emptyList(), User(), Question())
}