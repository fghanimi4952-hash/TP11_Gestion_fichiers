package com.example.tp;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class CsvParser {

    /**
     * Lit un fichier CSV et retourne une liste de Record.
     */
    public static List<Record> readCsv(String path) throws IOException {
        List<Record> records = new ArrayList<>();
        try (BufferedReader br = Files.newBufferedReader(Path.of(path))) {
            String line;
            br.readLine(); // sauter l’entête
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    int id = Integer.parseInt(parts[0]);
                    String name = parts[1];
                    double score = Double.parseDouble(parts[2]);
                    records.add(new Record(id, name, score));
                }
            }
        }
        return records;
    }

    /**
     * Écrit une liste de Record dans un fichier CSV.
     */
    public static void writeCsv(List<Record> records, String path) throws IOException {
        try (BufferedWriter bw = Files.newBufferedWriter(Path.of(path))) {
            bw.write("id,name,score");
            bw.newLine();
            for (Record r : records) {
                bw.write(r.toString());
                bw.newLine();
            }
        }
    }
}
