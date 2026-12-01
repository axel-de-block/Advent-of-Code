package day01;

import helpers.FileHelper;

import java.math.BigInteger;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static Map<String, Integer> topKeyValuePairs = new HashMap<>();

    private record KeyValuePair(String key, Integer value) {}

    public static void processKey(String key, Integer value) {
        if (topKeyValuePairs.size() < 3) {
            topKeyValuePairs.put(key, value);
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
    }

    // broken for real dataset, works for example...
    static void main() {
        List<String> lines = FileHelper.loadInput(1, false);
        Map<String, Integer> occurencyMap = new HashMap<>();

        for (String occurrence : lines) {
            occurencyMap.merge(occurrence, 1, Integer::sum);
        }

        occurencyMap.forEach(Main::processKey);
        System.out.println(topKeyValuePairs);
        System.out.printf("Answer: %d", topKeyValuePairs.keySet().stream()
                .map(num -> BigInteger.valueOf(Integer.parseInt(num)))
                .reduce(BigInteger.ONE, BigInteger::multiply));
    }
}
