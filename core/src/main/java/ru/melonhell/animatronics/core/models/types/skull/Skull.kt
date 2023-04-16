package ru.melonhell.animatronics.core.models.types.skull

import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import ru.melonhell.animatronics.core.craft.entity.ItemDisplayWrapper
import ru.melonhell.animatronics.core.craft.entity.ItemDisplayWrapperFactory
import ru.melonhell.animatronics.core.craft.wrappers.ItemStackFactory
import ru.melonhell.animatronics.core.models.SkinModel
import ru.melonhell.animatronics.core.skinLib.uv.UvConverterData
import ru.melonhell.animatronics.core.skinLib.uv.UvSkinImage
import ru.melonhell.skinlib.SkinService
import ru.melonhell.skinlib.skinImage.SkinImage
import ru.melonhell.uma.common.internal.core.utilts.data.math.QuaternionRotation
import ru.melonhell.uma.common.internal.core.utilts.data.math.Transform
import ru.melonhell.uma.common.internal.core.utilts.data.math.Vector3D
import ru.melonhell.uma.common.internal.core.wrappers.UmaWorld

class Skull(
    modelStandFactory: ItemDisplayWrapperFactory,
    private val skinService: SkinService,
    private val itemStackFactory: ItemStackFactory,
    override val world: UmaWorld,
    override var position: Transform,
    override var center: Vector3D,
    override var offset: Transform,
    private var scale: Vector3D,
    private val uvConverterData: UvConverterData? = null,
) : SkinModel {
    private val entity: ItemDisplayWrapper = modelStandFactory.create(world, position.position)

    init {
        entity.item = itemStackFactory.createHead()
        entity.itemDisplayTransform = ItemDisplayWrapper.ItemDisplayTransform.FIXED
        entity.update()
    }

    override fun teleport(pose: Transform, parent: Transform) {
        this.position = Transform(
            parent.position.add(parent.rotation.apply(pose.position.add(offset.position))),
            parent.rotation.multiply(offset.rotation).multiply(pose.rotation)
        )
        val rot180 = QuaternionRotation.fromAxisAngle(Vector3D(0.0, 1.0, 0.0), Math.PI)
        entity.location = position.position.add(position.rotation.apply(center.multiply(-1.0)))
        entity.transformation = ItemDisplayWrapper.Transformation(
            leftRotation = position.rotation.multiply(rot180),
            scale = scale
        )
        entity.update()
    }

    private var texture: String? = null
        set(texture) {
            field = texture
            entity.item = itemStackFactory.createHead().apply { setHeadTexture(texture) }
        }

    override var skin: SkinImage? = null
        set(value) {
            field = value
            if (value != null) {
                CoroutineScope(Dispatchers.IO + CoroutineExceptionHandler { _, ex -> ex.printStackTrace() }).launch {
                    val texture = skinService.getSkinTexture(UvSkinImage(value, uvConverterData))
                    this@Skull.texture = texture
                }
            } else {
                this.texture = null
            }
        }

    override fun remove() = entity.remove()
}