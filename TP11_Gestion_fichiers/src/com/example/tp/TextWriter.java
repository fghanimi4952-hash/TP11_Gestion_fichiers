package com.example.tp;

import java.io.*;

public class TextWriter {

    /**
     * Copie le contenu d’un fichier source vers un fichier destination
     * et ajoute un résumé du nombre total de lignes copiées.
     */
    public static void copyWithSummary(String src, String dest) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(src));
             BufferedWriter bw = new BufferedWriter(new FileWriter(dest))) {
            String line;
            int count = 0;
            while ((line = br.readLine()) != null) {
                bw.write(line);
                bw.newLine();
                count++;
            }
            bw.write("Nombre total de lignes copiées : " + count);
        }
    }
}
