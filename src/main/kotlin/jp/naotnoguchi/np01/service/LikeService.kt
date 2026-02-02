package jp.naotnoguchi.np01.service

import jp.naotnoguchi.np01.exception.LikeAlreadyExistsException
import jp.naotnoguchi.np01.exception.LikeNotFoundException
import jp.naotnoguchi.np01.model.Answer
import jp.naotnoguchi.np01.model.Like
import jp.naotnoguchi.np01.model.User
import jp.naotnoguchi.np01.persistence.LikeRepository
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service

@Service
class LikeService(
    private val likeRepository: LikeRepository
) {
    private val logger = LoggerFactory.getLogger(javaClass)

    fun like(user: User, answer: Answer): Like {
        if (!likeRepository.existsByAnswerIdAndUserId(answer.id, user.id)) {
            return likeRepository.save(Like(user, answer))
        } else {
            logger.error("すでにいいねされています。userId=${user.id}, answerId=${answer.id}")
            throw LikeAlreadyExistsException("すでにいいねされています。")
        }
    }

    fun delete(user: User, answer: Answer) {
        val target = likeRepository.findByAnswerIdAndUserId(answer.id, user.id).orElseThrow {
            LikeNotFoundException("いいねを取得できませんでした。userId=${user.id}, answerId=${answer.id}")
        }
        likeRepository.delete(target)
    }
}
