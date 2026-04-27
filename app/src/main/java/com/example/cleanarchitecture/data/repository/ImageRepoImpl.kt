package com.example.cleanarchitecture.data.repository

import com.example.cleanarchitecture.data.remote.RetrofitInstance
import com.example.cleanarchitecture.domain.model.DomainModel
import com.example.cleanarchitecture.domain.repository.ImagesRepository

class ImageRepoImpl : ImagesRepository {

    private val apiService by lazy { RetrofitInstance.getApiService() }

    override suspend fun getImages(query: String): Result<List<DomainModel>> {

        return try {
            val response = apiService.getImages(query = query)
            val listOfDomainModel = response.hits.map { DomainModel(imageUrl = it.largeImageURL) }
            Result.success(listOfDomainModel)
        } catch (e: Exception) {
            return Result.failure(e)
        }
    }
}