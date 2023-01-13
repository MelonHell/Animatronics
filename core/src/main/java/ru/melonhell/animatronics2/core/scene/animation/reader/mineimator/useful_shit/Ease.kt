package ru.melonhell.animatronics2.core.scene.animation.reader.mineimator.useful_shit

import ru.melonhell.animatronics2.core.scene.animation.reader.mineimator.useful_shit.Ease.Transition
import kotlin.math.cos
import kotlin.math.pow
import kotlin.math.sin
import kotlin.math.sqrt

object Ease {
    private val map: MutableMap<String, Transition> = HashMap()
    operator fun get(name: String): Transition? {
        return map[name]
    }

    init {
        map["linear"] = Transition { x -> x }
        map["instant"] = Transition { 0.0 }
        map["easeinquad"] = Transition { x -> easeInQuad(x) }
        map["easeoutquad"] = Transition { x -> easeOutQuad(x) }
        map["easeinoutquad"] = Transition { x -> easeInOutQuad(x) }
        map["easeincubic"] = Transition { x -> easeInCubic(x) }
        map["easeoutcubic"] = Transition { x -> easeOutCubic(x) }
        map["easeinoutcubic"] = Transition { x -> easeInOutCubic(x) }
        map["easeinquart"] = Transition { x -> easeInQuart(x) }
        map["easeoutquart"] = Transition { x -> easeOutQuart(x) }
        map["easeinoutquart"] = Transition { x: Double -> easeInOutQuart(x) }
        map["easeinquint"] = Transition { x: Double -> easeInQuint(x) }
        map["easeoutquint"] = Transition { x: Double -> easeOutQuint(x) }
        map["easeinoutquint"] = Transition { x: Double -> easeInOutQuint(x) }
        map["easeinsine"] = Transition { x: Double -> easeInSine(x) }
        map["easeoutsine"] = Transition { x: Double -> easeOutSine(x) }
        map["easeinoutsine"] = Transition { x: Double -> easeInOutSine(x) }
        map["easeinexpo"] = Transition { x: Double -> easeInExpo(x) }
        map["easeoutexpo"] = Transition { x: Double -> easeOutExpo(x) }
        map["easeinoutexpo"] = Transition { x: Double -> easeInOutExpo(x) }
        map["easeincirc"] = Transition { x: Double -> easeInCirc(x) }
        map["easeoutcirc"] = Transition { x: Double -> easeOutCirc(x) }
        map["easeinoutcirc"] = Transition { x: Double -> easeInOutCirc(x) }
        map["easeinelastic"] = Transition { x: Double -> easeInElastic(x) }
        map["easeoutelastic"] = Transition { x: Double -> easeOutElastic(x) }
        map["easeinoutelastic"] = Transition { x: Double -> easeInOutElastic(x) }
        map["easeinback"] = Transition { x: Double -> easeInBack(x) }
        map["easeoutback"] = Transition { x: Double -> easeOutBack(x) }
        map["easeinoutback"] = Transition { x: Double -> easeInOutBack(x) }
        map["easeinbounce"] = Transition { x: Double -> easeInBounce(x) }
        map["easeoutbounce"] = Transition { x: Double -> easeOutBounce(x) }
        map["easeinoutbounce"] = Transition { x: Double -> easeInOutBounce(x) }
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