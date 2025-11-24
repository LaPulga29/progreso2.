package Alternativa1;

public class ProductoPerecedero extends Producto {
    private String fechaVencimiento;

    public ProductoPerecedero(String codigo, String nombre, double precio,
                              int stockMinimo, String fechaVencimiento) {
        super(codigo, nombre, precio, stockMinimo);  // Llama al constructor del padre
        this.fechaVencimiento = fechaVencimiento;
    }

    public String getFechaVencimiento() { return fechaVencimiento; }
    public void setFechaVencimiento(String fecha) { this.fechaVencimiento = fecha; }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();  // Muestra info del padre
        System.out.println("Fecha vencimiento: " + fechaVencimiento);
    }
}
