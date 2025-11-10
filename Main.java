import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan NIM Mahasiswa : ");
        String nim = input.nextLine();
        System.out.print("Masukkan Nama Mahasiswa: ");
        String nama = input.nextLine();

        Mahasiswa mhs = new Mahasiswa(nim, nama);

        while (true) {
            System.out.println("\nTambah Mata Kuliah");
            System.out.print("Kode MK   : ");
            String kode = input.nextLine();
            System.out.print("Nama MK   : ");
            String namaMK = input.nextLine();
            System.out.print("Jumlah SKS: ");
            int sks = input.nextInt();
            input.nextLine();

            MataKuliah mk = new MataKuliah(kode, namaMK, sks);
            if (!mhs.tambahMataKuliah(mk)) {
                System.out.println("Tidak bisa menambah mata kuliah karena SKS melebihi batas.");
                break;
            }

            System.out.print("Tambah mata kuliah lagi? (y/n): ");
            String lanjut = input.nextLine();
            if (lanjut.equalsIgnoreCase("n")) {
                break;
            }
        }

        mhs.cetakKRS();
        input.close();
    }
}
