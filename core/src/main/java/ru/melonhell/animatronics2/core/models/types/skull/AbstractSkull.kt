package ru.melonhell.animatronics2.core.models.types.skull

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import ru.melonhell.animatronics2.core.models.SkinModel
import ru.melonhell.animatronics2.core.models.stand.ModelStand
import ru.melonhell.animatronics2.core.texture.skin.SkinService
import ru.melonhell.animatronics2.core.texture.skin.skinImage.Skin
import ru.melonhell.animatronics2.core.texture.uv.UvConverterData

abstract class AbstractSkull(
    private val skinService: SkinService,
    var uvConverterData: UvConverterData? = null
) : SkinModel {
    abstract val stand: ModelStand
    abstract var texture: String?
    override var skin: Skin? = null
        set(value) {
            field = value
            if (value != null) {
                CoroutineScope(Dispatchers.IO).launch {
                    val texture = skinService.getTexture(value, uvConverterData)
                    this@AbstractSkull.texture = texture
                }
            } else {
                this.texture = null
            }
        }

    override fun remove() {
        stand.remove()
    }
}