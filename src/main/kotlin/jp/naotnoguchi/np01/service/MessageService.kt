package jp.naotnoguchi.np01.service

import jp.naotnoguchi.np01.dto.EntityDTOConverter
import jp.naotnoguchi.np01.dto.MessageDTO
import jp.naotnoguchi.np01.dto.MessagePreviewDTO
import jp.naotnoguchi.np01.model.Message
import jp.naotnoguchi.np01.model.User
import jp.naotnoguchi.np01.persistence.MessageRepository
import org.springframework.stereotype.Service

@Service
class MessageService(
    private val messageRepository: MessageRepository
) {
    private val converter = EntityDTOConverter()
    fun sendMessage(sender: User, receiver: User, content: String) {
        val message = Message(sender, receiver, content)
        messageRepository.save(message)
    }

    fun getConversation(senderId: Long, receiverId: Long): List<MessageDTO> {
        val messages = messageRepository.findConversation(senderId, receiverId)
        val messageDTOs = messages.map {
            converter.convertMessageDTO(it)
        }
        return messageDTOs
    }

    fun getMyConversations(me: User): List<MessagePreviewDTO> {
        val messagePreviewDTOs = messageRepository.findLatestMessagesByConversation(me.id)
        // val messageDTOs = messages.map {
        //    converter.convertMessageDTO(it)
        // }
        return messagePreviewDTOs
    }
}
