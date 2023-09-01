package ru.melonhell.animatronics.core.utils.apacheGeometry

import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation

operator fun QuaternionRotation.times(o: QuaternionRotation) = multiply(o)