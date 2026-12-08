# Kontrak Kerja MVC — Character Manager FX (Kelompok 11)

Dokumen ini menjadi acuan bersama agar lapisan **Model**, **View**, dan **Controller** dapat dikembangkan secara paralel tanpa konflik saat digabungkan ke branch `main`.

## 1. Pembagian Peran & Area Kerja
| Peran | Anggota (Nama / NIM) | Branch | Folder / File Tanggung Jawab |
| :--- | :--- | :--- | :--- |
| **Model Manager** | [Nama Anggota 1 / NIM] | `feature/model` | `src/main/java/com/unpri/charactermanager/model/` (`Character.java`, `CharacterType.java`, `CharacterManager.java`, `ModelCheck.java`) |
| **View Manager** | [Nama Anggota 2 / NIM] | `feature/view` | `src/main/resources/com/unpri/charactermanager/view/CharacterView.fxml` |
| **Controller Manager** | [Nama Anggota 3 / NIM] | `feature/controller` | `pom.xml`, `src/main/java/com/unpri/charactermanager/CharacterManagerApp.java`, `src/main/java/com/unpri/charactermanager/controller/CharacterController.java` |

---

## 2. Kontrak Lapisan Model (`com.unpri.charactermanager.model`)
*Aturan wajib: Tidak boleh ada `import javafx.*` atau `import javax.swing.*` di dalam package `model`.*

* **`CharacterType.java` (Enum):**
  * Nilai konstanta: `WARRIOR`, `MAGE`, `ARCHER`, `HEALER` (atau tipe karakter sesuai v0.6).
* **`Character.java` (POJO):**
  * Atribut & Getter/Setter: `getName()`, `setName(String)`, `getType()`, `setType(CharacterType)`, `getLevel()`, `setLevel(int)`.
* **`CharacterManager.java` (Service / Pengelola Data):**
  * `void addCharacter(Character character)` — menambah karakter baru (validasi nama tidak kosong & level minimal 1).
  * `void removeCharacter(Character character)` — menghapus karakter terpilih.
  * `List<Character> getAllCharacters()` — mengembalikan daftar seluruh karakter.
  * `double getAverageLevel()` — menghitung rata-rata level seluruh karakter (`0.0` jika daftar kosong).
  * `int getTotalCharacters()` — mengembalikan jumlah total karakter.

---

## 3. Kontrak Lapisan View (`CharacterView.fxml`)
*Aturan wajib: Root layout menggunakan `BorderPane` dan terhubung ke `fx:controller="com.unpri.charactermanager.controller.CharacterController"`.*

| Komponen JavaFX | `fx:id` | Keterangan |
| :--- | :--- | :--- |
| `TextField` | `txtName` | Input nama karakter |
| `ComboBox<CharacterType>` | `cmbType` | Pilihan tipe/role karakter |
| `TextField` | `txtLevel` | Input level karakter (angka) |
| `Button` | `btnSave` | Tombol simpan (`onAction="#handleSave"`) |
| `Button` | `btnReset` | Tombol bersihkan form (`onAction="#handleReset"`) |
| `Button` | `btnDelete` | Tombol hapus karakter terpilih (`onAction="#handleDelete"`) |
| `ListView<Character>` / `TableView` | `listCharacters` | Daftar kartu/baris karakter di bagian tengah |
| `Label` | `lblStatus` | Pesan status/validasi di bagian bawah |
| `Label` | `lblAverageLevel` | Tampilan rata-rata level karakter |

---

## 4. Kontrak Lapisan Controller (`CharacterController.java`)
* **`@FXML public void initialize()`**: Mengisi pilihan `cmbType` dari `CharacterType.values()` dan memuat tampilan awal lewat `refreshList()`.
* **`@FXML private void handleSave()`**: Mengambil input dari `txtName`, `cmbType`, `txtLevel`, memanggil `model.addCharacter(...)`, memperbarui tampilan, dan menampilkan status berhasil/gagal di `lblStatus`.
* **`@FXML private void handleReset()`**: Mengosongkan `txtName`, `cmbType`, `txtLevel`, dan mereset `lblStatus`.
* **`@FXML private void handleDelete()`**: Menghapus item yang dipilih di `listCharacters` melalui `model.removeCharacter(...)` lalu memanggil `refreshList()`.
* **`private void refreshList()`**: Memperbarui daftar di `listCharacters` serta teks rata-rata level pada `lblAverageLevel`.