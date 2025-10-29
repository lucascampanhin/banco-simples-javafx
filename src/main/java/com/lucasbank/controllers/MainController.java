package com.lucasbank.controllers;

import com.lucasbank.model.Account;
import com.lucasbank.service.BankService;
import com.lucasbank.exception.BusinessException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.DirectoryChooser;
import javafx.stage.Window;

import java.nio.file.Path;
import java.nio.file.Paths;

public class MainController {

    @FXML private TextField ownerNameField;
    @FXML private TextField documentField;
    @FXML private ListView<Account> accountsList;
    @FXML private TextField amountField;
    @FXML private Label feedbackLabel;
    @FXML private ComboBox<Account> transferTargetBox;
    @FXML private Label dataDirLabel;

    private final ObservableList<Account> accounts = FXCollections.observableArrayList();
    private BankService service;

    @FXML
    public void initialize() {
        // default data dir is working dir "data"
        Path dataDir = Paths.get("data");
        dataDirLabel.setText(dataDir.toAbsolutePath().toString());
        service = new BankService(dataDir);
        accounts.setAll(service.listAccounts());
        accountsList.setItems(accounts);
        transferTargetBox.setItems(accounts);

        accountsList.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(Account item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) setText(null);
                else setText(item.getOwnerName() + " | CPF: " + item.getDocument() + " | Saldo: R$ " + String.format("%.2f", item.getBalance()));
            }
        });
    }

    @FXML
    public void chooseDataDir(ActionEvent e) {
        Window w = dataDirLabel.getScene().getWindow();
        DirectoryChooser dc = new DirectoryChooser();
        dc.setTitle("Escolher pasta de dados");
        var dir = dc.showDialog(w);
        if (dir != null) {
            dataDirLabel.setText(dir.getAbsolutePath());
            service = new BankService(dir.toPath());
            accounts.setAll(service.listAccounts());
        }
    }

    @FXML
    public void createAccount(ActionEvent e) {
        try {
            Account a = service.createAccount(ownerNameField.getText(), documentField.getText());
            accounts.add(a);
            ownerNameField.clear();
            documentField.clear();
            feedback("Conta criada!");
        } catch (BusinessException ex) {
            alert(ex.getMessage());
        }
    }

    @FXML
    public void deposit(ActionEvent e) {
        Account a = accountsList.getSelectionModel().getSelectedItem();
        if (a == null) { alert("Selecione uma conta"); return; }
        try {
            double amount = Double.parseDouble(amountField.getText());
            service.deposit(a.getId(), amount);
            refresh();
            feedback("Depósito realizado");
        } catch (NumberFormatException nfe) {
            alert("Valor inválido");
        } catch (BusinessException ex) {
            alert(ex.getMessage());
        }
    }

    @FXML
    public void withdraw(ActionEvent e) {
        Account a = accountsList.getSelectionModel().getSelectedItem();
        if (a == null) { alert("Selecione uma conta"); return; }
        try {
            double amount = Double.parseDouble(amountField.getText());
            service.withdraw(a.getId(), amount);
            refresh();
            feedback("Saque realizado");
        } catch (NumberFormatException nfe) {
            alert("Valor inválido");
        } catch (BusinessException ex) {
            alert(ex.getMessage());
        }
    }

    @FXML
    public void transfer(ActionEvent e) {
        Account from = accountsList.getSelectionModel().getSelectedItem();
        Account to = transferTargetBox.getSelectionModel().getSelectedItem();
        if (from == null || to == null) { alert("Selecione conta origem e destino"); return; }
        try {
            double amount = Double.parseDouble(amountField.getText());
            service.transfer(from.getId(), to.getId(), amount);
            refresh();
            feedback("Transferência realizada");
        } catch (NumberFormatException nfe) {
            alert("Valor inválido");
        } catch (BusinessException ex) {
            alert(ex.getMessage());
        }
    }

    private void refresh() {
        accounts.setAll(service.listAccounts());
    }

    private void feedback(String msg) { feedbackLabel.setText(msg); }
    private void alert(String msg) { new Alert(Alert.AlertType.ERROR, msg, ButtonType.OK).showAndWait(); }
}
