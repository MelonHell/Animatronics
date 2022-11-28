package ru.melonhell.animatronics2.core.config.data.other

data class ProxyConf(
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