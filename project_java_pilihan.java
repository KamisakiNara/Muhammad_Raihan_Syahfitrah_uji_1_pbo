// ================================================================
//  PROGRAM 2 — RPG Character System
//  Konsep: Abstract Class | Inheritance | Interface | Sealed Class
//  File   : RPGSystem.java
//  Cara run: javac RPGSystem.java && java RPGSystem
// ================================================================

import java.util.Scanner;

// ─────────────────────────────────────────────────────────────────
//  INTERFACE: Skill
//  Kontrak kemampuan untuk semua karakter RPG.
// ─────────────────────────────────────────────────────────────────
interface Skill {

    /** Skill pertama karakter */
    void useSkillOne(String casterName);

    /** Skill kedua / ultimate karakter */
    void useSkillTwo(String casterName);

    /** Tampilkan deskripsi kedua skill */
    default void showSkillList() {
        System.out.println("  [1] " + getSkillOneName() + " — " + getSkillOneDesc());
        System.out.println("  [2] " + getSkillTwoName() + " — " + getSkillTwoDesc());
    }

    String getSkillOneName();
    String getSkillOneDesc();
    String getSkillTwoName();
    String getSkillTwoDesc();
}

// ─────────────────────────────────────────────────────────────────
//  SEALED CLASS: LegendaryRole
//  Hanya LegendaryKnight & LegendaryWizard yang boleh meng-extend.
//  Fitur sealed class (Java 17+) memastikan kontrol ketat atas
//  hierarki class, sehingga tidak ada role ilegal yang bisa dibuat.
// ─────────────────────────────────────────────────────────────────
abstract sealed class LegendaryRole
        permits LegendaryRole.LegendaryKnight, LegendaryRole.LegendaryWizard {

    protected String holderName;
    protected String roleTitle;
    protected String lore;

    protected LegendaryRole(String holderName, String roleTitle, String lore) {
        this.holderName = holderName;
        this.roleTitle  = roleTitle;
        this.lore       = lore;
    }

    public abstract void displayLegendaryInfo();
    public abstract void activateLegendaryPower();

    // ── LEGENDARY KNIGHT ──────────────────────────────────────────
    // Diperoleh: Warrior, Assassin, Ranger yang mencapai level 10.
    // Singleton: hanya 1 Legendary Knight yang boleh ada di dunia.
    static final class LegendaryKnight extends LegendaryRole {

        private static boolean exists = false;

        static LegendaryKnight create(String holderName, String prevClass) {
            if (exists) {
                throw new IllegalStateException(
                    "LEGENDARY KNIGHT sudah ada! Hanya satu yang boleh ada di dunia ini."
                );
            }
            return new LegendaryKnight(holderName, prevClass);
        }

        private LegendaryKnight(String holderName, String prevClass) {
            super(holderName,
                  "⚜️  Legendary Knight",
                  "Dari darah " + prevClass + " yang melampaui batas manusia, " +
                  holderName + " menjadi penjaga abadi kerajaan.");
            exists = true;
        }

        @Override
        public void displayLegendaryInfo() {
            System.out.println("\n  ╔═════════════════════════════════════════╗");
            System.out.println("  ║       ⚜️   LEGENDARY KNIGHT   ⚜️          ║");
            System.out.println("  ╠═════════════════════════════════════════╣");
            System.out.printf( "  ║  Pemegang : %-29s║%n", holderName);
            System.out.println("  ╠═════════════════════════════════════════╣");
            System.out.printf( "  ║  📖 %-37s║%n", lore.length() > 37 ? lore.substring(0, 37) : lore);
            if (lore.length() > 37) {
                String rest = lore.substring(37);
                System.out.printf("  ║     %-37s║%n", rest.length() > 37 ? rest.substring(0, 37) : rest);
            }
            System.out.println("  ╚═════════════════════════════════════════╝");
        }

        @Override
        public void activateLegendaryPower() {
            System.out.println("\n  ⚜️  [OATH OF ETERNITY] " + holderName + " mengucapkan sumpah abadi!");
            System.out.println("  🏰 Cahaya emas memancar dari baju zirah...");
            System.out.println("  ⚔️  Pedang legendaris EXCALIBUR muncul dari tanah!");
            System.out.println("  💥 DIVINE SLASH! Serangan melingkupi seluruh medan perang!");
            System.out.println("  👑 Semua musuh berlutut di hadapan sang Legendary Knight!");
        }

        static void reset() { exists = false; }
    }

    // ── LEGENDARY WIZARD ──────────────────────────────────────────
    // Diperoleh: Mage, Supporter, Healer yang mencapai level 10.
    // Singleton: hanya 1 Legendary Wizard yang boleh ada dalam satu era.
    static final class LegendaryWizard extends LegendaryRole {

        private static boolean exists = false;

        static LegendaryWizard create(String holderName, String prevClass) {
            if (exists) {
                throw new IllegalStateException(
                    "LEGENDARY WIZARD sudah ada! Hanya satu yang boleh ada dalam satu era."
                );
            }
            return new LegendaryWizard(holderName, prevClass);
        }

        private LegendaryWizard(String holderName, String prevClass) {
            super(holderName,
                  "🌟 Legendary Wizard",
                  "Dari kebijaksanaan " + prevClass + " yang melampaui zaman, " +
                  holderName + " menjadi arsitek realitas itu sendiri.");
            exists = true;
        }

        @Override
        public void displayLegendaryInfo() {
            System.out.println("\n  ╔═════════════════════════════════════════╗");
            System.out.println("  ║       🌟  LEGENDARY WIZARD  🌟           ║");
            System.out.println("  ╠═════════════════════════════════════════╣");
            System.out.printf( "  ║  Pemegang : %-29s║%n", holderName);
            System.out.println("  ╠═════════════════════════════════════════╣");
            System.out.printf( "  ║  📖 %-37s║%n", lore.length() > 37 ? lore.substring(0, 37) : lore);
            if (lore.length() > 37) {
                String rest = lore.substring(37);
                System.out.printf("  ║     %-37s║%n", rest.length() > 37 ? rest.substring(0, 37) : rest);
            }
            System.out.println("  ╚═════════════════════════════════════════╝");
        }

        @Override
        public void activateLegendaryPower() {
            System.out.println("\n  🌟 [REALITY REWRITE] " + holderName + " menulis ulang hukum alam!");
            System.out.println("  📖 Kitab sihir kuno membuka dirinya sendiri...");
            System.out.println("  🌌 Langit terbelah, dimensi berguncang...");
            System.out.println("  ⚡ COSMIC ANNIHILATION! Semua musuh terhapus dari realitas!");
            System.out.println("  🌠 " + holderName + " kini dapat melihat 10 detik ke depan!");
        }

        static void reset() { exists = false; }
    }
}

