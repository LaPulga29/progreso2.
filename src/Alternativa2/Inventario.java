package Alternativa2;
import java.util.ArrayList;   // Importa ArrayList para usar listas
import java.util.List;        // Importa List para declarar listas
import java.util.Scanner;     // Importa Scanner para leer entrada del usuario

public class Inventario {
    private List<Producto> productos;  // Lista para almacenar todos los productos
    private Scanner scanner;           // Objeto para leer entrada del teclado

    // Constructor - inicializa el inventario
    public Inventario() {
        productos = new ArrayList<Producto>();  // Crea una lista vacía de productos
        scanner = new Scanner(System.in);       // Crea el scanner para leer entrada
    }

    // Metodo para agregar un producto a la lista
    public void agregarProducto(Producto producto) {
        productos.add(producto);  // Agrega el producto a la lista
        System.out.println("Producto agregado exitosamente:");  // Mensaje de confirmación
        System.out.println("Código: " + producto.getCodigo());   // Muestra código
        System.out.println("Nombre: " + producto.getNombre());   // Muestra nombre
        System.out.println("Precio: $" + producto.getPrecio());  // Muestra precio
    }

    // Metodo principal que muestra el menú y controla el flujo del programa
    public void mostrarMenuPrincipal() {
        boolean continuar = true;  // Variable para controlar el bucle del menú

        while (continuar) {  // Bucle que se repite hasta que el usuario elija salir
            // Muestra las opciones del menú
            System.out.println("\n=== SISTEMA DE GESTIÓN DE INVENTARIO ===");
            System.out.println("1. Agregar nuevo producto");
            System.out.println("2. Buscar producto");
            System.out.println("3. Actualizar stock");
            System.out.println("4. Vender producto");
            System.out.println("5. Ver productos que necesitan reponer");
            System.out.println("6. Mostrar todos los productos");
            System.out.println("7. Salir");
            System.out.print("Seleccione una opción: ");

            String opcion = scanner.nextLine();  // Lee la opción que elige el usuario

            // Switch para ejecutar la opción seleccionada
            switch (opcion) {
                case "1":
                    agregarProductoDesdeConsola();
                    break;
                case "2":
                    // VALIDADOR: Solo permite buscar si hay productos
                    if (productos.isEmpty()) {
                        System.out.println("Error: No hay productos registrados");
                    } else {
                        buscarProducto();
                    }
                    break;
                case "3":
                    // VALIDADOR: Solo permite actualizar stock si hay productos
                    if (productos.isEmpty()) {
                        System.out.println("Error: No hay productos registrados");
                    } else {
                        actualizarStock();
                    }
                    break;
                case "4":
                    // VALIDADOR: Solo permite vender si hay productos
                    if (productos.isEmpty()) {
                        System.out.println("Error: No hay productos registrados");
                    } else {
                        venderProducto();
                    }
                    break;
                case "5":
                    // VALIDADOR: Solo permite ver reposición si hay productos
                    if (productos.isEmpty()) {
                        System.out.println("Error: No hay productos registrados");
                    } else {
                        mostrarProductosReponer();
                    }
                    break;
                case "6":
                    // VALIDADOR: Solo permite mostrar si hay productos
                    if (productos.isEmpty()) {
                        System.out.println("Error: No hay productos registrados");
                    } else {
                        mostrarTodosProductos();
                    }
                    break;
                case "7":
                    continuar = false;
                    System.out.println("¡Hasta pronto!");
                    break;
                default:
                    System.out.println("Opción inválida");
            }
        }
    }

    // Metodo para agregar un nuevo producto pidiendo datos por consola
    public void agregarProductoDesdeConsola() {
        System.out.println("\n--- AGREGAR NUEVO PRODUCTO ---");
        System.out.print("Ingrese el código del producto: ");
        String codigo = scanner.nextLine();  // Lee el código del producto

        System.out.print("Ingrese el nombre del producto: ");
        String nombre = scanner.nextLine();  // Lee el nombre del producto

        System.out.print("Ingrese el precio del producto: ");
        String precioStr = scanner.nextLine();  // Lee el precio como texto

        System.out.print("Ingrese el stock mínimo: ");
        String stockMinStr = scanner.nextLine();  // Lee el stock mínimo como texto

        try {
            // Convierte los textos a números -  Estas líneas pueden fallar si el usuario ingresa letras en lugar de números
            double precio = Double.parseDouble(precioStr);      // Convierte texto a double
            int stockMinimo = Integer.parseInt(stockMinStr);    // Convierte texto a int
            // Crea el nuevo producto con los datos ingresados - Si llegamos aquí, la conversión fue exitosa
            Producto nuevoProducto = new Producto(codigo, nombre, precio, stockMinimo);
            agregarProducto(nuevoProducto);  // Agrega el producto al inventario
        } catch (NumberFormatException e) {
            // Si hay error en la conversión de números, muestra mensaje - Esta parte solo se ejecuta SI HUBO UN ERROR en las conversiones
            System.out.println("Error: Ingrese valores numéricos válidos");
        }
    }
    // Metodo para buscar un producto por su código
    public void buscarProducto() {
        System.out.println("\n--- BUSCAR PRODUCTO ---");
        System.out.print("Ingrese el código del producto a buscar: ");
        String codigo = scanner.nextLine();  // Lee el código a buscar
        Producto producto = buscarProductoPorCodigo(codigo);  // Busca el producto
        if (producto != null) {  // Si encontró el producto
            System.out.println("=== PRODUCTO ENCONTRADO ===");
            producto.mostrarInfo();  // Muestra la información del producto
            System.out.println("Necesita reponer: " + (producto.necesitaReponer() ? "SÍ" : "NO"));  // Muestra si necesita reponer
        } else {
            System.out.println("Producto no encontrado");  // Mensaje si no existe
        }
    }

