package com.learning.composebasics

import retrofit2.http.GET

interface PostApi {

    @GET("posts/1")
    suspend fun getPost(): Post

    @GET("posts")
    suspend fun getPosts(): List<Post>
}