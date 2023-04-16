package ru.melonhell.animatronics.core.models.char

import kotlinx.coroutines.*
import org.springframework.stereotype.Component
import ru.melonhell.animatronics.core.config.someShit.MainConfigService
import ru.melonhell.animatronics.core.models.ModelService
import ru.melonhell.uma.common.internal.core.utilts.data.math.Transform
import ru.melonhell.uma.common.internal.core.wrappers.UmaWorld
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

    fun create(world: UmaWorld, location: Transform): CharModel =
        CharModel(world, location, this).apply { modelList.add(this) }

    fun remove(charModel: CharModel) {
        modelList.remove(charModel)
        charModel.remove()
    }

    fun createPlayer(world: UmaWorld, location: Transform) = create(world, location).apply {
        addPart("Head", modelService.createPart("player.head", world, location), "BodyTop")
        addPart("BodyBottom", modelService.createPart("player.bodyBottom", world, location))
        addPart("BodyTop", modelService.createPart("player.bodyTop", world, location), "BodyBottom")
        addPart("LeftLegTop", modelService.createPart("player.leftLegTop", world, location))
        addPart("LeftLegBottom", modelService.createPart("player.leftLegBottom", world, location), "LeftLegTop")
        addPart("RightLegTop", modelService.createPart("player.rightLegTop", world, location))
        addPart("RightLegBottom", modelService.createPart("player.rightLegBottom", world, location), "RightLegTop")
        addPart("LeftArmTop", modelService.createPart("player.leftArmTop", world, location), "BodyTop")
        addPart("LeftArmBottom", modelService.createPart("player.leftArmBottom", world, location), "LeftArmTop")
        addPart("RightArmTop", modelService.createPart("player.rightArmTop", world, location), "BodyTop")
        addPart("RightArmBottom", modelService.createPart("player.rightArmBottom", world, location), "RightArmTop")
        tick()
    }
}