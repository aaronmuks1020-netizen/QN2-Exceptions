import java.io.*;

public class FileExample {

    public static void main(String[] args) {

        try (BufferedReader reader =
                new BufferedReader(new FileReader("data.txt"))) {

            String line = reader.readLine();
            System.out.println(line);

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}