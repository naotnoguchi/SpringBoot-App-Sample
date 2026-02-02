package jp.naotnoguchi.np01.service

import jp.naotnoguchi.np01.exception.FollowNotFoundException
import jp.naotnoguchi.np01.exception.UserAlreadyFollowedException
import jp.naotnoguchi.np01.model.Follow
import jp.naotnoguchi.np01.model.User
import jp.naotnoguchi.np01.persistence.FollowRepository
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service

@Service
class FollowService(
    private val followRepository: FollowRepository
) {
    private val logger = LoggerFactory.getLogger(javaClass)

    fun follow(user: User, followee: User) {
        val isFollowed = followRepository.existsByUserIdAndFolloweeId(user.id, followee.id)
        if (isFollowed) {
            logger.error("すでにフォローしています。userId=${user.id}, followeeId=${followee.id}")
            throw UserAlreadyFollowedException("すでにフォローしています。")
        } else {
            val follow = Follow(user, followee)
            followRepository.save(follow)
        }
    }

    fun unfollow(user: User, followee: User) {
        val follow = followRepository.findByUserIdAndFolloweeId(user.id, followee.id).orElseThrow {
            logger.error("フォローされていません。userId=${user.id}, followeeId=${followee.id}")
            FollowNotFoundException("フォローされていません。")
        }
        follow.map {
            followRepository.delete(it)
        }
    }

    fun findFollowsByUserId(user: User): List<Follow> {
        return followRepository.findByUserId(user.id)
    }

    fun findFollowsByFolloweeId(followee: User): List<Follow> {
        return followRepository.findByFolloweeId(followee.id)
    }

    fun checkFollowStatus(userId: Long, followeeId: Long): Boolean {
        return followRepository.existsByUserIdAndFolloweeId(userId, followeeId)
    }

    fun isMutualFollow(userId1: Long, userId2: Long): Boolean {
        val userId1FollowsUserId2 = followRepository.existsByUserIdAndFolloweeId(userId1, userId2)
        val userId2FollowsUserId1 = followRepository.existsByUserIdAndFolloweeId(userId2, userId1)
        return userId1FollowsUserId2 && userId2FollowsUserId1
    }
}