    // Metodo para actualizar el stock de un producto
    private void actualizarStock() {
        System.out.println("\n--- ACTUALIZAR STOCK ---");
        System.out.print("Ingrese el código del producto: ");
        String codigo = scanner.nextLine();  // Lee el código del producto

        Producto producto = buscarProductoPorCodigo(codigo);  // Busca el producto
        if (producto != null) {  // Si encontró el producto
            System.out.println("Producto: " + producto.getNombre());  // Muestra el nombre
            System.out.println("Stock actual: " + producto.getCantidad());  // Muestra stock actual
            System.out.print("Ingrese la cantidad a agregar: ");

            String cantidadStr = scanner.nextLine();  // Lee la cantidad a agregar
            try {
                int cantidad = Integer.parseInt(cantidadStr);  // Convierte texto a número
                producto.agregarStock(cantidad);  // Llama al metodo para agregar stock
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un número válido");  // Mensaje de error
            }
        } else {
            System.out.println("Producto no encontrado");  // Mensaje si no existe
        }
    }

    // Metodo para vender un producto (reducir stock)
    public void venderProducto() {
        System.out.println("\n--- VENDER PRODUCTO ---");
        System.out.print("Ingrese el código del producto a vender: ");
        String codigo = scanner.nextLine();  // Lee el código del producto

        Producto producto = buscarProductoPorCodigo(codigo);  // Busca el producto
        if (producto != null) {  // Si encontró el producto
            System.out.println("Producto: " + producto.getNombre());  // Muestra nombre
            System.out.println("Precio: $" + producto.getPrecio());   // Muestra precio
            System.out.println("Stock disponible: " + producto.getCantidad());  // Muestra stock
            System.out.print("Ingrese la cantidad a vender: ");

            String cantidadStr = scanner.nextLine();  // Lee la cantidad a vender
            try {
                int cantidad = Integer.parseInt(cantidadStr);  // Convierte texto a número
                producto.venderProducto(cantidad);  // Llama al metodo para vender
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un número válido");  // Mensaje de error
            }
        } else {
            System.out.println("Producto no encontrado");  // Mensaje si no existe
        }
    }

    // Metodo para mostrar los productos que necesitan reponerse
    public void mostrarProductosReponer() {
        System.out.println("\n--- PRODUCTOS QUE NECESITAN REPONER ---");
        List<Producto> paraReponer = new ArrayList<Producto>();  // Crea lista temporal
        for (int i = 0; i < productos.size(); i++) {  // Recorre todos los productos
            Producto producto = productos.get(i);  // Obtiene cada producto
            if (producto.necesitaReponer()) {  // Si necesita reponer
                paraReponer.add(producto);  // Lo agrega a la lista temporal
            }
        }

        if (paraReponer.isEmpty()) {  // Si la lista está vacía
            System.out.println("No hay productos que necesiten reponer");  // Mensaje
        } else {
            for (int i = 0; i < paraReponer.size(); i++) {  // Recorre la lista temporal
                Producto producto = paraReponer.get(i);  // Obtiene cada producto
                producto.mostrarInfo();  // Muestra su información
            }
        }
    }

    // Metodo para mostrar todos los productos del inventario
    public void mostrarTodosProductos() {
        System.out.println("\n--- TODOS LOS PRODUCTOS ---");
        if (productos.isEmpty()) {  // Si no hay productos
            System.out.println("No hay productos registrados");  // Mensaje
        } else {
            for (int i = 0; i < productos.size(); i++) {  // Recorre todos los productos
                Producto producto = productos.get(i);  // Obtiene cada producto
                producto.mostrarInfo();  // Muestra su información
            }
        }
    }

    // Metodo para buscar producto por código (usado internamente)
    public Producto buscarProductoPorCodigo(String codigo) {
        for (int i = 0; i < productos.size(); i++) {  // Recorre todos los productos
            Producto producto = productos.get(i);  // Obtiene cada producto
            if (producto.getCodigo().equals(codigo)) {  // Compara códigos
                return producto;  // Retorna el producto si lo encuentra
            }
        }
        return null;  // Retorna null si no lo encuentra
    }
}
