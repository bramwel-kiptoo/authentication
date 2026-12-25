import com.example.authentication.domain.model.User

sealed interface AuthResult{
    data class Success(
        val message: String,
        val user: User? = null
    ): AuthResult
    data class Failure(
        val message: String
    ): AuthResult
}