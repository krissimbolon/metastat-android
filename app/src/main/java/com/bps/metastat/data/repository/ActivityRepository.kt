package com.bps.metastat.data.repository

import com.bps.metastat.data.model.ActivityResponse
import com.bps.metastat.data.model.PagedResponse
import com.bps.metastat.data.remote.ApiService
import com.bps.metastat.util.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ActivityRepository @Inject constructor(
    private val apiService: ApiService
) {
    fun getActivities(
        page: Int = 0,
        size: Int = 20,
        domainId: Long? = null,
        subjectId: Long? = null,
        year: Int? = null,
        search: String? = null
    ): Flow<Resource<PagedResponse<ActivityResponse>>> = flow {
        try {
            emit(Resource.Loading())
            val response = apiService.getActivities(page, size, domainId, subjectId, year, search)
            
            if (response.success && response.data != null) {
                emit(Resource.Success(response.data))
            } else {
                emit(Resource.Error(response.message ?: "Failed to fetch activities"))
            }
        } catch (e: HttpException) {
            emit(Resource.Error(e.localizedMessage ?: "Network error occurred"))
        } catch (e: IOException) {
            emit(Resource.Error("Couldn't reach server. Check your internet connection."))
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "An unexpected error occurred"))
        }
    }

    fun getActivityDetail(id: Long): Flow<Resource<ActivityResponse>> = flow {
        try {
            emit(Resource.Loading())
            val response = apiService.getActivityDetail(id)
            
            if (response.success && response.data != null) {
                emit(Resource.Success(response.data))
            } else {
                emit(Resource.Error(response.message ?: "Failed to fetch activity detail"))
            }
        } catch (e: HttpException) {
            emit(Resource.Error(e.localizedMessage ?: "Network error occurred"))
        } catch (e: IOException) {
            emit(Resource.Error("Couldn't reach server. Check your internet connection."))
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "An unexpected error occurred"))
        }
    }
}
