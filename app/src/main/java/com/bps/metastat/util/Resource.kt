package com.bps.metastat.util

sealed class Resource<T>(val data: T? = null, val message: String? = null) {
    class Idle<T> : Resource<T>()
    class Loading<T> : Resource<T>()
    class Success<T>(val value: T) : Resource<T>(data = value)
    class Error<T>(val err: String) : Resource<T>(message = err)
}
