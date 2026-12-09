package com.staplett.showcase;

final class SciFiNameGenerator {
    static String generate(String[] values, int generation) {
        String first = prefix(values[0], 2) + prefix(values[1], 3);
        if (generation > 1) first += "-" + generation;
        return first + " " + prefix(values[2], 2) + prefix(values[3], 3)
                + " from the planet " + values[4] + values[5];
    }

    private static String prefix(String value, int length) {
        return value.substring(0, value.offsetByCodePoints(0, length));
    }
}
