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

import java.util.Scanner;

// Playlist berbasis ARRAY STATIS (maksimal 10 lagu). Menggantikan class Playlist dari TK1
// dan sekarang berisi operasi Traversal, Searching, Insertion, Deletion, dan Sorting.
public class PlaylistArray {

    private static final int KAPASITAS = 10;      // membuat ukuran maksimum array
    private Lagu[] playlist = new Lagu[KAPASITAS]; // array untuk menyimpan objek Lagu
    private int jumlah = 0;                        // jumlah lagu yang sudah terisi. nilai awalnya dibuat 0.
    private Scanner input = new Scanner(System.in);

    // Constructor untuk mengisi lagu awal sebagai contoh data
    public PlaylistArray() {
        playlist[0] = new Lagu("Perfect", "Ed Sheeran", 4.23);
        playlist[1] = new Lagu("Seberapa Pantas", "Sheila on 7", 4.01);
        jumlah = 2; // Jumlah lagu jadi 2, sesuai dengan data awal.
    }

    // Getter dipakai class lain untuk membaca isi array
    public int getJumlah() { return jumlah; }
    public Lagu getLagu(int index) { return playlist[index]; }

    // TRAVERSAL
    // Menelusuri array dari indeks 0 sampai jumlah-1 dan menampilkan tiap lagu.
    // Setiap elemen dikunjungi tepat satu kali, jadi waktunya O(n).
    public void tampilkanSemuaLagu() {
        cetakDaftar("Daftar lagu saat ini:");
    }

    // untuk mencetak daftar dengan judul tertentu
    private void cetakDaftar(String judul) {
        System.out.println(judul);
        if (jumlah == 0) { // Kalau tidak ada isi playlist
            System.out.println("(playlist masih kosong)");
            return;
        }
        for (int i = 0; i < jumlah; i++) { // Kalau ada isi playlist
            Lagu l = playlist[i];
            System.out.printf("%d. %s - %s (%.2f menit)%n", i + 1, l.getJudul(), l.getArtis(), l.getDurasi()); // Akan menampilkan judul, artis dan durasi setiap lagu yang ada di playlist
        }
    }

    // INSERTION
    // Menambah lagu baru di posisi kosong pertama (setelah array atau baris terakhir).
    public void tambahLagu() {
        // Pemeriksaan playlist penuh
        if (jumlah >= KAPASITAS) {
            System.out.println("Playlist penuh! Maksimal " + KAPASITAS + " lagu.");
            return;
        }

        System.out.print("Masukkan judul lagu : ");
        String judul = input.nextLine().trim();
        // Validasi input
        if (judul.isEmpty() || artis.isEmpty()) {
            System.out.println("Judul dan artis tidak boleh kosong. Lagu tidak ditambahkan.");
            return;
        }
        // Cek judul ganda: tolak kalau judul sudah ada (tidak peduli huruf besar/kecil)
        if (cariIndex(judul) != -1) {
            System.out.println("Lagu \"" + judul + "\" sudah ada di playlist. Lagu tidak ditambahkan.");
            return;
        }
        System.out.print("Masukkan artis : ");
        String artis = input.nextLine().trim();
        if (artis.isEmpty()) {
            System.out.println("Artis tidak boleh kosong. Lagu tidak ditambahkan.");
            return;
        }
        System.out.print("Masukkan durasi (menit): ");
        String teksDurasi = input.nextLine().trim().replace(',', '.'); // replace ini supaya bisa menerima koma (,) atau titik (.)

        double durasi;
        try {
            durasi = Double.parseDouble(teksDurasi);
        } catch (NumberFormatException e) {
            System.out.println("Durasi harus berupa angka. Lagu tidak ditambahkan.");
            return;
        }
        if (Double.isNaN(durasi) || Double.isInfinite(durasi) || durasi <= 0) {
            System.out.println("Durasi harus lebih dari 0. Lagu tidak ditambahkan.");
            return;
        }
        

        playlist[jumlah] = new Lagu(judul, artis, durasi); // simpan di array atau slot kosong pertama
        jumlah++;                                          // jumlah lagu bertambah
        System.out.println("Lagu berhasil ditambahkan!");
        tampilkanSemuaLagu(); // Langsung akan menampilkan semua lagu termasuk yang baru ditambah
    }

    // SEARCHING (LINEAR SEARCH)
    // mencari lagu dari indeks 0 sampai akhir, berhenti saat ketemu.
    private int cariIndex(String judul) {
        for (int i = 0; i < jumlah; i++) {
            if (playlist[i].getJudul().equalsIgnoreCase(judul)) { //equalsIgnoreCase ini agar tidak peduli huruf besar/ kecil.
                return i;
            }
        }
        return -1;
    }

    // Mencari lagu berdasarkan judul dan menampilkan detailnya.
    public void cariLagu() {
        System.out.print("Masukkan judul lagu yang dicari: ");
        String judul = input.nextLine().trim();

        int idx = cariIndex(judul);
        if (idx == -1) { // kenapa bukan 0? Karena 0 itu posisi pertama di array, jadi -1 dipakai sebagai tanda "tidak ditemukan" (posisinya tidak ada di array)
            System.out.println("Lagu \"" + judul + "\" tidak ditemukan.");
        } else {
            System.out.println("Lagu ditemukan pada urutan ke-" + (idx + 1) + ":");
            playlist[idx].tampilkanInfo();
        }
    }

