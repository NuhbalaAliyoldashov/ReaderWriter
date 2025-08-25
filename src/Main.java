import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
public class Main {
    public static void main(String[] args) {

        String desktopPath = "C:/Users/lenovo/OneDrive/Masaüstü";
        File Logs = new File(desktopPath, "Logs");


        if (!Logs.exists()) {
            Logs.mkdir();
            System.out.println("Directory created: " + Logs.getAbsolutePath());
        } else {
            System.out.println("Directory already exists: " + Logs.getAbsolutePath());
        }
        LocalDate now = LocalDate.now();
        String fileName= "logs_"+ now +".txt";
        File logFile = new File(Logs, fileName);

        if (!logFile.exists()) {
            try {
                logFile.createNewFile();
                System.out.println("File created: " + logFile.getAbsolutePath());
            } catch (IOException e) {
                System.out.println("Error creating file: " + e.getMessage());
            }
        }
        System.out.println("Fayl adı: " + logFile.getName());
        System.out.println("Tam yolu: " + logFile.getAbsolutePath());
        System.out.println("Fayl ölçüsü: " + logFile.length() + " bytes");
    }
}