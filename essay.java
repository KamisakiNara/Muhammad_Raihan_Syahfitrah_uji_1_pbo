/*
 * ============================================================
 *  Nama   : Muhammad Raihan Syahfitrah
 *  NIM    : 4253250032
 *  Kelas  : PSIK25A
 *  Ujian Tengah Semester Pemrograman Berorientasi Objek
 * ============================================================
 */

public class essay {

    public static void main(String[] args) {
        System.out.println("Essay OOP - Baca komentar di source code untuk jawaban lengkap.");
    }
}


// ╔══════════════════════════════════════════════════════════════╗
// ║  SOAL 1                                                      ║
// ║  Jelaskan bagaimana prinsip encapsulation, inheritance,      ║
// ║  polymorphism, dan abstraction saling mendukung dalam        ║
// ║  membangun sistem perangkat lunak yang mudah dikembangkan    ║
// ║  dan dipelihara. Sertakan analogi kehidupan nyata.           ║
// ╚══════════════════════════════════════════════════════════════╝

/*
 * JAWABAN SOAL 1
 * --------------
 *
 * ── 1. ABSTRACTION ─────────────────────────────────────────────
 * Abstraction adalah tentang menyembunyikan detail yang tidak perlu
 * dan hanya menampilkan "apa yang bisa dilakukan", bukan "bagaimana
 * caranya". Ini adalah titik awal desain sistem.
 *
 * Analogi: Ketika kamu menekan tombol power di TV, kamu tidak perlu
 * tahu rangkaian listrik di dalamnya. Kamu cukup tahu: "tekan tombol
 * = TV menyala". Itulah abstraksi.
 *
 * ── 2. ENCAPSULATION ───────────────────────────────────────────
 * Encapsulation melindungi data internal class dari akses liar.
 * Field disembunyikan (private), dan hanya bisa diakses lewat
 * method yang sudah kita kontrol (getter/setter).
 *
 * Analogi: ATM adalah contoh sempurna. Kamu tidak bisa langsung
 * masuk ke brankas bank dan ambil uang sendiri. Kamu harus lewat
 * mesin ATM yang mengatur validasi, batas penarikan, dan pencatatan.
 * Data (saldo) terlindungi, dan akses hanya bisa lewat "pintu resmi".
 *
 * ── 3. INHERITANCE ─────────────────────────────────────────────
 * Inheritance memungkinkan sebuah class mewarisi sifat dan perilaku
 * dari class lain. Ini menghindari duplikasi kode dan membuat
 * hierarki yang logis.
 *
 * Analogi: Bayangkan formulir di kantor. Ada formulir umum yang berisi
 * nama, alamat, tanggal lahir. Lalu ada formulir khusus karyawan yang
 * mewarisi semua kolom umum itu, ditambah kolom jabatan dan gaji.
 * Tidak perlu tulis ulang kolom nama dari awal.
 *
 * ── 4. POLYMORPHISM ────────────────────────────────────────────
 * Polymorphism berarti satu perintah bisa menghasilkan perilaku
 * berbeda tergantung siapa yang menjalankannya. Kode jadi fleksibel
 * dan tidak perlu banyak kondisi if-else.
 *
 * Analogi: Perintah "buat suara" diberikan ke kucing, anjing, dan
 * burung. Hasilnya berbeda: "Meow", "Guk", "Cuit". Perintahnya sama,
 * tapi implementasinya masing-masing punya cara sendiri.
 *
 * ── BAGAIMANA KEEMPAT HAL TERSEBUT SALING MENDUKUNG ───────────────────
 * Dalam praktik nyata, abstraction menentukan "kontrak" (apa yang
 * harus bisa dilakukan sistem). Inheritance mewujudkan kontrak itu
 * lewat hierarki class yang terstruktur. Encapsulation menjaga agar
 * data di setiap class aman dari perubahan sembarangan. Lalu
 * polymorphism memastikan kita bisa menulis kode yang bekerja untuk
 * semua jenis objek tanpa perlu tahu detailnya.
 *
 * Hasilnya: sistem yang mudah diperluas (tambah class baru tanpa ubah
 * yang lama), mudah diuji (tiap class punya tanggung jawab yang jelas),
 * dan mudah dipahami oleh developer lain.
 */


