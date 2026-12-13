package cl.taller.prisma3D.controller;

import cl.taller.prisma3D.dao.ImpresionDAO;
import cl.taller.prisma3D.dao.ImpresionDAOImpl;
import cl.taller.prisma3D.dao.PersistenciaException;

import cl.taller.prisma3D.model.Impresion;
import cl.taller.prisma3D.model.ImpresionFDM;
import cl.taller.prisma3D.model.ImpresionenResina;
import cl.taller.prisma3D.model.Cortelaser;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.collections.FXCollections;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.Optional;

public class MainController {

    @FXML private TableView<Impresion> tabla;

    @FXML private TableColumn<Impresion, Integer> colId;
    @FXML private TableColumn<Impresion, String> colTipo;
    @FXML private TableColumn<Impresion, String> colNombre;
    @FXML private TableColumn<Impresion, String> colRut;
    @FXML private TableColumn<Impresion, String> colCorreo;
    @FXML private TableColumn<Impresion, String> colDescripcion;
    @FXML private TableColumn<Impresion, Integer> colCantidad;
    @FXML private TableColumn<Impresion, String> colPrioridad;
    @FXML private TableColumn<Impresion, String> colDetalle;

    @FXML private ComboBox<String> cbTipo;
    @FXML private TextField txtNombre;
    @FXML private TextField txtRut;
    @FXML private TextField txtCorreo;
    @FXML private TextField txtDescripcion;
    @FXML private TextField txtCantidad;
    @FXML private ComboBox<String> cbPrioridad;

    @FXML private ComboBox<String> cbMaterialFDM;
    @FXML private TextField txtGramos;

    @FXML private TextField txtMilimetros;
    @FXML private CheckBox chkCurado;

    @FXML private ComboBox<String> cbMaterialLaser;
    @FXML private TextField txtMinutosCorte;

    @FXML private Button btnRegistrar;

    private static final String[] MATERIALES_FDM = {"PLA", "PETG", "ABS"};

    private final ImpresionDAO dao = new ImpresionDAOImpl();

    private Impresion impresionSeleccionada;

    @FXML
    public void initialize() {

        cbTipo.setItems(FXCollections.observableArrayList("FDM", "Resina", "Laser"));
        cbPrioridad.setItems(FXCollections.observableArrayList("Normal", "Urgente"));
        cbMaterialFDM.setItems(FXCollections.observableArrayList(MATERIALES_FDM));
        cbMaterialLaser.setItems(FXCollections.observableArrayList(
                "Material 1", "Material 2", "Material 3"
        ));

        configurarTabla();

        cbTipo.valueProperty().addListener(
                (observable, anterior, nuevo) -> mostrarCampos()
        );

        tabla.setPlaceholder(new Label("No hay encargos registrados."));

        mostrarCampos();
        cargarTabla();
    }

    private void configurarTabla() {

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colRut.setCellValueFactory(new PropertyValueFactory<>("rut"));
        colCorreo.setCellValueFactory(new PropertyValueFactory<>("correo"));
        colDescripcion.setCellValueFactory(new PropertyValueFactory<>("descripcion"));
        colCantidad.setCellValueFactory(new PropertyValueFactory<>("cantidad"));

        colPrioridad.setCellValueFactory(d -> new SimpleStringProperty(
                d.getValue().getPrioridad() == 1 ? "Normal" : "Urgente"
        ));

        colDetalle.setCellValueFactory(
                d -> new SimpleStringProperty(obtenerDetalle(d.getValue()))
        );
    }

    @FXML
    private void onRegistrar() {

        try {

            validarDatos();

            if (impresionSeleccionada == null) {

                dao.insertar(crearImpresion(0));
                mostrarMensaje("Encargo registrado correctamente.");

            } else {

                // Se crea un objeto nuevo: si algo falla, la tabla no se altera
                dao.actualizar(crearImpresion(impresionSeleccionada.getId()));
                mostrarMensaje("Encargo actualizado correctamente.");
            }

            cargarTabla();
            limpiarFormulario();

        } catch (IllegalArgumentException e) {

            mostrarError(e.getMessage());

        } catch (PersistenciaException e) {

            mostrarError("Error al guardar: " + e.getMessage());
        }
    }

