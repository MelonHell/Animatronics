package ru.melonhell.animatronics2.core.models.factory

import org.springframework.core.ResolvableType
import ru.melonhell.animatronics2.core.config.data.models.BasePartConf

@Suppress("UNCHECKED_CAST")
abstract class AbstractModelFactory<CONF : BasePartConf> : ModelFactory<CONF> {
    final override val type: Class<CONF>


    init {
        val resolvable = ResolvableType.forClass(AbstractModelFactory::class.java, javaClass)
        type = resolvable.generics[0].resolve() as Class<CONF>
    }
}