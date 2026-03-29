class percobaan3 {
    // Method untuk mengecek nilai dengan parameter objek [cite: 101, 124]
    void ceknilai(mahasiswa mhs) {
        if (mhs.nilai >= 75) {
            System.out.println(mhs.nama + " Lulus");
        } else {
            System.out.println(mhs.nama + " Tidak Lulus");
        }
    }

    public static void main(String[] args) {
        // Inisialisasi objek mahasiswa [cite: 100]
        mahasiswa mahasiswa1 = new mahasiswa("Zhuxin my bini", "Teknik Informatika", "129", 22, 90);
        mahasiswa mahasiswa2 = new mahasiswa("SuperToYy nih bos", "Teknik Informatika", "124", 23, 85);
        mahasiswa mahasiswa3 = new mahasiswa("Kelra Jago bgt jir", "Teknik Elektro", "123", 24, 88);

        // Eksekusi pengecekan [cite: 102]
        percobaan3 percobaan = new percobaan3();
        percobaan.ceknilai(mahasiswa1);
        percobaan.ceknilai(mahasiswa2);
        percobaan.ceknilai(mahasiswa3);
    }
}