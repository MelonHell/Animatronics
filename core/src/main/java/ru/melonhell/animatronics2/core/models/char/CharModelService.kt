package ru.melonhell.animatronics2.core.models.char

import kotlinx.coroutines.*
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.config.someShit.MainConfigService
import ru.melonhell.animatronics2.core.utils.data.Transform
import ru.melonhell.animatronics2.core.utils.wrappers.WorldWrapper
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
                modelList.toList().forEach(CharModel::tick)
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

    fun create(world: WorldWrapper, location: Transform): CharModel =
        CharModel(world, location, this).apply { modelList.add(this) }

    fun remove(charModel: CharModel) {
        modelList.remove(charModel)
        charModel.remove()
    }

    fun createPlayer(world: WorldWrapper, location: Transform) = create(world, location).apply {
        val typeDir = mainConfigService.data.test.playerModel
        addPart("Head", modelService.createPart("head", world, location), "BodyTop")
        addPart("BodyBottom", modelService.createPart("$typeDir.bodyBottom", world, location))
        addPart("BodyTop", modelService.createPart("$typeDir.bodyTop", world, location), "BodyBottom")
        addPart("LeftLegTop", modelService.createPart("$typeDir.leftLegTop", world, location))
        addPart("LeftLegBottom", modelService.createPart("$typeDir.leftLegBottom", world, location), "LeftLegTop")
        addPart("RightLegTop", modelService.createPart("$typeDir.rightLegTop", world, location))
        addPart("RightLegBottom", modelService.createPart("$typeDir.rightLegBottom", world, location), "RightLegTop")
        addPart("LeftArmTop", modelService.createPart("$typeDir.leftArmTop", world, location), "BodyTop")
        addPart("LeftArmBottom", modelService.createPart("$typeDir.leftArmBottom", world, location), "LeftArmTop")
        addPart("RightArmTop", modelService.createPart("$typeDir.rightArmTop", world, location), "BodyTop")
        addPart("RightArmBottom", modelService.createPart("$typeDir.rightArmBottom", world, location), "RightArmTop")
        tick()
    }
}