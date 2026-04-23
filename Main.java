import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== SIMULASI SISTEM KAMPUS ===");

        // SIMULASI DOSEN
        System.out.println("\n--- Input Data Dosen ---");
        System.out.print("Masukkan Nama Dosen: ");
        String teacherName = input.nextLine();
        System.out.print("Masukkan Alamat Dosen: ");
        String teacherAddress = input.nextLine();
        
        Teacher dosen = new Teacher(teacherName, teacherAddress);

        // dibuat loop supaya langsung keluar jika lebh dari max
        int jmlMatkulDosen;
        while (true) {
                    System.out.print("Berapa mata kuliah yang diampu? (Max 5): ");
                    jmlMatkulDosen = input.nextInt();
                    input.nextLine(); 

                    if (jmlMatkulDosen <= 5 && jmlMatkulDosen >= 0) {
                        break; // Keluar dari loop jika input valid (0-5)
                    } else {
                        System.out.println(">> Penuh! Maksimal hanya 5 mata kuliah");
                    }
                }
                // loop banyaknya matkul
        for (int i = 0; i < jmlMatkulDosen; i++) {
            System.out.print("Masukkan nama mata kuliah ke-" + (i + 1) + ": ");
            String matkul = input.nextLine();
            
            boolean berhasil = dosen.addCourse(matkul);
            if (berhasil) {
                System.out.println(">> Mata kuliah berhasil ditambahkan!");
            } else {
                System.out.println(">> Mata kuliah sudah ada sebelumnya.");
            }
        }
        System.out.print("\nTulis mata kuliah yang ingin dihapus? (ketik no untuk skip): ");
        String hapusMatkul = input.nextLine();

        // perintah hapus matkul dosen
        if (!hapusMatkul.equalsIgnoreCase("no")) {
            boolean berhasilHapus = dosen.removeCourse(hapusMatkul);
            if (berhasilHapus) {
                System.out.println(">> Berhasil! Mata kuliah '" + hapusMatkul + "' telah dihapus.");
            } else {
                System.out.println(">> Gagal! Mata kuliah '" + hapusMatkul + "' tidak ditemukan.");
            }
        } else {
            System.out.println(">> Tidak ada mata kuliah yang dihapus.");
        }

        // SIMULASI MAHASISWA
        System.out.println("\n--- Input Data Mahasiswa ---");
        System.out.print("Masukkan Nama Mahasiswa: ");
        String studentName = input.nextLine();
        System.out.print("Masukkan Alamat Mahasiswa: ");
        String studentAddress = input.nextLine();
        
        Student mahasiswa = new Student(studentName, studentAddress);

        int jmlNilai;
        // Logika perulangan untuk validasi input
        while (true) {
            System.out.print("Berapa mata kuliah Mahasiswa ini? (Max 5): ");
            jmlNilai = input.nextInt();
            input.nextLine(); // Bersihkan buffer

            if (jmlNilai <= 5 && jmlNilai >= 0) {
                break; // Keluar dari loop jika input valid
            } else {
                System.out.println("Penuh! Maksimal hanya 5 mata kuliah. Silakan input ulang.");
            }
        }

        // loop input matkul
        for (int i = 0; i < jmlNilai; i++) {
            System.out.print("Nama mata kuliah ke-" + (i + 1) + ": ");
            String namaMatkul = input.nextLine();
            System.out.print("Nilai untuk " + namaMatkul + ": ");
            int nilai = input.nextInt();
            input.nextLine(); 
            
            mahasiswa.addCourseGrade(namaMatkul, nilai);
        }

// --- 3. HASIL AKHIR ---
        System.out.println("\n==================================");
        System.out.println("       Dosen");
        System.out.println("==================================");
        System.out.println("Dosen: " + dosen.getName());
        System.out.println("alamat: " + dosen.getAddress());
        
        dosen.printCourses(); 

        System.out.println("\n==================================");
        System.out.println("       Mahasiswa");
        System.out.println("==================================");
        System.out.println("Mahasiswa: " + mahasiswa.getName());
        System.out.println("alamat: " + mahasiswa.getAddress());
        mahasiswa.printGrades();
        System.out.println("Rata-rata Nilai: " + mahasiswa.getAverageGrade());
        System.out.println("==================================");

        input.close();
    }
}