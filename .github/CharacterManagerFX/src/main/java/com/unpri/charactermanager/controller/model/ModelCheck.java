package com.unpri.charactermanager.model;

public class ModelCheck {
    public static void main(String[] args) {
        CharacterManager manager = new CharacterManager();

        // Check 1: Average level kosong = 0.0
        assert manager.getAverageLevel() == 0.0 : "Gagal: rata-rata kosong harus 0.0";

        // Check 2: Tambah karakter valid
        Character c1 = new Character("Arthur", CharacterType.WARRIOR, 10);
        assert manager.addCharacter(c1) : "Gagal: harus bisa tambah karakter valid";
        assert manager.getTotalCharacters() == 1 : "Gagal: total harus 1";

        // Check 3: Tolak duplikat nama (case-insensitive)
        assert manager.isNameTaken("arthur") : "Gagal: nama duplikat harus terdeteksi";
        Character cDup = new Character("ARTHUR", CharacterType.MAGE, 5);
        assert !manager.addCharacter(cDup) : "Gagal: duplikat tidak boleh masuk";

        // Check 4: Perhitungan rata-rata level
        manager.addCharacter(new Character("Merlin", CharacterType.MAGE, 20));
        assert manager.getAverageLevel() == 15.0 : "Gagal: rata-rata 10 dan 20 harus 15.0";

        // Check 5: Validasi level di luar 1-99
        boolean invalidCaught = false;
        try {
            new Character("Invalid", CharacterType.ROGUE, 100);
        } catch (IllegalArgumentException e) {
            invalidCaught = true;
        }
        assert invalidCaught : "Gagal: level 100 harus melempar IllegalArgumentException";

        // Check 6: Defensive copy pada getAllCharacters()
        manager.getAllCharacters().clear();
        assert manager.getTotalCharacters() == 2 : "Gagal: list internal tidak boleh terpengaruh";

        System.out.println("Semua 6 pengecekan ModelCheck berhasil!");
    }
}