// ╔══════════════════════════════════════════════════════════════╗
// ║  SOAL 2                                                      ║
// ║  Apa kelebihan Java 21 dibanding versi sebelumnya dalam OOP? ║
// ║  Berikan minimal dua fitur modern dan jelaskan dampaknya.    ║
// ╚══════════════════════════════════════════════════════════════╝

/*
 * JAWABAN SOAL 2
 * 
 * Java 21 (LTS) membawa sejumlah fitur yang memang terasa seperti
 * "napas segar" buat developer OOP. Dua fitur paling relevan adalah:
 *
 * ── FITUR 1: SEALED CLASSES (Stabil di Java 17, disempurnakan di Java 21)
 *
 * Sealed class memungkinkan kita mengontrol secara eksplisit class mana
 * saja yang boleh meng-extend sebuah class atau interface. Ini adalah
 * cara yang jauh lebih aman dan ekspresif dibanding pendekatan lama.
 *
 * Sebelum sealed class (Java lama):
 * Kalau kita punya class Bentuk dan ingin membatasi subclass-nya,
 * tidak ada cara resmi untuk itu. Siapa saja bisa extends Bentuk,
 * bahkan dari package lain. Kita hanya bisa menggunakan final class
 * (tapi itu memblokir semua inheritance, bukan membatasi).
 *
 * Dengan sealed class (Java 17-21):
 * Kita bisa tulis: "sealed class Bentuk permits Lingkaran, Persegi"
 * Artinya HANYA Lingkaran dan Persegi yang boleh extend Bentuk.
 * Ini memberikan keamanan tipe yang lebih kuat dan membantu compiler
 * mendeteksi kesalahan lebih awal.
 *
 * Manfaat untuk OOP:
 * - Hierarki class jadi terdefinisi dengan jelas
 * - Tidak ada class "ilegal" yang bisa muncul tiba-tiba
 * - Pattern matching (fitur 2) bisa bekerja lebih aman
 *
 * ── FITUR 2: PATTERN MATCHING FOR SWITCH (Java 21)
 *
 * Ini adalah salah satu fitur yang paling mengubah cara kita menulis
 * kode OOP sehari-hari. Di Java lama, ketika kita ingin melakukan
 * sesuatu berdasarkan tipe objek, kodenya panjang dan rentan error.
 *
 * Cara lama (verbose dan rawan bug):
 *   if (obj instanceof Lingkaran) {
 *       Lingkaran l = (Lingkaran) obj; // harus cast manual
 *       System.out.println(l.getRadius());
 *   } else if (obj instanceof Persegi) {
 *       Persegi p = (Persegi) obj;     // cast lagi
 *       System.out.println(p.getSisi());
 *   }
 *
 * Cara Java 21 (bersih, aman, ekspresif):
 *   switch (obj) {
 *       case Lingkaran l -> System.out.println(l.getRadius());
 *       case Persegi p   -> System.out.println(p.getSisi());
 *   }
 *
 * Perbedaannya bukan cuma soal panjang kode. Di cara baru, compiler
 * memastikan kita tidak lupa menangani tipe tertentu (exhaustiveness),
 * terutama kalau dikombinasikan dengan sealed class. Ini meningkatkan
 * keandalan kode secara signifikan.
 *
 * Kesimpulan: Java 21 membuat OOP lebih aman (sealed class), lebih
 * ringkas (pattern matching), dan lebih ekspresif tanpa kehilangan
 * sifat strongly-typed yang sudah lama jadi kekuatan Java.
 */


// ╔══════════════════════════════════════════════════════════════╗
// ║  SOAL 3                                                      ║
// ║  Jelaskan perbedaan class dan object. Berikan contoh         ║
// ║  dalam konteks program manajemen data mahasiswa.             ║
// ╚══════════════════════════════════════════════════════════════╝