// ─────────────────────────────────────────────────────────────────
//  ABSTRACT CLASS: GameCharacter
//  Blueprint dasar semua karakter RPG.
//  (Nama 'GameCharacter' dipakai agar tidak bentrok dengan java.lang.Character)
// ─────────────────────────────────────────────────────────────────
abstract class GameCharacter implements Skill {

    protected String name;
    protected int    level;
    protected int    health;
    protected int    maxHealth;
    protected String characterClass;
    protected String role;

    public GameCharacter(String name, String characterClass) {
        this.name           = name;
        this.characterClass = characterClass;
        this.level          = 1;
        this.maxHealth      = 100;
        this.health         = maxHealth;
        this.role           = characterClass;
    }

    /** Setiap subclass menampilkan info stat unik kelasnya */
    public abstract void displayClassInfo();

    public void setLevel(int level) {
        this.level     = level;
        this.maxHealth = 100 + (level * 20);
        this.health    = maxHealth;
    }

    /** Cek dan tampilkan pesan unlock legendary jika level >= 10 */
    public void checkLegendaryUnlock() {
        if (level >= 10) {
            System.out.println("\n  ✨✨✨ LEGENDARY ROLE TERBUKA! ✨✨✨");
            unlockLegendaryRole();
        }
    }

    /** Setiap subclass mendefinisikan role legendary-nya sendiri */
    protected abstract void unlockLegendaryRole();

