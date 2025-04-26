package org.example;

import org.example.models.Report;

import java.util.*;

public class Search {
    private final List<Report> reports;
    private final List<Map<String, Integer>> reportVectors;


    public Search(List<Report> entries, List<Map<String, Integer>> reportVectors) {
        this.reports = entries;
        this.reportVectors = reportVectors;
    }

    public List<String> search(String query, int limit) {
        Map<String, Integer> queryVector = WordVectorizer.getBigramsFrequency(query);

        List<Map.Entry<Integer, Double>> similarityList = new ArrayList<>();

        for (int i = 0; i < reportVectors.size(); i++) {
            double similarity = WordVectorizer.cosineSimilarity(queryVector, reportVectors.get(i));
            similarityList.add(Map.entry(i, similarity));
        }

        similarityList.sort((entry1, entry2) -> Double.compare(entry2.getValue(), entry1.getValue()));

        List<String> result = new ArrayList<>();
        for (int i = 0; i < limit && i < similarityList.size(); i++) {
            int idx = similarityList.get(i).getKey();
            result.add(reports.get(idx).getGuid());
        }

        return result;
    }
}