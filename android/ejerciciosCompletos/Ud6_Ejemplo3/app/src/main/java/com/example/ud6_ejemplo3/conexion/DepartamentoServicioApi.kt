package com.example.ud6_ejemplo3.conexion

import com.example.ud6_ejemplo3.modelo.Departamento
import com.example.ud6_ejemplo3.modelo.Trabajador
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface DepartamentoServicioApi {
    @GET("departamento")
    suspend fun obtenerDepartamento(): Departamento

    @PUT("Departamento/{id}")
    suspend fun actualizarDepartamento(
        @Path("id") id: String,
        @Body Departamento: Departamento
    ): Departamento
}