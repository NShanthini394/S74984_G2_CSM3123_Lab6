package my.edu.my.campusconnect.partC

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path

interface UserApi {

    // Get all users
    @GET("users")
    suspend fun getUsers(): List<User>

    // Get one user using ID
    @GET("users/{id}")
    suspend fun getUser(
        @Path("id") id: Int
    ): User

    // Callback version for testing
    @GET("users")
    fun getUsersCall(): Call<List<User>>
}