package jp.naotnoguchi.np01.service

import jp.naotnoguchi.np01.dto.EntityDTOConverter
import jp.naotnoguchi.np01.dto.SkillCategoryDTO
import jp.naotnoguchi.np01.persistence.SkillCategoryRepository
import org.springframework.stereotype.Service

@Service
class SkillService(
    private val skillCategoryRepository: SkillCategoryRepository
) {
    private val converter = EntityDTOConverter()

    fun getAllCategoriesWithSkills(): List<SkillCategoryDTO> {
        return skillCategoryRepository.findAll().map { converter.convertSkillCategoryDTO(it) }
    }
}
