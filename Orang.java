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
