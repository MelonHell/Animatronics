package ru.melonhell.animatronics.core.models.types.multi

import ru.melonhell.animatronics.core.models.Model
import ru.melonhell.animatronics.core.models.SkinModel
import ru.melonhell.skinlib.skinImage.SkinImage
import ru.melonhell.uma.common.internal.core.utilts.data.math.QuaternionRotation
import ru.melonhell.uma.common.internal.core.utilts.data.math.Transform
import ru.melonhell.uma.common.internal.core.utilts.data.math.Vector3D
import ru.melonhell.uma.common.internal.core.wrappers.UmaWorld

class MultiModel(
    override val world: UmaWorld,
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
        models.forEach { it.teleport(Transform(center.multiply(-1.0), QuaternionRotation.IDENTITY), position) }
    }

    override var skin: SkinImage? = null
        set(value) {
            field = value
            models.forEach {
                if (it is SkinModel) it.skin = value
            }
        }
}