package ru.melonhell.animatronics.legacy.animations;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@Deprecated
public class Ease {
    public static final Map<String, Intrapolation> intrapolationMap;

    public interface Intrapolation {
        double intrapolate(double x);
    }

    static {
        Map<String, Intrapolation> map = new HashMap<>();

        map.put("linear", x -> x);
        map.put("instant", x -> 0);
        map.put("easeinquad", x -> x * x);


        intrapolationMap = Collections.unmodifiableMap(map);
    }

    public static double ease(String name, double x) {
        return intrapolationMap.get(name).intrapolate(x);
    }

    public static double easeOld(String name, double x) {
        double x2 = x * 2;
        double xm1 = x - 1;

        double p, s;

        switch (name) {
            case "linear":
                return x;

            case "instant":
                return 0;

            case "easeinquad":
                return x * x;

            case "easeoutquad":
                return -x * (x - 2);

            case "easeinoutquad":
                if (x2 < 1)
                    return 0.5 * x2 * x2;
                return -0.5 * ((x2 - 1) * (x2 - 3) - 1);

            case "easeincubic":
                return x * x * x;

            case "easeoutcubic":
                return ((xm1) * xm1 * xm1 + 1);

            case "easeinoutcubic":
                if (x2 < 1)
                    return 0.5 * x2 * x2 * x2;
                return 0.5 * ((x2 - 2) * (x2 - 2) * (x2 - 2) + 2);

            case "easeinquart":
                return x * x * x * x;

            case "easeoutquart":
                return -((xm1) * xm1 * xm1 * xm1 - 1);

            case "easeinoutquart":
                if (x2 < 1)
                    return 0.5 * x2 * x2 * x2 * x2;
                return -0.5 * ((x2 - 2) * (x2 - 2) * (x2 - 2) * (x2 - 2) - 2);

            case "easeinquint":
                return x * x * x * x * x;

            case "easeoutquint":
                return ((xm1) * xm1 * xm1 * xm1 * xm1 + 1);

            case "easeinoutquint":
                if (x2 < 1)
                    return 0.5 * x2 * x2 * x2 * x2 * x2;
                return 0.5 * ((x2 - 2) * (x2 - 2) * (x2 - 2) * (x2 - 2) * (x2 - 2) + 2);

            case "easeinsine":
                return -Math.cos(x * (Math.PI / 2)) + 1;

            case "easeoutsine":
                return Math.sin(x * (Math.PI / 2));

            case "easeinoutsine":
                return -0.5 * (Math.cos(Math.PI * x / 1) - 1);

            case "easeinexpo":
                return Math.pow(2, 10 * (x - 1));

            case "easeoutexpo":
                return -Math.pow(2, -10 * x) + 1;

            case "easeinoutexpo":
                if (x2 < 1)
                    return 0.5 * Math.pow(2, 10 * (x2 - 1));
                return 0.5 * (-Math.pow(2, -10 * (x2 - 1)) + 2);

            case "easeincirc":
                return -(Math.sqrt(1 - x * x) - 1);

            case "easeoutcirc":
                return Math.sqrt(1 - (xm1) * xm1);

            case "easeinoutcirc":
                if (x2 < 1)
                    return -0.5 * (Math.sqrt(1 - x2 * x2) - 1);
                return 0.5 * (Math.sqrt(Math.max(0, 1 - (x2 - 2) * (x2 - 2))) + 1);

            case "easeinelastic":
                p = 0.3;
                s = p / (2 * Math.PI) * Math.asin(1);
                return -(Math.pow(2, 10 * (x - 1)) * Math.sin(((x - 1) * 1 - s) * (2 * Math.PI) / p));

            case "easeoutelastic":
                p = 0.3;
                s = p / (2 * Math.PI) * Math.asin(1);
                return Math.pow(2, -10 * x) * Math.sin((x * 1 - s) * (2 * Math.PI) / p) + 1;

            case "easeinoutelastic":
                p = 0.3 * 1.5;
                s = p / (2 * Math.PI) * Math.asin(1);
                if (x2 < 1)
                    return -0.5 * (Math.pow(2, 10 * (x2 - 1)) * Math.sin(((x2 - 1) * 1 - s) * (2 * Math.PI) / p));
                return Math.pow(2, -10 * (x2 - 1)) * Math.sin(((x2 - 1) * 1 - s) * (2 * Math.PI) / p) * 0.5 + 1;

            case "easeinback":
                s = 1.70158;
                return x * x * ((s + 1) * x - s);

            case "easeoutback":
                s = 1.70158;
                return (xm1 * xm1 * ((s + 1) * xm1 + s) + 1);

            case "easeinoutback":
                s = 1.70158;
                if (x2 < 1)
                    return 0.5 * (x2 * x2 * (((s * (1.525)) + 1) * x2 - (s * (1.525))));
                return 0.5 * ((x2 - 2) * (x2 - 2) * (((s * (1.525)) + 1) * (x2 - 2) + (s * (1.525))) + 2);

            case "easeinbounce": {
                x = 1 - x;
                if (x < (1 / 2.75))
                    return 1 - (7.5625 * x * x);
                else if (x < (2 / 2.75))
                    return 1 - (7.5625 * (x - (1.5 / 2.75)) * (x - (1.5 / 2.75)) + 0.75);
                else if (x < (2.5 / 2.75))
                    return 1 - (7.5625 * (x - (2.25 / 2.75)) * (x - (2.25 / 2.75)) + 0.9375);
                else
                    return 1 - (7.5625 * (x - (2.625 / 2.75)) * (x - (2.625 / 2.75)) + 0.984375);
            }

            case "easeoutbounce": {
                if (x < (1 / 2.75))
                    return (7.5625 * x * x);
                else if (x < (2 / 2.75))
                    return (7.5625 * (x - (1.5 / 2.75)) * (x - (1.5 / 2.75)) + 0.75);
                else if (x < (2.5 / 2.75))
                    return (7.5625 * (x - (2.25 / 2.75)) * (x - (2.25 / 2.75)) + 0.9375);
                else
                    return (7.5625 * (x - (2.625 / 2.75)) * (x - (2.625 / 2.75)) + 0.984375);
            }

            case "easeinoutbounce": {
                double ret;
                if (x < 0.5) {
                    x *= 2;
                    x = 1 - x;
                    if (x < (1 / 2.75))
                        ret = (7.5625 * x * x);
                    else if (x < (2 / 2.75))
                        ret = (7.5625 * (x - (1.5 / 2.75)) * (x - (1.5 / 2.75)) + 0.75);
                    else if (x < (2.5 / 2.75))
                        ret = (7.5625 * (x - (2.25 / 2.75)) * (x - (2.25 / 2.75)) + 0.9375);
                    else
                        ret = (7.5625 * (x - (2.625 / 2.75)) * (x - (2.625 / 2.75)) + 0.984375);
                    ret = 1 - ret;
                    ret *= .5;
                } else {
                    x = x * 2 - 1;
                    if (x < (1 / 2.75))
                        ret = (7.5625 * x * x);
                    else if (x < (2 / 2.75))
                        ret = (7.5625 * (x - (1.5 / 2.75)) * (x - (1.5 / 2.75)) + 0.75);
                    else if (x < (2.5 / 2.75))
                        ret = (7.5625 * (x - (2.25 / 2.75)) * (x - (2.25 / 2.75)) + 0.9375);
                    else
                        ret = (7.5625 * (x - (2.625 / 2.75)) * (x - (2.625 / 2.75)) + 0.984375);
                    ret *= 0.5;
                    ret += 0.5;
                }
                return ret;
            }
        }
        return x2;
    }
}
