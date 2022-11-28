package ru.melonhell.animatronics2.core.texture.skin.uploaders.mineskin

import com.fasterxml.jackson.core.JsonProcessingException
import com.fasterxml.jackson.databind.DeserializationFeature
import com.fasterxml.jackson.databind.json.JsonMapper
import com.fasterxml.jackson.module.kotlin.registerKotlinModule
import com.google.common.base.Preconditions
import org.apache.http.HttpHost
import org.apache.http.auth.AuthScope
import org.apache.http.auth.UsernamePasswordCredentials
import org.apache.http.client.CredentialsProvider
import org.apache.http.client.entity.EntityBuilder
import org.apache.http.client.methods.HttpGet
import org.apache.http.client.methods.HttpPost
import org.apache.http.client.methods.HttpRequestBase
import org.apache.http.config.Registry
import org.apache.http.config.RegistryBuilder
import org.apache.http.conn.socket.ConnectionSocketFactory
import org.apache.http.conn.socket.PlainConnectionSocketFactory
import org.apache.http.conn.ssl.SSLConnectionSocketFactory
import org.apache.http.conn.ssl.TrustAllStrategy
import org.apache.http.entity.ContentType
import org.apache.http.entity.mime.MultipartEntityBuilder
import org.apache.http.impl.client.BasicCredentialsProvider
import org.apache.http.impl.client.CloseableHttpClient
import org.apache.http.impl.client.HttpClients
import org.apache.http.impl.conn.PoolingHttpClientConnectionManager
import org.apache.http.protocol.HttpContext
import org.apache.http.ssl.SSLContexts
import org.apache.http.util.EntityUtils
import ru.melonhell.animatronics2.core.config.data.other.ProxyConf
import ru.melonhell.animatronics2.core.texture.skin.uploaders.mineskin.data.Skin
import java.awt.image.RenderedImage
import java.io.*
import java.net.InetSocketAddress
import java.net.Proxy
import java.net.Socket
import java.util.*
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import java.util.concurrent.Executors
import javax.imageio.ImageIO


