package org.example;

import java.util.*;

public class WordVectorizer {

    private static List<String> tokenize(String sentence) {
        if (sentence == null || sentence.isEmpty()) {
            return List.of();
        }
        if (sentence == null || sentence.isEmpty()) {
            return List.of();
        }

        String lowerCased = sentence.toLowerCase(Locale.ROOT);

        String cleaned = lowerCased.replaceAll("[^a-zа-я0-9\\s]", "");

        String[] parts = cleaned.split("\\s+");

        List<String> tokens = new ArrayList<>();
        for (String part : parts) {
            if (!part.isBlank()) {
                tokens.add(part);
            }
        }

        return tokens;
    }

    public static List<String> wordToBigrams(String word) {
        List<String> bigrams = new ArrayList<>();
        for (int i = 0; i < word.length() - 1; i++) {
            bigrams.add(word.substring(i, i + 2));
        }
        return bigrams;
    }

    public static List<String> sentenceToBigrams(String sentence) {
        List<String> words = tokenize(sentence);
        List<String> bigrams = new ArrayList<>();
        for (String word : words) {
            bigrams.addAll(wordToBigrams(word));
        }
        return bigrams;
    }

    public static Map<String, Integer> getBigramsFrequency(String sentence) {
        List<String> bigrams = sentenceToBigrams(sentence);
        Map<String, Integer> frequencyMap = new HashMap<>();
        for (String bigram : bigrams) {
            frequencyMap.put(bigram, frequencyMap.getOrDefault(bigram, 0) + 1);
        }
        return frequencyMap;
    }

    public static double cosineSimilarity(Map<String, Integer> vec1, Map<String, Integer> vec2) {
        Set<String> allKeys = new HashSet<>();
        allKeys.addAll(vec1.keySet());
        allKeys.addAll(vec2.keySet());

        double scalarProduct = 0.0;
        double normVec1 = 0.0;
        double normVec2 = 0.0;

        for (String key : allKeys) {
            int v1 = vec1.getOrDefault(key, 0);
            int v2 = vec2.getOrDefault(key, 0);

            scalarProduct += v1 * v2;
            normVec1 += v1 * v1;
            normVec2 += v2 * v2;
        }

        if (normVec1 == 0.0 || normVec2 == 0.0) return 0.0;

        return scalarProduct / (Math.sqrt(normVec1) * Math.sqrt(normVec2));
    }
}


