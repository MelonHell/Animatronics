package ru.melonhell.animatronics.core.config.serializers

import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.JsonParser
import org.apache.commons.geometry.euclidean.threed.rotation.AxisAngleSequence
import org.apache.commons.geometry.euclidean.threed.rotation.AxisSequence
import org.springframework.stereotype.Component
import ru.melonhell.animatronics.core.config.JacksonSerializer
import ru.melonhell.uma.common.internal.core.utilts.data.math.QuaternionRotation
import ru.melonhell.uma.common.internal.core.utilts.data.math.Transform
import ru.melonhell.uma.common.internal.core.utilts.data.math.Vector3D
import ru.melonhell.uma.common.internal.core.utilts.math.ApacheQuaternionRotation

@Component
class PosRotSerializer : JacksonSerializer<Transform>(Transform::class.java) {
    override fun serialize(value: Transform, gen: JsonGenerator) {
        val apacheRot = ApacheQuaternionRotation.of(
            value.rotation.qw,
            value.rotation.qx,
            value.rotation.qy,
            value.rotation.qz
        )
        val (angleX, angleY, angleZ) = apacheRot.toRelativeAxisAngleSequence(AxisSequence.XYZ).angles
        gen.writeString("${value.position.x}, ${value.position.y}, ${value.position.z} | $angleX, $angleY, $angleZ")
    }

    override fun deserialize(parser: JsonParser): Transform {
        val text = parser.readValueAs(String::class.java)
        val split = text.replace(" ", "").split("|")
        val (x, y, z) = split[0].split(",").map { it.toDouble() }
        val rotation = if (split.size == 2) {
            val (rotX, rotY, rotZ) = split[1].split(",").map { Math.toRadians(it.toDouble()) }
            ApacheQuaternionRotation.fromAxisAngleSequence(
                AxisAngleSequence.createRelative(AxisSequence.XYZ, rotX, rotY, rotZ)
            )
        } else ApacheQuaternionRotation.identity()
        return Transform(
            Vector3D(x, y, z),
            QuaternionRotation(
                rotation.quaternion.x,
                rotation.quaternion.y,
                rotation.quaternion.z,
                rotation.quaternion.w
            )
        )
    }
}