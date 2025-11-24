package Alternativa1;
import java.util.ArrayList;
import java.util.List;
public class Inventario {
    private List<Producto> productos;
    public Inventario() {
        productos = new ArrayList<Producto>();  // ✅ Tipo especificado
    }
    public void agregarProducto(Producto producto) {
        productos.add(producto);
        System.out.println("Producto agregado: " + producto.getNombre());
    }
    public Producto buscarProducto(String codigo) {
        for (int i = 0; i < productos.size(); i++) {
            Producto producto = productos.get(i);
            if (producto.getCodigo().equals(codigo)) {
                return producto;
            }
        }
        return null;
    }
    public List<Producto> obtenerProductosReponer() {
        List<Producto> paraReponer = new ArrayList<Producto>();
        for (int i = 0; i < productos.size(); i++) {
            Producto producto = productos.get(i);
            if (producto.necesitaReponer()) {
                paraReponer.add(producto);
            }
        }
        return paraReponer;
    }
    public void mostrarTodosProductos() {
        if (productos.isEmpty()) {
            System.out.println("No hay productos en el inventario");
        } else {
            System.out.println("=== INVENTARIO COMPLETO ===");
            for (int i = 0; i < productos.size(); i++) {
                Producto producto = productos.get(i);
                producto.mostrarInfo();
                System.out.println("-----------------------------");
            }
        }
    }
}