package ru.melonhell.animatronics2.bukkit.parts.factory

import org.springframework.core.ResolvableType
import ru.melonhell.animatronics2.bukkit.parts.config.BaseBodyPartConf

@Suppress("UNCHECKED_CAST")
abstract class AbstractPartFactory<CONF : BaseBodyPartConf> : PartFactory<CONF> {
    final override val type: Class<CONF>


    init {
        val resolvable = ResolvableType.forClass(AbstractPartFactory::class.java, javaClass)
        type = resolvable.generics[0].resolve() as Class<CONF>
    }
}