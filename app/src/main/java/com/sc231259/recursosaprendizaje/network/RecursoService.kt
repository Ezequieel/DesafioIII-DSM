package com.sc231259.recursosaprendizaje.network

import com.sc231259.recursosaprendizaje.model.Recurso
import retrofit2.Response
import retrofit2.http.*

interface RecursoService {

    @GET("recursos")
    suspend fun listarRecursos(): Response<List<Recurso>>

    @GET("recursos/{id}")
    suspend fun obtenerPorId(@Path("id") id: String): Response<Recurso>

    @POST("recursos")
    suspend fun agregarRecurso(@Body recurso: Recurso): Response<Recurso>

    @PUT("recursos/{id}")
    suspend fun modificarRecurso(@Path("id") id: String, @Body recurso: Recurso): Response<Recurso>

    @DELETE("recursos/{id}")
    suspend fun eliminarRecurso(@Path("id") id: String): Response<Unit>
}
