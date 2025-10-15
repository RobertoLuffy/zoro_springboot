package com.example.zoro.zoro.user

import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/users")
class UserController (private val repo: UserRepository) {

    fun getAllUsers() = repo.findAll()

    fun createUser(@RequestBody user: User) = repo.save(user)
}