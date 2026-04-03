import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;

public class StudentFileWriter {
    public static void main(String[] args) {
        File file = new File("students.txt");

        if (file.exists()) {
            System.out.println("Warning: students.txt already exists. It will be overwritten.");
        }

        try (PrintWriter writer = new PrintWriter(file)) {
            writer.println("Ali Karimov 3.85 ComputerScience");
            writer.println("Karim Aliyev 3.92 Pedagogy");
            writer.println("Vali Ikramov 3.70 AiAndRobotics");
            writer.println("Ikrom Valiyev 3.55 ChemicalEngineering");
            writer.println("Valijon Shamsiyev 3.20 AppliedMathematics");

            System.out.println("File written successfully.");
        } catch (IOException e) {
            System.out.println("An error occurred while writing to the file: " + e.getMessage());
        }
    }
}