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
        charModel.addPart("Head", modelService.createPart("head", location), "BodyTop")
        charModel.addPart("BodyBottom", modelService.createPart("$typeDir.bodyBottom", location))
        charModel.addPart("BodyTop", modelService.createPart("$typeDir.bodyTop", location), "BodyBottom")
        charModel.addPart("LeftLegTop", modelService.createPart("$typeDir.leftLegTop", location))
        charModel.addPart("LeftLegBottom", modelService.createPart("$typeDir.leftLegBottom", location), "LeftLegTop")
        charModel.addPart("RightLegTop", modelService.createPart("$typeDir.rightLegTop", location))
        charModel.addPart("RightLegBottom", modelService.createPart("$typeDir.rightLegBottom", location), "RightLegTop")
        charModel.addPart("LeftArmTop", modelService.createPart("$typeDir.leftArmTop", location), "BodyTop")
        charModel.addPart("LeftArmBottom", modelService.createPart("$typeDir.leftArmBottom", location), "LeftArmTop")
        charModel.addPart("RightArmTop", modelService.createPart("$typeDir.rightArmTop", location), "BodyTop")
        charModel.addPart("RightArmBottom", modelService.createPart("$typeDir.rightArmBottom", location), "RightArmTop")
        return charModel
    }
}