/*
 * JAWABAN SOAL 3
 * 
 * ── CLASS: Blueprint / Cetakan ─────────────────────────────────
 * Class adalah "desain" atau "template". Dia mendefinisikan seperti
 * apa suatu entitas: atribut apa yang dimiliki, dan perilaku apa
 * yang bisa dilakukan. Class itu sendiri tidak menempati memori
 * untuk data (hanya untuk definisi).
 *
 * Class bisa dianalogikan sebagai cetakan kue. Cetakan itu sendiri
 * bukan kue. Tapi dari satu cetakan yang sama, bisa dibuat ratusan
 * kue dengan bentuk yang sama tapi isian yang berbeda-beda.
 *
 * ── OBJECT: Instansi Nyata dari Class ──────────────────────────
 * Object adalah "kue" yang sudah jadi. Dibuat dari class menggunakan
 * keyword "new". Setiap object punya ruang memori sendiri, dan nilai
 * atributnya bisa berbeda satu sama lain meski dibuat dari class yang
 * sama.
 *
 * Perbedaan kunci:
 * - Class ditulis satu kali, object bisa dibuat berkali-kali
 * - Class tidak punya nilai data, object punya nilai data nyata
 * - Class ada di level kode (compile time), object ada saat program
 *   berjalan (runtime) dan menempati heap memory
 *
 * ── CONTOH DALAM MANAJEMEN DATA MAHASISWA ──────────────────────
 * Kita mendefinisikan class Mahasiswa sekali. Lalu setiap mahasiswa
 * yang terdaftar adalah object berbeda dari class yang sama.
 * "Budi", "Sari", dan "Andi" adalah tiga object Mahasiswa yang
 * masing-masing punya NIM, nama, dan IPK berbeda, tapi semuanya
 * mengikuti "aturan" yang sama dari class Mahasiswa.
 * _______________________________________________________________________
 * Di bawah ini adalah contoh bagaimana class Mahasiswa digunakan
 * untuk membuat OBJECT (instansi nyata):
 *
 *   Mahasiswa mhs1 = new Mahasiswa("2021001", "Budi",  "Informatika");
 *   Mahasiswa mhs2 = new Mahasiswa("2021002", "Sari",  "Sistem Informasi");
 *   Mahasiswa mhs3 = new Mahasiswa("2021003", "Andi",  "Teknik Komputer");
 *
 * mhs1, mhs2, mhs3 adalah tiga object yang berbeda:
 * - Ketiganya lahir dari class Mahasiswa yang sama
 * - Ketiganya punya memori sendiri di heap
 * - Nilai nim, nama, ipk masing-masing independen
 *
 * Jika kita ubah mhs1.updateIPK(3.75), nilai IPK mhs2 dan mhs3
 * tidak terpengaruh sama sekali. Itulah yang membedakan object
 * satu dengan yang lain.
 */


// ╔══════════════════════════════════════════════════════════════╗
// ║  SOAL 4                                                      ║
// ║  Buat class BankAccount. Jelaskan bagaimana menerapkan       ║
// ║  encapsulation agar balance tidak bisa diubah sembarangan.   ║
// ║  Mengapa encapsulation penting untuk keamanan sistem?        ║
// ╚══════════════════════════════════════════════════════════════╝

/*
 * JAWABAN SOAL 4
 * 
 * Encapsulation dalam konteks rekening bank adalah hal yang sangat
 * nyata dan bisa langsung kita rasakan urgensinya.
 *
 * Bayangkan kalau field balance dibiarkan public:
 *
 *   rekening.balance = 999999999; // siapa saja bisa ubah langsung!
 *
 * Ini jelas berbahaya. Tidak ada validasi, tidak ada logging,
 * tidak ada kontrol. Encapsulation mencegah ini.
 *
 * Caranya:
 * 1. Jadikan field balance sebagai PRIVATE — tidak bisa diakses
 *    langsung dari luar class.
 * 2. Sediakan method deposit() dan withdraw() yang mengandung
 *    logika validasi sebelum mengubah saldo.
 * 3. Sediakan getBalance() untuk membaca saldo, tapi TIDAK ada
 *    setBalance() — saldo hanya bisa berubah lewat transaksi resmi.
 *
 * Mengapa encapsulation penting untuk keamanan sistem?
 * - Validasi terpusat: semua perubahan data pasti lewat satu pintu
 * - Mudah di-audit: bisa tambah logging di method, bukan di semua
 *   tempat yang akses field
 * - Mencegah state tidak valid: saldo tidak bisa jadi negatif karena
 *   withdraw() sudah mengeceknya
 * - Perubahan internal tidak merusak kode luar: kalau kita ganti cara
 *   menyimpan saldo (misal dari double ke BigDecimal untuk presisi),
 *   kode yang menggunakan BankAccount tidak perlu diubah
*/

