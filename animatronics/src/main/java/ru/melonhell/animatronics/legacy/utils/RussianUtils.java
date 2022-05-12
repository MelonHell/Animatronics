package ru.melonhell.animatronics.legacy.utils;

@Deprecated
public class RussianUtils {
    public static String declineNumerals(int num, String a, String b, String c) {
        int preLastDigit = num % 100 / 10;
        if (preLastDigit == 1) return c;
        switch (num % 10) {
            case 1:
                return a;
            case 2:
            case 3:
            case 4:
                return b;
            default:
                return c;
        }
    }
}