    private Impresion crearImpresion(int id) {

        String nombre = txtNombre.getText().trim();
        String rut = txtRut.getText().trim();
        String correo = txtCorreo.getText().trim();
        String descripcion = txtDescripcion.getText().trim();

        int cantidad = leerEntero(txtCantidad, "La cantidad", 2000);
        int prioridad = cbPrioridad.getValue().equals("Normal") ? 1 : 2;

        switch (cbTipo.getValue()) {

            case "FDM":

                if (cbMaterialFDM.getValue() == null) {
                    throw new IllegalArgumentException("Selecciona el material FDM.");
                }

                return new ImpresionFDM(
                        id, nombre, rut, correo, descripcion, cantidad, prioridad,
                        cbMaterialFDM.getSelectionModel().getSelectedIndex() + 1,
                        leerEntero(txtGramos, "Los gramos", 2000)
                );

            case "Resina":

                return new ImpresionenResina(
                        id, nombre, rut, correo, descripcion, cantidad, prioridad,
                        leerEntero(txtMilimetros, "Los milímetros", 1000),
                        chkCurado.isSelected()
                );

            case "Laser":

                if (cbMaterialLaser.getValue() == null) {
                    throw new IllegalArgumentException("Selecciona el material de la plancha.");
                }

                return new Cortelaser(
                        id, nombre, rut, correo, descripcion, cantidad, prioridad,
                        cbMaterialLaser.getSelectionModel().getSelectedIndex() + 1,
                        leerEntero(txtMinutosCorte, "Los minutos de corte", 240)
                );

            default:
                throw new IllegalArgumentException("Selecciona un tipo de impresión.");
        }
    }

    private int leerEntero(TextField campo, String nombre, int maximo) {

        String error = nombre + ": ingresa un número entero entre 1 y " + maximo + ".";

        try {
            int valor = Integer.parseInt(campo.getText().trim());

            if (valor < 1 || valor > maximo) {
                throw new IllegalArgumentException(error);
            }

            return valor;

        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(error);
        }
    }

    private void validarDatos() {

        if (cbTipo.getValue() == null ||
                cbPrioridad.getValue() == null ||
                txtNombre.getText().isBlank() ||
                txtRut.getText().isBlank() ||
                txtCorreo.getText().isBlank() ||
                txtDescripcion.getText().isBlank()) {

            throw new IllegalArgumentException("Completa todos los campos.");
        }
    }

    @FXML
    private void onEditar() {

        Impresion seleccionada = tabla.getSelectionModel().getSelectedItem();

        if (seleccionada == null) {
            mostrarError("Selecciona un encargo de la tabla.");
            return;
        }

        limpiarFormulario();
        impresionSeleccionada = seleccionada;

        txtNombre.setText(seleccionada.getNombre());
        txtRut.setText(seleccionada.getRut());
        txtCorreo.setText(seleccionada.getCorreo());
        txtDescripcion.setText(seleccionada.getDescripcion());
        txtCantidad.setText(String.valueOf(seleccionada.getCantidad()));

        cbPrioridad.setValue(
                seleccionada.getPrioridad() == 1 ? "Normal" : "Urgente"
        );

        if (seleccionada instanceof ImpresionFDM fdm) {

            cbTipo.setValue("FDM");
            cbMaterialFDM.getSelectionModel().select(fdm.getMaterial() - 1);
            txtGramos.setText(String.valueOf(fdm.getGramos()));

        } else if (seleccionada instanceof ImpresionenResina resina) {

            cbTipo.setValue("Resina");
            txtMilimetros.setText(String.valueOf(resina.getMilimetros()));
            chkCurado.setSelected(resina.isCuradoaDicional());

        } else if (seleccionada instanceof Cortelaser laser) {

            cbTipo.setValue("Laser");
            cbMaterialLaser.getSelectionModel().select(laser.getMaterial_plancha() - 1);
            txtMinutosCorte.setText(String.valueOf(laser.getMinutos_corte()));
        }

        // El tipo no se puede cambiar al editar
        cbTipo.setDisable(true);
        btnRegistrar.setText("Guardar cambios");
    }

