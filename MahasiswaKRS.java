import java.util.Scanner;

class MataKuliah {
    private String kode;
    private String nama;
    private int sks;

    public MataKuliah(String kode, String nama, int sks) {
        this.kode = kode;
        this.nama = nama;
        this.sks = sks;
    }

    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public int getSks() {
        return sks;
    }

    @Override
    public String toString() {
        return "Kode: " + kode + ", Nama: " + nama + ", SKS: " + sks;
    }
}

class Mahasiswa {
    private String nim;
    private String nama;
    private MataKuliah[] mataKuliahList;
    private int count;
    private int totalSks;

    public Mahasiswa(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
        this.mataKuliahList = new MataKuliah[10];
        this.count = 0;
        this.totalSks = 0;
    }

    public String getNim() {
        return nim;
    }

    public String getNama() {
        return nama;
    }

    public void tambahMataKuliah(MataKuliah mk) {
        if (totalSks + mk.getSks() <= 24 && count < 10) {
            mataKuliahList[count] = mk;
            count++;
            totalSks += mk.getSks();
        } else {
            System.out.println("Tidak dapat menambah mata kuliah. Total SKS akan melebihi 24 atau daftar penuh.");
        }
    }

    public MataKuliah[] getMataKuliahList() {
        return mataKuliahList;
    }

    public int getCount() {
        return count;
    }

    public int getTotalSks() {
        return totalSks;
    }

    public String getKPS() {
        if (nim.startsWith("1")) {
            return "Dr. Ahmad";
        } else if (nim.startsWith("2")) {
            return "Dr. Budi";
        } else {
            return "Dr. Citra";
        }
    }
}

public class MahasiswaKRS {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan NIM: ");
        String nim = in.nextLine();
        System.out.print("Masukkan Nama: ");
        String nama = in.nextLine();

        Mahasiswa mahasiswa = new Mahasiswa(nim, nama);

        while (true) {
            System.out.print("Masukkan kode mata kuliah ('selesai' untuk berhenti): ");
            String kode = in.nextLine();
            if (kode.equalsIgnoreCase("selesai")) {
                break;
            }
            System.out.print("Masukkan nama mata kuliah: ");
            String namaMk = in.nextLine();
            System.out.print("Masukkan SKS mata kuliah: ");
            int sks = in.nextInt();
            in.nextLine();

            MataKuliah mk = new MataKuliah(kode, namaMk, sks);
            mahasiswa.tambahMataKuliah(mk);
        }

        System.out.println("\n=== KARTU RENCANA STUDI ===");
        System.out.println("NIM: " + mahasiswa.getNim());
        System.out.println("Nama: " + mahasiswa.getNama());
        System.out.println("Daftar Mata Kuliah:");
        for (int i = 0; i < mahasiswa.getCount(); i++) {
            System.out.println("- " + mahasiswa.getMataKuliahList()[i].toString());
        }
        System.out.println("Total SKS: " + mahasiswa.getTotalSks());
        System.out.println("TTD KPS: " + mahasiswa.getKPS());

        in.close();
    }
}