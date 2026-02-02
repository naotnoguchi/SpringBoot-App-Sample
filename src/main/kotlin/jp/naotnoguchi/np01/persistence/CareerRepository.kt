package jp.naotnoguchi.np01.persistence

import jp.naotnoguchi.np01.model.Career
import org.springframework.data.jpa.repository.JpaRepository

interface CareerRepository : JpaRepository<Career, Long> {
    fun findCareersByUserId(userId: Long): List<Career>
}