    public void displayStatus() {
        System.out.println("\n╔══════════════════════════════════════════════╗");
        System.out.printf( "║  %-44s║%n", " CHARACTER STATUS");
        System.out.println("╠══════════════════════════════════════════════╣");
        System.out.printf( "║  Nama   : %-35s║%n", name);
        System.out.printf( "║  Kelas  : %-35s║%n", characterClass);
        System.out.printf( "║  Role   : %-35s║%n", role);
        System.out.printf( "║  Level  : %-35s║%n", level);
        System.out.printf( "║  HP     : %-35s║%n", health + " / " + maxHealth);
        System.out.println("╠══════════════════════════════════════════════╣");
        displayClassInfo();
        System.out.println("╠══════════════════════════════════════════════╣");
        System.out.println("║  ⚡ DAFTAR SKILL:                            ║");
        showSkillList();
        System.out.println("╚══════════════════════════════════════════════╝");
    }

    public String getName()           { return name;           }
    public int    getLevel()          { return level;          }
    public String getCharacterClass() { return characterClass; }
    public String getRole()           { return role;           }
    protected void setRole(String role) { this.role = role; }
}

// ─────────────────────────────────────────────────────────────────
//  SUBCLASS: Warrior | Legendary Path → Legendary Knight
// ─────────────────────────────────────────────────────────────────
class Warrior extends GameCharacter {

    private int attackPower = 85;
    private int armorRating = 70;

    public Warrior(String name) { super(name, "Warrior"); }

    @Override
    public void displayClassInfo() {
        System.out.printf("║  ⚔️  Attack Power : %-26s║%n", attackPower);
        System.out.printf("║  🛡️  Armor Rating : %-26s║%n", armorRating);
    }

    @Override
    protected void unlockLegendaryRole() {
        setRole("⚜️  LEGENDARY KNIGHT");
        attackPower += 50; armorRating += 50;
        System.out.println("  ⚜️  Kamu telah menjadi LEGENDARY KNIGHT!");
        System.out.println("  🏰 Kesatria legendaris pelindung kerajaan.");
        System.out.println("  ⬆️  Attack Power → " + attackPower + " | Armor → " + armorRating);
    }

    @Override
    public void useSkillOne(String casterName) {
        System.out.println("\n  ⚔️  [BERSERKER RAGE] " + casterName + " mengaktifkan mode berserk!");
        System.out.println("  💢 Mata memerah, tubuh membara dengan amarah...");
        System.out.println("  💥 SMASH! Triple combo menghancurkan musuh!");
        System.out.println("  ❤️  " + casterName + " menyerap 30 HP dari setiap serangan!");
    }

    @Override
    public void useSkillTwo(String casterName) {
        System.out.println("\n  🛡️  [IRON FORTRESS] " + casterName + " mengangkat perisai raksasa!");
        System.out.println("  🌪️  Membentuk formasi fortress di sekitar diri...");
        System.out.println("  ⛓️  Semua serangan musuh dipantulkan 50% damage-nya!");
        System.out.println("  💪 " + casterName + " kebal dari efek knockback selama 10 detik!");
    }

    @Override public String getSkillOneName() { return "Berserker Rage"; }
    @Override public String getSkillOneDesc() { return "Triple combo + life steal per hit"; }
    @Override public String getSkillTwoName() { return "Iron Fortress"; }
    @Override public String getSkillTwoDesc() { return "Reflect 50% damage + knockback immunity"; }
}

// ─────────────────────────────────────────────────────────────────
//  SUBCLASS: Mage | Legendary Path → Legendary Wizard
// ─────────────────────────────────────────────────────────────────
class Mage extends GameCharacter {

    private int magicPower = 120;
    private int manaPool   = 200;

