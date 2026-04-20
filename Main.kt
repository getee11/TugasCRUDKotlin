// ============================================================
// FILE: Main.kt
// Entry point program - Menu console CRUD
// ============================================================

fun main() {
    val manager = ItemManager()
    var running = true

    println("╔══════════════════════════════════════════╗")
    println("║     APLIKASI CRUD KOTLIN - CONSOLE       ║")
    println("║        Tugas Individu Kotlin             ║")
    println("╚══════════════════════════════════════════╝")

    while (running) {
        tampilkanMenu()

        // NULL SAFETY: readLine() bisa mengembalikan null
        val input: String? = readLine()

        // ELVIS OPERATOR: jika null, gunakan string kosong
        val pilihan = input?.trim() ?: ""

        when (pilihan) {
            "1" -> menuTambahData(manager)
            "2" -> manager.listData()
            "3" -> menuEditData(manager)
            "4" -> menuHapusData(manager)
            "5" -> menuShowData(manager)
            "0" -> {
                println("\n👋 Terima kasih! Program selesai.")
                running = false
            }
            else -> println("❌ Pilihan tidak valid! Masukkan angka 0-5.")
        }

        if (running) {
            println("\nTekan ENTER untuk kembali ke menu...")
            readLine()
        }
    }
}

// --------------------------------------------------------
// Tampilkan menu utama
// --------------------------------------------------------
fun tampilkanMenu() {
    println("\n╔══════════════════════════════════════╗")
    println("║              MENU UTAMA              ║")
    println("╠══════════════════════════════════════╣")
    println("║  1. Tambah Data                      ║")
    println("║  2. List Data                        ║")
    println("║  3. Edit Data                        ║")
    println("║  4. Hapus Data                       ║")
    println("║  5. Show Data (by Key)               ║")
    println("║  0. Keluar                           ║")
    println("╚══════════════════════════════════════╝")
    print("Pilih menu: ")
}

// --------------------------------------------------------
// Menu Tambah Data
// --------------------------------------------------------
fun menuTambahData(manager: ItemManager) {
    println("\n── TAMBAH DATA ──")

    print("Masukkan Key   : ")
    // NULLABLE: readLine() bisa null, gunakan ?: ""
    val key = readLine()?.trim() ?: ""

    print("Masukkan Value : ")
    val value = readLine()?.trim() ?: ""

    manager.tambahData(key, value)
}

// --------------------------------------------------------
// Menu Edit Data
// --------------------------------------------------------
fun menuEditData(manager: ItemManager) {
    if (manager.jumlahData() == 0) {
        println("📭 Belum ada data untuk diedit.")
        return
    }

    // Tampilkan data dulu agar user tahu key yang ada
    manager.listData()

    println("\n── EDIT DATA ──")
    print("Masukkan Key yang ingin diedit : ")
    val key = readLine()?.trim() ?: ""

    print("Masukkan Value baru            : ")
    val newValue = readLine()?.trim() ?: ""

    manager.editData(key, newValue)
}

// --------------------------------------------------------
// Menu Hapus Data
// --------------------------------------------------------
fun menuHapusData(manager: ItemManager) {
    if (manager.jumlahData() == 0) {
        println("📭 Belum ada data untuk dihapus.")
        return
    }

    manager.listData()

    println("\n── HAPUS DATA ──")
    print("Masukkan Key yang ingin dihapus : ")
    val key = readLine()?.trim() ?: ""

    print("Yakin ingin menghapus key '$key'? (y/n): ")
    val konfirmasi = readLine()?.trim()?.lowercase() ?: "n"

    if (konfirmasi == "y") {
        manager.hapusData(key)
    } else {
        println("⚠️ Penghapusan dibatalkan.")
    }
}

// --------------------------------------------------------
// Menu Show Data
// --------------------------------------------------------
fun menuShowData(manager: ItemManager) {
    if (manager.jumlahData() == 0) {
        println("📭 Belum ada data untuk ditampilkan.")
        return
    }

    println("\n── SHOW DATA ──")
    print("Masukkan Key yang ingin dilihat : ")
    val key = readLine()?.trim() ?: ""

    manager.showData(key)
}
