package jp.naotnoguchi.np01.model

import jakarta.persistence.*
import jp.naotnoguchi.np01.converter.StringListConverter
import jp.naotnoguchi.np01.enums.QuestionStatus
import org.hibernate.annotations.Fetch
import org.hibernate.annotations.FetchMode

@Entity
@Table(name = "questions")
data class Question(

    var title: String,

    var description: String,

    @Convert(converter = StringListConverter::class)
    @Column(name = "image_urls")
    var imageUrls: List<String> = emptyList(),

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    var category: QuestionCategory,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sub_category_id")
    var subCategory: QuestionSubCategory,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    var user: User,

    @Enumerated(EnumType.STRING)
    var status: QuestionStatus = QuestionStatus.NEW,

    @Column(name = "is_visible", nullable = false)
    var isVisible: Boolean = true,

    @OneToMany(mappedBy = "question", fetch = FetchType.LAZY, cascade = [CascadeType.ALL])
    @Fetch(FetchMode.SUBSELECT)
    var answers: MutableList<Answer> = mutableListOf(),

    @OneToMany(mappedBy = "question", fetch = FetchType.LAZY, cascade = [CascadeType.ALL])
    @Fetch(FetchMode.SUBSELECT)
    var bookmarks: MutableList<Bookmark> = mutableListOf(),

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "question_hashtags",
        joinColumns = [JoinColumn(name = "question_id")],
        inverseJoinColumns = [JoinColumn(name = "hashtag_id")]
    )
    var hashtags: MutableList<Hashtag> = mutableListOf()

) : BaseEntity() {

    constructor() : this("", "", emptyList(), QuestionCategory(), QuestionSubCategory(), User(), QuestionStatus.NEW)
}