    public Mage(String name) { super(name, "Mage"); }

    @Override
    public void displayClassInfo() {
        System.out.printf("║  🔮 Magic Power : %-27s║%n", magicPower);
        System.out.printf("║  💧 Mana Pool   : %-27s║%n", manaPool);
    }

    @Override
    protected void unlockLegendaryRole() {
        setRole("🌟 LEGENDARY WIZARD");
        magicPower += 80; manaPool += 150;
        System.out.println("  🌟 Kamu telah menjadi LEGENDARY WIZARD!");
        System.out.println("  📚 Penyihir agung penguasa semua elemen.");
        System.out.println("  ⬆️  Magic Power → " + magicPower + " | Mana → " + manaPool);
    }

    @Override
    public void useSkillOne(String casterName) {
        System.out.println("\n  🌀 [VOID COLLAPSE] " + casterName + " merobek dimensi!");
        System.out.println("  ⚫ Lubang hitam mini muncul di tengah medan perang...");
        System.out.println("  🌪️  Semua musuh dalam radius 10m tersedot ke dalam void!");
        System.out.println("  💥 BOOM! Void meledak, menghancurkan segalanya!");
    }

    @Override
    public void useSkillTwo(String casterName) {
        System.out.println("\n  ⚡ [ARCANE STORM] " + casterName + " memanggil badai sihir!");
        System.out.println("  ✨ Kilatan arcane berwarna ungu memenuhi langit...");
        System.out.println("  🌩️  Ribuan petir sihir menghantam area 30x30 meter!");
        System.out.println("  🔮 Musuh terkena Silence: tidak bisa pakai skill 5 detik!");
    }

    @Override public String getSkillOneName() { return "Void Collapse"; }
    @Override public String getSkillOneDesc() { return "Black hole: tarik + ledakkan semua musuh"; }
    @Override public String getSkillTwoName() { return "Arcane Storm"; }
    @Override public String getSkillTwoDesc() { return "AoE petir sihir + silence efek"; }
}

// ─────────────────────────────────────────────────────────────────
//  SUBCLASS: Assassin | Legendary Path → Legendary Knight
// ─────────────────────────────────────────────────────────────────
class Assassin extends GameCharacter {

    private int criticalChance = 65;
    private int movementSpeed  = 95;

    public Assassin(String name) { super(name, "Assassin"); }

    @Override
    public void displayClassInfo() {
        System.out.printf("║  🗡️  Critical Chance : %-23s║%n", criticalChance + "%");
        System.out.printf("║  💨 Move Speed     : %-23s║%n", movementSpeed);
    }

    @Override
    protected void unlockLegendaryRole() {
        setRole("⚜️  LEGENDARY KNIGHT");
        criticalChance = 100; movementSpeed += 40;
        System.out.println("  ⚜️  Kamu telah menjadi LEGENDARY KNIGHT!");
        System.out.println("  🗡️  Assassin sempurna, kini menjadi kesatria bayangan.");
        System.out.println("  ⬆️  Critical → 100% | Move Speed → " + movementSpeed);
    }

    @Override
    public void useSkillOne(String casterName) {
        System.out.println("\n  👤 [PHANTOM STEP] " + casterName + " menghilang dari pandangan!");
        System.out.println("  💨 Tubuh menjadi bayangan... tak terlihat, tak terdengar...");
        System.out.println("  🗡️  TELEPORT! Muncul tepat di belakang target!");
        System.out.println("  ☠️  Menancapkan belati ke leher: 300% CRITICAL BACKSTAB!");
    }

    @Override
    public void useSkillTwo(String casterName) {
        System.out.println("\n  💀 [DEATH MARK] " + casterName + " menandai jiwa musuh!");
        System.out.println("  🔴 Sebuah rune merah menyala di dahi target...");
        System.out.println("  ⏳ Target menerima 15% HP sebagai damage setiap 2 detik!");
        System.out.println("  💥 Jika target mati dalam 10 detik, SEMUA cooldown direset!");
    }

