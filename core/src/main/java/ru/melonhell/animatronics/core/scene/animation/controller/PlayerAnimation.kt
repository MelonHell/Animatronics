package ru.melonhell.animatronics.core.scene.animation.controller

import ru.melonhell.animatronics.core.scene.animation.pose.EmptyPose
import ru.melonhell.animatronics.core.scene.animation.pose.Pose
import ru.melonhell.animatronics.core.utils.stat.math.lerp

class PlayerAnimation() : Animation {

    var walkAnimation: SimpleAnimation? = null
    var idleAnimation: Animation? = null


    private var lastPose: Pose = EmptyPose

    private var currentState: State = State.IDLE
        set(value) {
            if (field != value) {
                field = value
                interpolationStep = 0
            }
        }
    private val interpolationSteps = 5
    private var interpolationStep = 0

    enum class State {
        IDLE,
        WALK,
        JUMP,
        ATTACK
    }

    override fun next(): Pose {
        return if (interpolationStep < interpolationSteps) {
            val nextPose = getPoseByState(currentState)
            val result = lerp(lastPose, nextPose, interpolationStep++ / interpolationSteps.toDouble())
            result
        } else {
            lastPose = getPoseByState(currentState)
            lastPose
        }
    }

    private fun getPoseByState(state: State): Pose = when (state) {
        State.IDLE -> idleAnimation?.next() ?: EmptyPose
        State.WALK -> walkAnimation?.next() ?: EmptyPose
        State.JUMP -> EmptyPose
        State.ATTACK -> EmptyPose
    }

    fun idle() {
        currentState = State.IDLE
    }

    fun walk(speed: Double) {
        currentState = State.WALK
        walkAnimation?.speed = speed
    }
}