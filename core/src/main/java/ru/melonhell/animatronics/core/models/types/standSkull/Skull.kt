package ru.melonhell.animatronics.core.models.types.standSkull

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import ru.melonhell.animatronics.core.models.entity.ModelItemDisplay
import ru.melonhell.animatronics.core.models.entity.ModelItemDisplayFactory
import ru.melonhell.animatronics.core.skinLib.uv.UvConverterData
import ru.melonhell.animatronics.core.utils.data.Transform
import ru.melonhell.animatronics.core.utils.tools.ItemStackFactory
import ru.melonhell.animatronics.core.utils.wrappers.WorldWrapper
import ru.melonhell.skinlib.SkinService

class Skull(
    modelStandFactory: ModelItemDisplayFactory,
    skinService: SkinService,
    private val itemStackFactory: ItemStackFactory,
    override val world: WorldWrapper,
    override var position: Transform,
    override var center: Vector3D,
    override var offset: Transform,
    private var scale: Vector3D,
    uvConverterData: UvConverterData? = null,
) : AbstractSkull(skinService, uvConverterData) {
    override val entity: ModelItemDisplay


    init {
        entity = modelStandFactory.create(world, position.position)
        entity.rotation = position.rotation
        entity.item = itemStackFactory.createHead()
        entity.scale = scale
        entity.update()
    }

    override fun teleport(pose: Transform, parent: Transform) {
        this.position = Transform(
            parent.position.add(parent.rotation.apply(pose.position.add(offset.position))),
            parent.rotation.multiply(offset.rotation).multiply(pose.rotation)
        )
        val rot180 = QuaternionRotation.fromAxisAngle(Vector3D.of(0.0, 1.0, 0.0), Math.PI)
        entity.rotation = position.rotation.multiply(rot180)
        entity.location = position.position.add(position.rotation.apply(center.multiply(-1.0)))
        entity.update()
    }

    override var texture: String? = null
        set(texture) {
            field = texture
            entity.item = itemStackFactory.createHead().apply { setHeadTexture(texture) }
        }
}