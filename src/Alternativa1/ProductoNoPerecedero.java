package Alternativa1;

public class ProductoNoPerecedero extends Producto {
    private String seccionAlmacen;

    public ProductoNoPerecedero(String codigo, String nombre, double precio,
                                int stockMinimo, String seccionAlmacen) {
        super(codigo, nombre, precio, stockMinimo);  // Llama al constructor del padre
        this.seccionAlmacen = seccionAlmacen;
    }

    public String getSeccionAlmacen() { return seccionAlmacen; }
    public void setSeccionAlmacen(String seccion) { this.seccionAlmacen = seccion; }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();  // Muestra info del padre
        System.out.println("Sección almacén: " + seccionAlmacen);
    }
}