package jp.naotnoguchi.np01.service

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseToken
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.stereotype.Service

@Service
class FirebaseAuthService {
    fun verifyIdToken(idToken: String): FirebaseToken {
        return FirebaseAuth.getInstance().verifyIdToken(idToken)
    }

    fun getFirebaseUid(): String {
        return SecurityContextHolder.getContext().authentication.principal as String
    }

    fun deleteUser(firebaseUid: String) {
        FirebaseAuth.getInstance().deleteUser(firebaseUid)
    }
}
