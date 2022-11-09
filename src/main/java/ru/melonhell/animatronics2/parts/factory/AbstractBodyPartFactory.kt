package ru.melonhell.animatronics2.parts.factory

import org.springframework.core.ResolvableType
import ru.melonhell.animatronics2.parts.config.BaseBodyPartConf

@Suppress("UNCHECKED_CAST")
abstract class AbstractBodyPartFactory<CONF : BaseBodyPartConf> : IBodyPartFactory<CONF> {
    final override val type: Class<CONF>


    init {
        val resolvable = ResolvableType.forClass(AbstractBodyPartFactory::class.java, javaClass)
        type = resolvable.generics[0].resolve() as Class<CONF>
    }
}