package modelo;

import java.util.ArrayList;

public class Miscelanea {

    private ArrayList<Articulo> productos = new ArrayList<>();
    private double[] ventas = new double[7]; // 0 = lunes ... 6 = domingo

    // Devuelve false si ya existe un producto con ese código
    public boolean agregarProducto(Articulo nuevo) {
        for (Articulo a : productos) {
            if (a.getCodigo() == nuevo.getCodigo()) {
                return false;
            }
        }
        productos.add(nuevo);
        return true;
    }

    public boolean eliminarProducto(int codigo) {
        for (int i = 0; i < productos.size(); i++) {
            if (productos.get(i).getCodigo() == codigo) {
                productos.remove(i);
                return true;
            }
        }
        return false;
    }

    public ArrayList<Articulo> getProductos() {
        return productos;
    }

    public void setProductos(ArrayList<Articulo> productos) {
        this.productos = productos;
    }

    // Devuelve null si todavía no hay productos
    public Articulo masCostoso() {
        if (productos.size() == 0) {
            return null;
        }
        Articulo mayor = productos.get(0);
        for (Articulo a : productos) {
            if (a.getPrecio() > mayor.getPrecio()) {
                mayor = a;
            }
        }
        return mayor;
    }

    // Devuelve null si el artículo no se vende
    public Articulo buscarPorNombre(String nombre) {
        for (Articulo a : productos) {
            if (a.getNombre().equalsIgnoreCase(nombre)) {
                return a;
            }
        }
        return null;
    }

    public void registrarVenta(int dia, double valor) {
        ventas[dia] = valor;
    }

    public double[] getVentas() {
        return ventas;
    }

    public void setVentas(double[] ventas) {
        this.ventas = ventas;
    }

    public double totalVentas() {
        double total = 0;
        for (double v : ventas) {
            total += v;
        }
        return total;
    }
}
