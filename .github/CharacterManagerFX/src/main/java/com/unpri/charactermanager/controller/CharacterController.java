package com.unpri.charactermanager.controller;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

import java.util.List;

public class CharacterController {

    @FXML private TextField txtName;
    @FXML private ComboBox<CharacterType> cmbType;
    @FXML private TextField txtLevel;
    @FXML private Button btnSave;
    @FXML private Button btnReset;
    @FXML private CheckBox chkFilterMage;
    @FXML private Label lblMessage;
    @FXML private VBox vboxCharacterList;
    @FXML private Label lblTotal;
    @FXML private Label lblAverageLevel;

    private CharacterManager manager;

    @FXML
    public void initialize() {
        cmbType.getItems().setAll(CharacterType.values());
    }

    public void setManager(CharacterManager manager) {
        this.manager = manager;
        refreshList();
    }

    @FXML
    private void handleSave() {
        String rawName = txtName.getText();
        String nameError = validateName(rawName);
        if (nameError != null) {
            showMessage(nameError, true);
            return;
        }

        String trimmedName = rawName.trim();
        if (manager.isNameTaken(trimmedName)) {
            showMessage("Nama '" + trimmedName + "' sudah digunakan.", true);
            return;
        }

        CharacterType selectedType = cmbType.getValue();
        if (selectedType == null) {
            showMessage("Silakan pilih role karakter.", true);
            return;
        }

        int level;
        try {
            level = Integer.parseInt(txtLevel.getText().trim());
        } catch (NumberFormatException e) {
            showMessage("Level harus berupa angka bulat.", true);
            return;
        }

        try {
            Character newChar = new Character(trimmedName, selectedType, level);
            boolean added = manager.addCharacter(newChar);
            if (added) {
                clearInputs();
                showMessage("Karakter '" + newChar.getName() + "' berhasil disimpan.", false);
                refreshList();
            } else {
                showMessage("Gagal menyimpan karakter (duplikat).", true);
            }
        } catch (IllegalArgumentException e) {
            showMessage(e.getMessage(), true);
        }
    }

    @FXML
    private void handleReset() {
        clearInputs();
        lblMessage.setText("");
    }

    @FXML
    private void handleFilterChange() {
        refreshList();
    }

    private String validateName(String rawName) {
        if (rawName == null || rawName.trim().isEmpty()) {
            return "Nama karakter tidak boleh kosong.";
        }
        return null;
    }

    private void refreshList() {
        if (manager == null) {
            return;
        }

        vboxCharacterList.getChildren().clear();
        List<Character> characters = manager.getAllCharacters();
        boolean onlyMage = chkFilterMage.isSelected();
        int displayedCount = 0;

        for (Character c : characters) {
            if (onlyMage && c.getType() != CharacterType.MAGE) {
                continue;
            }
            vboxCharacterList.getChildren().add(createCharacterCard(c));
            displayedCount++;
        }

        if (displayedCount == 0) {
            Label emptyLabel = new Label(onlyMage
                    ? "Belum ada karakter dengan role MAGE."
                    : "Belum ada karakter. Tambahkan melalui form di sebelah kiri.");
            emptyLabel.setStyle("-fx-text-fill: #64748b; -fx-font-style: italic;");
            vboxCharacterList.getChildren().add(emptyLabel);
        }

        lblTotal.setText("Total Karakter: " + manager.getTotalCharacters());
        lblAverageLevel.setText(String.format("Rata-rata Level: %.1f", manager.getAverageLevel()));
    }

    private HBox createCharacterCard(Character c) {
        HBox card = new HBox(12);
        card.setStyle("-fx-background-color: #f8fafc; -fx-border-color: #cbd5e1; " +
                      "-fx-border-radius: 6; -fx-background-radius: 6; -fx-padding: 12;");

        VBox leftInfo = new VBox(4);
        Label lblTitle = new Label(c.getName() + " [" + c.getType() + "]");
        lblTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 14px; -fx-text-fill: #0f172a;");
        Label lblSub = new Label("Level " + c.getLevel());
        lblSub.setStyle("-fx-text-fill: #475569;");
        leftInfo.getChildren().addAll(lblTitle, lblSub);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        VBox rightStats = new VBox(4);
        Label lblHp = new Label("HP: " + c.getHitPoints());
        lblHp.setStyle("-fx-text-fill: #16a34a; -fx-font-weight: bold;");
        Label lblAtk = new Label("ATK: " + c.getAttackPower());
        lblAtk.setStyle("-fx-text-fill: #dc2626; -fx-font-weight: bold;");
        rightStats.getChildren().addAll(lblHp, lblAtk);

        card.getChildren().addAll(leftInfo, spacer, rightStats);
        return card;
    }

    private void clearInputs() {
        txtName.clear();
        cmbType.getSelectionModel().clearSelection();
        txtLevel.clear();
    }

    private void showMessage(String message, boolean isError) {
        lblMessage.setText(message);
        if (isError) {
            lblMessage.setStyle("-fx-text-fill: #dc2626; -fx-font-weight: bold;");
        } else {
            lblMessage.setStyle("-fx-text-fill: #16a34a; -fx-font-weight: bold;");
        }
    }
}