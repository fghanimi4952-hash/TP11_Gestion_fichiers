package com.example.tp;

import java.io.*;
import java.util.List;

public class ObjectSerializer {

    /**
     * Sérialise une liste d’objets Record dans un fichier binaire.
     */
    public static void serialize(List<Record> data, String path) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(path))) {
            oos.writeObject(data);
        }
    }

    /**
     * Désérialise et retourne une liste d’objets Record.
     */
    @SuppressWarnings("unchecked")
    public static List<Record> deserialize(String path) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(path))) {
            return (List<Record>) ois.readObject();
        }
    }
}
