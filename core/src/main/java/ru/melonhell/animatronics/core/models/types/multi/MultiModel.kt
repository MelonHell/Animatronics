package ru.melonhell.animatronics.core.models.types.multi

import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.animatronics.core.models.Model
import ru.melonhell.animatronics.core.models.SkinModel
import ru.melonhell.animatronics.core.craft.data.Transform
import ru.melonhell.animatronics.core.utils.apacheGeometry.plus
import ru.melonhell.animatronics.core.utils.apacheGeometry.times
import ru.melonhell.skinlib.skinImage.SkinImage
import ru.melonhell.survival.api.SWorld

class MultiModel(
    override val world: SWorld,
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
            parent.position + parent.rotation.apply(pose.position + offset.position),
            parent.rotation * offset.rotation * pose.rotation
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