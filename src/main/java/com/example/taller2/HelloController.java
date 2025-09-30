package com.example.taller2;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.util.Callback;

import java.net.URL;
import java.util.ResourceBundle;

public class HelloController implements Initializable {
    public TableColumn cEliminate;
    @FXML
    private TextField txtnombre;
    @FXML
    private TextField txtgenero;
    @FXML
    private TextField txtedad;
    @FXML
    private TextField txtciudad;
    @FXML
    private Button guardar;
    @FXML
    private Button ver;
    @FXML
    private TableColumn<Persona,String> cNames;
    @FXML
    private TableColumn<Persona,String> cGenders;
    @FXML
    private TableColumn<Persona,String> cAges;
    @FXML
    private TableColumn <Persona,String>cCities;
    @FXML
    private  TableView<Persona> tablaDatos;

    private ObservableList<Persona> personas = FXCollections.observableArrayList();
    private Button btneliminar;


    public void initialize(URL url, ResourceBundle resourceBundle){
        cNames.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        cNames.setStyle("-fx-alignment: CENTER-LEFT");
        cAges.setCellValueFactory(new PropertyValueFactory<>("edad"));
        cAges.setStyle("-fx-alignment: CENTER-LEFT");
        cGenders.setCellValueFactory(new PropertyValueFactory<>("genero"));
        cGenders.setStyle("-fx-alignment: CENTER-LEFT");
        cCities.setCellValueFactory(new PropertyValueFactory<>("ciudad"));
        cCities.setStyle("-fx-alignment: CENTER-LEFT");
        cEliminate.setCellValueFactory(new PropertyValueFactory<>("btn"));
        cEliminate.setStyle("-fx-alignment: CENTER-LEFT");
        Callback<TableColumn<Persona, String>, TableCell<Persona, String>> construirCEliminar = (param) -> {
            final TableCell<Persona, String> cell = new TableCell<Persona, String>() {
                @Override
                public void updateItem(String item, boolean empty) {
                    if(empty ) {
                        setGraphic(null);
                        setText(null);
                    }else{
                        btneliminar = createButton("Eliminar");
                        btneliminar.setOnAction((event) -> {
                            Persona persona = getTableView().getItems().get(getIndex());
                            tablaDatos.getItems().remove(persona);
                        });
                        setGraphic(btneliminar);
                        setText(null);
                    }
                }
            };
            return cell;
        };
        cEliminate.setCellFactory(construirCEliminar);
    }

    public void guardarDatosClick(ActionEvent actionEvent) {
        if(!"".equals(txtnombre.getText().trim())){
            personas.add(new Persona(txtnombre.getText().trim(),txtedad.getText().trim(),txtgenero.getText().trim(),txtciudad.getText().trim()));
            tablaDatos.setItems(personas);
            tablaDatos.refresh();
            txtnombre.setText("");
            txtedad.setText("");
            txtgenero.setText("");
            txtciudad.setText("");
        }else {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Error");
            alert.setHeaderText("Error");
            alert.setContentText("Ingrese como se ha indicado");
            alert.showAndWait();
        }
    }
    private Button createButton(String tooltip) {
        Button btn = new Button();
        btn.setTooltip(new Tooltip(tooltip));
        btn.setText("Eliminar");
        return btn;
    }
}