    @Override public String getSkillOneName() { return "Phantom Step"; }
    @Override public String getSkillOneDesc() { return "Stealth + teleport + 300% backstab crit"; }
    @Override public String getSkillTwoName() { return "Death Mark"; }
    @Override public String getSkillTwoDesc() { return "DoT 15% HP/2s + cooldown reset on kill"; }
}

// ─────────────────────────────────────────────────────────────────
//  SUBCLASS: Supporter | Legendary Path → Legendary Wizard
// ─────────────────────────────────────────────────────────────────
class Supporter extends GameCharacter {

    private int buffPower      = 90;
    private int shieldStrength = 110;

    public Supporter(String name) { super(name, "Supporter"); }

    @Override
    public void displayClassInfo() {
        System.out.printf("║  ✨ Buff Power      : %-24s║%n", buffPower);
        System.out.printf("║  🔵 Shield Strength : %-24s║%n", shieldStrength);
    }

    @Override
    protected void unlockLegendaryRole() {
        setRole("🌟 LEGENDARY WIZARD");
        buffPower += 60; shieldStrength += 100;
        System.out.println("  🌟 Kamu telah menjadi LEGENDARY WIZARD!");
        System.out.println("  🌠 Supporter yang mampu mengubah alur pertempuran seorang diri.");
        System.out.println("  ⬆️  Buff Power → " + buffPower + " | Shield → " + shieldStrength);
    }

    @Override
    public void useSkillOne(String casterName) {
        System.out.println("\n  🔵 [DIVINE AEGIS] " + casterName + " memanggil perisai ilahi!");
        System.out.println("  💠 Cahaya biru berkilau menyelimuti seluruh tim...");
        System.out.println("  🛡️  Setiap anggota tim mendapat shield " + shieldStrength + " HP!");
        System.out.println("  ✨ Shield meledak saat dihancurkan, menyilaukan musuh 2 detik!");
    }

    @Override
    public void useSkillTwo(String casterName) {
        System.out.println("\n  🙏 [ASCENDANT PRAYER] " + casterName + " memohon kepada para dewa!");
        System.out.println("  🌟 Cahaya emas turun dari langit menyinari seluruh tim...");
        System.out.println("  ⚡ Semua stat tim meningkat 40% selama 15 detik!");
        System.out.println("  💊 Memulihkan 25% HP maksimum untuk setiap anggota tim!");
    }

    @Override public String getSkillOneName() { return "Divine Aegis"; }
    @Override public String getSkillOneDesc() { return "AoE shield + blind explosion on break"; }
    @Override public String getSkillTwoName() { return "Ascendant Prayer"; }
    @Override public String getSkillTwoDesc() { return "40% stat buff + 25% HP heal untuk tim"; }
}

// ─────────────────────────────────────────────────────────────────
//  SUBCLASS: Healer | Legendary Path → Legendary Wizard
// ─────────────────────────────────────────────────────────────────
class Healer extends GameCharacter {

    private int healingPower = 130;
    private int spiritEnergy = 180;

    public Healer(String name) { super(name, "Healer"); }

    @Override
    public void displayClassInfo() {
        System.out.printf("║  💚 Healing Power : %-25s║%n", healingPower);
        System.out.printf("║  👻 Spirit Energy : %-25s║%n", spiritEnergy);
    }

    @Override
    protected void unlockLegendaryRole() {
        setRole("🌟 LEGENDARY WIZARD");
        healingPower += 70; spiritEnergy += 120;
        System.out.println("  🌟 Kamu telah menjadi LEGENDARY WIZARD!");
        System.out.println("  💫 Healer yang menyatu dengan kekuatan alam semesta.");
        System.out.println("  ⬆️  Healing Power → " + healingPower + " | Spirit → " + spiritEnergy);
    }

