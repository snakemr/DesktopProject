package data

//import io.ktor.client.HttpClient
//import io.ktor.client.call.body
//import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
//import io.ktor.client.plugins.defaultRequest
//import io.ktor.client.request.get
//import io.ktor.serialization.gson.gson
//
//private val client by lazy {
//    HttpClient {
//        install(ContentNegotiation) {
//            gson()
//        }
//        defaultRequest {
//            url("https://example.com/")
//        }
//    }
//}
//
//suspend fun response(): String = client.get("").body()