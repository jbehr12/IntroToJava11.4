import java.io.*;
import java.util.*;

public class CarFilter {
   public static void main (String[] args) {
        
        String inputFile = "carDetails.txt";
        String outputFile = "filteredCarDetails.txt";
        filteredCars(inputFile, outputFile);
   }

   public static void filteredCars(String inputFile, String outputFile) {
        List<String> filteredList = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile))) {
            String header = reader.readLine();
            if (header == null) {
                System.out.println("This file has no contents.");
                return;
            }

            filteredList.add(header);
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(", ");
                if (parts.length < 2) continue;
                try {
                    double horsepower = Double.parseDouble(parts[2].trim());
                    if (horsepower >= 250) {
                        filteredList.add(line);
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Skipping invalid value: " + parts[2]);
                }
            }

            try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
                for (String car : filteredList) {
                    writer.write(car);
                    writer.newLine();
                }
            }

            System.out.println("Cars saved to new file: " + outputFile + ".");
        } catch (IOException e) {
            System.out.println("Error writing oe saving this file: " + e.getMessage());
        }
    }
}