class BankAccount {
    // PRIVATE: field balance tidak bisa diakses langsung dari luar
    private double balance;
    private String accountNumber;
    private String ownerName;
 
    public BankAccount(String accountNumber, String ownerName, double initialBalance) {
        this.accountNumber = accountNumber;
        this.ownerName     = ownerName;
        // Validasi bahkan di constructor: saldo awal tidak boleh negatif
        this.balance       = initialBalance >= 0 ? initialBalance : 0;
    }

    // Hanya getBalance() yang tersedia — tidak ada setBalance()
    // Artinya saldo HANYA bisa dibaca, tidak bisa diset sembarangan
    public double getBalance() {
        return balance;
    }

    // Satu-satunya cara menambah saldo: lewat deposit yang tervalidasi
    public boolean deposit(double amount) {
        if (amount <= 0) {
            System.out.println("[ERROR] Nominal deposit harus lebih dari 0.");
            return false;
        }
        balance += amount;
        System.out.printf("[DEPOSIT] +%.0f | Saldo sekarang: %.0f%n", amount, balance);
        return true;
    }

    // Satu-satunya cara mengurangi saldo: lewat withdraw yang tervalidasi
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("[ERROR] Nominal penarikan harus lebih dari 0.");
            return false;
        }
        if (amount > balance) {
            System.out.println("[ERROR] Saldo tidak mencukupi.");
            return false;
        }
        balance -= amount;
        System.out.printf("[TARIK]   -%.0f | Saldo sekarang: %.0f%n", amount, balance);
        return true;
    }

    public void printInfo() {
        System.out.println("Rekening: " + accountNumber + " | " + ownerName + " | Saldo: Rp " + String.format("%.0f", balance));
    }
 
    public String getAccountNumber() { return accountNumber; }
    public String getOwnerName()     { return ownerName;     }
}

/*
 * Contoh penggunaan:
 *
 *   BankAccount rek = new BankAccount("1234-5678", "Budi", 1000000);
 *   rek.deposit(500000);    // OK: +500000
 *   rek.withdraw(2000000);  // DITOLAK: saldo tidak cukup
 *   rek.withdraw(300000);   // OK: -300000
 *
 *   // Baris ini TIDAK BISA dilakukan — kompiler langsung error:
 *   // rek.balance = 999999; // Error: balance has private access
 *
 * Inilah kekuatan encapsulation: bahkan jika ada programmer lain yang
 * mencoba "membobol" saldo, kode-nya tidak akan bisa dikompilasi.
 */


// ╔══════════════════════════════════════════════════════════════╗
// ║  SOAL 5                                                      ║
// ║  Jelaskan constructor chaining pada pewarisan di Java.       ║
// ║  Apa yang terjadi jika constructor superclass tidak          ║
// ║  dipanggil eksplisit? Ilustrasi: Karyawan dan Manager.       ║
// ╚══════════════════════════════════════════════════════════════╝

