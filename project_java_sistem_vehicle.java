// ================================================================
//  PROGRAM 1 — Vehicle System
//  Konsep: Abstraction | Inheritance | Interface | Polymorphism
//  File   : VehicleSystem.java
//  Cara run: javac VehicleSystem.java && java VehicleSystem
// ================================================================

// ─────────────────────────────────────────────────────────────────
//  INTERFACE: Electric
//  Kontrak untuk semua kendaraan listrik.
// ─────────────────────────────────────────────────────────────────
interface Electric {
    /** Mengisi daya baterai kendaraan listrik */
    void chargeBattery();
}

// ─────────────────────────────────────────────────────────────────
//  ABSTRACT CLASS: Vehicle
//  Blueprint dasar semua kendaraan. Method startEngine() bersifat
//  abstract sehingga setiap subclass WAJIB mengimplementasikannya
//  sesuai karakteristik masing-masing.
// ─────────────────────────────────────────────────────────────────
abstract class Vehicle {

    protected String brand;
    protected int    year;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year  = year;
    }

    /**
     * Abstract method: cara menyalakan mesin berbeda tiap kendaraan.
     */
    public abstract void startEngine();

    /**
     * Method konkrit yang diwariskan ke semua subclass.
     */
    public void displayInfo() {
        System.out.println("=== Informasi Kendaraan ===");
        System.out.println("Merek : " + brand);
        System.out.println("Tahun : " + year);
    }

    public String getBrand() { return brand; }
    public int    getYear()  { return year;  }
}

// ─────────────────────────────────────────────────────────────────
//  CLASS: Car
//  Inheritance : extends Vehicle
//  Interface   : implements Electric
//  Override    : startEngine() — logika mobil listrik
// ─────────────────────────────────────────────────────────────────
class Car extends Vehicle implements Electric {

    private int batteryCapacity; // kWh
    private int currentCharge;   // Persen (%)

    public Car(String brand, int year, int batteryCapacity) {
        super(brand, year);
        this.batteryCapacity = batteryCapacity;
        this.currentCharge   = 20; // Default daya awal 20%
    }

    /**
     * Override: Mobil listrik cek daya baterai sebelum menyala.
     */
    @Override
    public void startEngine() {
        System.out.println("\n[CAR] " + brand + " (" + year + ")");
        if (currentCharge > 10) {
            System.out.println("  ✅ Mesin listrik dinyalakan secara senyap.");
            System.out.println("  🔋 Daya baterai saat ini: " + currentCharge + "%");
            System.out.println("  ⚡ Mode: Silent Electric Drive aktif.");
        } else {
            System.out.println("  ⚠️  Daya terlalu rendah (" + currentCharge + "%). Isi daya dulu!");
        }
    }

    /**
     * Override dari interface Electric: isi baterai hingga penuh.
     */
    @Override
    public void chargeBattery() {
        System.out.println("\n[CAR - Charging] " + brand);
        System.out.println("  🔌 Menghubungkan ke stasiun pengisian daya...");
        System.out.println("  🔋 Daya sebelum: " + currentCharge + "%");
        currentCharge = 100;
        System.out.println("  ✅ Pengisian selesai! Daya sekarang: " + currentCharge + "%");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Tipe   : Mobil Listrik");
        System.out.println("Baterai: " + batteryCapacity + " kWh | Daya: " + currentCharge + "%");
    }
}

// ─────────────────────────────────────────────────────────────────
//  CLASS: Motorcycle
//  Inheritance : extends Vehicle
//  Override    : startEngine() — logika motor bensin (kick/electric)
// ─────────────────────────────────────────────────────────────────
class Motorcycle extends Vehicle {

    private String  engineType;
    private boolean hasElectricStarter;

    public Motorcycle(String brand, int year, String engineType, boolean hasElectricStarter) {
        super(brand, year);
        this.engineType         = engineType;
        this.hasElectricStarter = hasElectricStarter;
    }

    /**
     * Override: Motor bensin punya dua cara starter, berbeda dari Car.
     */
    @Override
    public void startEngine() {
        System.out.println("\n[MOTORCYCLE] " + brand + " (" + year + ") - Mesin " + engineType);
        if (hasElectricStarter) {
            System.out.println("  🔑 Memutar kunci kontak...");
            System.out.println("  ⚙️  Electric starter aktif: VROOM! Mesin bensin menyala!");
        } else {
            System.out.println("  🦵 Menggunakan kick starter...");
            System.out.println("  ⚙️  Kick! Kick! VROOM! Mesin menyala secara manual!");
        }
        System.out.println("  🏍️  Siap melaju di jalan raya.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Tipe   : Motor Bensin (" + engineType + ")");
        System.out.println("Starter: " + (hasElectricStarter ? "Electric Starter" : "Kick Starter"));
    }
}

// ─────────────────────────────────────────────────────────────────
//  CLASS UTAMA: VehicleSystem (Main)
//  Demonstrasi: Polymorphism, Abstraction, Inheritance, Interface
// ─────────────────────────────────────────────────────────────────
public class VehicleSystem {

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║       VEHICLE MANAGEMENT SYSTEM          ║");
        System.out.println("║  Abstraction | Inheritance | Interface   ║");
        System.out.println("╚══════════════════════════════════════════╝");

        // ── POLYMORPHISM ──
        // Array bertipe Vehicle menyimpan Car & Motorcycle (upcasting).
        // JVM menentukan method mana yang dipanggil saat runtime (dynamic dispatch).
        Vehicle[] garage = {
            new Car("Tesla Model S",    2024, 100),
            new Car("BYD Atto 3",       2023, 60),
            new Motorcycle("Honda CB150R",   2022, "4-Stroke", true),
            new Motorcycle("Kawasaki KX65",  2021, "2-Stroke", false)
        };

        // ── Tampilkan info semua kendaraan ──
        System.out.println("\n📋 DAFTAR KENDARAAN DI GARASI:");
        System.out.println("─".repeat(44));
        for (Vehicle v : garage) {
            v.displayInfo();
            System.out.println("─".repeat(44));
        }

        // ── Polymorphism: startEngine() dipanggil sesuai tipe aktual ──
        System.out.println("\n🚀 MENYALAKAN SEMUA KENDARAAN:");
        System.out.println("─".repeat(44));
        for (Vehicle v : garage) {
            v.startEngine(); // Polymorphism
        }

        // ── Interface check: hanya Car yang implements Electric ──
        // instanceof digunakan sebelum downcast agar aman.
        System.out.println("\n🔋 MENGISI DAYA KENDARAAN LISTRIK:");
        System.out.println("─".repeat(44));
        for (Vehicle v : garage) {
            if (v instanceof Electric ev) {
                // Pattern matching instanceof (Java 16+)
                ev.chargeBattery();
            }
        }

        // ── Setelah charge, nyalakan kembali ──
        System.out.println("\n✅ MENYALAKAN MOBIL SETELAH PENGISIAN DAYA:");
        System.out.println("─".repeat(44));
        for (Vehicle v : garage) {
            if (v instanceof Car) {
                v.startEngine();
            }
        }

        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║     Demonstrasi OOP selesai!             ║");
        System.out.println("╚══════════════════════════════════════════╝");
    }
}
