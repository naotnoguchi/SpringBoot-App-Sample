package jp.naotnoguchi.np01.controller

import jp.naotnoguchi.np01.dto.SkillCategoryDTO
import jp.naotnoguchi.np01.service.SkillService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/skills")
class SkillController(
    private val skillService: SkillService
) {
    @GetMapping
    fun getAllSkills(): ResponseEntity<List<SkillCategoryDTO>> {
        return ResponseEntity.ok(skillService.getAllCategoriesWithSkills())
    }
}
