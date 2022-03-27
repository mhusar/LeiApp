package leiapp.util;

import java.util.TreeMap;

/**
 * An util class for roman numbers.
 */
public class RomanNumber {
    /**
     * A tree map representing the sequence of roman numbers.
     */
    private final static TreeMap<Integer, String> map = new TreeMap<>();

    static {
        map.put(1000, "M");
        map.put(900, "CM");
        map.put(500, "D");
        map.put(400, "CD");
        map.put(100, "C");
        map.put(90, "XC");
        map.put(50, "L");
        map.put(40, "XL");
        map.put(10, "X");
        map.put(9, "IX");
        map.put(5, "V");
        map.put(4, "IV");
        map.put(1, "I");
    }

    /**
     * Converts a number to a roman number.
     *
     * @param number a number
     * @return A roman number string.
     */
    public static String toRoman(int number) {
        int greatestKey =  map.floorKey(number);

        if (number == greatestKey) {
            return map.get(number);
        }

        return map.get(greatestKey) + toRoman(number - greatestKey);
    }
}