    // DELETION
    // Menghapus lagu berdasarkan judul.
    public void hapusLagu() {
        if (jumlah == 0) {
            System.out.println("Playlist kosong, tidak ada lagu yang bisa dihapus.");
            return;
        }

        System.out.print("Masukkan judul lagu yang dihapus: ");
        String judul = input.nextLine().trim();

        int idx = cariIndex(judul);
        if (idx == -1) {
            System.out.println("Lagu \"" + judul + "\" tidak ditemukan.");
            return;
        }

        // Geser elemen: playlist[i] diisi playlist[i+1], mulai dari posisi yang dihapus
        for (int i = idx; i < jumlah - 1; i++) {
            playlist[i] = playlist[i + 1];
        }
        playlist[jumlah - 1] = null; // slot terakhir dikosongkan
        jumlah--;                    // jumlah lagu berkurang

        System.out.println("Lagu \"" + judul + "\" berhasil dihapus!");
        tampilkanSemuaLagu();
    }

    // SORTING (BUBBLE SORT)
    // Mengurutkan lagu berdasarkan durasi secara ascending (kecil ke besar).
    public void urutkanLaguBerdasarkanDurasi() {
        if (jumlah < 2) { // Kalau lagu kurang dari 2 alias hanya 1.
            System.out.println("Lagu kurang dari 2, tidak ada yang perlu diurutkan.");
            return;
        }

        cetakDaftar("Sebelum pengurutan:");

        for (int i = 0; i < jumlah - 1; i++) {
            boolean adaTukar = false;
            for (int j = 0; j < jumlah - 1 - i; j++) {
                if (playlist[j].getDurasi() > playlist[j + 1].getDurasi()) {
                    // tukar posisi dua lagu
                    Lagu sementara = playlist[j];
                    playlist[j] = playlist[j + 1];
                    playlist[j + 1] = sementara;
                    adaTukar = true;
                }
            }
            if (!adaTukar) {
                break; // sudah terurut, tidak perlu lanjut
            }
        }

        System.out.println();
        cetakDaftar("Sesudah pengurutan (durasi ascending):");
    }

    // -------------------- MENU --------------------
    // Menampilkan menu dan menjalankan operasi sesuai pilihan sampai pengguna keluar.
    public void jalankanMenu(User user) {
        boolean jalan = true;
        while (jalan) {
            System.out.println();
            System.out.println("--- MENU PLAYLIST MUSIK ---");
            System.out.println("1. Tampilkan semua lagu");
            System.out.println("2. Tambah lagu baru");
            System.out.println("3. Hapus lagu berdasarkan judul");
            System.out.println("4. Cari lagu berdasarkan judul");
            System.out.println("5. Urutkan berdasarkan durasi");
            System.out.println("6. Keluar");
            System.out.print("Pilih menu: ");

            int pilihan;
            // Bagian try-catch ini biar program nggak crash kalau pengguna ngetik yang bukan angka (misalnya "abc").
            try {
                pilihan = Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                pilihan = -1; // Kalau bukan angka, pilihan jadinya diisi -1. Itu bukan menu yang valid (menu cuma 1-6), jadi nanti ketangkap sama pengecekan di bawah dan muncul pesan "Pilihan tidak valid".
            }

            if (pilihan < 1 || pilihan > 6) { // di luar 1-6 berarti tidak valid
                System.out.println("Pilihan tidak valid, masukkan angka 1-6.");
                continue;
            }
            if (!user.bolehMenu(pilihan)) { // cek hak akses: Member tidak boleh tambah/hapus/urutkan
                System.out.println("Akses ditolak: menu ini hanya untuk Admin.");
                continue;
            }

            switch (pilihan) {
                case 1:
                    user.lihatDaftarLagu();   // Traversal (method milik parent User)
                    break;
                case 2: tambahLagu(); break;
                case 3: hapusLagu(); break;
                case 4: cariLagu(); break;
                case 5: urutkanLaguBerdasarkanDurasi(); break;
                case 6:
                    System.out.println("Anda keluar dari akun " + user.getNama() + ".");
                    jalan = false;
                    break;
            }
        }
    }

    // Layar awal: pengguna pilih mau masuk sebagai Admin atau Member, baru setelah itu masuk ke menu playlist.
    public void mulai() {
        boolean jalan = true;
        while (jalan) {
            System.out.println();
            System.out.println("--- PLAYLIST MUSIK ---");
            System.out.println("1. Masuk sebagai Admin");
            System.out.println("2. Masuk sebagai Member");
            System.out.println("0. Keluar program");
            System.out.print("Pilih: ");
            String pilih = input.nextLine().trim();

            if (pilih.equals("1") || pilih.equals("2")) {
                System.out.print("Nama: ");
                String nama = input.nextLine().trim();
                User user;
                if (pilih.equals("1")) {
                    user = new Admin(nama, this);
                } else {
                    user = new Member(nama, this);
                }
                System.out.println();
                user.tampilkanAkses(); // menampilkan akses (Admin atau Member) (polymorphism)
                jalankanMenu(user);
            } else if (pilih.equals("0")) {
                System.out.println("Terima kasih!");
                jalan = false;
            } else {
                System.out.println("Pilihan tidak valid.");
            }
        }
    }

    public static void main(String[] args) {
        new PlaylistArray().mulai();
    }
}
