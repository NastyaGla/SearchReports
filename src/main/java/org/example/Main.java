package org.example;


import org.example.models.Report;
import org.example.models.SearchResult;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) throws IOException {
        long initStart = System.currentTimeMillis();

        ArgsParser argsParser;
        argsParser = new ArgsParser(args);

        if (argsParser.isHelp()) {
            ArgsParser.printHelp();
            return;
        }

        Path dataFilePath = Path.of(argsParser.getDataPath());
        Path inputFilePath = Path.of(argsParser.getInputFilePath());
        Path outputFilePath = Path.of(argsParser.getOutputFilePath());

        List<String> inputLines = ReaderWriter.readInput(inputFilePath);

        List<Report> reports = ReaderWriter.readReports(dataFilePath);

        List<Map<String, Integer>> reportVectors = new ArrayList<>();
        for (Report report : reports) {
            reportVectors.add(WordVectorizer.getBigramsFrequency(report.getDescription()));
        }
        Search search = new Search(reports, reportVectors);

        long initTime = System.currentTimeMillis() - initStart;

        int limit = 5;

        List<SearchResult> results = new ArrayList<>();
        for (String query : inputLines) {
            long start = System.currentTimeMillis();
            List<String> guids = search.search(query, limit);
            long time = System.currentTimeMillis() - start;
            results.add(new SearchResult(query, guids, time));
        }

        ReaderWriter.writeResult(outputFilePath, initTime, results);
    }
    }
