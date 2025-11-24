package Alternativa2;
public class Producto {
    // Atributos privados para encapsulamiento
    private String codigo;      // Almacena el código único del producto
    private String nombre;      // Almacena el nombre del producto
    private double precio;      // Almacena el precio del producto
    private int cantidad;       // Almacena la cantidad actual en stock
    private int stockMinimo;    // Almacena el stock mínimo requerido
    private String fechaUltimoReabastecimiento;  // Almacena la fecha del último reabastecimiento
    private String fechaProximoReabastecimiento; // Almacena la fecha del próximo reabastecimiento planeado
    private int tiempoEntrega;  // Almacena los días de espera para recibir el producto
    private int anaquelesOcupados; // Almacena cuántos anaqueles ocupa este producto
    // Constructor - se ejecuta al crear un nuevo objeto Producto
    public Producto(String codigo, String nombre, double precio, int stockMinimo,
                    int tiempoEntrega, int anaquelesOcupados) {
        this.codigo = codigo;           // Asigna el código recibido al atributo
        this.nombre = nombre;           // Asigna el nombre recibido al atributo
        this.precio = precio;           // Asigna el precio recibido al atributo
        this.stockMinimo = stockMinimo; // Asigna el stock mínimo recibido al atributo
        this.tiempoEntrega = tiempoEntrega; // Asigna el tiempo de entrega recibido al atributo
        this.anaquelesOcupados = anaquelesOcupados; // Asigna los anaqueles ocupados recibidos al atributo
        this.cantidad = 0;              // Inicializa la cantidad en 0
        this.fechaUltimoReabastecimiento = null; // Inicializa sin fecha de último reabastecimiento
        this.fechaProximoReabastecimiento = null; // Inicializa sin fecha de próximo reabastecimiento
    }
    // Métodos GET - permiten acceder a los atributos privados desde otras clases
    public String getCodigo() { return codigo; }           // Devuelve el código
    public String getNombre() { return nombre; }           // Devuelve el nombre
    public double getPrecio() { return precio; }           // Devuelve el precio
    public int getCantidad() { return cantidad; }          // Devuelve la cantidad
    public int getStockMinimo() { return stockMinimo; }    // Devuelve el stock mínimo
    public String getFechaUltimoReabastecimiento() { return fechaUltimoReabastecimiento; } // Devuelve fecha último reabastecimiento
    public String getFechaProximoReabastecimiento() { return fechaProximoReabastecimiento; } // Devuelve fecha próximo reabastecimiento
    public int getTiempoEntrega() { return tiempoEntrega; } // Devuelve el tiempo de entrega en días
    public int getAnaquelesOcupados() { return anaquelesOcupados; } // Devuelve los anaqueles ocupados
    // Métodos SET - permiten modificar los atributos privados
    public void setPrecio(double precio) { this.precio = precio; }       // Cambia el precio
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }  // Cambia la cantidad
    public void setFechaProximoReabastecimiento(String fecha) {
        this.fechaProximoReabastecimiento = fecha;  // Establece la fecha del próximo reabastecimiento
    }
    // Metodo para agregar stock al producto
    public void agregarStock(int cantidadAgregar) {
        this.cantidad = this.cantidad + cantidadAgregar;  // Suma la cantidad nueva al stock actual
        this.fechaUltimoReabastecimiento = obtenerFechaActual(); // Registra la fecha actual como último reabastecimiento
        System.out.println("Stock actualizado: " + cantidadAgregar + " unidades agregadas");  // Muestra mensaje
        System.out.println("Stock total: " + this.cantidad);  // Muestra el nuevo total
    }
    // Metodo para vender producto (reducir stock)
    public void venderProducto(int cantidadVender) {
        if (cantidadVender <= this.cantidad) {  // Verifica si hay suficiente stock
            this.cantidad = this.cantidad - cantidadVender;  // Resta la cantidad vendida
            System.out.println("Venta realizada: " + cantidadVender + " unidades vendidas");  // Mensaje de éxito
            System.out.println("Stock restante: " + this.cantidad);  // Muestra stock restante
        } else {
            System.out.println("Error: Stock insuficiente");  // Mensaje de error
            System.out.println("Stock disponible: " + this.cantidad);  // Muestra stock disponible
        }
    }
    // Metodo que verifica si el producto necesita reponerse
    public boolean necesitaReponer() {
        return cantidad <= stockMinimo;  // True si cantidad es menor o igual al mínimo
    }
    // Metodo que verifica si necesita reponer considerando tiempo de entrega
    public boolean necesitaReponerUrgente() {
        // Considera el tiempo de entrega para alertas más proactivas
        return cantidad <= (stockMinimo + tiempoEntrega);  // Ejemplo simplificado de cálculo
    }
    // Metodo para mostrar la información del producto
    public void mostrarInfo() {
        System.out.println("Codigo: " + codigo + " | Nombre: " + nombre +
                " | Precio: $" + precio + " | Stock: " + cantidad +
                " | Minimo: " + stockMinimo + " | Anaqueles: " + anaquelesOcupados +
                " | Tiempo entrega: " + tiempoEntrega + " dias");

        if (fechaUltimoReabastecimiento != null) {
            System.out.println("Ultimo reabastecimiento: " + fechaUltimoReabastecimiento);
        }
        if (fechaProximoReabastecimiento != null) {
            System.out.println("Proximo reabastecimiento: " + fechaProximoReabastecimiento);
        }
    }
    // Metodo auxiliar para obtener la fecha actual en formato simple
    private String obtenerFechaActual() {
        return "2025-11-01";
    }
}