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

// Member hanya bisa melihat dan mencari lagu.
public class Member extends User { // extends ini untuk membuat kelas ini bisa menggunakan kelas induknya User. jadi otomatis punya atribut dan method milik induknya User
    public Member(String nama, PlaylistArray playlist) {
        super(nama, playlist);
    }

    // Override hak akses Member
    @Override
    public void tampilkanAkses() {
    System.out.println("[MEMBER] " + getNama() + ": bisa melihat daftar dan mencari lagu.");
    }                                                                   
    // Override Member hanya boleh lihat (1), cari (4), dan keluar (6)
    @Override
    public boolean bolehMenu(int menu) {
        return menu == 1 || menu == 4 || menu == 6;
    }
}