    @FXML
    private void onEliminar() {

        Impresion seleccionada = tabla.getSelectionModel().getSelectedItem();

        if (seleccionada == null) {
            mostrarError("Selecciona un encargo para eliminar.");
            return;
        }

        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setTitle("Eliminar encargo");
        alerta.setHeaderText("¿Deseas eliminar este encargo?");
        alerta.setContentText("Esta acción no se puede deshacer.");

        Optional<ButtonType> respuesta = alerta.showAndWait();

        if (respuesta.isPresent() && respuesta.get() == ButtonType.OK) {

            try {

                dao.eliminar(seleccionada.getId());

                cargarTabla();
                limpiarFormulario();

                mostrarMensaje("Encargo eliminado correctamente.");

            } catch (PersistenciaException e) {

                mostrarError("No se pudo eliminar: " + e.getMessage());
            }
        }
    }

    @FXML
    private void onCancelar() {
        limpiarFormulario();
    }

    private void cargarTabla() {

        try {

            tabla.setItems(FXCollections.observableArrayList(dao.obtenerTodos()));

        } catch (PersistenciaException e) {

            mostrarError("No se pudieron cargar los encargos: " + e.getMessage());
        }
    }

    private void mostrarCampos() {

        String tipo = cbTipo.getValue();

        boolean fdm = "FDM".equals(tipo);
        boolean resina = "Resina".equals(tipo);
        boolean laser = "Laser".equals(tipo);

        cbMaterialFDM.setDisable(!fdm);
        txtGramos.setDisable(!fdm);

        txtMilimetros.setDisable(!resina);
        chkCurado.setDisable(!resina);

        cbMaterialLaser.setDisable(!laser);
        txtMinutosCorte.setDisable(!laser);
    }

    private void limpiarFormulario() {

        impresionSeleccionada = null;

        cbTipo.setDisable(false);
        cbTipo.setValue(null);
        cbPrioridad.setValue(null);

        txtNombre.clear();
        txtRut.clear();
        txtCorreo.clear();
        txtDescripcion.clear();
        txtCantidad.clear();

        cbMaterialFDM.setValue(null);
        txtGramos.clear();

        txtMilimetros.clear();
        chkCurado.setSelected(false);

        cbMaterialLaser.setValue(null);
        txtMinutosCorte.clear();

        btnRegistrar.setText("Registrar");

        mostrarCampos();

        tabla.getSelectionModel().clearSelection();
    }

    private String obtenerDetalle(Impresion impresion) {

        if (impresion instanceof ImpresionFDM fdm) {
            return MATERIALES_FDM[fdm.getMaterial() - 1] +
                    " / " + fdm.getGramos() + " gramos";
        }

        if (impresion instanceof ImpresionenResina resina) {
            return resina.getMilimetros() + " mm / Curado adicional: " +
                    (resina.isCuradoaDicional() ? "Sí" : "No");
        }

        if (impresion instanceof Cortelaser laser) {
            return "Material " + laser.getMaterial_plancha() +
                    " / " + laser.getMinutos_corte() + " minutos";
        }

        return "-";
    }

    private void mostrarMensaje(String mensaje) {
        mostrarAlerta(Alert.AlertType.INFORMATION, "Información", mensaje);
    }

    private void mostrarError(String mensaje) {
        mostrarAlerta(Alert.AlertType.ERROR, "Error", mensaje);
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {

        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}