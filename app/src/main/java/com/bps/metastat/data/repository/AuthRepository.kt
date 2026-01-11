package com.bps.metastat.data.repository

import com.bps.metastat.data.local.TokenManager
import com.bps.metastat.data.model.LoginRequest
import com.bps.metastat.data.model.LoginResponse
import com.bps.metastat.data.remote.ApiService
import com.bps.metastat.util.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepository @Inject constructor(
    private val apiService: ApiService,
    private val tokenManager: TokenManager
) {
    fun login(request: LoginRequest): Flow<Resource<LoginResponse>> = flow {
        try {
            emit(Resource.Loading())
            val response = apiService.login(request)
            
            if (response.success && response.data != null) {
                // Save token and user data
                tokenManager.saveToken(response.data.token)
                tokenManager.saveUserData(
                    userId = response.data.user.id,
                    email = response.data.user.email,
                    role = response.data.user.role
                )
                emit(Resource.Success(response.data))
            } else {
                emit(Resource.Error(response.message ?: "Login failed"))
            }
        } catch (e: HttpException) {
            emit(Resource.Error(e.localizedMessage ?: "Network error occurred"))
        } catch (e: IOException) {
            emit(Resource.Error("Couldn't reach server. Check your internet connection."))
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "An unexpected error occurred"))
        }
    }

    suspend fun logout() {
        tokenManager.clearAll()
    }

    fun isLoggedIn(): Flow<Boolean> = flow {
        tokenManager.getToken().collect { token ->
            emit(!token.isNullOrBlank())
        }
    }
}
