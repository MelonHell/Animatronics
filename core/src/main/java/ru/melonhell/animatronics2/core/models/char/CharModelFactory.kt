package ru.melonhell.animatronics2.core.models.char

import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.config.someShit.MainConfigService
import ru.melonhell.animatronics2.core.minecraft.data.AbsolutePosRot
import ru.melonhell.animatronics2.core.models.ModelService

@Component
class CharModelFactory(
    private val modelService: ModelService,
    private val mainConfigService: MainConfigService
) {
    fun create(location: AbsolutePosRot): CharModel {
        return CharModel(location)
    }

    fun createPlayer(location: AbsolutePosRot): CharModel {
        val charModel = CharModel(location)
        val typeDir = mainConfigService.data.test.playerModel
        charModel.addPart("head", modelService.createPart("head", location), "bodyTop")
        charModel.addPart("bodyBottom", modelService.createPart("$typeDir.bodyBottom", location))
        charModel.addPart("bodyTop", modelService.createPart("$typeDir.bodyTop", location), "bodyBottom")
        charModel.addPart("leftLegTop", modelService.createPart("$typeDir.leftLegTop", location))
        charModel.addPart("leftLegBottom", modelService.createPart("$typeDir.leftLegBottom", location), "leftLegTop")
        charModel.addPart("rightLegTop", modelService.createPart("$typeDir.rightLegTop", location))
        charModel.addPart("rightLegBottom", modelService.createPart("$typeDir.rightLegBottom", location), "rightLegTop")
        charModel.addPart("leftArmTop", modelService.createPart("$typeDir.leftArmTop", location), "bodyTop")
        charModel.addPart("leftArmBottom", modelService.createPart("$typeDir.leftArmBottom", location), "leftArmTop")
        charModel.addPart("rightArmTop", modelService.createPart("$typeDir.rightArmTop", location), "bodyTop")
        charModel.addPart("rightArmBottom", modelService.createPart("$typeDir.rightArmBottom", location), "rightArmTop")
        return charModel
    }
}