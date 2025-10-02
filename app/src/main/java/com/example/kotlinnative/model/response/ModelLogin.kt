package com.example.kotlinnative.model.response

import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.core.JsonParser
import com.fasterxml.jackson.databind.DeserializationContext
import com.fasterxml.jackson.databind.JsonDeserializer
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.annotation.JsonDeserialize

data class ModelLogin(
    @JsonProperty("data")
    @JsonDeserialize(using = DataDeserializer::class)
    val data: Data? = null,
    @JsonProperty("code")
    val code: Int? = null,
    @JsonProperty("mess")
    val mess: String? = null,
    @JsonProperty("meta")
    val meta: List<Any>? = null,
    val totalData: Int? = null
)

data class Data(
    @JsonProperty("id")
    val id: Int? = null,
    @JsonProperty("phone")
    val phone: String? = null,
    @JsonProperty("name")
    val name: String? = null,
    @JsonProperty("email")
    val email: String? = null,
    @JsonProperty("code_otp")
    val codeOtp: String? = null,
    @JsonProperty("password")
    val password: String? = null,
    @JsonProperty("status")
    val status: String? = null,
    @JsonProperty("created_at")
    val createdAt: String? = null,
    @JsonProperty("token")
    val token: String? = null,
    @JsonProperty("token_device")
    val tokenDevice: String? = null,
    @JsonProperty("grant_permission")
    val grantPermission: Int? = null
)

class DataDeserializer : JsonDeserializer<Data?>() {
    override fun deserialize(p: JsonParser, ctxt: DeserializationContext): Data? {
        val node: JsonNode = p.codec.readTree(p)

        return if (node.isArray) {
            null
        } else {
            p.codec.treeToValue(node, Data::class.java)
        }
    }
}


