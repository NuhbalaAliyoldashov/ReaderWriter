import java.io.*;
public class Main2 {
    public static void main(String[] args) throws IOException {
        String desktopPath = "C:/Users/lenovo/OneDrive/Masaüstü";
        File logFile = new File(desktopPath, "test.txt");

        if (!logFile.exists()) {
            try {
                logFile.createNewFile();  // Fayl yaradılır
                System.out.println("File created: " + logFile.getAbsolutePath());
            } catch (IOException e) {
                System.out.println("Error creating file: " + e.getMessage());
            }
        }

        try (FileWriter fw = new FileWriter("output.txt");
             BufferedWriter bw = new BufferedWriter(fw)){
            bw.write("Hello");
            bw.newLine();
            bw.write("Java");
            bw.newLine();
            bw.write("Group Proteus!!!");

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        try (FileReader fileReader = new FileReader("output.txt");
             BufferedReader bufferedReader = new BufferedReader(fileReader)) {

            String line;
            while((line = bufferedReader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}