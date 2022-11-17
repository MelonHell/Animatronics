package ru.melonhell.animatronics2.core.minecraft.data

import org.apache.commons.geometry.euclidean.threed.Vector3D

data class EntityLocation(
    val world: WorldWrapper,
    val position: Vector3D,
    val look: Look
)