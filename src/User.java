/*
 * TUGAS KELOMPOK 2 - COSC6025 Data Structures and Algorithm Analysis
 * Kelas: DACA-LEC
 * Sistem Manajemen Playlist Musik (Operasi Array)
 *
 * Identitas Kelompok (Group-6):
 * 1. ARYA JATI YUDHA PERWIRA - 2902858420
 * 2. RESTA FEBYANTO - 2902839062
 * 3. MOCHAMMAD DIMAS EDITIYA - 2902860974
 * 4. MARULI TUA HASIAN SIAGIAN - 2902855702
 * 5. ERY SADEWO - 2802645393
 */

// Parent class: berisi data dan perilaku yang sama untuk semua pengguna.
public class User {
    private String nama;
    protected PlaylistArray playlist; // protected supaya bisa dipakai class turunan

    public User(String nama, PlaylistArray playlist) {
        this.nama = nama;
        this.playlist = playlist;
    }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    // Ini method yang akan di override oleh class turunannya (polymorphism)
    public void tampilkanAkses() {
        System.out.println(nama);
    }

    // Menentukan menu mana yang boleh dipakai pengguna. Default: hanya lihat (1), cari (4), dan keluar (6).
    public boolean bolehMenu(int menu) {
        return menu == 1 || menu == 4 || menu == 6;
    }

    // Melihat daftar semua lagu. Ditulis sekali di kelas induk, jadi Admin dan Member sama-sama bisa memakainya (inheritance). Isinya memanggil operasi Traversal.
    public void lihatDaftarLagu() {
        playlist.tampilkanSemuaLagu();
    }
}
