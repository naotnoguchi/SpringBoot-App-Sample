package jp.naotnoguchi.np01.service

import jp.naotnoguchi.np01.model.Hashtag
import jp.naotnoguchi.np01.persistence.HashtagRepository
import org.springframework.stereotype.Service

@Service
class HashtagService(
    private val hashtagRepository: HashtagRepository
) {
    fun findOrCreateHashtags(hashtagNames: List<String>): List<Hashtag> {
        // 既に存在するハッシュタグを取得
        val existingHashtags = hashtagRepository.findByHashtagNameIn(hashtagNames)

        // 既に存在するハッシュタグ名のリストを作成
        val existingHashtagNames = existingHashtags.map { it.hashtagName }

        // 存在しないハッシュタグ名をフィルタ
        val newHashtagNames = hashtagNames.filterNot { existingHashtagNames.contains(it) }

        // 存在しないハッシュタグ名を新たに作成
        val newHashtags = newHashtagNames.map { hashtagName ->
            hashtagRepository.save(Hashtag(hashtagName = hashtagName))
        }

        // 既存のハッシュタグと新規作成されたハッシュタグをまとめて返却
        return existingHashtags + newHashtags
    }
}
