
package cl.taller.prisma3D.controller;

import cl.taller.prisma3D.dao.ImpresionDAO;
import cl.taller.prisma3D.dao.ImpresionDAOImpl;
import cl.taller.prisma3D.dao.PersistenciaException;

import cl.taller.prisma3D.model.Impresion;
import cl.taller.prisma3D.model.ImpresionFDM;
import cl.taller.prisma3D.model.ImpresionenResina;
import cl.taller.prisma3D.model.Cortelaser;

import javafx.fxml.FXML;
import javafx.collections.FXCollections;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;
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
    @FXML private TableColumn<Impresion, Integer> colPrioridad;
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

    private final ImpresionDAO dao = new ImpresionDAOImpl();

    private Impresion impresionSeleccionada;

    @FXML
    public void initialize() {

        cbTipo.setItems(FXCollections.observableArrayList(
                "FDM", "Resina", "Laser"
        ));

        cbPrioridad.setItems(FXCollections.observableArrayList(
                "Normal", "Urgente"
        ));

        cbMaterialFDM.setItems(FXCollections.observableArrayList(
                "PLA", "PETG", "ABS"
        ));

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
        colPrioridad.setCellValueFactory(new PropertyValueFactory<>("prioridad"));

        colDetalle.setCellValueFactory(
                new PropertyValueFactory<>("descripcion")
        );

        colDetalle.setCellFactory(columna -> new TableCell<Impresion, String>() {

            @Override
            protected void updateItem(String item, boolean vacio) {

                super.updateItem(item, vacio);

                if (vacio || getTableRow() == null ||
                        getTableRow().getItem() == null) {

                    setText(null);

                } else {

                    setText(obtenerDetalle(getTableRow().getItem()));
                }
            }
        });
    }

    @FXML
    private void onRegistrar() {

        try {

            validarDatos();

            if (impresionSeleccionada == null) {

                Impresion nueva = crearImpresion();

                dao.insertar(nueva);

                mostrarMensaje("Encargo registrado correctamente.");

            } else {

                actualizarDatos(impresionSeleccionada);

                dao.actualizar(impresionSeleccionada);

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

    private Impresion crearImpresion() {

        String nombre = txtNombre.getText().trim();
        String rut = txtRut.getText().trim();
        String correo = txtCorreo.getText().trim();
        String descripcion = txtDescripcion.getText().trim();

        int cantidad = Integer.parseInt(txtCantidad.getText());

        int prioridad = cbPrioridad.getValue().equals("Normal") ? 1 : 2;

        switch (cbTipo.getValue()) {

            case "FDM":

                int material = cbMaterialFDM.getSelectionModel()
                        .getSelectedIndex() + 1;

                int gramos = Integer.parseInt(txtGramos.getText());

                return new ImpresionFDM(
                        0, nombre, rut, correo, descripcion,
                        cantidad, prioridad, material, gramos
                );

            case "Resina":

                int milimetros = Integer.parseInt(txtMilimetros.getText());

                return new ImpresionenResina(
                        0, nombre, rut, correo, descripcion,
                        cantidad, prioridad, milimetros,
                        chkCurado.isSelected()
                );

            case "Laser":

                int materialLaser = cbMaterialLaser.getSelectionModel()
                        .getSelectedIndex() + 1;

                int minutos = Integer.parseInt(txtMinutosCorte.getText());

                return new Cortelaser(
                        0, nombre, rut, correo, descripcion,
                        cantidad, prioridad, materialLaser, minutos
                );

            default:
                throw new IllegalArgumentException(
                        "Selecciona un tipo de impresión."
                );
        }
    }

    private void actualizarDatos(Impresion impresion) {

        impresion.setNombre(txtNombre.getText().trim());
        impresion.setRut(txtRut.getText().trim());
        impresion.setCorreo(txtCorreo.getText().trim());
        impresion.setDescripcion(txtDescripcion.getText().trim());
        impresion.setCantidad(Integer.parseInt(txtCantidad.getText()));

        impresion.setPrioridad(
                cbPrioridad.getValue().equals("Normal") ? 1 : 2
        );

        if (impresion instanceof ImpresionFDM) {

            ImpresionFDM fdm = (ImpresionFDM) impresion;

            fdm.setMaterial(
                    cbMaterialFDM.getSelectionModel().getSelectedIndex() + 1
            );

            fdm.setGramos(Integer.parseInt(txtGramos.getText()));

        } else if (impresion instanceof ImpresionenResina) {

            ImpresionenResina resina = (ImpresionenResina) impresion;

            resina.setMilimetros(
                    Integer.parseInt(txtMilimetros.getText())
            );

            resina.setCuradoaDicional(chkCurado.isSelected());

        } else if (impresion instanceof Cortelaser) {

            Cortelaser laser = (Cortelaser) impresion;

            laser.setMaterial_plancha(
                    cbMaterialLaser.getSelectionModel().getSelectedIndex() + 1
            );

            laser.setMinutos_corte(
                    Integer.parseInt(txtMinutosCorte.getText())
            );
        }
    }

    @FXML
    private void onEditar() {

        Impresion seleccionada = tabla.getSelectionModel().getSelectedItem();

        if (seleccionada == null) {
            mostrarError("Selecciona un encargo de la tabla.");
            return;
        }

        impresionSeleccionada = seleccionada;

        txtNombre.setText(seleccionada.getNombre());
        txtRut.setText(seleccionada.getRut());
        txtCorreo.setText(seleccionada.getCorreo());
        txtDescripcion.setText(seleccionada.getDescripcion());
        txtCantidad.setText(String.valueOf(seleccionada.getCantidad()));

        cbPrioridad.setValue(
                seleccionada.getPrioridad() == 1 ? "Normal" : "Urgente"
        );

        if (seleccionada instanceof ImpresionFDM) {

            ImpresionFDM fdm = (ImpresionFDM) seleccionada;

            cbTipo.setValue("FDM");
            cbMaterialFDM.getSelectionModel().select(fdm.getMaterial() - 1);
            txtGramos.setText(String.valueOf(fdm.getGramos()));

        } else if (seleccionada instanceof ImpresionenResina) {

            ImpresionenResina resina = (ImpresionenResina) seleccionada;

            cbTipo.setValue("Resina");
            txtMilimetros.setText(String.valueOf(resina.getMilimetros()));
            chkCurado.setSelected(resina.isCuradoaDicional());

        } else if (seleccionada instanceof Cortelaser) {

            Cortelaser laser = (Cortelaser) seleccionada;

            cbTipo.setValue("Laser");
            cbMaterialLaser.getSelectionModel()
                    .select(laser.getMaterial_plancha() - 1);

            txtMinutosCorte.setText(
                    String.valueOf(laser.getMinutos_corte())
            );
        }

        btnRegistrar.setText("Guardar cambios");

        mostrarCampos();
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

        if (respuesta.isPresent() &&
                respuesta.get() == ButtonType.OK) {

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

            List<Impresion> lista = dao.obtenerTodos();

            tabla.setItems(
                    FXCollections.observableArrayList(lista)
            );

        } catch (PersistenciaException e) {

            mostrarError("No se pudieron cargar los encargos: " + e.getMessage());
        }
    }

    private void validarDatos() {

        if (cbTipo.getValue() == null ||
                txtNombre.getText().trim().isEmpty() ||
                txtRut.getText().trim().isEmpty() ||
                txtCorreo.getText().trim().isEmpty() ||
                txtDescripcion.getText().trim().isEmpty() ||
                txtCantidad.getText().trim().isEmpty() ||
                cbPrioridad.getValue() == null) {

            throw new IllegalArgumentException(
                    "Completa todos los campos."
            );
        }

        if (Integer.parseInt(txtCantidad.getText()) <= 0) {
            throw new IllegalArgumentException(
                    "La cantidad debe ser mayor que cero."
            );
        }

        if (cbTipo.getValue().equals("FDM")) {

            if (cbMaterialFDM.getValue() == null ||
                    txtGramos.getText().isEmpty()) {
                throw new IllegalArgumentException(
                        "Completa los datos de FDM."
                );
            }

        } else if (cbTipo.getValue().equals("Resina")) {

            if (txtMilimetros.getText().isEmpty()) {
                throw new IllegalArgumentException(
                        "Ingresa los milímetros."
                );
            }

        } else if (cbTipo.getValue().equals("Laser")) {

            if (cbMaterialLaser.getValue() == null ||
                    txtMinutosCorte.getText().isEmpty()) {
                throw new IllegalArgumentException(
                        "Completa los datos del láser."
                );
            }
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

        if (impresion instanceof ImpresionFDM) {

            ImpresionFDM fdm = (ImpresionFDM) impresion;

            String[] materiales = {"PLA", "PETG", "ABS"};

            return materiales[fdm.getMaterial() - 1] +
                    " / " + fdm.getGramos() + " gramos";
        }

        if (impresion instanceof ImpresionenResina) {

            ImpresionenResina resina = (ImpresionenResina) impresion;

            return resina.getMilimetros() + " mm / Curado adicional: " +
                    (resina.isCuradoaDicional() ? "Sí" : "No");
        }

        if (impresion instanceof Cortelaser) {

            Cortelaser laser = (Cortelaser) impresion;

            return "Material " + laser.getMaterial_plancha() +
                    " / " + laser.getMinutos_corte() + " minutos";
        }

        return "-";
    }

    private void mostrarMensaje(String mensaje) {

        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Información");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    private void mostrarError(String mensaje) {

        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Error");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
