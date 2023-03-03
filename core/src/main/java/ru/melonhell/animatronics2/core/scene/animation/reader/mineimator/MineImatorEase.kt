package ru.melonhell.animatronics2.core.scene.animation.reader.mineimator

import ru.melonhell.animatronics2.core.scene.animation.reader.mineimator.MineImatorEase.Transition
import kotlin.math.cos
import kotlin.math.pow
import kotlin.math.sin
import kotlin.math.sqrt

object MineImatorEase {
    private val map: MutableMap<String, Transition> = HashMap()
    operator fun get(name: String): Transition {
        return map[name.lowercase()] ?: throw RuntimeException("Transition $name not found")
    }

    init {
        map["linear"] = Transition { it }
        map["instant"] = Transition { 0.0 }
        map["easeinquad"] = Transition(MineImatorEase::easeInQuad)
        map["easeoutquad"] = Transition(MineImatorEase::easeOutQuad)
        map["easeinoutquad"] = Transition(MineImatorEase::easeInOutQuad)
        map["easeincubic"] = Transition(MineImatorEase::easeInCubic)
        map["easeoutcubic"] = Transition(MineImatorEase::easeOutCubic)
        map["easeinoutcubic"] = Transition(MineImatorEase::easeInOutCubic)
        map["easeinquart"] = Transition(MineImatorEase::easeInQuart)
        map["easeoutquart"] = Transition(MineImatorEase::easeOutQuart)
        map["easeinoutquart"] = Transition(MineImatorEase::easeInOutQuart)
        map["easeinquint"] = Transition(MineImatorEase::easeInQuint)
        map["easeoutquint"] = Transition(MineImatorEase::easeOutQuint)
        map["easeinoutquint"] = Transition(MineImatorEase::easeInOutQuint)
        map["easeinsine"] = Transition(MineImatorEase::easeInSine)
        map["easeoutsine"] = Transition(MineImatorEase::easeOutSine)
        map["easeinoutsine"] = Transition(MineImatorEase::easeInOutSine)
        map["easeinexpo"] = Transition(MineImatorEase::easeInExpo)
        map["easeoutexpo"] = Transition(MineImatorEase::easeOutExpo)
        map["easeinoutexpo"] = Transition(MineImatorEase::easeInOutExpo)
        map["easeincirc"] = Transition(MineImatorEase::easeInCirc)
        map["easeoutcirc"] = Transition(MineImatorEase::easeOutCirc)
        map["easeinoutcirc"] = Transition(MineImatorEase::easeInOutCirc)
        map["easeinelastic"] = Transition(MineImatorEase::easeInElastic)
        map["easeoutelastic"] = Transition(MineImatorEase::easeOutElastic)
        map["easeinoutelastic"] = Transition(MineImatorEase::easeInOutElastic)
        map["easeinback"] = Transition(MineImatorEase::easeInBack)
        map["easeoutback"] = Transition(MineImatorEase::easeOutBack)
        map["easeinoutback"] = Transition(MineImatorEase::easeInOutBack)
        map["easeinbounce"] = Transition(MineImatorEase::easeInBounce)
        map["easeoutbounce"] = Transition(MineImatorEase::easeOutBounce)
        map["easeinoutbounce"] = Transition(MineImatorEase::easeInOutBounce)
    }

    private fun easeInSine(x: Double): Double {
        return 1 - cos(x * Math.PI / 2)
    }

    private fun easeOutSine(x: Double): Double {
        return sin(x * Math.PI / 2)
    }

    private fun easeInOutSine(x: Double): Double {
        return -(cos(Math.PI * x) - 1) / 2
    }

    private fun easeInQuad(x: Double): Double {
        return x.pow(2.0)
    }

    private fun easeOutQuad(x: Double): Double {
        return 1 - (1 - x) * (1 - x)
    }

    private fun easeInOutQuad(x: Double): Double {
        return if (x < 0.5) 2 * x.pow(2.0) else 1 - (-2 * x + 2).pow(2.0) / 2
    }

    private fun easeInCubic(x: Double): Double {
        return x.pow(3.0)
    }

    private fun easeOutCubic(x: Double): Double {
        return 1 - (1 - x).pow(3.0)
    }

    private fun easeInOutCubic(x: Double): Double {
        return if (x < 0.5) 4 * x.pow(3.0) else 1 - (-2 * x + 2).pow(3.0) / 2
    }

    private fun easeInQuart(x: Double): Double {
        return x.pow(4.0)
    }