class MineskinClient(
    private val userAgent: String = "MineSkin-JavaClient",
    private val apiKey: String? = null,
    private val proxyConf: ProxyConf? = null,
    private val requestExecutor: Executor = Executors.newSingleThreadExecutor(),
) {
    private val httpClient: CloseableHttpClient

    init {
        val builder = HttpClients.custom()
        builder.setUserAgent(userAgent)
        val sslContext = SSLContexts.custom().loadTrustMaterial(TrustAllStrategy()).build()
        builder.setSSLContext(sslContext)
        if (proxyConf != null) {
            if (proxyConf.type == ProxyConf.Type.HTTP || proxyConf.type == ProxyConf.Type.HTTPS) {
                builder.setProxy(HttpHost(proxyConf.host, proxyConf.port, proxyConf.type.name))
                if (proxyConf.auth != null) {
                    val credentialsProvider: CredentialsProvider = BasicCredentialsProvider()
                    credentialsProvider.setCredentials(
                        AuthScope(proxyConf.host, proxyConf.port),
                        UsernamePasswordCredentials(proxyConf.auth.username, proxyConf.auth.password)
                    )
                    builder.setDefaultCredentialsProvider(credentialsProvider)
                }
            } else if (proxyConf.type == ProxyConf.Type.SOCKS4 || proxyConf.type == ProxyConf.Type.SOCKS5) {
                val reg: Registry<ConnectionSocketFactory> =
                    RegistryBuilder.create<ConnectionSocketFactory>()
                        .register("http", object : PlainConnectionSocketFactory() {
                            override fun createSocket(context: HttpContext?): Socket {
                                val proxy = Proxy(Proxy.Type.SOCKS, InetSocketAddress(proxyConf.host, proxyConf.port))
                                return Socket(proxy)
                            }
                        })
                        .register("https", object : SSLConnectionSocketFactory(sslContext) {
                            override fun createSocket(context: HttpContext?): Socket {
                                val proxy = Proxy(Proxy.Type.SOCKS, InetSocketAddress(proxyConf.host, proxyConf.port))
                                return Socket(proxy)
                            }
                        }).build()
                builder.setConnectionManager(PoolingHttpClientConnectionManager(reg))
            }
        }
        httpClient = builder.build()
    }

    var nextRequest: Long = 0
        private set

    fun getIp(): String {
        return EntityUtils.toString(httpClient.execute(HttpGet("https://httpbin.org/ip")).entity)
    }

    private fun generateRequest(endpoint: String): HttpPost {
        val post = HttpPost("$API_BASE/generate$endpoint")
        if (apiKey != null) {
            post.addHeader("Authorization", "Bearer $apiKey")
        }
        return post
    }

    private fun getRequest(endpoint: String): HttpGet {
        return HttpGet("$API_BASE/get$endpoint")
    }

    fun getId(id: Long): CompletableFuture<Skin> {
        return CompletableFuture.supplyAsync(
            {
                try {
                    val connection = getRequest("/id/$id")
                    return@supplyAsync handleResponse(connection)
                } catch (e: Exception) {
                    throw RuntimeException(e)
                }
            }, requestExecutor
        )
    }

    fun getUuid(uuid: UUID): CompletableFuture<Skin> {
        return CompletableFuture.supplyAsync(
            {
                try {
                    val connection = getRequest("/uuid/$uuid")
                    return@supplyAsync handleResponse(connection)
                } catch (e: Exception) {
                    throw RuntimeException(e)
                }
            }, requestExecutor
        )
    }

    /**
     * Generates skin data from an URL
     */
    @JvmOverloads
    fun generateUrl(url: String?, options: SkinOptions = SkinOptions()): CompletableFuture<Skin> {
        Preconditions.checkNotNull(url)
        Preconditions.checkNotNull(options)
        return CompletableFuture.supplyAsync(
            {
                try {
                    if (System.currentTimeMillis() < nextRequest) {
                        val delay = nextRequest - System.currentTimeMillis()
                        Thread.sleep(delay + 1000)
                    }
                    val body = options.toJson()
                    body.put("url", url)
                    val connection = generateRequest("/url")
                    connection.addHeader("Content-Type", "application/json")
                    val entityBuilder = EntityBuilder.create()
                    entityBuilder.text = body.toString()
                    connection.entity = entityBuilder.build()
                    return@supplyAsync handleResponse(connection)
                } catch (e: Exception) {
                    throw RuntimeException(e)
                }
            }, requestExecutor
        )
    }

    @JvmOverloads
    fun generateUpload(
        inputStream: InputStream,
        options: SkinOptions = SkinOptions(),
        name: String = options.name + ".png"
    ): CompletableFuture<Skin> {
        return CompletableFuture.supplyAsync(
            {
                try {
                    if (System.currentTimeMillis() < nextRequest) {
                        val delay = nextRequest - System.currentTimeMillis()
                        Thread.sleep(delay + 1000)
                    }
                    val connection = generateRequest("/upload")
                    val entityBuilder: MultipartEntityBuilder = MultipartEntityBuilder.create()
                    entityBuilder.addBinaryBody("file", inputStream, ContentType.IMAGE_PNG, name)
                    options.addAsData(entityBuilder)
                    connection.entity = entityBuilder.build()
                    return@supplyAsync handleResponse(connection)
                } catch (e: Exception) {
                    throw RuntimeException(e)
                }
            }, requestExecutor
        )
    }

    /**
     * Uploads and generates skin data from a local file (with default options)
     */
    @JvmOverloads
    @Throws(FileNotFoundException::class)
    fun generateUpload(file: File, options: SkinOptions = SkinOptions()): CompletableFuture<Skin> {
        Preconditions.checkNotNull(file)
        Preconditions.checkNotNull(options)
        return generateUpload(FileInputStream(file), options, file.name)
    }

    /**
     * Uploads and generates skin data from a RenderedImage object (with default options)
     */
    @JvmOverloads
    @Throws(IOException::class)
    fun generateUpload(
        image: RenderedImage?,
        options: SkinOptions = SkinOptions()
    ): CompletableFuture<Skin> {
        Preconditions.checkNotNull(image)
        Preconditions.checkNotNull(options)
        val baos = ByteArrayOutputStream()
        ImageIO.write(image, "png", baos)
        return generateUpload(ByteArrayInputStream(baos.toByteArray()), options)
    }

    /**
     * Loads skin data from an existing player
     */
    @JvmOverloads
    fun generateUser(uuid: UUID, options: SkinOptions = SkinOptions()): CompletableFuture<Skin> {
        Preconditions.checkNotNull(uuid)
        Preconditions.checkNotNull(options)
        return CompletableFuture.supplyAsync(
            {
                try {
                    if (System.currentTimeMillis() < nextRequest) {
                        val delay = nextRequest - System.currentTimeMillis()
                        Thread.sleep(delay + 1000)
                    }
                    val body = options.toJson()
                    body.put("uuid", uuid.toString())
                    val connection = generateRequest("/user")
                    connection.addHeader("Content-Type", "application/json")
                    val entityBuilder = EntityBuilder.create()
                    entityBuilder.text = body.toString()
                    connection.entity = entityBuilder.build()
                    return@supplyAsync handleResponse(connection)
                } catch (e: Exception) {
                    throw RuntimeException(e)
                }
            }, requestExecutor
        )
    }

    @Throws(MineskinException::class, JsonProcessingException::class)
    fun handleResponse(connection: HttpRequestBase): Skin {
        val body = EntityUtils.toString(httpClient.execute(connection).entity)
        val jsonNode = mapper.readTree(body)
        if (jsonNode.has("error")) throw MineskinException(jsonNode["error"].asText())
        val skin = mapper.convertValue(jsonNode, Skin::class.java)
        nextRequest =
            System.currentTimeMillis() + (skin.delayInfo.millis + if (apiKey == null) 10_000 else 100).toLong()
        return skin
    }

    companion object {
        private const val API_BASE = "https://api.mineskin.org"
        val mapper = JsonMapper().apply {
            registerKotlinModule()
            configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
        }
    }
}