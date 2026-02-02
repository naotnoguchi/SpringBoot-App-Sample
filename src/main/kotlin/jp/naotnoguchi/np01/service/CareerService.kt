package jp.naotnoguchi.np01.service

import jp.naotnoguchi.np01.controller.param.CareerParams
import jp.naotnoguchi.np01.dto.CareerDTO
import jp.naotnoguchi.np01.dto.EntityDTOConverter
import jp.naotnoguchi.np01.exception.CareerNotFoundException
import jp.naotnoguchi.np01.model.Career
import jp.naotnoguchi.np01.model.User
import jp.naotnoguchi.np01.persistence.CareerRepository
import org.springframework.stereotype.Service

@Service
class CareerService(
    private val careerRepository: CareerRepository
) {
    private val converter = EntityDTOConverter()

    fun getCareersByUser(user: User): List<CareerDTO> {
        val careers = careerRepository.findCareersByUserId(user.id)
        return careers.map { converter.convertCareerDTO(it) }
    }

    fun getCareerById(careerId: Long): CareerDTO {
        val career = careerRepository.findById(careerId).orElseThrow {
            CareerNotFoundException("キャリアを取得できませんでした。careerId=$careerId")
        }
        return converter.convertCareerDTO(career)
    }

    fun registerCareer(params: CareerParams, user: User): CareerDTO {
        val newCareer = Career(params.category, params.title, params.subTitle, params.roleName, params.comment, termFrom = params.termFrom, termTo = params.termTo, user)
        return converter.convertCareerDTO(careerRepository.save(newCareer))
    }

    fun updateCareer(careerId: Long, params: CareerParams): CareerDTO {
        val target = careerRepository.findById(careerId).orElseThrow {
            CareerNotFoundException("キャリアを取得できませんでした。careerId=$careerId")
        }
        target.category = params.category
        target.title = params.title
        target.subTitle = params.subTitle
        target.roleName = params.roleName
        target.comment = params.comment
        target.termFrom = params.termFrom
        target.termTo = params.termTo
        return converter.convertCareerDTO(careerRepository.save(target))
    }

    fun deleteCareer(careerId: Long) {
        careerRepository.deleteById(careerId)
    }
}
