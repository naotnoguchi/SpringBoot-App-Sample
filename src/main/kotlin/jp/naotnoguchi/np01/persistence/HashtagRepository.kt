package jp.naotnoguchi.np01.persistence

import jp.naotnoguchi.np01.model.Hashtag
import org.springframework.data.jpa.repository.JpaRepository

interface HashtagRepository : JpaRepository<Hashtag, Long> {
    fun findByHashtagNameIn(hashtagNames: List<String>): List<Hashtag>
    fun findByHashtagName(hashtagName: String): Hashtag?
}
