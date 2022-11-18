package ru.melonhell.animatronics2.core.texture.skin.uploaders.mineskin

data class MineskinProxy(
    val type: Type,
    val host: String,
    val port: Int,
    val auth: Auth? = null
) {
    data class Auth(
        val username: String,
        val password: String
    )
    enum class Type{
        HTTP,
        HTTPS,
        SOCKS4,
        SOCKS5
    }
}