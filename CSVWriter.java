import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class CSVWriter {
    public static void main(String[] args) {
        // Menyimpan file baru di folder proyek kamu saat ini
        String csvFile = "new_student.csv";
        Scanner scanner = new Scanner(System.in);

        // Mode 'true' agar data baru ditambahkan di bawahnya tanpa menghapus data lama
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(csvFile, true))) {
            System.out.print("Masukkan jumlah data mahasiswa yang ingin diinput: ");
            int jumlahData = scanner.nextInt();
            scanner.nextLine(); // Membersihkan sisa baris baru di buffer

            for (int i = 0; i < jumlahData; i++) {
                System.out.println("\nData Mahasiswa ke-" + (i + 1));
                
                System.out.print("Masukkan NIM   : ");
                String nim = scanner.nextLine();
                
                System.out.print("Masukkan Nama  : ");
                String nama = scanner.nextLine();
                
                System.out.print("Masukkan Umur  : ");
                String umur = scanner.nextLine();
                
                System.out.print("Masukkan Prodi : ");
                String prodi = scanner.nextLine();

                // Menggabungkan input menjadi baris berformat CSV
                String line = nim + ", " + nama + ", " + umur + ", " + prodi;
                
                // Menulis data ke file
                bw.write(line);
                bw.newLine(); // Memberikan baris baru
            }
            
            System.out.println("\nData berhasil disimpan ke " + csvFile);

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            scanner.close(); // Menutup objek scanner
        }
    }
}