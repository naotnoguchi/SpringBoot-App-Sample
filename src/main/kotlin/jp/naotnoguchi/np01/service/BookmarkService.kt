package jp.naotnoguchi.np01.service

import jp.naotnoguchi.np01.exception.BookmarkAlreadyExistsException
import jp.naotnoguchi.np01.exception.BookmarkNotFoundException
import jp.naotnoguchi.np01.model.Bookmark
import jp.naotnoguchi.np01.model.Question
import jp.naotnoguchi.np01.model.User
import jp.naotnoguchi.np01.persistence.BookmarkRepository
import org.springframework.stereotype.Service

@Service
class BookmarkService(
    private val bookmarkRepository: BookmarkRepository
) {
    fun bookmark(user: User, question: Question): Bookmark {
        if (!bookmarkRepository.existsByQuestionIdAndUserId(question.id, user.id)) {
            return bookmarkRepository.save(Bookmark(user, question))
        } else {
            throw BookmarkAlreadyExistsException("すでにブックマークされています。userId=${user.id}, questionId=${question.id}")
        }
    }

    fun delete(user: User, question: Question) {
        val target = bookmarkRepository.findByUserIdAndQuestionId(user.id, question.id).orElseThrow {
            BookmarkNotFoundException("ブックマークを取得できませんでした。userId=${user.id}, questionId=${question.id}")
        }
        bookmarkRepository.delete(target)
    }

    fun fetchByUserId(userId: Long): List<Bookmark> =
        bookmarkRepository.findByUserId(userId)

    fun isBookmarked(userId: Long, questionId: Long): Boolean {
        return bookmarkRepository.existsByQuestionIdAndUserId(questionId, userId)
    }
}
