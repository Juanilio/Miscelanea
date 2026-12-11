package vista;

import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import modelo.Articulo;

public class VentanaPrincipal extends JFrame {

    public static final String[] DIAS = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};

    // Productos
    private JTextField txtNombre = new JTextField(10);
    private JTextField txtPrecio = new JTextField(7);
    private JTextField txtCodigo = new JTextField(5);
    private JButton btnAgregar = new JButton("Agregar");
    private JButton btnMasCostoso = new JButton("Más costoso");
    private JTextField txtBusqueda = new JTextField(10);
    private JButton btnBuscar = new JButton("Buscar");
    private JButton btnEliminar = new JButton("Borrar seleccionado");
    private JPanel listaProductos = new JPanel(new GridLayout(0, 1, 4, 4));
    private Integer codigoProductoSeleccionado;

    // Ventas
    private JComboBox<String> cmbDia = new JComboBox<>(DIAS);
    private JTextField txtVenta = new JTextField(8);
    private JButton btnRegistrarVenta = new JButton("Registrar venta");
    private JButton btnTotal = new JButton("Total de la semana");
    private JLabel lblTotal = new JLabel(" ");
    private JPanel listaVentas = new JPanel(new GridLayout(0, 1, 4, 4));

    // Archivos
    private JButton btnGuardar = new JButton("Guardar datos");
    private JButton btnCargar = new JButton("Cargar datos");

    public VentanaPrincipal() {
        super("Miscelánea");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(700, 420);
        setLocationRelativeTo(null);

        JTabbedPane pestanas = new JTabbedPane();
        pestanas.addTab("Productos", crearPanelProductos());
        pestanas.addTab("Ventas", crearPanelVentas());

        JPanel panelArchivos = new JPanel();
        panelArchivos.add(btnGuardar);
        panelArchivos.add(btnCargar);

        add(pestanas, BorderLayout.CENTER);
        add(panelArchivos, BorderLayout.SOUTH);
    }

    private JPanel crearPanelProductos() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel arriba = new JPanel();
        arriba.add(new JLabel("Nombre:"));
        arriba.add(txtNombre);
        arriba.add(new JLabel("Precio:"));
        arriba.add(txtPrecio);
        arriba.add(new JLabel("Código:"));
        arriba.add(txtCodigo);
        arriba.add(btnAgregar);

        JPanel abajo = new JPanel();
        btnEliminar.setEnabled(false);
        abajo.add(btnEliminar);
        abajo.add(btnMasCostoso);
        abajo.add(new JLabel("Buscar artículo:"));
        abajo.add(txtBusqueda);
        abajo.add(btnBuscar);

        panel.add(arriba, BorderLayout.NORTH);
        panel.add(new JScrollPane(listaProductos), BorderLayout.CENTER);
        panel.add(abajo, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel crearPanelVentas() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel arriba = new JPanel();
        arriba.add(new JLabel("Día:"));
        arriba.add(cmbDia);
        arriba.add(new JLabel("Ventas ($):"));
        arriba.add(txtVenta);
        arriba.add(btnRegistrarVenta);

        JPanel abajo = new JPanel();
        abajo.add(btnTotal);
        abajo.add(lblTotal);

        panel.add(arriba, BorderLayout.NORTH);
        panel.add(new JScrollPane(listaVentas), BorderLayout.CENTER);
        panel.add(abajo, BorderLayout.SOUTH);
        return panel;
    }

    // ---------- Botones (el control les pone los listeners) ----------

    public JButton getBtnAgregar() { return btnAgregar; }
    public JButton getBtnEliminar() { return btnEliminar; }
    public JButton getBtnMasCostoso() { return btnMasCostoso; }
    public JButton getBtnBuscar() { return btnBuscar; }
    public JButton getBtnRegistrarVenta() { return btnRegistrarVenta; }
    public JButton getBtnTotal() { return btnTotal; }
    public JButton getBtnGuardar() { return btnGuardar; }
    public JButton getBtnCargar() { return btnCargar; }

    // ---------- Leer lo que escribió el usuario ----------

    public String getNombre() { return txtNombre.getText(); }
    public String getPrecio() { return txtPrecio.getText(); }
    public String getCodigo() { return txtCodigo.getText(); }
    public String getBusqueda() { return txtBusqueda.getText(); }
    public int getDia() { return cmbDia.getSelectedIndex(); }
    public String getValorVenta() { return txtVenta.getText(); }

    // ---------- Cambiar lo que se ve en pantalla ----------

    public void limpiarProducto() {
        txtNombre.setText("");
        txtPrecio.setText("");
        txtCodigo.setText("");
    }

    public void limpiarVenta() {
        txtVenta.setText("");
    }

    public Integer getCodigoProductoSeleccionado() {
        return codigoProductoSeleccionado;
    }

    public void mostrarProductos(ArrayList<Articulo> productos) {
        listaProductos.removeAll();
        codigoProductoSeleccionado = null;
        btnEliminar.setEnabled(false);

        for (Articulo articulo : productos) {
            JButton botonProducto = new JButton(
                    articulo.getCodigo() + " - " + articulo.getNombre() + " - "
                            + String.format("$%,.2f", articulo.getPrecio()));
            botonProducto.setHorizontalAlignment(SwingConstants.LEFT);
            botonProducto.setMargin(new Insets(2, 6, 2, 6));
            botonProducto.addActionListener(e -> {
                codigoProductoSeleccionado = articulo.getCodigo();
                for (java.awt.Component componente : listaProductos.getComponents()) {
                    ((JButton) componente).setBorder(UIManager.getBorder("Button.border"));
                }
                botonProducto.setBorder(BorderFactory.createLineBorder(new Color(70, 130, 180), 2));
                btnEliminar.setEnabled(true);
            });
            listaProductos.add(botonProducto);
        }

        listaProductos.revalidate();
        listaProductos.repaint();
    }

    public void mostrarVentas(double[] ventas) {
        listaVentas.removeAll();
        for (int i = 0; i < ventas.length; i++) {
            JButton botonVenta = new JButton(DIAS[i] + ": " + String.format("$%,.2f", ventas[i]));
            botonVenta.setHorizontalAlignment(SwingConstants.LEFT);
            botonVenta.setMargin(new Insets(2, 6, 2, 6));
            listaVentas.add(botonVenta);
        }
        listaVentas.revalidate();
        listaVentas.repaint();
    }

    public void setTotal(String texto) {
        lblTotal.setText(texto);
    }

    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }
}