    @Override
    public void useSkillOne(String casterName) {
        System.out.println("\n  🌸 [SOUL BLOSSOM] " + casterName + " mekar bersama jiwa alam!");
        System.out.println("  🌺 Bunga-bunga cahaya bermekaran di sekitar seluruh tim...");
        System.out.println("  💚 Setiap bunga memulihkan " + (healingPower / 4) + " HP/detik selama 8 detik!");
        System.out.println("  🌿 Tim juga kebal terhadap efek racun dan kutukan!");
    }

    @Override
    public void useSkillTwo(String casterName) {
        System.out.println("\n  💫 [RESURRECTION BEACON] " + casterName + " menyalakan suar kehidupan!");
        System.out.println("  ⚡ Energi putih bersinar terang... mengguncang medan perang...");
        System.out.println("  💀➡️❤️ Membangkitkan seluruh tim yang gugur dengan 50% HP!");
        System.out.println("  🌟 Seluruh tim invincible selama 3 detik setelah bangkit!");
    }

    @Override public String getSkillOneName() { return "Soul Blossom"; }
    @Override public String getSkillOneDesc() { return "HoT AoE + cleanse racun & kutukan"; }
    @Override public String getSkillTwoName() { return "Resurrection Beacon"; }
    @Override public String getSkillTwoDesc() { return "Revive semua tim + 3s invincible"; }
}

// ─────────────────────────────────────────────────────────────────
//  SUBCLASS: Ranger | Legendary Path → Legendary Knight
// ─────────────────────────────────────────────────────────────────
class Ranger extends GameCharacter {

    private int precision     = 88;
    private int rangeDistance = 150;

    public Ranger(String name) { super(name, "Ranger"); }

    @Override
    public void displayClassInfo() {
        System.out.printf("║  🎯 Precision  : %-28s║%n", precision + "%");
        System.out.printf("║  🏹 Range Dist : %-28s║%n", rangeDistance + "m");
    }

    @Override
    protected void unlockLegendaryRole() {
        setRole("⚜️  LEGENDARY KNIGHT");
        precision = 100; rangeDistance += 100;
        System.out.println("  ⚜️  Kamu telah menjadi LEGENDARY KNIGHT!");
        System.out.println("  🏹 Ranger yang panahnya menembus baja, kini kesatria rimba.");
        System.out.println("  ⬆️  Precision → 100% | Range → " + rangeDistance + "m");
    }

    @Override
    public void useSkillOne(String casterName) {
        System.out.println("\n  🏹 [STORM ARROW] " + casterName + " melepaskan badai anak panah!");
        System.out.println("  💨 Tangan bergerak secepat kilat, 12 anak panah dilepas sekaligus!");
        System.out.println("  🎯 Setiap panah mencari target sendiri dengan akurasi sempurna!");
        System.out.println("  ⚡ Panah terakhir membawa petir: ELECTROCUTE! Musuh terparalisis 2 detik!");
    }

    @Override
    public void useSkillTwo(String casterName) {
        System.out.println("\n  🦅 [EAGLE EYE SNIPE] " + casterName + " masuk mode konsentrasi penuh!");
        System.out.println("  👁️  Pupil melebar... deteksi gerakan di radius " + rangeDistance + " meter...");
        System.out.println("  🌬️  Napas ditahan... satu detik... dua detik...");
        System.out.println("  💥 RELEASE! Anak panah raksasa menembus 5 target! HEADSHOT!");
    }

    @Override public String getSkillOneName() { return "Storm Arrow"; }
    @Override public String getSkillOneDesc() { return "12 homing arrows + chain lightning terakhir"; }
    @Override public String getSkillTwoName() { return "Eagle Eye Snipe"; }
    @Override public String getSkillTwoDesc() { return "Penetrating snipe tembus 5 target + headshot"; }
}

// ─────────────────────────────────────────────────────────────────
//  CLASS UTAMA: RPGSystem (Main)
// ─────────────────────────────────────────────────────────────────
public class RPGSystem {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        printBanner();

        // STEP 1: Input nama
        String name = inputNama();

        // STEP 2: Pilih kelas — hasilnya disimpan sebagai GameCharacter (Polymorphism)
        GameCharacter character = inputSubclass(name);

