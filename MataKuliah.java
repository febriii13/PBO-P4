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
