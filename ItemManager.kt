// ============================================================
// FILE: ItemManager.kt
// Konsep: ArrayList (mutable collection), Null Safety,
//         Nullable return type (?), Elvis operator (?:)
// ============================================================

class ItemManager {

    // MUTABLE ArrayList sebagai penyimpanan data (bukan database)
    private val items: ArrayList<Item> = ArrayList()

    // --------------------------------------------------------
    // CREATE: Tambah data baru
    // --------------------------------------------------------
    fun tambahData(key: String, value: String): Boolean {
        // NULL SAFETY: Cek apakah key atau value blank
        if (key.isBlank() || value.isBlank()) {
            println("❌ Key dan Value tidak boleh kosong!")
            return false
        }

        // Cek duplikat key
        val existing = cariByKey(key)
        if (existing != null) {
            println("❌ Key '$key' sudah ada! Gunakan key yang berbeda.")
            return false
        }

        val item = Item(key = key, value = value)
        items.add(item)
        println("✅ Data berhasil ditambahkan: key='$key', value='$value'")
        return true
    }

    // --------------------------------------------------------
    // READ: List semua data
    // --------------------------------------------------------
    fun listData() {
        if (items.isEmpty()) {
            println("📭 Belum ada data tersimpan.")
            return
        }

        println("\n╔══════════════════════════════════════════════════╗")
        println("║               DAFTAR SEMUA DATA                 ║")
        println("╠════╦══════════════════════╦═════════════════════╣")
        println("║ ID ║ KEY                  ║ VALUE               ║")
        println("╠════╬══════════════════════╬═════════════════════╣")

        for (item in items) {
            val idStr   = item.id.toString().padEnd(3)
            val keyStr  = item.key.take(20).padEnd(20)
            val valStr  = item.value.take(19).padEnd(19)
            println("║ $idStr║ $keyStr ║ $valStr ║")
        }

        println("╚════╩══════════════════════╩═════════════════════╝")
        println("Total: ${items.size} data")
    }

    // --------------------------------------------------------
    // READ: Show data by key (menampilkan key & value)
    // --------------------------------------------------------
    fun showData(key: String) {
        // NULLABLE: cariByKey bisa mengembalikan null
        val item: Item? = cariByKey(key)

        // NULL SAFETY dengan if-null check
        if (item == null) {
            println("❌ Data dengan key '$key' tidak ditemukan.")
            return
        }

        println("\n╔══════════════════════════════════════╗")
        println("║           DETAIL DATA                ║")
        println("╠══════════════════════════════════════╣")
        println("║ ID    : ${item.id}")
        println("║ KEY   : ${item.key}")
        println("║ VALUE : ${item.value}")
        println("╚══════════════════════════════════════╝")

        // Contoh penggunaan toSnapshot() - immutable copy
        val snapshot: ItemSnapshot = item.toSnapshot()
        println("📸 Snapshot (immutable): key='${snapshot.key}', value='${snapshot.value}'")
    }

    // --------------------------------------------------------
    // UPDATE: Edit data berdasarkan key
    // --------------------------------------------------------
    fun editData(key: String, newValue: String): Boolean {
        // NULLABLE RETURN TYPE: item bisa null jika tidak ditemukan
        val item: Item? = cariByKey(key)

        // ELVIS OPERATOR (?:) untuk handle null
        val foundItem = item ?: run {
            println("❌ Data dengan key '$key' tidak ditemukan.")
            return false
        }

        val oldValue = foundItem.value

        // Menggunakan SETTER CUSTOM dari class Item
        foundItem.value = newValue

        // Cek apakah setter berhasil (setter melakukan validasi)
        if (foundItem.value == newValue) {
            println("✅ Data berhasil diperbarui!")
            println("   Key   : $key")
            println("   Lama  : $oldValue")
            println("   Baru  : $newValue")
            return true
        }
        return false
    }

    // --------------------------------------------------------
    // DELETE: Hapus data berdasarkan key
    // --------------------------------------------------------
    fun hapusData(key: String): Boolean {
        val item: Item? = cariByKey(key)

        if (item == null) {
            println("❌ Data dengan key '$key' tidak ditemukan.")
            return false
        }

        items.remove(item)
        println("✅ Data dengan key '$key' berhasil dihapus.")
        return true
    }

    // --------------------------------------------------------
    // HELPER: Cari item berdasarkan key
    // Return type nullable (Item?) karena bisa tidak ditemukan
    // --------------------------------------------------------
    private fun cariByKey(key: String): Item? {
        // find() mengembalikan null jika tidak ditemukan (null safety)
        return items.find { it.key.equals(key, ignoreCase = true) }
    }

    // --------------------------------------------------------
    // HELPER: Jumlah data
    // --------------------------------------------------------
    fun jumlahData(): Int = items.size
}
