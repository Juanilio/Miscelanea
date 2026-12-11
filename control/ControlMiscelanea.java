package control;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.ArrayList;
import modelo.Articulo;
import modelo.GestorArchivos;
import modelo.Miscelanea;
import vista.VentanaPrincipal;

public class ControlMiscelanea implements ActionListener {

    private Miscelanea modelo;
    private VentanaPrincipal vista;
    private GestorArchivos archivos = new GestorArchivos();

    public ControlMiscelanea(Miscelanea modelo, VentanaPrincipal vista) {
        this.modelo = modelo;
        this.vista = vista;

        vista.getBtnAgregar().addActionListener(this);
        vista.getBtnEliminar().addActionListener(this);
        vista.getBtnMasCostoso().addActionListener(this);
        vista.getBtnBuscar().addActionListener(this);
        vista.getBtnRegistrarVenta().addActionListener(this);
        vista.getBtnTotal().addActionListener(this);
        vista.getBtnGuardar().addActionListener(this);
        vista.getBtnCargar().addActionListener(this);
    }

    // Muestra la ventana y carga los datos guardados (si existen)
    public void iniciar() {
        mostrarProductos();
        mostrarVentas();
        vista.setVisible(true);
        cargarDatos(false);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object origen = e.getSource();

        if (origen == vista.getBtnAgregar()) {
            agregarProducto();
        } else if (origen == vista.getBtnEliminar()) {
            eliminarProducto();
        } else if (origen == vista.getBtnMasCostoso()) {
            mostrarMasCostoso();
        } else if (origen == vista.getBtnBuscar()) {
            buscarProducto();
        } else if (origen == vista.getBtnRegistrarVenta()) {
            registrarVenta();
        } else if (origen == vista.getBtnTotal()) {
            consultarTotal();
        } else if (origen == vista.getBtnGuardar()) {
            guardarDatos();
        } else if (origen == vista.getBtnCargar()) {
            cargarDatos(true);
        }
    }

    // ---------- Productos ----------

    private void agregarProducto() {
        try {
            String nombre = vista.getNombre().trim();
            double precio = Double.parseDouble(vista.getPrecio().trim().replace(",", "."));
            int codigo = Integer.parseInt(vista.getCodigo().trim());

            if (nombre.equals("")) {
                vista.mostrarMensaje("El nombre no puede estar vacío.");
                return;
            }
            if (nombre.contains(";")) {
                vista.mostrarMensaje("El nombre no puede tener el símbolo ';'.");
                return;
            }
            if (!numeroValido(precio)) {
                vista.mostrarMensaje("El precio debe ser mayor o igual a 0.");
                return;
            }
            if (codigo < 0) {
                vista.mostrarMensaje("El código debe ser mayor o igual a 0.");
                return;
            }

            boolean agregado = modelo.agregarProducto(new Articulo(nombre, precio, codigo));
            if (agregado) {
                mostrarProductos();
                vista.limpiarProducto();
                vista.mostrarMensaje("Producto agregado.");
            } else {
                vista.mostrarMensaje("Ya existe un producto con el código " + codigo + ".");
            }
        } catch (NumberFormatException ex) {
            vista.mostrarMensaje("Escriba solo números válidos en el precio y el código.");
        }
    }

    private void mostrarMasCostoso() {
        Articulo a = modelo.masCostoso();
        if (a == null) {
            vista.mostrarMensaje("Aún no hay productos registrados.");
        } else {
            vista.mostrarMensaje("Producto más costoso: " + a.getNombre() + "\nPrecio: " + moneda(a.getPrecio()));
        }
    }

    private void eliminarProducto() {
        Integer codigo = vista.getCodigoProductoSeleccionado();
        if (codigo == null) {
            vista.mostrarMensaje("Seleccione el producto que desea borrar.");
            return;
        }

        if (modelo.eliminarProducto(codigo)) {
            mostrarProductos();
            vista.mostrarMensaje("Producto eliminado.");
        } else {
            vista.mostrarMensaje("No se pudo borrar el producto seleccionado.");
        }
    }

    private void buscarProducto() {
        String nombre = vista.getBusqueda().trim();
        if (nombre.equals("")) {
            vista.mostrarMensaje("Escriba el nombre del artículo que desea buscar.");
            return;
        }

        Articulo a = modelo.buscarPorNombre(nombre);
        if (a != null) {
            vista.mostrarMensaje("Sí se vende el artículo: " + a.getNombre() + " (" + moneda(a.getPrecio()) + ")");
        } else {
            vista.mostrarMensaje("El artículo no se encontró.");
        }
    }

    // ---------- Ventas ----------

    private void registrarVenta() {
        try {
            int dia = vista.getDia();
            double valor = Double.parseDouble(vista.getValorVenta().trim().replace(",", "."));

            if (!numeroValido(valor)) {
                vista.mostrarMensaje("La venta debe ser mayor o igual a 0.");
                return;
            }

            modelo.registrarVenta(dia, valor);
            mostrarVentas();
            vista.limpiarVenta();
            vista.mostrarMensaje("Venta registrada.");
        } catch (NumberFormatException ex) {
            vista.mostrarMensaje("Escriba solo números válidos (ejemplo: 2500 o 2500.50).");
        }
    }

    private void consultarTotal() {
        vista.setTotal("Total: " + moneda(modelo.totalVentas()));
    }

    // ---------- Archivos ----------

    private void guardarDatos() {
        boolean productosOk = archivos.guardarProductos(modelo.getProductos());
        boolean ventasOk = archivos.guardarVentas(modelo.getVentas());

        if (productosOk && ventasOk) {
            vista.mostrarMensaje("Datos guardados correctamente.");
        } else {
            vista.mostrarMensaje("No se pudieron guardar los datos.");
        }
    }

    // Si avisar es false (al abrir el programa) no muestra mensajes cuando no hay archivos
    private void cargarDatos(boolean avisar) {
        File archivoProductos = new File(GestorArchivos.ARCHIVO_PRODUCTOS);
        File archivoVentas = new File(GestorArchivos.ARCHIVO_VENTAS);

        if (!archivoProductos.exists() && !archivoVentas.exists()) {
            if (avisar) {
                vista.mostrarMensaje("Todavía no hay archivos guardados.");
            }
            return;
        }

        if (archivoProductos.exists()) {
            ArrayList<Articulo> lista = archivos.cargarProductos();
            if (lista == null) {
                vista.mostrarMensaje("No se pudo leer el archivo " + GestorArchivos.ARCHIVO_PRODUCTOS + ".");
                return;
            }
            modelo.setProductos(lista);
        }

        if (archivoVentas.exists()) {
            double[] ventas = archivos.cargarVentas();
            if (ventas == null) {
                vista.mostrarMensaje("No se pudo leer el archivo " + GestorArchivos.ARCHIVO_VENTAS + ".");
                return;
            }
            modelo.setVentas(ventas);
        }

        mostrarProductos();
        mostrarVentas();
        if (avisar) {
            vista.mostrarMensaje("Datos cargados correctamente.");
        }
    }

    // ---------- Apoyo ----------

    private void mostrarProductos() {
        vista.mostrarProductos(modelo.getProductos());
    }

    private void mostrarVentas() {
        vista.mostrarVentas(modelo.getVentas());
        vista.setTotal(" ");
    }

    // El número debe ser mayor o igual a 0 (y no NaN ni infinito)
    private boolean numeroValido(double numero) {
        return !Double.isNaN(numero) && !Double.isInfinite(numero) && numero >= 0;
    }

    private String moneda(double valor) {
        return String.format("$%,.2f", valor);
    }
}
