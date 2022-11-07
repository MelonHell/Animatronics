package ru.melonhell.animatronics2.legacy.animation.reader.useful_shit;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Ease {
    private static final Map<String, Transition> TRANSITION_MAP;

    public interface Transition {
        double interpolate(double x);
    }

    public static Transition get(String name) {
        return TRANSITION_MAP.get(name);
    }

    static {
        Map<String, Transition> map = new HashMap<>();

        map.put("linear", x -> x);
        map.put("instant", x -> 0);
        map.put("easeinquad", Ease::easeInQuad);
        map.put("easeoutquad", Ease::easeOutQuad);
        map.put("easeinoutquad", Ease::easeInOutQuad);
        map.put("easeincubic", Ease::easeInCubic);
        map.put("easeoutcubic", Ease::easeOutCubic);
        map.put("easeinoutcubic", Ease::easeInOutCubic);
        map.put("easeinquart", Ease::easeInQuart);
        map.put("easeoutquart", Ease::easeOutQuart);
        map.put("easeinoutquart", Ease::easeInOutQuart);
        map.put("easeinquint", Ease::easeInQuint);
        map.put("easeoutquint", Ease::easeOutQuint);
        map.put("easeinoutquint", Ease::easeInOutQuint);
        map.put("easeinsine", Ease::easeInSine);
        map.put("easeoutsine", Ease::easeOutSine);
        map.put("easeinoutsine", Ease::easeInOutSine);
        map.put("easeinexpo", Ease::easeInExpo);
        map.put("easeoutexpo", Ease::easeOutExpo);
        map.put("easeinoutexpo", Ease::easeInOutExpo);
        map.put("easeincirc", Ease::easeInCirc);
        map.put("easeoutcirc", Ease::easeOutCirc);
        map.put("easeinoutcirc", Ease::easeInOutCirc);
        map.put("easeinelastic", Ease::easeInElastic);
        map.put("easeoutelastic", Ease::easeOutElastic);
        map.put("easeinoutelastic", Ease::easeInOutElastic);
        map.put("easeinback", Ease::easeInBack);
        map.put("easeoutback", Ease::easeOutBack);
        map.put("easeinoutback", Ease::easeInOutBack);
        map.put("easeinbounce", Ease::easeInBounce);
        map.put("easeoutbounce", Ease::easeOutBounce);
        map.put("easeinoutbounce", Ease::easeInOutBounce);

        TRANSITION_MAP = Collections.unmodifiableMap(map);
    }


    public static double easeInSine(double x) {
        return 1 - Math.cos((x * Math.PI) / 2);
    }

    public static double easeOutSine(double x) {
        return Math.sin((x * Math.PI) / 2);
    }

    public static double easeInOutSine(double x) {
        return -(Math.cos(Math.PI * x) - 1) / 2;
    }

    public static double easeInQuad(double x) {
        return Math.pow(x, 2);
    }

    public static double easeOutQuad(double x) {
        return 1 - (1 - x) * (1 - x);
    }

    public static double easeInOutQuad(double x) {
        if (x < 0.5) return 2 * Math.pow(x, 2);
        return 1 - Math.pow(-2 * x + 2, 2) / 2;
    }

    public static double easeInCubic(double x) {
        return Math.pow(x, 3);
    }

    public static double easeOutCubic(double x) {
        return 1 - Math.pow(1 - x, 3);
    }

    public static double easeInOutCubic(double x) {
        if (x < 0.5) return 4 * Math.pow(x, 3);
        return 1 - Math.pow(-2 * x + 2, 3) / 2;
    }

    public static double easeInQuart(double x) {
        return Math.pow(x, 4);
    }

    public static double easeOutQuart(double x) {
        return 1 - Math.pow(1 - x, 4);
    }

    public static double easeInOutQuart(double x) {
        if (x < 0.5) return 8 * Math.pow(x, 4);
        return 1 - Math.pow(-2 * x + 2, 4) / 2;
    }

    public static double easeInQuint(double x) {
        return Math.pow(x, 5);
    }

    public static double easeOutQuint(double x) {
        return 1 - Math.pow(1 - x, 5);
    }

    public static double easeInOutQuint(double x) {
        if (x < 0.5) return 16 * Math.pow(x, 5);
        return 1 - Math.pow(-2 * x + 2, 5) / 2;
    }

    public static double easeInExpo(double x) {
        if (x == 0) return 0;
        return Math.pow(2, 10 * x - 10);
    }

    public static double easeOutExpo(double x) {
        if (x == 1) return 1;
        return 1 - Math.pow(2, -10 * x);
    }

    public static double easeInOutExpo(double x) {
        if (x == 0) return 0;
        if (x == 1) return 1;
        if (x < 0.5) return Math.pow(2, 20 * x - 10) / 2;
        return (2 - Math.pow(2, -20 * x + 10)) / 2;
    }

    public static double easeInCirc(double x) {
        return 1 - Math.sqrt(1 - Math.pow(x, 2));
    }

    public static double easeOutCirc(double x) {
        return Math.sqrt(1 - Math.pow(x - 1, 2));
    }

    public static double easeInOutCirc(double x) {
        if (x < 0.5) return (1 - Math.sqrt(1 - Math.pow(2 * x, 2))) / 2;
        return (Math.sqrt(1 - Math.pow(-2 * x + 2, 2)) + 1) / 2;
    }

    public static double easeInBack(double x) {
        double c1 = 1.70158;
        double c3 = c1 + 1;
        return c3 * Math.pow(x, 3) - c1 * Math.pow(x, 2);
    }

    public static double easeOutBack(double x) {
        double c1 = 1.70158;
        double c3 = c1 + 1;
        return 1 + c3 * Math.pow(x - 1, 3) + c1 * Math.pow(x - 1, 2);
    }

    public static double easeInOutBack(double x) {
        double c1 = 1.70158;
        double c2 = c1 * 1.525;
        if (x < 0.5) return (Math.pow(2 * x, 2) * ((c2 + 1) * 2 * x - c2)) / 2;
        return (Math.pow(2 * x - 2, 2) * ((c2 + 1) * (x * 2 - 2) + c2) + 2) / 2;
    }

    public static double easeInElastic(double x) {
        double c4 = (2 * Math.PI) / 3;
        if (x == 0) return 0;
        if (x == 1) return 1;
        return -Math.pow(2, 10 * x - 10) * Math.sin((x * 10 - 10.75) * c4);
    }

    public static double easeOutElastic(double x) {
        double c4 = (2 * Math.PI) / 3;
        if (x == 0) return 0;
        if (x == 1) return 1;
        return Math.pow(2, -10 * x) * Math.sin((x * 10 - 0.75) * c4) + 1;
    }

    public static double easeInOutElastic(double x) {
        double c5 = (2 * Math.PI) / 4.5;
        if (x == 0) return 0;
        if (x == 1) return 1;
        double sin = Math.sin((20 * x - 11.125) * c5);
        if (x < 0.5) return -(Math.pow(2, 20 * x - 10) * sin) / 2;
        return Math.pow(2, -20 * x + 10) * sin / 2 + 1;
    }

    public static double easeInBounce(double x) {
        return 1 - easeOutBounce(1 - x);
    }

    public static double easeOutBounce(double x) {
        double n1 = 7.5625;
        double d1 = 2.75;
        if (x < 1 / d1) return n1 * Math.pow(x, 2);
        if (x < 2 / d1) return n1 * (x -= 1.5 / d1) * x + 0.75;
        if (x < 2.5 / d1) return n1 * (x -= 2.25 / d1) * x + 0.9375;
        return n1 * (x -= 2.625 / d1) * x + 0.984375;
    }

    public static double easeInOutBounce(double x) {
        if (x < 0.5) return (1 - easeOutBounce(1 - 2 * x)) / 2;
        return (1 + easeOutBounce(2 * x - 1)) / 2;
    }
}
