package jp.naotnoguchi.np01.controller

import jp.naotnoguchi.np01.service.MessageService
import jp.naotnoguchi.np01.service.UserService
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/messages")
class MessageController(
    private val messageService: MessageService,
    private val userService: UserService
)
