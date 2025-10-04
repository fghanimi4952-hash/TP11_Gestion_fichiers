package com.example.tp;

import java.io.IOException;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        try {
            // ===== Exercice 1 =====
            System.out.println("=== Lecture input.txt ===");
            TextReader.readLines("input.txt");

            // ===== Exercice 2 =====
            System.out.println("\n=== Copie avec résumé ===");
            TextWriter.copyWithSummary("input.txt", "output.txt");

            // ===== Exercice 3 =====
            System.out.println("\n=== Lecture et filtrage CSV ===");
            List<Record> all = CsvParser.readCsv("data.csv");
            List<Record> passed = all.stream()
                                     .filter(r -> r.getScore() >= 50)
                                     .toList();
            CsvParser.writeCsv(passed, "passed.csv");

            // ===== Exercice 4 =====
            System.out.println("\n=== Sérialisation / Désérialisation ===");
            ObjectSerializer.serialize(all, "records.ser");
            List<Record> loaded = ObjectSerializer.deserialize("records.ser");
            loaded.forEach(System.out::println);

            // ===== Exercice 5 =====
            System.out.println("\n=== Journalisation ===");
            LogManager logger = new LogManager("application.log");
            logger.log("INFO", "Démarrage de l’application");
            logger.log("DEBUG", "Lecture du CSV");
            logger.log("ERROR", "Erreur simulée");

            // ===== Exercice 6 =====
            System.out.println("\n=== Écriture d’un CSV ===");
            List<String> header = Arrays.asList("id", "nom", "score");
            List<String[]> rows = List.of(
                new String[]{"1", "Alice", "85"},
                new String[]{"2", "Bob", "92"},
                new String[]{"3", "Carol", "78"}
            );
            CsvWriter.writeCsv("report.csv", header, rows);

            // ===== Exercice 7 =====
            System.out.println("\n=== Génération d’une page HTML ===");
            HtmlGenerator.writeHtml("index.html", "TP 11 Gestion des fichiers",
                    "Page générée automatiquement avec PrintWriter !");
            System.out.println("Fichier index.html généré avec succès.");

        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erreur : " + e.getMessage());
        }
    }
}
