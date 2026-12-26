package com.rohitmane.hotel;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles File I/O persistence for hotel reservations using CSV format.
 */
public class FileStorage {
    private static final String FILE_PATH = "reservations.csv";

    public void saveReservations(List<Reservation> reservations) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_PATH))) {
            for (Reservation r : reservations) {
                writer.println(r.toCsvLine());
            }
        } catch (IOException e) {
            System.out.println("Error saving reservations: " + e.getMessage());
        }
    }

    public List<Reservation> loadReservations() {
        List<Reservation> list = new ArrayList<>();
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            return list;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Reservation r = Reservation.fromCsvLine(line.trim());
                if (r != null) {
                    list.add(r);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading reservations: " + e.getMessage());
        }
        return list;
    }
}
