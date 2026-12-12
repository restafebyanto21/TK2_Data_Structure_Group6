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

// Merepresentasikan satu lagu. Atribut private (enkapsulasi), diakses lewat getter dan setter.
public class Lagu {
    private String judul;
    private String artis;
    private double durasi; // dalam menit

    // ini Constructornya untuk mengisi data lagu
    public Lagu(String judul, String artis, double durasi) {
        this.judul = judul;
        this.artis = artis;
        setDurasi(durasi); // lewat setter supaya ikut divalidasi
    }

    public String getJudul() { return judul; }
    public void setJudul(String judul) { this.judul = judul; }

    public String getArtis() { return artis; }
    public void setArtis(String artis) { this.artis = artis; }

    public double getDurasi() { return durasi; }

    // Setter durasi dengan validasi: durasi harus lebih dari 0
    public void setDurasi(double durasi) {
        if (durasi > 0) {
            this.durasi = durasi;
        } else {
            System.out.println("Durasi tidak valid, harus lebih dari 0.");
        }
    }

    // Menampilkan informasi lengkap lagu
    public void tampilkanInfo() {
        System.out.println("Judul  : " + judul);
        System.out.println("Artis  : " + artis);
        System.out.printf("Durasi : %.2f menit%n", durasi);
    }
}
