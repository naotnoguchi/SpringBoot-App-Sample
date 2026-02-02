package jp.naotnoguchi.np01.service

import jp.naotnoguchi.np01.dto.EntityDTOConverter
import jp.naotnoguchi.np01.dto.UserSkillDTO
import jp.naotnoguchi.np01.model.User
import jp.naotnoguchi.np01.model.UserSkill
import jp.naotnoguchi.np01.persistence.SkillRepository
import jp.naotnoguchi.np01.persistence.UserSkillRepository
import org.springframework.stereotype.Service

@Service
class UserSkillService(
    private val userSkillRepository: UserSkillRepository,
    private val skillRepository: SkillRepository
) {
    private val converter = EntityDTOConverter()

    fun getUserSkills(user: User): List<UserSkillDTO> =
        userSkillRepository.findByUserId(user.id).map { converter.convertUserSkillDTO(it) }

    fun addSkillToUser(user: User, skillId: Long, comment: String) {
        val skill = skillRepository.findById(skillId).orElseThrow { IllegalArgumentException("Skill not found") }
        val userSkill = UserSkill(user, skill, comment)
        userSkillRepository.save(userSkill)
    }

    fun updateUserSkill(userSkillId: Long, user: User, comment: String) {
        val target = userSkillRepository.findById(userSkillId).orElseThrow { IllegalArgumentException("userSkill not found") }
        if (target.user.id == user.id) {
            target.comment = comment
            userSkillRepository.save(target)
        } else {
            throw IllegalArgumentException("User does not match")
        }
    }

    fun removeSkillFromUser(userSkillId: Long, user: User) {
        val target = userSkillRepository.findById(userSkillId).orElseThrow { IllegalArgumentException("userSkill not found") }
        if (target.user.id == user.id) {
            userSkillRepository.delete(target)
        } else {
            throw IllegalArgumentException("User does not match")
        }
    }
}
