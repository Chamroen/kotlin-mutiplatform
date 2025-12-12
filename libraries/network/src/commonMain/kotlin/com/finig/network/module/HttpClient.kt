package com.finig.network.module

import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.DEFAULT
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.http.HttpHeaders
import io.ktor.serialization.kotlinx.json.json

import io.ktor.client.call.*
import io.ktor.client.request.*
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.serialization.json.Json

class NetworkModule(val baseUrl: String) {
    val httpClient: HttpClient = HttpClient {
        val json = Json {
            prettyPrint = true
            ignoreUnknownKeys = true
        }
        install(ContentNegotiation) {
            json(json)
        }
        install(Logging) {
            logger = Logger.DEFAULT
            level = LogLevel.ALL
            sanitizeHeader { header ->
                header == HttpHeaders.Authorization
            }
        }
    }

    // GET request helper
    suspend inline fun <reified T> get(path: String): T {
        return httpClient.get(baseUrl + path).body()
    }

    // POST request helper
    suspend inline fun <reified T> post(path: String, body: Any): T {
        return httpClient.post(baseUrl + path) {
            contentType(ContentType.Application.Json)
            setBody(body)
        }.body()
    }
}