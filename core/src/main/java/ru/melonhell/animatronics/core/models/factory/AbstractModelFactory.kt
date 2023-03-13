package ru.melonhell.animatronics.core.models.factory

import org.springframework.core.ResolvableType
import ru.melonhell.animatronics.core.config.data.models.ModelConf

@Suppress("UNCHECKED_CAST")
abstract class AbstractModelFactory<CONF : ModelConf> : ModelFactory<CONF> {
    final override val type: Class<CONF>

    init {
        val resolvable = ResolvableType.forClass(AbstractModelFactory::class.java, javaClass)
        type = resolvable.generics[0].resolve() as Class<CONF>
    }
}