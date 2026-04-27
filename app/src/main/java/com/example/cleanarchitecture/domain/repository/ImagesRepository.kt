package com.example.cleanarchitecture.domain.repository

import com.example.cleanarchitecture.domain.model.DomainModel

interface ImagesRepository {

    suspend fun getImages(query: String): Result<List<DomainModel>>
}