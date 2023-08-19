package ru.melonhell.animatronics.core.models

import com.google.inject.AbstractModule
import com.google.inject.TypeLiteral
import com.google.inject.multibindings.Multibinder
import ru.melonhell.animatronics.core.config.JacksonSerializer
import ru.melonhell.animatronics.core.models.char.CharModelService
import ru.melonhell.animatronics.core.models.factory.AliasModelFactory
import ru.melonhell.animatronics.core.models.factory.ModelFactory
import ru.melonhell.animatronics.core.models.types.multi.MultiModelFactory
import ru.melonhell.animatronics.core.models.types.skull.SkullFactory

object ModelsModule : AbstractModule(){
    override fun configure() {
        bind(ModelService::class.java)
        bind(CharModelService::class.java)
        Multibinder.newSetBinder(binder(), object : TypeLiteral<ModelFactory<*>>() {}).apply {
            addBinding().to(AliasModelFactory::class.java)
            addBinding().to(MultiModelFactory::class.java)
            addBinding().to(SkullFactory::class.java)
        }
    }
}