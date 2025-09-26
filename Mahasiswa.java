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
