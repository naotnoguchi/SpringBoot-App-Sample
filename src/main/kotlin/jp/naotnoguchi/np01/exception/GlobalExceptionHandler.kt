package jp.naotnoguchi.np01.exception

import org.slf4j.LoggerFactory
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.context.request.WebRequest

class UserNotFoundException(message: String) : RuntimeException(message)
class QuestionCategoryNotFoundException(message: String) : RuntimeException(message)
class QuestionNotFoundException(message: String) : RuntimeException(message)
class AnswerNotFoundException(message: String) : RuntimeException(message)
class CustomException(message: String, cause: Throwable) : RuntimeException(message, cause)
class BookmarkNotFoundException(message: String) : RuntimeException(message)
class BookmarkAlreadyExistsException(message: String) : RuntimeException(message)
class LikeAlreadyExistsException(message: String) : RuntimeException(message)
class LikeNotFoundException(message: String) : RuntimeException(message)
class CareerNotFoundException(message: String) : RuntimeException(message)
class CareerOwnerNotMatchException(message: String) : RuntimeException(message)
class UserAlreadyFollowedException(message: String) : RuntimeException(message)
class FollowNotFoundException(message: String) : RuntimeException(message)

@ControllerAdvice
class GlobalExceptionHandler {
    private val logger = LoggerFactory.getLogger(javaClass)

    @ExceptionHandler
    fun handleUserNotFoundException(ex: UserNotFoundException, request: WebRequest): ResponseEntity<String> {
        logger.info(ResponseEntity(ex.message, HttpStatus.NOT_FOUND).toString())
        return ResponseEntity(ex.message, HttpStatus.NOT_FOUND)
    }

    @ExceptionHandler
    fun handleQuestionCategoryNotFoundException(ex: QuestionCategoryNotFoundException, request: WebRequest): ResponseEntity<String> {
        logger.info(ResponseEntity(ex.message, HttpStatus.NOT_FOUND).toString())
        return ResponseEntity(ex.message, HttpStatus.NOT_FOUND)
    }

    @ExceptionHandler
    fun handleQuestionNotFoundException(ex: QuestionNotFoundException, request: WebRequest): ResponseEntity<String> {
        logger.info(ResponseEntity(ex.message, HttpStatus.NOT_FOUND).toString())
        return ResponseEntity(ex.message, HttpStatus.NOT_FOUND)
    }

    @ExceptionHandler
    fun handleAnswerNotFoundException(ex: AnswerNotFoundException, request: WebRequest): ResponseEntity<String> {
        logger.info(ResponseEntity(ex.message, HttpStatus.NOT_FOUND).toString())
        return ResponseEntity(ex.message, HttpStatus.NOT_FOUND)
    }

    @ExceptionHandler
    fun handleBookmarkNotFoundException(ex: BookmarkNotFoundException, request: WebRequest): ResponseEntity<String> {
        logger.info(ResponseEntity(ex.message, HttpStatus.NOT_FOUND).toString())
        return ResponseEntity(ex.message, HttpStatus.NOT_FOUND)
    }

    @ExceptionHandler
    fun handleCareerNotFoundException(ex: CareerNotFoundException, request: WebRequest): ResponseEntity<String> {
        logger.info(ResponseEntity(ex.message, HttpStatus.NOT_FOUND).toString())
        return ResponseEntity(ex.message, HttpStatus.NOT_FOUND)
    }
}