/*
 * JAWABAN SOAL 5
 * 
 * Constructor chaining adalah mekanisme di mana constructor sebuah
 * class memanggil constructor class lain (biasanya parent-nya) untuk
 * menginisialisasi bagian yang diwarisinya. Di Java, ini dilakukan
 * dengan keyword super(). Contruktor memiliki aturan dasar yaitu :
 * Ketika kita membuat object dari subclass, Java SELALU menjalankan
 * constructor superclass terlebih dahulu, baru constructor subclass.
 * Urutan ini tidak bisa dibalik.
 *
 * ── APA YANG TERJADI JIKA super() TIDAK DIPANGGIL EKSPLISIT? ──
 * Ini bagian yang sering membuat bingung. Kalau kita tidak menulis
 * super() secara eksplisit, Java OTOMATIS menyisipkan pemanggilan
 * ke no-argument constructor superclass (super()).
 *
 * Ini aman HANYA JIKA superclass punya constructor tanpa parameter.
 * Tapi jika superclass TIDAK punya no-arg constructor (karena sudah
 * mendefinisikan constructor dengan parameter), maka program akan
 * GAGAL DIKOMPILASI. Compiler akan melempar error seperti ini:
 *   "There is no default constructor available in 'Karyawan'"
 *
 * Makanya, best practice-nya adalah selalu tulis super() secara
 * eksplisit dengan argumen yang tepat agar niatnya jelas.
 *
 * ── URUTAN EKSEKUSI ────────────────────────────────────────────
 * Saat kita tulis: new Manager("Budi", 5000000, "IT")
 * Urutannya:
 *   1. Constructor Manager dipanggil
 *   2. Baris pertama Manager memanggil super(nama, gaji)
 *   3. Constructor Karyawan dijalankan dulu sampai selesai
 *   4. Kembali ke Manager, lanjutkan inisialisasi departemen
 *
 * Ini seperti rantai: sebelum anak bisa berdiri sendiri, dia
 * harus memastikan "bagian orang tuanya" sudah siap dulu.
 */


// ╔══════════════════════════════════════════════════════════════╗
// ║  SOAL 6                                                      ║
// ║  Jelaskan bagaimana interface mendukung polymorphism.        ║
// ║  Berikan contoh dalam sistem pemesanan makanan online.       ║
// ╚══════════════════════════════════════════════════════════════╝

/*
 * JAWABAN SOAL 6
 * 
 * Interface dan polymorphism adalah dua hal yang sangat cocok
 * dipadukan. Interface mendefinisikan "kontrak" (apa yang harus
 * bisa dilakukan), sementara polymorphism memastikan kita bisa
 * memperlakukan semua implementasi kontrak itu secara seragam.
 *
 * ── BAGAIMANA INTERFACE MENDUKUNG POLYMORPHISM ─────────────────
 * Ketika beberapa class mengimplementasikan interface yang sama,
 * kita bisa menyimpan semua object mereka dalam variabel bertipe
 * interface tersebut. Lalu ketika method dipanggil, Java secara
 * otomatis menjalankan versi yang sesuai dengan class aktualnya.
 *
 * Ini adalah runtime polymorphism — keputusan "method mana yang
 * jalan" dibuat saat program berjalan, bukan saat kompilasi.
 *
 * ── CONTOH: SISTEM PEMESANAN MAKANAN ONLINE ────────────────────
 * Bayangkan aplikasi seperti GoFood atau GrabFood. Ada banyak
 * metode pembayaran: kartu kredit, dompet digital, transfer bank,
 * cod. Semuanya harus bisa "memproses pembayaran", tapi caranya
 * berbeda-beda.
 *
 * Daripada kita buat if-else panjang di mana-mana, kita buat
 * interface MetodePembayaran. Setiap metode pembayaran
 * mengimplementasikan interface yang sama. Sistem pemesanan
 * cukup tahu: "ini MetodePembayaran, minta dia proses pembayaran".
 * Tidak perlu tahu detailnya apa.
 *
 * Keuntungan nyata:
 * - Kalau besok mau tambah metode pembayaran baru (misal crypto),
 *   cukup buat class baru yang implements interface. Kode pemesanan
 *   TIDAK perlu diubah sama sekali. Ini yang disebut Open/Closed
 *   Principle.
 * - Kode lebih mudah diuji (testing) karena bisa mock interface
 * - Lebih mudah dibaca karena abstraksinya jelas
 */


