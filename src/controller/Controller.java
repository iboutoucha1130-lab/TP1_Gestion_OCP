package controller;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

import implementation.GestionEmployeDB;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import models.*;

public class Controller implements Initializable {
    
    @FXML private TextField txtName;
    @FXML private TextField txtAge;
    @FXML private TextField txtDate;
    @FXML private TextField txtValue;
    
    @FXML private ComboBox<String> comboProducteur;
    
    @FXML private TableView<Employe> table;
    
    @FXML private TableColumn<Employe, Integer> colId;
    @FXML private TableColumn<Employe, String> colName;
    @FXML private TableColumn<Employe, Integer> colAge;
    @FXML private TableColumn<Employe, String> colDate;
    @FXML private TableColumn<Employe, Double> colSalary;
    
    private ObservableList<Employe> employeeList = FXCollections.observableArrayList();
    
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        comboProducteur.getItems().addAll(
            "VENDEUR",
            "REPRESENTANT",
            "PRODUCTEUR",
            "MANUTENTIONNAIRE"
        );
        
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colAge.setCellValueFactory(new PropertyValueFactory<>("age"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("dateEntree"));
        colSalary.setCellValueFactory(param ->
            new SimpleDoubleProperty(param.getValue().calculerSalaire()).asObject()
        );
        
        table.setItems(employeeList);
        
        afficherAction();
    }
    
    @FXML
    private void ajouterAction() {
        try {
            String name = txtName.getText();
            int age = Integer.parseInt(txtAge.getText());
            String date = txtDate.getText();
            String type = comboProducteur.getValue();
            double value = Double.parseDouble(txtValue.getText());
            
            Employe emp = switch (type) {
                case "VENDEUR" -> new Vendeur(name, age, date, value);
                case "REPRESENTANT" -> new Representant(name, age, date, value);
                case "PRODUCTEUR" -> new Producteur(name, age, date, (int) value);
                case "MANUTENTIONNAIRE" -> new Manutentionnaire(name, age, date, (int) value);
                default -> throw new IllegalArgumentException("Type invalide");
            };
            
            GestionEmployeDB.addEmployee(emp, type, value, false);
            afficherAction();
            clearFields();
            
        } catch (Exception e) {
            showAlert("Erreur", e.getMessage());
        }
    }
    
    @FXML
    private void modifierAction() {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Modifier un employé");
        dialog.setHeaderText("Entrez l'ID de l'employé à modifier :");
        dialog.setContentText("ID :");
        
        dialog.showAndWait().ifPresent(idStr -> {
            try {
                int id = Integer.parseInt(idStr);
                
                GestionEmployeDB.updateEmployee(
                    id,
                    txtName.getText(),
                    Integer.parseInt(txtAge.getText()),
                    txtDate.getText(),
                    Double.parseDouble(txtValue.getText()),
                    false
                );
                
                afficherAction();
                clearFields();
                
            } catch (Exception e) {
                showAlert("Erreur", e.getMessage());
            }
        });
    }
    
    @FXML
    private void supprimerAction() {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Supprimer un employé");
        dialog.setHeaderText("Entrez l'ID de l'employé à supprimer :");
        dialog.setContentText("ID :");
        
        dialog.showAndWait().ifPresent(idStr -> {
            try {
                GestionEmployeDB.deleteEmployee(Integer.parseInt(idStr));
                afficherAction();
            } catch (Exception e) {
                showAlert("Erreur", e.getMessage());
            }
        });
    }
    
    @FXML
    private void afficherAction() {
        List<Employe> list = GestionEmployeDB.getAllEmployees();
        employeeList.setAll(list);
    }
    
    @FXML
    private void salaireMoyenAction() {
        double avg = GestionEmployeDB.getAverageSalary();
        showAlert("Salaire Moyen", String.format("Salaire moyen : %.2f Dhs", avg));
    }
    
    private void clearFields() {
        txtName.clear();
        txtAge.clear();
        txtDate.clear();
        txtValue.clear();
        comboProducteur.setValue(null);
    }
    
    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setTitle(title);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}