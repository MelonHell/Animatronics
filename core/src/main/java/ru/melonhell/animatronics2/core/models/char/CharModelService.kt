package ru.melonhell.animatronics2.core.models.char

import kotlinx.coroutines.*
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.config.someShit.MainConfigService
import ru.melonhell.animatronics2.core.minecraft.data.AbsolutePosRot
import ru.melonhell.animatronics2.core.models.ModelService
import javax.annotation.PreDestroy

@Component
class CharModelService(
    private val modelService: ModelService,
    private val mainConfigService: MainConfigService
) {
    private val modelList = ArrayList<CharModel>()
    private var destroyed = false

    init {
        CoroutineScope(Dispatchers.IO + CoroutineExceptionHandler { _, ex -> ex.printStackTrace() }).launch {
            while (!destroyed) {
                modelList.forEach(CharModel::tick)
                delay(50)
            }
        }
    }

    @PreDestroy
    fun destroy() {
        destroyed = true
        modelList.toList().forEach(CharModel::remove)
        modelList.clear()
    }
    fun create(location: AbsolutePosRot): CharModel = CharModel(location, this).apply { modelList.add(this) }

    fun remove(charModel: CharModel) {
        modelList.remove(charModel)
        charModel.remove()
    }

    fun createPlayer(location: AbsolutePosRot) = create(location).apply {
        val typeDir = mainConfigService.data.test.playerModel
        addPart("Head", modelService.createPart("head", location), "BodyTop")
        addPart("BodyBottom", modelService.createPart("$typeDir.bodyBottom", location))
        addPart("BodyTop", modelService.createPart("$typeDir.bodyTop", location), "BodyBottom")
        addPart("LeftLegTop", modelService.createPart("$typeDir.leftLegTop", location))
        addPart("LeftLegBottom", modelService.createPart("$typeDir.leftLegBottom", location), "LeftLegTop")
        addPart("RightLegTop", modelService.createPart("$typeDir.rightLegTop", location))
        addPart("RightLegBottom", modelService.createPart("$typeDir.rightLegBottom", location), "RightLegTop")
        addPart("LeftArmTop", modelService.createPart("$typeDir.leftArmTop", location), "BodyTop")
        addPart("LeftArmBottom", modelService.createPart("$typeDir.leftArmBottom", location), "LeftArmTop")
        addPart("RightArmTop", modelService.createPart("$typeDir.rightArmTop", location), "BodyTop")
        addPart("RightArmBottom", modelService.createPart("$typeDir.rightArmBottom", location), "RightArmTop")
        tick()
    }
}