    private fun easeOutQuart(x: Double): Double {
        return 1 - (1 - x).pow(4.0)
    }

    private fun easeInOutQuart(x: Double): Double {
        return if (x < 0.5) 8 * x.pow(4.0) else 1 - (-2 * x + 2).pow(4.0) / 2
    }

    private fun easeInQuint(x: Double): Double {
        return x.pow(5.0)
    }

    private fun easeOutQuint(x: Double): Double {
        return 1 - (1 - x).pow(5.0)
    }

    private fun easeInOutQuint(x: Double): Double {
        return if (x < 0.5) 16 * x.pow(5.0) else 1 - (-2 * x + 2).pow(5.0) / 2
    }

    private fun easeInExpo(x: Double): Double {
        return if (x == 0.0) 0.0 else 2.0.pow(10 * x - 10)
    }

    private fun easeOutExpo(x: Double): Double {
        return if (x == 1.0) 1.0 else 1 - 2.0.pow(-10 * x)
    }

    private fun easeInOutExpo(x: Double): Double {
        if (x == 0.0) return 0.0
        if (x == 1.0) return 1.0
        return if (x < 0.5) 2.0.pow(20 * x - 10) / 2 else (2 - 2.0.pow(-20 * x + 10)) / 2
    }

    private fun easeInCirc(x: Double): Double {
        return 1 - sqrt(1 - x.pow(2.0))
    }

    private fun easeOutCirc(x: Double): Double {
        return sqrt(1 - (x - 1).pow(2.0))
    }

    private fun easeInOutCirc(x: Double): Double {
        return if (x < 0.5) (1 - sqrt(1 - (2 * x).pow(2.0))) / 2 else (sqrt(
            1 - (-2 * x + 2).pow(2.0)
        ) + 1) / 2
    }

    private fun easeInBack(x: Double): Double {
        val c1 = 1.70158
        val c3 = c1 + 1
        return c3 * x.pow(3.0) - c1 * x.pow(2.0)
    }

    private fun easeOutBack(x: Double): Double {
        val c1 = 1.70158
        val c3 = c1 + 1
        return 1 + c3 * (x - 1).pow(3.0) + c1 * (x - 1).pow(2.0)
    }

    private fun easeInOutBack(x: Double): Double {
        val c1 = 1.70158
        val c2 = c1 * 1.525
        return if (x < 0.5) (2 * x).pow(2.0) * ((c2 + 1) * 2 * x - c2) / 2 else ((2 * x - 2).pow(2.0) * ((c2 + 1) * (x * 2 - 2) + c2) + 2) / 2
    }

    private fun easeInElastic(x: Double): Double {
        val c4 = 2 * Math.PI / 3
        if (x == 0.0) return 0.0
        return if (x == 1.0) 1.0 else (-2.0).pow(10 * x - 10) * sin((x * 10 - 10.75) * c4)
    }

    private fun easeOutElastic(x: Double): Double {
        val c4 = 2 * Math.PI / 3
        if (x == 0.0) return 0.0
        return if (x == 1.0) 1.0 else 2.0.pow(-10 * x) * sin((x * 10 - 0.75) * c4) + 1
    }

    private fun easeInOutElastic(x: Double): Double {
        val c5 = 2 * Math.PI / 4.5
        if (x == 0.0) return 0.0
        if (x == 1.0) return 1.0
        val sin = sin((20 * x - 11.125) * c5)
        return if (x < 0.5) -(2.0.pow(20 * x - 10) * sin) / 2 else 2.0.pow(-20 * x + 10) * sin / 2 + 1
    }

    private fun easeInBounce(x: Double): Double {
        return 1 - easeOutBounce(1 - x)
    }

    private fun easeOutBounce(x: Double): Double {
        var newX = x
        val n1 = 7.5625
        val d1 = 2.75
        if (newX < 1 / d1) return n1 * newX.pow(2.0)
        if (newX < 2 / d1) return n1 * (1.5 / d1.let { newX -= it; newX }) * newX + 0.75
        return if (newX < 2.5 / d1) n1 * (2.25 / d1.let { newX -= it; newX }) * newX + 0.9375 else n1 * (2.625 / d1.let { newX -= it; newX }) * newX + 0.984375
    }

    private fun easeInOutBounce(x: Double): Double {
        return if (x < 0.5) (1 - easeOutBounce(1 - 2 * x)) / 2 else (1 + easeOutBounce(2 * x - 1)) / 2
    }

    fun interface Transition {
        fun interpolate(x: Double): Double
    }
}