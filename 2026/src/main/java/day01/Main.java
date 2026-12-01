package day01;

import helpers.FileHelper;

import java.math.BigInteger;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static Map<String, Integer> topKeyValuePairs = new HashMap<>();
    public static Map<String, Integer> bottomKeyValuePairs = new HashMap<>();

    private record KeyValuePair(String key, Integer value) {}

    /*
    this can be dropped if you do the sort in-place with a stream
    long answer = occurencyMap.entrySet().stream()
        .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
        .limit(3)
        .mapToLong(e -> Long.parseLong(e.getKey()))
        .reduce(1, (a, b) -> a * b);
     */
    public static void processKey(String key, Integer value) {
        if (topKeyValuePairs.size() < 3) {
            topKeyValuePairs.put(key, value);
            bottomKeyValuePairs.put(key, value);
            return;
        }

        List<KeyValuePair> topPairs = topKeyValuePairs.keySet().stream()
                .map(num -> new KeyValuePair(num, topKeyValuePairs.get(num)))
                .sorted(Comparator.comparing(KeyValuePair::value))
                .toList();

        for (KeyValuePair pair : topPairs) {
            if (pair.value() < value) {
                topKeyValuePairs.put(key, value);
                topKeyValuePairs.remove(pair.key());
                break;
            }
        }

        List<KeyValuePair> bottomPairs = bottomKeyValuePairs.keySet().stream()
                .map(num -> new KeyValuePair(num, bottomKeyValuePairs.get(num)))
                .sorted(Comparator.comparing(KeyValuePair::value).reversed())
                .toList();

        for (KeyValuePair pair : bottomPairs) {
            if (pair.value() > value) {
                bottomKeyValuePairs.put(key, value);
                bottomKeyValuePairs.remove(pair.key());
                break;
            }
        }
    }

    static void main() {
        List<String> lines = FileHelper.loadInput(1, false);
        Map<String, Integer> occurencyMap = new HashMap<>();

        for (String occurrence : lines) {
            occurencyMap.merge(occurrence, 1, Integer::sum);
        }

        occurencyMap.forEach(Main::processKey);
        System.out.println(topKeyValuePairs);
        System.out.printf("Answer - Part 1: %d%n", topKeyValuePairs.keySet().stream()
                .map(num -> BigInteger.valueOf(Integer.parseInt(num)))
                .reduce(BigInteger.ONE, BigInteger::multiply));
        System.out.println(bottomKeyValuePairs);
        System.out.printf("Answer - Part 2: %d%n", bottomKeyValuePairs.keySet().stream()
                .map(num -> BigInteger.valueOf(Integer.parseInt(num)))
                .reduce(BigInteger.ONE, BigInteger::multiply));
    }
}
