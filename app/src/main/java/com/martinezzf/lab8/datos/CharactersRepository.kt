package com.martinezzf.lab8.datos

import android.app.Application
import android.util.Log
import com.martinezzf.lab8.datos.remote.ApiService
import com.martinezzf.lab8.datos.remote.CharacterDto
import com.martinezzf.lab8.datos.remote.RetrofitClient

class CharactersRepository(app: Application) {

    private val db = AppDatabase.get(app)
    private val dao = db.characterDao()
    private val api = RetrofitClient.create(ApiService::class.java)

    suspend fun getAll(): List<CharacterEntity> {
        val cached = dao.getAll()
        if (cached.isNotEmpty()) {
            Log.d("CharsRepo", "Serving from Room: ${cached.size}")
            return cached
        }

        Log.d("CharsRepo", "Room vacío, solicitando API…")
        val apiResp = api.getCharacters() // 20 por defecto
        val entities: List<CharacterEntity> = apiResp.results.map { dto: CharacterDto ->
            CharacterEntity(
                id = dto.id,
                name = dto.name,
                status = dto.status,
                species = dto.species,
                gender = dto.gender,
                image = dto.image
            )
        }

        dao.insertAll(entities)
        Log.d("CharsRepo", "Persistidos ${entities.size}")
        return entities
    }

    suspend fun getById(id: Int): CharacterEntity? {
        return dao.getById(id)
    }
}
