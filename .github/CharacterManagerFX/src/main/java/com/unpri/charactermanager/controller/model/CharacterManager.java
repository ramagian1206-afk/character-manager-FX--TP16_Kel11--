package com.unpri.charactermanager.model;

import java.util.ArrayList;
import java.util.List;

public class CharacterManager {
    private final List<Character> characters;

    public CharacterManager() {
        this.characters = new ArrayList<>();
    }

    public boolean isNameTaken(String name) {
        if (name == null) {
            return false;
        }
        String normalized = name.trim();
        for (Character c : characters) {
            if (c.getName().equalsIgnoreCase(normalized)) {
                return true;
            }
        }
        return false;
    }

    public boolean addCharacter(Character character) {
        if (character == null || isNameTaken(character.getName())) {
            return false;
        }
        characters.add(character);
        return true;
    }

    public List<Character> getAllCharacters() {
        return new ArrayList<>(characters);
    }

    public int getTotalCharacters() {
        return characters.size();
    }

    public double getAverageLevel() {
        if (characters.isEmpty()) {
            return 0.0;
        }
        int totalLevel = 0;
        for (Character c : characters) {
            totalLevel += c.getLevel();
        }
        return (double) totalLevel / characters.size();
    }
}