import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class CSVCopy {
    public static void main(String[] args) {
        // Mengambil sumber data dari file students.csv yang kamu buat pertama kali
        String sourceFile = "students.csv";
        // File tujuan backup baru yang akan otomatis dibuat oleh sistem
        String targetFile = "students_backup.csv";

        System.out.println("Memulai proses penyalinan file...");

        try (BufferedReader br = new BufferedReader(new FileReader(sourceFile));
             BufferedWriter bw = new BufferedWriter(new FileWriter(targetFile))) {
            
            String line;
            int barisTersalin = 0;

            // Membaca baris dari file asal dan langsung menulisnya ke file tujuan
            while ((line = br.readLine()) != null) {
                bw.write(line);
                bw.newLine(); // Memberikan baris baru di file cadangan
                barisTersalin++;
            }

            System.out.println("Penyalinan selesai dengan sukses!");
            System.out.println("Berhasil menyalin " + barisTersalin + " baris ke file: " + targetFile);

        } catch (IOException e) {
            System.out.println("Terjadi kesalahan saat menyalin file.");
            e.printStackTrace();
        }
    }
}