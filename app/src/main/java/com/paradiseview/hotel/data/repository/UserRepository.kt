package com.paradiseview.hotel.data.repository

import com.paradiseview.hotel.data.local.UserDao
import com.paradiseview.hotel.data.model.User

class UserRepository(private val userDao: UserDao) {

    suspend fun login(email: String, passwordHash: String): User? =
        userDao.login(email, passwordHash)

    suspend fun register(user: User): Boolean {
        return try {
            val exists = userDao.emailExists(user.email)
            if (exists > 0) false
            else {
                userDao.insert(user)
                true
            }
        } catch (e: Exception) {
            false
        }
    }

    suspend fun getUserById(id: String): User? = userDao.getUserById(id)

    suspend fun getUserByEmail(email: String): User? = userDao.getUserByEmail(email)

    suspend fun updateUser(user: User) = userDao.update(user)
}
