import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CSVReader {
    public static void main(String[] args) {
        // PENTING: Ganti path ini sesuai letak file students.csv di laptopmu
        String csvFile = "students.csv";
        String line;
        String csvSplitBy = ",";
        int indeks = 0;
        int totalBaris = 0; 

        System.out.println("NIM, NAMA, UMUR, PRODI");
        System.out.println("------------------------");

        try (BufferedReader br = new BufferedReader(new FileReader(csvFile))) {
            while ((line = br.readLine()) != null) {
                indeks++;
                if (indeks > 1) {
                    String[] student = line.split(csvSplitBy);
                    if (student.length >= 4) {
                        System.out.println(student[0].trim() + ", " + student[1].trim() + ", " + student[2].trim() + ", " + student[3].trim());
                    }
                }
                totalBaris++; 
            }
            
            System.out.println("------------------------");
            System.out.println("Total baris dalam file (termasuk header): " + totalBaris);
            System.out.println("Total data mahasiswa: " + (totalBaris - 1));

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}