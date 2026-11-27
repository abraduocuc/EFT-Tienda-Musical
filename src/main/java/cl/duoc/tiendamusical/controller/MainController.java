package cl.duoc.tiendamusical.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;

import cl.duoc.tiendamusical.model.*;
import cl.duoc.tiendamusical.repository.ProductoRepository;
import cl.duoc.tiendamusical.repository.ProductoRepositoryImpl;

import java.util.Locale;

public class MainController {

    @FXML private TextField txtCodigo;
    @FXML private TextField txtAlbum;
    @FXML private TextField txtArtista;
    @FXML private TextField txtGenero;
    @FXML private TextField txtAnio;
    @FXML private TextField txtPrecio;
    @FXML private TextField txtCanciones;
    @FXML private TextField txtBuscar;

    @FXML private ComboBox<String> cmbTipo;
    @FXML private ComboBox<String> cmbProveedor;
    @FXML private ComboBox<Integer> cmbTamanio;
    @FXML private ComboBox<Integer> cmbVelocidad;
    @FXML private ComboBox<String> cmbEstado;

    @FXML private CheckBox chkDeluxe;

    @FXML private TableView<ProductoMusical> tablaProductos;

    @FXML private TableColumn<ProductoMusical, String> colCodigo;
    @FXML private TableColumn<ProductoMusical, String> colAlbum;
    @FXML private TableColumn<ProductoMusical, String> colArtista;
    @FXML private TableColumn<ProductoMusical, String> colGenero;
    @FXML private TableColumn<ProductoMusical, Integer> colAnio;
    @FXML private TableColumn<ProductoMusical, Double> colPrecio;
    @FXML private TableColumn<ProductoMusical, String> colTipo;
    @FXML private TableColumn<ProductoMusical, String> colEstado;
    @FXML private TableColumn<ProductoMusical, String> colProveedor;

    @FXML private Button btnRegistrar;
    @FXML private Button btnActualizar;
    @FXML private Button btnEliminar;
    @FXML private Button btnLimpiar;

    private final ProductoRepository repository =
            new ProductoRepositoryImpl();

    private final ObservableList<ProductoMusical> productos =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        cmbTipo.getItems().addAll("Vinilo", "CD");
        cmbTamanio.getItems().addAll(7, 10, 12);
        cmbVelocidad.getItems().addAll(33, 45, 78);

        cmbEstado.getItems().addAll(
                "Disponible",
                "Reservado",
                "Vendido"
        );

        cmbProveedor.getItems().add("PRO-0001");

        colCodigo.setCellValueFactory(
                new PropertyValueFactory<>("codigo"));

        colAlbum.setCellValueFactory(
                new PropertyValueFactory<>("nombreAlbum"));

        colArtista.setCellValueFactory(
                new PropertyValueFactory<>("artista"));

        colGenero.setCellValueFactory(
                new PropertyValueFactory<>("generoMusical"));

        colAnio.setCellValueFactory(
                new PropertyValueFactory<>("anioLanzamiento"));

        colEstado.setCellValueFactory(
                new PropertyValueFactory<>("estado"));

        colPrecio.setCellValueFactory(datos ->
                new SimpleObjectProperty<>(
                        datos.getValue().calcularPrecioFinal()));

        colPrecio.setCellFactory(columna ->
                new TableCell<ProductoMusical, Double>() {

                    @Override
                    protected void updateItem(Double precio, boolean empty) {

                        super.updateItem(precio, empty);

                        if (empty || precio == null) {
                            setText(null);
                        } else {
                            setText(String.format(
                                    Locale.forLanguageTag("es-CL"),
                                    "$%,.0f", precio));
                        }
                    }
                });

        colTipo.setCellValueFactory(datos ->
                new SimpleStringProperty(
                        datos.getValue().getClass().getSimpleName()));

        colProveedor.setCellValueFactory(datos ->
                new SimpleStringProperty(
                        datos.getValue().getProveedor().getNombre()));

