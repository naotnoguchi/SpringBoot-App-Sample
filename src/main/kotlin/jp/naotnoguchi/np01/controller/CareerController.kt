package jp.naotnoguchi.np01.controller

import jp.naotnoguchi.np01.controller.param.CareerParams
import jp.naotnoguchi.np01.dto.CareerDTO
import jp.naotnoguchi.np01.service.CareerService
import jp.naotnoguchi.np01.service.FirebaseAuthService
import jp.naotnoguchi.np01.service.UserService
import org.jetbrains.annotations.NotNull
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/careers")
class CareerController(
    private val careerService: CareerService,
    private val userService: UserService,
    private val firebaseAuthService: FirebaseAuthService
) {

    // TODO: 削除予定
    @GetMapping
    fun getCareers(): ResponseEntity<List<CareerDTO>> =
        ResponseEntity.ok().body(careerService.getCareersByUser(userService.getUserEntityByFirebaseUid(firebaseAuthService.getFirebaseUid())))

    @GetMapping("/{careerId}")
    fun getCareer(
        @PathVariable @NotNull
        careerId: Long
    ): ResponseEntity<CareerDTO> {
        val career = careerService.getCareerById(careerId)
        return ResponseEntity.ok(career)
    }

    @PostMapping
    fun register(
        @RequestBody params: CareerParams
    ): ResponseEntity<CareerDTO> {
        val loginUser = userService.getLoginUserEntity()
        return ResponseEntity.status(HttpStatus.CREATED).body(
            careerService.registerCareer(params, loginUser)
        )
    }

    @PatchMapping("/{careerId}")
    fun updateCareer(
        @PathVariable @NotNull
        careerId: Long,
        @RequestBody params: CareerParams
    ): ResponseEntity<CareerDTO> =
        ResponseEntity.ok(careerService.updateCareer(careerId, params))

    @DeleteMapping("/{careerId}")
    fun deleteCareer(
        @PathVariable @NotNull
        careerId: Long
    ): ResponseEntity<Any> {
        careerService.deleteCareer(careerId)
        return ResponseEntity.noContent().build()
    }
}