        // STEP 3: Input level
        int level = inputLevel();
        character.setLevel(level);

        // STEP 4: Tampilkan status
        System.out.println("\n\n📊 STATUS KARAKTER KAMU:");
        character.displayStatus();

        // STEP 5: Cek Legendary Role (sealed class)
        LegendaryRole legendaryRole = null;
        if (level >= 10) {
            System.out.println("\n\n🎉 SELAMAT! Kamu mencapai Level " + level + "!");
            System.out.println("══════════════════════════════════════════════");
            character.checkLegendaryUnlock();
            legendaryRole = createLegendaryRole(character);
            if (legendaryRole != null) legendaryRole.displayLegendaryInfo();
        } else {
            System.out.println("\n\n💡 Tip: Capai Level 10 untuk membuka Legendary Role!");
        }

        // STEP 6: Demo skill
        demoSkills(character, legendaryRole);

        // STEP 7: Penutup
        printClosing(character, legendaryRole);
        scanner.close();
    }

    // ── Input nama karakter ──────────────────────────────────────
    private static String inputNama() {
        System.out.println("\n📝 LANGKAH 1: NAMA KARAKTER");
        System.out.println("─".repeat(50));
        System.out.print("  Masukkan nama karaktermu: ");
        String name = scanner.nextLine().trim();
        while (name.isEmpty()) {
            System.out.print("  ⚠️  Nama tidak boleh kosong! Coba lagi: ");
            name = scanner.nextLine().trim();
        }
        System.out.println("  ✅ Nama karakter: " + name);
        return name;
    }

    // ── Input dan buat subclass karakter ────────────────────────
    private static GameCharacter inputSubclass(String name) {
        System.out.println("\n\n⚔️  LANGKAH 2: PILIH KELAS KARAKTER");
        System.out.println("─".repeat(50));
        System.out.println("  [1] ⚔️   Warrior   — Petarung tangguh, armor tebal, damage brutal");
        System.out.println("  [2] 🔮  Mage      — Penyihir handal, magic damage tertinggi");
        System.out.println("  [3] 🗡️   Assassin  — Pembunuh bayaran, stealth & critical tinggi");
        System.out.println("  [4] ✨  Supporter — Pendukung tim, buff & shield yang kuat");
        System.out.println("  [5] 💚  Healer    — Penyembuh tim, revive & healing powerful");
        System.out.println("  [6] 🏹  Ranger    — Penembak jarak jauh, presisi & range tinggi");
        System.out.println();

        int choice = -1;
        while (choice < 1 || choice > 6) {
            System.out.print("  Masukkan pilihan (1-6): ");
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
                if (choice < 1 || choice > 6)
                    System.out.println("  ⚠️  Pilihan tidak valid! Masukkan angka 1-6.");
            } catch (NumberFormatException e) {
                System.out.println("  ⚠️  Input tidak valid! Masukkan angka 1-6.");
            }
        }

        // switch expression + polymorphism: semua disimpan sebagai GameCharacter
        GameCharacter character = switch (choice) {
            case 1 -> new Warrior(name);
            case 2 -> new Mage(name);
            case 3 -> new Assassin(name);
            case 4 -> new Supporter(name);
            case 5 -> new Healer(name);
            case 6 -> new Ranger(name);
            default -> throw new IllegalStateException("Pilihan tidak valid");
        };

        System.out.println("  ✅ Kelas dipilih: " + character.getCharacterClass());
        return character;
    }

    // ── Input level ──────────────────────────────────────────────
    private static int inputLevel() {
        System.out.println("\n\n📈 LANGKAH 3: INPUT LEVEL KARAKTER");
        System.out.println("─".repeat(50));
        System.out.println("  🌟 Capai Level 10 untuk membuka LEGENDARY ROLE!");

        int level = -1;
        while (level < 1 || level > 100) {
            System.out.print("  Masukkan level (1-100): ");
            try {
                level = Integer.parseInt(scanner.nextLine().trim());
                if (level < 1 || level > 100)
                    System.out.println("  ⚠️  Level harus antara 1 dan 100!");
            } catch (NumberFormatException e) {
                System.out.println("  ⚠️  Input tidak valid! Masukkan angka 1-100.");
            }
        }

        System.out.println("  ✅ Level karakter: " + level);
        if (level >= 10)
            System.out.println("  🌟 Level " + level + " — Syarat Legendary Role TERPENUHI!");
        return level;
    }

    // ── Buat LegendaryRole sesuai kelas karakter (sealed class) ──
    private static LegendaryRole createLegendaryRole(GameCharacter character) {
        String cls = character.getCharacterClass();
        try {
            return switch (cls) {
                case "Warrior", "Assassin", "Ranger" ->
                    LegendaryRole.LegendaryKnight.create(character.getName(), cls);
                case "Mage", "Supporter", "Healer" ->
                    LegendaryRole.LegendaryWizard.create(character.getName(), cls);
                default -> null;
            };
        } catch (IllegalStateException e) {
            System.out.println("\n  ⚠️  " + e.getMessage());
            return null;
        }
    }

    // ── Demo penggunaan skill (polymorphism via interface Skill) ──
    private static void demoSkills(GameCharacter character, LegendaryRole legendaryRole) {
        System.out.println("\n\n⚡ LANGKAH 4: DEMONSTRASI SKILL");
        System.out.println("─".repeat(50));
        System.out.println("  Saksikan skill " + character.getName() + " dalam aksi!\n");

        System.out.print("  Tekan ENTER untuk menggunakan Skill 1...");
        scanner.nextLine();
        character.useSkillOne(character.getName()); // Polymorphism via interface

        System.out.println();
        System.out.print("  Tekan ENTER untuk menggunakan Skill 2...");
        scanner.nextLine();
        character.useSkillTwo(character.getName());

        if (legendaryRole != null) {
            System.out.println();
            System.out.print("  Tekan ENTER untuk mengaktifkan kekuatan LEGENDARY...");
            scanner.nextLine();
            legendaryRole.activateLegendaryPower();
        }
    }

    // ── Penutup ──────────────────────────────────────────────────
    private static void printBanner() {
        System.out.println("╔══════════════════════════════════════════════════╗");
        System.out.println("║           ⚔️   RPG CHARACTER CREATOR  ⚔️          ║");
        System.out.println("║    Abstract | Interface | Sealed Class | OOP     ║");
        System.out.println("╠══════════════════════════════════════════════════╣");
        System.out.println("║  Selamat datang, Petualang!                      ║");
        System.out.println("║  Buat karaktermu dan mulai petualangan epik!     ║");
        System.out.println("╚══════════════════════════════════════════════════╝");
    }

    private static void printClosing(GameCharacter character, LegendaryRole legendaryRole) {
        System.out.println("\n\n╔══════════════════════════════════════════════════╗");
        System.out.println("║            RINGKASAN AKHIR KARAKTER               ║");
        System.out.println("╠══════════════════════════════════════════════════╣");
        System.out.printf( "║  Nama  : %-40s║%n", character.getName());
        System.out.printf( "║  Kelas : %-40s║%n", character.getCharacterClass());
        System.out.printf( "║  Role  : %-40s║%n", character.getRole());
        System.out.printf( "║  Level : %-40s║%n", character.getLevel());
        System.out.println("╠══════════════════════════════════════════════════╣");
        if (legendaryRole != null)
            System.out.println("║  🌟 STATUS: LEGENDARY — Petualang Terpilih!      ║");
        else if (character.getLevel() >= 10)
            System.out.println("║  ⚡ STATUS: MAX LEVEL — Siap Bertarung!           ║");
        else
            System.out.println("║  📈 STATUS: Terus tingkatkan levelmu!             ║");
        System.out.println("╠══════════════════════════════════════════════════╣");
        System.out.println("║  Terima kasih sudah bermain! Selamat petualangan! ║");
        System.out.println("╚══════════════════════════════════════════════════╝");
    }
}
