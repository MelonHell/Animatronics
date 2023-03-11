package ru.melonhell.animatronics2.bukkit.utils.stat

import com.google.common.collect.ForwardingMultimap
import org.bukkit.entity.Player
import org.bukkit.inventory.meta.SkullMeta
import java.util.*

object NmsUtils {
    // GameProfile
    private val gameProfileClass = Class.forName("com.mojang.authlib.GameProfile")
    private val gameProfileConstructor = gameProfileClass.getConstructor(UUID::class.java, String::class.java)
    private val gameProfileGetPropertiesMethod = gameProfileClass.getMethod("getProperties")

    // Property
    private val propertyClass = Class.forName("com.mojang.authlib.properties.Property")
    private val propertyConstructor = propertyClass.getConstructor(String::class.java, String::class.java)


    @Suppress("UNCHECKED_CAST")
    fun gameProfileGetProperties(gameProfile: Any): ForwardingMultimap<String, Any> {
        return gameProfileGetPropertiesMethod.invoke(gameProfile) as ForwardingMultimap<String, Any>
    }

    fun newGameProfile(uuid: UUID?, name: String?): Any {
        return gameProfileConstructor.newInstance(uuid, name)
    }

    fun newProperty(name: String, value: String): Any {
        return propertyConstructor.newInstance(name, value)
    }

    fun SkullMeta.setProfile(gameProfile: Any) {
        try {
            val metaSetProfileMethod = javaClass.getDeclaredMethod("setProfile", gameProfileClass)
            metaSetProfileMethod.isAccessible = true
            metaSetProfileMethod.invoke(this, gameProfile)
        } catch (ex: Exception) {
            val metaProfileField = javaClass.getDeclaredField("profile")
            metaProfileField.isAccessible = true
            metaProfileField[this] = gameProfile
        }
    }

    fun Player.getProfile(): Any {
        return javaClass.getMethod("getProfile").invoke(this)
    }
}