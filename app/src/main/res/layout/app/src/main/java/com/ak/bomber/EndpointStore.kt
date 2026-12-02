package com.ak.bomber

data class Endpoint(val name: String, val url: String, val field: String)

object EndpointStore {
    val endpoints: List<Endpoint> = listOf(
        Endpoint("site1", "https://api.example1.com/otp/send", "phone"),
        Endpoint("site2", "https://api.example2.com/auth/send-otp", "mobile")
    )
}
