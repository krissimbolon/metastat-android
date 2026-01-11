package com.bps.metastat.data.model

data class LoginResponse(
    val token: String,
    val user: User
)

data class User(
    val id: Long,
    val email: String,
    val role: String
)
package com.bps.metastat.data.model

data class LoginResponse(
    val token: String,
    val userId: String
)
