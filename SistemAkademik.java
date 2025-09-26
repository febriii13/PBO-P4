import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Orang {
    protected String nama;
    protected String alamat;

    public Orang(String nama, String alamat) {
        this.nama = nama;
        this.alamat = alamat;
    }

    // Getters
    public String getNama() {
        return nama;
    }

    public String getAlamat() {
        return alamat;
    }
}

class Mahasiswa extends Orang {
    private String nim;
    private String jurusan;
    private List<MataKuliah> mkDiambil;

    public Mahasiswa(String nama, String alamat, String nim, String jurusan) {
        super(nama, alamat);
        this.nim = nim;
        this.jurusan = jurusan;
        this.mkDiambil = new ArrayList<>();
    }

    public void tambahMataKuliah(MataKuliah mk) {
        mkDiambil.add(mk);
    }

    // Getters
    public String getNim() {
        return nim;
    }

    public String getJurusan() {
        return jurusan;
    }

    public List<MataKuliah> getMkDiambil() {
        return mkDiambil;
    }
}

class Dosen extends Orang {
    private String nidn;
    private String mataKuliah;

    public Dosen(String nama, String alamat, String nidn, String mataKuliah) {
        super(nama, alamat);
        this.nidn = nidn;
        this.mataKuliah = mataKuliah;
    }

    // Getters
    public String getNidn() {
        return nidn;
    }

    public String getMataKuliah() {
        return mataKuliah;
    }
}

class MataKuliah {
    private String namaMK;
    private int sks;

    public MataKuliah(String namaMK, int sks) {
        this.namaMK = namaMK;
        this.sks = sks;
    }

    // Getters
    public String getNamaMK() {
        return namaMK;
    }

    public int getSks() {
        return sks;
    }

    @Override
    public String toString() {
        return namaMK + " (" + sks + " SKS)";
    }
}

public class SistemAkademik {
    private static ArrayList<Mahasiswa> daftarMahasiswa = new ArrayList<>();
    private static ArrayList<Dosen> daftarDosen = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            tampilkanMenu();
            int pilihan = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (pilihan) {
                case 1:
                    tambahMahasiswa();
                    break;
                case 2:
                    tambahDosen();
                    break;
                case 3:
                    lihatSemuaData();
                    break;
                case 4:
                    System.out.println("Terima kasih!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
    }

    private static void tampilkanMenu() {
        System.out.println("\n=== Sistem Akademik ===");
        System.out.println("1. Tambah Mahasiswa");
        System.out.println("2. Tambah Dosen");
        System.out.println("3. Lihat Semua Data");
        System.out.println("4. Keluar");
        System.out.print("Pilih menu: ");
    }

    private static void tambahMahasiswa() {
        System.out.print("Masukkan Nama Mahasiswa: ");
        String nama = scanner.nextLine();
        System.out.print("Masukkan Alamat: ");
        String alamat = scanner.nextLine();
        System.out.print("Masukkan NIM: ");
        String nim = scanner.nextLine();
        System.out.print("Masukkan Jurusan: ");
        String jurusan = scanner.nextLine();

        Mahasiswa mhs = new Mahasiswa(nama, alamat, nim, jurusan);

        System.out.print("Berapa jumlah mata kuliah yang diambil? ");
        int jumlahMK = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        for (int i = 1; i <= jumlahMK; i++) {
            System.out.print("Masukkan Mata Kuliah " + i + ": ");
            String namaMK = scanner.nextLine();
            System.out.print("Masukkan SKS: ");
            int sks = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            MataKuliah mk = new MataKuliah(namaMK, sks);
            mhs.tambahMataKuliah(mk);
        }

        daftarMahasiswa.add(mhs);
        System.out.println("Mahasiswa berhasil ditambahkan!");
    }

    private static void tambahDosen() {
        System.out.print("Masukkan Nama Dosen: ");
        String nama = scanner.nextLine();
        System.out.print("Masukkan Alamat: ");
        String alamat = scanner.nextLine();
        System.out.print("Masukkan NIDN: ");
        String nidn = scanner.nextLine();
        System.out.print("Masukkan Mata Kuliah: ");
        String mataKuliah = scanner.nextLine();

        Dosen dsn = new Dosen(nama, alamat, nidn, mataKuliah);
        daftarDosen.add(dsn);
        System.out.println("Dosen berhasil ditambahkan!");
    }

    private static void lihatSemuaData() {
        System.out.println("\n--- Daftar Mahasiswa ---");
        if (daftarMahasiswa.isEmpty()) {
            System.out.println("Tidak ada data mahasiswa.");
        } else {
            for (Mahasiswa mhs : daftarMahasiswa) {
                System.out.println("Mahasiswa: " + mhs.getNama() + " (" + mhs.getJurusan() + ")");
                if (mhs.getMkDiambil().isEmpty()) {
                    System.out.println("- Tidak ada mata kuliah.");
                } else {
                    for (MataKuliah mk : mhs.getMkDiambil()) {
                        System.out.println("- " + mk.toString());
                    }
                }
                System.out.println(); // Baris kosong untuk pemisah
            }
        }

        System.out.println("--- Daftar Dosen ---");
        if (daftarDosen.isEmpty()) {
            System.out.println("Tidak ada data dosen.");
        } else {
            for (Dosen dsn : daftarDosen) {
                System.out.println("Dosen: " + dsn.getNama() + " (NIDN: " + dsn.getNidn() + ", Mata Kuliah: " + dsn.getMataKuliah() + ")");
            }
        }
        System.out.println(); // Baris kosong akhir
    }
}
