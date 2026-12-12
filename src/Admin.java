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

// Admin bertugas mengelola playlist: menambah, menghapus, mengurutkan, dan melihat lagu.
public class Admin extends User { // extends = Admin mewarisi User
    public Admin(String nama, PlaylistArray playlist) {
        super(nama, playlist); // memanggil constructor parent
    }

    // Override hak akses Admin
    @Override
    public void tampilkanAkses() {
        System.out.println("[ADMIN] " + getNama() + ": bisa menampilkan, menambah, menghapus, mencari, dan mengurutkan lagu.");
    }

    // Override Admin boleh memakai semua menu
    @Override
    public boolean bolehMenu(int menu) {
        return true;
    }
}
