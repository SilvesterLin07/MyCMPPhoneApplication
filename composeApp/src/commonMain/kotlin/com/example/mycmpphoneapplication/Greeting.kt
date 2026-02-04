package com.example.mycmpphoneapplication

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable
data class Post(val userId: Int, val id: Int, val title: String, val body: String)

class Greeting {
    private val client = HttpClient {
        install(ContentNegotiation) {
            json(Json { 
                prettyPrint = true
                isLenient = true
                ignoreUnknownKeys = true 
            })
        }
    }

    suspend fun greet(): String {
        return try {
            val randomPostId = (1..100).random()
            val post = client.get("https://jsonplaceholder.typicode.com/posts/$randomPostId").body<Post>()
            "Fetched Post #${post.id}: ${post.title}"
        } catch (e: Exception) {
            "Error: ${e.message}"
        }
    }
}
