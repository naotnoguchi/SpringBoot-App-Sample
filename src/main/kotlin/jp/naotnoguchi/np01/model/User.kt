package jp.naotnoguchi.np01.model

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "users")
data class User(

    // FirebaseのUID.
    @Column(nullable = false, unique = true)
    var firebaseUid: String,

    // メールアドレス.
    var email: String,

    // ユーザ名.
    var username: String,

    // 表示名.
    var displayName: String,

    val userRole: String = "user",

    // 職業.
    var job: String,

    // 居住地.
    var location: String,

    // 自己紹介.
    var introduction: String,

    // プロフィール画像URL.
    @Column(name = "profile_image_url")
    var profileImageUrl: String? = null,

    // 削除済み.
    var isDeleted: Boolean,

    // 削除日時.
    var deletedAt: LocalDateTime?,

    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY, cascade = [CascadeType.ALL])
    var careers: MutableList<Career> = mutableListOf(),

    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY, cascade = [CascadeType.ALL])
    var userSkills: MutableList<UserSkill> = mutableListOf(),

    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY, cascade = [CascadeType.ALL])
    var questions: MutableList<Question> = mutableListOf(),

    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY, cascade = [CascadeType.ALL])
    var answers: MutableList<Answer> = mutableListOf(),

    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY, cascade = [CascadeType.ALL])
    var bookmarks: MutableList<Bookmark> = mutableListOf(),

    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY, cascade = [CascadeType.ALL])
    var likes: MutableList<Like> = mutableListOf(),

    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY, cascade = [CascadeType.ALL])
    var followees: MutableList<Follow> = mutableListOf(),

    @OneToMany(mappedBy = "followee", fetch = FetchType.LAZY, cascade = [CascadeType.ALL])
    var followers: MutableList<Follow> = mutableListOf()

) : BaseEntity() {

    constructor() : this("", "", "", "", "user", "", "", "", null, false, null)
}