        btnConfigurar();
        configurarBuscador();
        cargarTabla();
    }

    private void btnConfigurar() {

        btnRegistrar.setOnAction(e -> registrar());
        btnEliminar.setOnAction(e -> eliminar());
        btnActualizar.setOnAction(e -> cambiarEstado());
        btnLimpiar.setOnAction(e -> limpiar());
    }

    private void registrar() {

        try {

            String codigo = txtCodigo.getText().trim();
            String album = txtAlbum.getText().trim();
            String artista = txtArtista.getText().trim();
            String genero = txtGenero.getText().trim();

            if (codigo.isEmpty() || album.isEmpty()
                    || artista.isEmpty() || genero.isEmpty()) {

                mensaje("Completa todos los campos obligatorios");
                return;
            }

            if (cmbTipo.getValue() == null
                    || cmbProveedor.getValue() == null
                    || cmbEstado.getValue() == null) {

                mensaje("Selecciona el tipo, proveedor y estado");
                return;
            }

            int anio = Integer.parseInt(txtAnio.getText().trim());
            double precio = Double.parseDouble(txtPrecio.getText().trim());

            if (!Double.isFinite(precio) || precio <= 0) {
                mensaje("Ingresa un precio válido");
                return;
            }

            if (!"Disponible".equals(cmbEstado.getValue())) {
                mensaje("El producto nuevo debe estar Disponible");
                return;
            }

            for (ProductoMusical existente : productos) {

                if (existente.getCodigo().equalsIgnoreCase(codigo)) {
                    mensaje("El código ya está registrado");
                    return;
                }
            }

            Proveedor proveedor = new Proveedor();

            proveedor.setCodigo(cmbProveedor.getValue());
            proveedor.setNombre("Distribuidora Musical Chile");
            proveedor.setTelefono("912345678");
            proveedor.setCorreo("ventas@example.com");

            ProductoMusical producto;

            if ("Vinilo".equals(cmbTipo.getValue())) {

                if (cmbTamanio.getValue() == null
                        || cmbVelocidad.getValue() == null) {

                    mensaje("Selecciona el tamaño y la velocidad");
                    return;
                }

                Vinilo vinilo = new Vinilo();

                vinilo.setTamanio(cmbTamanio.getValue());
                vinilo.setVelocidad(cmbVelocidad.getValue());

                producto = vinilo;

            } else {

                CD cd = new CD();

                cd.setCantidadCanciones(
                        Integer.parseInt(txtCanciones.getText().trim()));

                cd.setEdicionDeluxe(chkDeluxe.isSelected());

                producto = cd;
            }

            producto.setCodigo(codigo);
            producto.setNombreAlbum(album);
            producto.setArtista(artista);
            producto.setGeneroMusical(genero);
            producto.setAnioLanzamiento(anio);
            producto.setPrecioBase(precio);
            producto.setEstado(cmbEstado.getValue());
            producto.setProveedor(proveedor);

            repository.guardar(producto);

            cargarTabla();
            limpiar();

            mensaje("Producto registrado correctamente");

        } catch (NumberFormatException e) {

            mensaje("Ingresa valores numéricos válidos");

        } catch (Exception e) {

            mensaje("Error: " + e.getMessage());
        }
    }

    private void cargarTabla() {

        productos.setAll(repository.listar());
    }

    private void configurarBuscador() {

        FilteredList<ProductoMusical> filtrados =
                new FilteredList<>(productos, p -> true);

        txtBuscar.textProperty().addListener(
                (observable, anterior, nuevo) -> {

                    String texto = nuevo.trim().toLowerCase(Locale.ROOT);

                    filtrados.setPredicate(producto ->

                            producto.getCodigo()
                                    .toLowerCase(Locale.ROOT)
                                    .contains(texto)

                                    || producto.getNombreAlbum()
                                    .toLowerCase(Locale.ROOT)
                                    .contains(texto)

                                    || producto.getArtista()
                                    .toLowerCase(Locale.ROOT)
                                    .contains(texto));
                });

        SortedList<ProductoMusical> ordenados =
                new SortedList<>(filtrados);

        ordenados.comparatorProperty().bind(
                tablaProductos.comparatorProperty());

        tablaProductos.setItems(ordenados);
    }

    private void eliminar() {

        ProductoMusical producto =
                tablaProductos.getSelectionModel().getSelectedItem();

        if (producto == null) {
            mensaje("Selecciona un producto");
            return;
        }

        try {

            repository.eliminar(producto.getCodigo());

            cargarTabla();

            mensaje("Producto eliminado correctamente");

        } catch (Exception e) {

            mensaje("No se pudo eliminar: " + e.getMessage());
        }
    }

    private void cambiarEstado() {

        ProductoMusical producto =
                tablaProductos.getSelectionModel().getSelectedItem();

        if (producto == null) {
            mensaje("Selecciona un producto");
            return;
        }

        String estado = cmbEstado.getValue();

        if (estado == null) {
            mensaje("Selecciona un estado");
            return;
        }

        try {

            repository.actualizarEstado(
                    producto.getCodigo(), estado);

            cargarTabla();

            mensaje("Estado actualizado correctamente");

        } catch (Exception e) {

            mensaje("No se pudo cambiar el estado: " + e.getMessage());
        }
    }

    private void limpiar() {

        txtCodigo.clear();
        txtAlbum.clear();
        txtArtista.clear();
        txtGenero.clear();
        txtAnio.clear();
        txtPrecio.clear();
        txtCanciones.clear();
        txtBuscar.clear();

        cmbTipo.setValue(null);
        cmbProveedor.setValue(null);
        cmbTamanio.setValue(null);
        cmbVelocidad.setValue(null);
        cmbEstado.setValue(null);

        chkDeluxe.setSelected(false);

        tablaProductos.getSelectionModel().clearSelection();
    }

    private void mensaje(String texto) {

        Alert alerta = new Alert(Alert.AlertType.INFORMATION);

        alerta.setTitle("Almas Musicales");
        alerta.setHeaderText(null);
        alerta.setContentText(texto);

        alerta.showAndWait();
    }
}