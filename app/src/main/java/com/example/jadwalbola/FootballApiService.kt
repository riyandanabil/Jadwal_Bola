package com.example.jadwalbola

import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.Path


interface FootballApiService {
    @Headers("X-Auth-Token:d7db4edcc33e44cca113cc7e02944bcc")
    @GET("/v4/competitions/{id}/standings")
    suspend fun getUpcomingMatches(): MatchResponse

    @Headers("X-Auth-Token:d7db4edcc33e44cca113cc7e02944bcc")
    @GET("v4/matches/{id}")
    suspend fun getMatchDetail(@Path("id") matchId: Int): Match

}