// ╔══════════════════════════════════════════════════════════════╗
// ║  SOAL 7                                                      ║
// ║  Bandingkan abstract class, interface, dan sealed class      ║
// ║  di Java. Kapan masing-masing lebih tepat digunakan?         ║
// ╚══════════════════════════════════════════════════════════════╝

/*
 * JAWABAN SOAL 7
 *
 * ── ABSTRACT CLASS ─────────────────────────────────────────────
 * Abstract class adalah class yang tidak bisa diinstansiasi langsung.
 * Dia bisa punya method dengan implementasi (konkret) DAN method
 * tanpa implementasi (abstract). Subclass wajib mengimplementasikan
 * semua method abstract-nya.
 *
 * Karakteristik:
 * - Bisa punya field instance dengan state
 * - Bisa punya constructor
 * - Subclass hanya bisa extend SATU abstract class (single inheritance)
 * - Bisa campur method abstract dan konkret
 *
 * Kapan dipakai?
 * Ketika ada hubungan "IS-A" yang kuat dan ada kode yang bisa di-share
 * antar subclass. Contoh: Hewan adalah abstract class yang punya method
 * makan() (konkret, semua hewan makan) dan bersuara() (abstract, tiap
 * hewan berbeda suaranya).
 *
 * ── INTERFACE ──────────────────────────────────────────────────
 * Interface adalah kontrak murni. Semua method-nya (sebelum Java 8)
 * adalah abstract. Sejak Java 8 ada default method, dan Java 9 ada
 * private method. Tapi filosofinya tetap: interface mendefinisikan
 * KEMAMPUAN, bukan IDENTITAS.
 *
 * Karakteristik:
 * - Tidak bisa punya field instance (hanya konstanta)
 * - Tidak bisa punya constructor
 * - Satu class bisa implement BANYAK interface (multiple interface)
 * - Semua method secara default public dan abstract
 *
 * Kapan dipakai?
 * Ketika ingin mendefinisikan kemampuan yang bisa dimiliki oleh class-
 * class yang tidak memiliki hubungan hierarki. Contoh: Serializable,
 * Printable, Comparable. Seekor Kucing dan sebuah Dokumen bisa sama-
 * sama Serializable meski tidak ada hubungan parent-child di antara keduanya.
 *
 * ── SEALED CLASS (Java 17+) ────────────────────────────────────
 * Sealed class adalah "abstract class atau interface yang dikunci".
 * Kita mendefinisikan secara eksplisit siapa saja yang boleh
 * meng-extend atau mengimplementasikannya. Tidak bisa ada class lain
 * di luar daftar "permits" yang ikut bergabung.
 *
 * Karakteristik:
 * - Mengontrol hierarki class secara ketat
 * - Subclass-nya bisa final, non-sealed, atau sealed lagi
 * - Sangat cocok dikombinasikan dengan pattern matching switch
 * - Compiler bisa memverifikasi kelengkapan kasus (exhaustiveness)
 *
 * Kapan dipakai?
 * Ketika domain kita punya set kemungkinan yang terbatas dan sudah
 * pasti. Contoh: Status pembayaran hanya bisa Berhasil, Gagal, atau
 * Pending. Jenis kartu hanya Visa, Mastercard, GPN. Tidak masuk akal
 * kalau ada pihak lain yang menambahkan status atau jenis baru yang
 * tidak kita ketahui.
 *
 * ── PERBANDINGAN ────────────────────────────────────────
 *
 *   Aspek             Abstract Class     Interface          Sealed Class
 *   ─────────────────────────────────────────────────────────────────────
 *   Punya state?      Ya                 Tidak              Tergantung subclass
 *   Multiple inherit? Tidak              Ya                 Bisa (sealed iface)
 *   Kontrol hierarki? Tidak              Tidak              Ya (permits)
 *   Cocok untuk       Hubungan IS-A,     Kemampuan lintas   Domain terbatas
 *                     kode shared        hierarki           dan tertutup
 *
 * Dalam praktiknya, ketiga ini sering dikombinasikan. Misalnya:
 * sealed interface mendefinisikan set, abstract class memberikan
 * implementasi bersama, dan final class melengkapi dengan detail spesifik.
 */