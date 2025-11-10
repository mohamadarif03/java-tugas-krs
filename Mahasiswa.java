import java.util.ArrayList;

public class Mahasiswa {
    private String nim;
    private String nama;
    private ArrayList<MataKuliah> daftarMK;
    private final int BATAS_SKS = 24;

    public Mahasiswa(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
        this.daftarMK = new ArrayList<>();
    }

    public boolean tambahMataKuliah(MataKuliah mk) {
        int total = hitungTotalSKS();
        if (total + mk.getSks() > BATAS_SKS) {
            System.out.println("❌ SKS melebihi batas maksimum (" + BATAS_SKS + ")");
            return false;
        } else {
            daftarMK.add(mk);
            return true;
        }
    }

    public int hitungTotalSKS() {
        int total = 0;
        for (MataKuliah mk : daftarMK) {
            total += mk.getSks();
        }
        return total;
    }

    public void cetakKRS() {
        System.out.println("\n==================== KARTU RENCANA STUDI ====================");
        System.out.println("NIM   : " + nim);
        System.out.println("Nama  : " + nama);
        System.out.println("-------------------------------------------------------------");
        System.out.printf("%-10s| %-30s| %s\n", "Kode", "Nama Mata Kuliah", "SKS");
        System.out.println("-------------------------------------------------------------");

        for (MataKuliah mk : daftarMK) {
            mk.tampilData();
        }

        System.out.println("-------------------------------------------------------------");
        System.out.println("Total SKS : " + hitungTotalSKS());
        System.out.println("-------------------------------------------------------------");
        System.out.println("Tanda Tangan KPS: ( " + nama + " - " + nim + " )");
        System.out.println("=============================================================\n");
    }
}
