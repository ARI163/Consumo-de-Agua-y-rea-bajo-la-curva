package controller;

import javafx.fxml.FXML;
import javafx.scene.chart.AreaChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleDoubleProperty;

import model.*;

public class MainController {

    // =======================
    // 📥 INPUTS
    // =======================
    @FXML
    private TextField txtHora;

    @FXML
    private TextField txtConsumo;

    @FXML
    private Label lblResultado;

    // =======================
    // 📊 GRÁFICO (AREA CHART)
    // =======================
    @FXML
    private AreaChart<Number, Number> graficoConsumo;

    private XYChart.Series<Number, Number> serie =
            new XYChart.Series<>();

    // =======================
    // 📋 TABLA
    // =======================
    @FXML
    private TableView<Medicion> tablaMediciones;

    @FXML
    private TableColumn<Medicion, Integer> colHora;

    @FXML
    private TableColumn<Medicion, Double> colConsumo;

    private ObservableList<Medicion> listaTabla =
            FXCollections.observableArrayList();

    // =======================
    // 📦 LÓGICA
    // =======================
    private ListaMediciones lista = new ListaMediciones();

    // =======================
    // 🚀 INICIALIZACIÓN
    // =======================
    @FXML
    public void initialize() {

        // GRÁFICO
        serie.setName("Consumo");
        graficoConsumo.getData().add(serie);

        // TABLA
        colHora.setCellValueFactory(data ->
                new SimpleIntegerProperty(
                        data.getValue().getHora()
                ).asObject()
        );

        colConsumo.setCellValueFactory(data ->
                new SimpleDoubleProperty(
                        data.getValue().getConsumo()
                ).asObject()
        );

        tablaMediciones.setItems(listaTabla);
    }

    // =======================
    // ➕ AGREGAR MEDICIÓN
    // =======================
    @FXML
    private void agregarMedicion() {

        int hora = Integer.parseInt(txtHora.getText());
        double consumo = Double.parseDouble(txtConsumo.getText());

        Medicion m = new Medicion(hora, consumo);

        lista.agregar(m);

        // 📈 gráfico
        serie.getData().add(
                new XYChart.Data<>(hora, consumo)
        );

        // 📋 tabla
        listaTabla.add(m);

        txtHora.clear();
        txtConsumo.clear();
    }

    // =======================
    // 🧮 INTEGRAL (trapecio)
    // =======================
    @FXML
    private void calcularIntegral() {

        Integrador integrador = new Integrador();

        double total = integrador.trapecio(
                lista.obtenerTodas()
        );

        lblResultado.setText(
                "Consumo Total: " + total + " litros"
        );
    }

    @FXML
private void limpiar() {
    listaTabla.clear();
    lista.obtenerTodas().clear();
    serie.getData().clear();
}
}