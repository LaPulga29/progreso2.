package Alternativa1;
import java.util.List;
public class MainAlt1 {
    public static void main(String[] args) {
        // Crear el inventario
        Inventario inventario = new Inventario();
        // Crear productos perecederos
        ProductoPerecedero leche = new ProductoPerecedero("P001", "Leche", 2.50, 10, "2024-12-31");
        ProductoPerecedero yogurt = new ProductoPerecedero("P002", "Yogurt", 1.80, 15, "2024-11-30");
        // Crear productos no perecederos
        ProductoNoPerecedero arroz = new ProductoNoPerecedero("NP001", "Arroz", 1.20, 20, "Granos");
        ProductoNoPerecedero frijoles = new ProductoNoPerecedero("NP002", "Frijoles", 2.00, 15, "Granos");
        // Agregar productos al inventario
        inventario.agregarProducto(leche);
        inventario.agregarProducto(yogurt);
        inventario.agregarProducto(arroz);
        inventario.agregarProducto(frijoles);
        // Agregar stock
        leche.agregarStock(25);
        yogurt.agregarStock(5);  // Solo 5 - debería necesitar reponer
        arroz.agregarStock(30);
        frijoles.agregarStock(10);  // Solo 10 - debería necesitar reponer
        // Mostrar todos los productos
        inventario.mostrarTodosProductos();
        // Ver productos que necesitan reponer
        System.out.println("\n=== PRODUCTOS QUE NECESITAN REPONER ===");
        List<Producto> reponer = inventario.obtenerProductosReponer();
        for (int i = 0; i < reponer.size(); i++) {
            Producto producto = reponer.get(i);
            System.out.println(producto.getNombre() +
                    " - Stock: " + producto.getCantidad() +
                    " - Mínimo: " + producto.getStockMinimo());
        }
        // Buscar un producto específico
        System.out.println("\n=== BUSCAR PRODUCTO ===");
        Producto encontrado = inventario.buscarProducto("P001");
        if (encontrado != null) {
            System.out.println("Producto encontrado:");
            encontrado.mostrarInfo();
        }
    }
}