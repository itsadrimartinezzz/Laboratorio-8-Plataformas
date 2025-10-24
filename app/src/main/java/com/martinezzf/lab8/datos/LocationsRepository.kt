package com.martinezzf.lab8.datos

import android.app.Application
import android.util.Log
import com.martinezzf.lab8.datos.remote.ApiService
import com.martinezzf.lab8.datos.remote.LocationDto
import com.martinezzf.lab8.datos.remote.RetrofitClient

class LocationsRepository(app: Application) {

    private val db = AppDatabase.get(app)
    private val dao = db.locationDao()
    private val api = RetrofitClient.create(ApiService::class.java)

    suspend fun getAll(): List<LocationEntity> {
        val cached = dao.getAll()
        if (cached.isNotEmpty()) {
            Log.d("LocsRepo", "Serving from Room: ${cached.size}")
            return cached
        }

        Log.d("LocsRepo", "Room vacío (locations), solicitando API…")
        val apiResp = api.getLocations()
        val entities: List<LocationEntity> = apiResp.results.map { dto: LocationDto ->
            LocationEntity(
                id = dto.id,
                name = dto.name,
                type = dto.type,
                dimension = dto.dimension
            )
        }

        dao.insertAll(entities)
        Log.d("LocsRepo", "Persistidos ${entities.size}")
        return entities
    }

    suspend fun getById(id: Int): LocationEntity? {
        return dao.getById(id)
    }
}
