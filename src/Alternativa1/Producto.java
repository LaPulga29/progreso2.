package Alternativa1;

public class Producto {
    private String codigo;
    private String nombre;
    private double precio;
    private int cantidad;
    private int stockMinimo;

    public Producto(String codigo, String nombre, double precio, int stockMinimo) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.stockMinimo = stockMinimo;
        this.cantidad = 0;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getCantidad() { return cantidad; }
    public int getStockMinimo() { return stockMinimo; }

    public void setPrecio(double precio) { this.precio = precio; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    public void agregarStock(int cantidadAgregar) {
        this.cantidad = this.cantidad + cantidadAgregar;
    }

    public void venderProducto(int cantidadVender) {
        if (cantidadVender <= this.cantidad) {
            this.cantidad = this.cantidad - cantidadVender;
        }
    }

    public boolean necesitaReponer() {
        return cantidad <= stockMinimo;
    }

    public void mostrarInfo() {
        System.out.println("Código: " + codigo + " | " + nombre +
                " | Precio: $" + precio + " | Stock: " + cantidad);
    }
}