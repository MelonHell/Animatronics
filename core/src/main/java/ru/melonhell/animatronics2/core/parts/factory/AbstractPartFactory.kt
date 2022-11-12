package ru.melonhell.animatronics2.core.parts.factory

import org.springframework.core.ResolvableType
import ru.melonhell.animatronics2.core.config.data.parts.BasePartConf

@Suppress("UNCHECKED_CAST")
abstract class AbstractPartFactory<CONF : BasePartConf> : PartFactory<CONF> {
    final override val type: Class<CONF>


    init {
        val resolvable = ResolvableType.forClass(AbstractPartFactory::class.java, javaClass)
        type = resolvable.generics[0].resolve() as Class<CONF>
    }
}