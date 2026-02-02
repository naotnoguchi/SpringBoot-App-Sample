package jp.naotnoguchi.np01.controller

import jp.naotnoguchi.np01.dto.EntityDTOConverter
import jp.naotnoguchi.np01.service.BookmarkService
import jp.naotnoguchi.np01.service.UserService
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/bookmarks")
class BookmarkController(
    private val bookmarkService: BookmarkService,
    private val userService: UserService
) {
    private val converter = EntityDTOConverter()
}
