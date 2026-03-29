class mahasiswa {
    // Atribut
    String nama, prodi, NIM;
    int umur, nilai;

    // Konstruktor untuk inisialisasi data
    mahasiswa(String nama, String prodi, String NIM, int umur, int nilai) {
        this.nama = nama;
        this.prodi = prodi;
        this.NIM = NIM;
        this.umur = umur;
        this.nilai = nilai;
    }

    // Method untuk menampilkan data
    void TampilMahasiswa() {
        System.out.println("Nama  : " + nama);
        System.out.println("Prodi : " + prodi);
        System.out.println("NIM   : " + NIM);
        System.out.println("Umur  : " + umur);
        System.out.println("Nilai : " + nilai);
    }
}

class percobaan1 {
    public static void main(String[] args) {
        // Membuat 2 objek dari class mahasiswa
        mahasiswa mahasiswa1 = new mahasiswa("Zhuxin my bini", "Teknik Informatika", "129", 22, 90);
        mahasiswa mahasiswa2 = new mahasiswa("SuperToYy nih bos", "Teknik Informatika", "124", 23, 85);

        System.out.println("Data mahasiswa ITERA");
        System.out.println();

        // Memanggil method tampil
        mahasiswa1.TampilMahasiswa();
        System.out.println();
        mahasiswa2.TampilMahasiswa();
    }
}