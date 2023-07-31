package ru.melonhell.animatronics.core.config

import com.google.inject.AbstractModule
import com.google.inject.TypeLiteral
import com.google.inject.multibindings.Multibinder
import ru.melonhell.animatronics.core.config.serializers.PosRotSerializer
import ru.melonhell.animatronics.core.config.serializers.UvConverterSerializer
import ru.melonhell.animatronics.core.config.serializers.Vector3DSerializer
import ru.melonhell.animatronics.core.config.someShit.AnimationDataService


object ConfigModule : AbstractModule() {
    override fun configure() {
        bind(ConfigService::class.java)
        bind(AnimationDataService::class.java)
        bind(DataLib::class.java)

        Multibinder.newSetBinder(binder(), object : TypeLiteral<JacksonSerializer<*>>() {}).apply {
            addBinding().to(PosRotSerializer::class.java)
            addBinding().to(UvConverterSerializer::class.java)
            addBinding().to(Vector3DSerializer::class.java)
        }
    }
}