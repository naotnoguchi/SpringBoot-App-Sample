package jp.naotnoguchi.np01.model

import jakarta.persistence.*

@Entity
@Table(name = "question_categories")
data class QuestionCategory(

    var categoryName: String,

    var sortNumber: Int,

    @OneToMany(mappedBy = "category", fetch = FetchType.LAZY, cascade = [CascadeType.ALL])
    var questionSubCategories: MutableList<QuestionSubCategory> = mutableListOf()

) : BaseEntity() {

    constructor() : this("", 0)
}