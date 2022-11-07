package ru.melonhell.animatronics2.legacy.models.player.parts

import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import org.bukkit.Location
import org.bukkit.util.Vector
import ru.melonhell.animatronics2.legacy.models.simple.SkullModel
import ru.melonhell.animatronics2.legacy.models.stand.factory.ModelStandFactory

class Head(
    modelStandFactory: ModelStandFactory, //<editor-fold defaultstate="collapsed" desc="delombok">
    override var location: Location, //</editor-fold>
    override var rotation: QuaternionRotation
) : IBodyPart {
    private val skullModel: SkullModel

    constructor(modelStandFactory: ModelStandFactory, loc: Location) : this(
        modelStandFactory,
        loc,
        QuaternionRotation.identity()
    ) {
    }

    init {
        skullModel = SkullModel(modelStandFactory, location, rotation)
    }

    override fun update() {
        skullModel.teleport(location, rotation)
    }

    override var axis: Vector
        get() = Vector()
        set(axis) {}

    override fun remove() {
        skullModel.remove()
    }

    fun setTexture(texture: String?) {
        skullModel.texture = texture
    }
}