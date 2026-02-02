package jp.naotnoguchi.np01.model

import jakarta.persistence.*

@Entity
@Table(name = "question_sub_categories")
data class QuestionSubCategory(

    var subCategoryName: String,

    var sortNumber: Int,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    var category: QuestionCategory,

    @OneToMany(mappedBy = "subCategory", fetch = FetchType.LAZY, cascade = [CascadeType.ALL])
    var questions: MutableList<Question> = mutableListOf()

) : BaseEntity() {

    constructor() : this("", 0, QuestionCategory())
}