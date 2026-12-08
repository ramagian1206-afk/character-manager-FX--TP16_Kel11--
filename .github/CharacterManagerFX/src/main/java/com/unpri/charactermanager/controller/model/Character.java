package com.unpri.charactermanager.model;

public class Character {
    private final String name;
    private final CharacterType type;
    private final int level;
    private final int hitPoints;
    private final int attackPower;

    public Character(String name, CharacterType type, int level) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama karakter tidak boleh kosong.");
        }
        if (type == null) {
            throw new IllegalArgumentException("Role karakter harus dipilih.");
        }
        if (level < 1 || level > 99) {
            throw new IllegalArgumentException("Level harus berada di antara 1 sampai 99.");
        }

        this.name = name.trim();
        this.type = type;
        this.level = level;
        this.hitPoints = calculateHitPoints(type, level);
        this.attackPower = calculateAttackPower(type, level);
    }

    private int calculateHitPoints(CharacterType type, int level) {
        return switch (type) {
            case WARRIOR -> 120 + (level * 15);
            case MAGE -> 80 + (level * 8);
            case ARCHER -> 100 + (level * 11);
            case ROGUE -> 95 + (level * 10);
        };
    }

    private int calculateAttackPower(CharacterType type, int level) {
        return switch (type) {
            case WARRIOR -> 15 + (level * 3);
            case MAGE -> 25 + (level * 5);
            case ARCHER -> 20 + (level * 4);
            case ROGUE -> 22 + (level * 4);
        };
    }

    public String getName() {
        return name;
    }

    public CharacterType getType() {
        return type;
    }

    public int getLevel() {
        return level;
    }

    public int getHitPoints() {
        return hitPoints;
    }

    public int getAttackPower() {
        return attackPower;
    }
}