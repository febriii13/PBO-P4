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
