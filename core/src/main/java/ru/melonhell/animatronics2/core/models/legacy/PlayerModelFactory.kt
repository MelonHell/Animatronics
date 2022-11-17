package ru.melonhell.animatronics2.core.models.legacy

import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.config.mainConfig.MainConfig
import ru.melonhell.animatronics2.core.minecraft.data.AbsolutePosRot
import ru.melonhell.animatronics2.core.models.ModelService

@Component
class PlayerModelFactory(
    private val modelService: ModelService,
    private val mainConfig: MainConfig
) {
    fun create(location: AbsolutePosRot): PlayerModel {
        return PlayerModel(location, modelService, mainConfig)
    }
}