package ejeFactura;

public class Factura {
    private int numFactura;
    private String producto;
    private  int cantidad;
    private double precio;

    private static int numFacturas;
    private final static double IVA = 0.15;

    public Factura(){
        numFactura = ++numFacturas;
    }

    public Factura(String producto, int cantidad, double precio){
        numFacturas++;
        this.numFactura = numFacturas;
        this.producto = producto;
        setCantidad(cantidad);
        setPrecio(precio);
    }

    //METODOS SETS
    public void  setProducto(String producto){
        this.producto = producto;

    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setNumFactura(int numFactura) {
        this.numFactura = numFactura;
    }

    public static void setNumFacturas(int numFacturas) {
        Factura.numFacturas = numFacturas;
    }



    //METODOS GETS
    public String getProducto(){
        return producto;
    }

    public int getCantidad(){
        return  cantidad;

    }

    public double getPrecio(){
        return precio;
    }

    public static  int getNumFacturas(){
        return numFacturas;
    }

    public static double getIva(){

        return  IVA;
    }

    public double calcularValorPago(){
        return (cantidad * precio)*(1+IVA);
    }

    public void mostrarDatos(){
        System.out.println("Factura: "+numFactura+"\nProducto: "+producto+"\nCantidad: "+cantidad+"\nPrecio: "+precio);
    }







}









