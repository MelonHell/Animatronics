package ru.melonhell.animatronics.core.models.types.skull

import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import ru.melonhell.animatronics.core.models.SkinModel
import ru.melonhell.animatronics.core.models.stand.ModelStand
import ru.melonhell.animatronics.core.skinLib.uv.UvConverterData
import ru.melonhell.animatronics.core.skinLib.uv.UvSkinImage
import ru.melonhell.skinlib.SkinService
import ru.melonhell.skinlib.skinImage.SkinImage

abstract class AbstractSkull(
    private val skinService: SkinService,
    var uvConverterData: UvConverterData? = null
) : SkinModel {
    abstract val stand: ModelStand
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
        stand.remove()
    }

    companion object {
        const val DEFAULT_TEXTURE = "ewogICJ0aW1lc3RhbXAiIDogMTY4ODg5MTk2MTYzNCwKICAicHJvZmlsZUlkIiA6ICI0ODI1MmJmMjE0Yzk0Y2JjODZiMWRkNjgxNDA5NmYxNyIsCiAgInByb2ZpbGVOYW1lIiA6ICJNZWNoYW5pY2FsX2hpdmUiLAogICJzaWduYXR1cmVSZXF1aXJlZCIgOiB0cnVlLAogICJ0ZXh0dXJlcyIgOiB7CiAgICAiU0tJTiIgOiB7CiAgICAgICJ1cmwiIDogImh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZWRlNTRiODQ4M2RmMDA2OWFiYzNlYTZmMzA1MTQ0YTJiNmQyMmM1OGRlMDkzYzFmMGIwNDhiYmFkZDk2M2MyNyIsCiAgICAgICJtZXRhZGF0YSIgOiB7CiAgICAgICAgIm1vZGVsIiA6ICJzbGltIgogICAgICB9CiAgICB9CiAgfQp9"
    }
}