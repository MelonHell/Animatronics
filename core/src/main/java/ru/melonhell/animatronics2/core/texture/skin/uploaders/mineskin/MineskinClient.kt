package ru.melonhell.animatronics2.core.texture.skin.uploaders.mineskin

import com.fasterxml.jackson.core.JsonProcessingException
import com.fasterxml.jackson.databind.DeserializationFeature
import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.databind.json.JsonMapper
import com.fasterxml.jackson.module.kotlin.registerKotlinModule
import com.google.common.base.Preconditions
import org.jsoup.Connection
import org.jsoup.Jsoup
import ru.melonhell.animatronics2.core.texture.skin.uploaders.mineskin.data.Skin
import java.awt.image.RenderedImage
import java.io.*
import java.util.*
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import java.util.concurrent.Executors
import javax.imageio.ImageIO

class MineskinClient(
    private val requestExecutor: Executor = Executors.newSingleThreadExecutor(),
    private val userAgent: String = "MineSkin-JavaClient",
    private val apiKey: String? = null
) {
    var nextRequest: Long = 0
        private set

    private fun generateRequest(endpoint: String): Connection {
        val connection = Jsoup.connect("$API_BASE/generate$endpoint")
            .method(Connection.Method.POST)
            .userAgent(userAgent)
            .ignoreContentType(true)
            .ignoreHttpErrors(true)
            .timeout(30000)
        if (apiKey != null) {
            connection.header("Authorization", "Bearer $apiKey")
        }
        return connection
    }

    private fun getRequest(endpoint: String): Connection {
        return Jsoup.connect("$API_BASE/get$endpoint")
            .method(Connection.Method.GET)
            .userAgent(userAgent)
            .ignoreContentType(true)
            .ignoreHttpErrors(true)
            .timeout(5000)
    }

    fun getId(id: Long): CompletableFuture<Skin> {
        return CompletableFuture.supplyAsync(
            {
                try {
                    val connection = getRequest("/id/$id")
                    return@supplyAsync handleResponse(connection.execute().body())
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
                    return@supplyAsync handleResponse(connection.execute().body())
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
                        .header("Content-Type", "application/json")
                        .requestBody(body.toString())
                    return@supplyAsync handleResponse(connection.execute().body())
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
                    val connection =
                        generateRequest("/upload") // It really doesn't like setting a content-type header here for some reason
                            .data("file", name, inputStream)
                    options.addAsData(connection)
                    return@supplyAsync handleResponse(connection.execute().body())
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
                        .header("Content-Type", "application/json")
                        .requestBody(body.toString())
                    return@supplyAsync handleResponse(connection.execute().body())
                } catch (e: Exception) {
                    throw RuntimeException(e)
                }
            }, requestExecutor
        )
    }

    @Throws(MineskinException::class, JsonProcessingException::class)
    fun handleResponse(body: String?): Skin {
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