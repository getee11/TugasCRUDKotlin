// ============================================================
// FILE: Item.kt
// Konsep: Data class, Class biasa, Mutable/Immutable,
//         Null Safety, Getter & Setter Custom
// ============================================================

// -----------------------------------------------------------
// DATA CLASS (immutable fields dengan val)
// Digunakan untuk representasi snapshot/read-only data
// -----------------------------------------------------------
data class ItemSnapshot(
    val key: String,        // val = IMMUTABLE (tidak bisa diubah setelah dibuat)
    val value: String       // val = IMMUTABLE
)

// -----------------------------------------------------------
// CLASS BIASA dengan getter & setter CUSTOM
// Digunakan sebagai objek utama yang bisa diubah (mutable)
// -----------------------------------------------------------
class Item(key: String, value: String) {

    // IMMUTABLE: ID tidak boleh diubah setelah dibuat
    val id: Int = ++counter

    // Backing field untuk key (private)
    private var _key: String = key

    // Backing field untuk value (private)
    private var _value: String = value

    // GETTER & SETTER CUSTOM untuk key
    // Validasi: key tidak boleh kosong
    var key: String
        get() = _key                          // getter: kembalikan nilai _key
        set(newKey) {
            if (newKey.isBlank()) {           // validasi setter
                println("❌ Key tidak boleh kosong!")
            } else {
                _key = newKey                 // set nilai baru jika valid
            }
        }

    // GETTER & SETTER CUSTOM untuk value
    // Validasi: value tidak boleh kosong
    var value: String
        get() = _value                        // getter: kembalikan nilai _value
        set(newValue) {
            if (newValue.isBlank()) {         // validasi setter
                println("❌ Value tidak boleh kosong!")
            } else {
                _value = newValue             // set nilai baru jika valid
            }
        }

    // Fungsi untuk mengubah Item menjadi ItemSnapshot (immutable copy)
    fun toSnapshot(): ItemSnapshot {
        return ItemSnapshot(key = this._key, value = this._value)
    }

    // Override toString untuk tampilan yang rapi
    override fun toString(): String {
        return "Item(id=$id, key='$_key', value='$_value')"
    }

    // COMPANION OBJECT: counter ID otomatis (seperti static di Java)
    companion object {
        private var counter: Int = 0

        // Reset counter (untuk keperluan testing)
        fun resetCounter() {
            counter = 0
        }
    }
}
