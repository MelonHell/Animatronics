package ru.melonhell.animatronics.core.models.types.standSkull

import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import ru.melonhell.animatronics.core.models.SkinModel
import ru.melonhell.animatronics.core.models.entity.ModelItemDisplay
import ru.melonhell.animatronics.core.skinLib.uv.UvConverterData
import ru.melonhell.animatronics.core.skinLib.uv.UvSkinImage
import ru.melonhell.skinlib.SkinService
import ru.melonhell.skinlib.skinImage.SkinImage

abstract class AbstractSkull(
    private val skinService: SkinService,
    private var uvConverterData: UvConverterData? = null
) : SkinModel {
    abstract val entity: ModelItemDisplay
    abstract var texture: String?
    override var skin: SkinImage? = null
        set(value) {
            field = value
            if (value != null) {
                CoroutineScope(Dispatchers.IO + CoroutineExceptionHandler { _, ex -> ex.printStackTrace() }).launch {
                    val texture = skinService.getSkinTexture(UvSkinImage(value, uvConverterData))
                    this@AbstractSkull.texture = texture
                }
            } else {
                this.texture = null
            }
        }

    override fun remove() {
        entity.remove()
    }
}