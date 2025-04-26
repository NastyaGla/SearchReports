package org.example;

import org.example.models.Report;
import org.example.models.SearchResult;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ReaderWriter {
    public static List<String> readInput(Path path) throws IOException {
        return Files.readAllLines(path);
    }

    public static void writeResult(Path outputFile, long initTime, List<SearchResult> results) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(outputFile)) {
            writer.write("{");
            writer.write("\"initTime\": " + initTime + ", ");
            writer.write("\"result\": [\n");

            for (int i = 0; i < results.size(); i++) {
                SearchResult r = results.get(i);
                writer.write("  {\"search\": \"" + r.getSearch() + "\", \"result\": [\"");

                List<String> values = r.getResult();
                for (int j = 0; j < values.size(); j++) {
                    writer.write(String.valueOf(values.get(j)));
                    if (j != values.size() - 1) writer.write("\", \"");
                }
                writer.write("\"],");

                long time = r.getTime();
                writer.write(" \"time\": " + time + "}");

                if (i != results.size() - 1) writer.write(",");
                writer.write("\n");
            }

            writer.write("]}");
        }
    }

    public static List<Report> readReports(Path dataPath) throws IOException {
        List<Report> reports = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(String.valueOf(dataPath)), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 3) {
                    reports.add(new Report(parts[0].trim(), parts[1].trim(), parts[2].trim()));
                } else {
                    throw new IOException("Incorrect report format");
                }
            }
        }
        return reports;
    }
}
