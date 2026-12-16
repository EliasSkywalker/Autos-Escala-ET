package cl.duoc.et.demo;

import Model.AutoBasico;
import Model.AutoColeccionable;
import Model.AutoEscala;
import cl.duoc.et.demo.dao.AutoDAO;
import cl.duoc.et.demo.dao.ColeccionistaDAO;
import cl.duoc.et.demo.repository.InventarioRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML private TextField txtCodigo;
    @FXML private TextField txtMarca;
    @FXML private TextField txtModelo;
    @FXML private TextField txtAnio;
    @FXML private TextField txtEscala;
    @FXML private TextField txtPrecioBase;
    @FXML private ComboBox<String> cmbTipoAuto;
    @FXML private TextField txtExtra1;
    @FXML private TextField txtExtra2;
    @FXML private Label lblEstado;
    @FXML private ListView<AutoEscala> lstAutos;

    private InventarioRepository inventarioRepository;
    private final ObservableList<AutoEscala> autosObservable = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        this.inventarioRepository = new InventarioRepository(
                new ColeccionistaDAO(),
                new AutoDAO()
        );
        cmbTipoAuto.setItems(FXCollections.observableArrayList("BASICO", "COLECCIONABLE"));
        cmbTipoAuto.getSelectionModel().selectFirst();
        lstAutos.setItems(autosObservable);
        refrescarLista();
    }

    @FXML
    protected void onGuardarAutoClick() {
        try {
            String codigo = txtCodigo.getText().trim();
            String marca = txtMarca.getText().trim();
            String modelo = txtModelo.getText().trim();
            int anio = Integer.parseInt(txtAnio.getText().trim());
            String escala = txtEscala.getText().trim();
            double precioBase = Double.parseDouble(txtPrecioBase.getText().trim());
            String tipo = cmbTipoAuto.getValue();

            AutoEscala auto;
            if ("COLECCIONABLE".equalsIgnoreCase(tipo)) {
                int numeroSerie = Integer.parseInt(txtExtra2.getText().trim());
                auto = new AutoColeccionable(
                        codigo, marca, modelo, anio, escala, precioBase,
                        txtExtra1.getText().trim(), numeroSerie
                );
            } else {
                auto = new AutoBasico(
                        codigo, marca, modelo, anio, escala, precioBase,
                        txtExtra1.getText().trim(), txtExtra2.getText().trim()
                );
            }

            if (inventarioRepository.registrarAuto(auto)) {
                lblEstado.setText("Guardado en MySQL.");
                limpiarCampos();
                refrescarLista();
            } else {
                lblEstado.setText("No se pudo guardar.");
            }
        } catch (NumberFormatException e) {
            lblEstado.setText("Año, precio o N° serie deben ser numéricos.");
        }
    }

    @FXML
    protected void onRefrescarClick() {
        refrescarLista();
    }

    private void refrescarLista() {
        autosObservable.setAll(inventarioRepository.listarAutos());
    }

    private void limpiarCampos() {
        txtCodigo.clear();
        txtMarca.clear();
        txtModelo.clear();
        txtAnio.clear();
        txtEscala.clear();
        txtPrecioBase.clear();
        txtExtra1.clear();
        txtExtra2.clear();
    }
}