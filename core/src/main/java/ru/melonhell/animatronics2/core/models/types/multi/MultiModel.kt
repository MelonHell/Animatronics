package ru.melonhell.animatronics2.core.models.types.multi

import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.animatronics2.core.utils.data.Transform
import ru.melonhell.animatronics2.core.utils.wrappers.WorldWrapper
import ru.melonhell.animatronics2.core.models.Model
import ru.melonhell.animatronics2.core.models.SkinModel
import ru.melonhell.skinlib.skinImage.SkinImage

class MultiModel(
    override val world: WorldWrapper,
    spawnLocation: Transform,
    override var center: Vector3D,
    override var offset: Transform,
    val models: List<Model>,
) : SkinModel {
    override var position = spawnLocation
        private set

    override fun remove() {
        models.forEach { it.remove() }
    }

    override fun teleport(pose: Transform, parent: Transform) {
        position = Transform(
            parent.position.add(parent.rotation.apply(pose.position.add(offset.position))),
            parent.rotation.multiply(offset.rotation).multiply(pose.rotation)
        )
        models.forEach { it.teleport(Transform(center.negate()), position) }
    }

    override var skin: SkinImage? = null
        set(value) {
            field = value
            models.forEach {
                if (it is SkinModel) it.skin = value
            }
        }
}