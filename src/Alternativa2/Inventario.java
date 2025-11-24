package Alternativa2;
import java.util.ArrayList;   // Importa ArrayList para usar listas
import java.util.List;        // Importa List para declarar listas
import java.util.Scanner;     // Importa Scanner para leer entrada del usuario

public class Inventario {
    private List<Producto> productos;  // Lista para almacenar todos los productos
    private Scanner scanner;           // Objeto para leer entrada del teclado
    private double presupuestoMaximo;  // Restricción: presupuesto máximo disponible para inventario
    private int totalAnaqueles;        // Total de anaqueles disponibles en el almacén
    private double presupuestoUtilizado; // Control del presupuesto actualmente utilizado
    private int anaquelesUtilizados;   // Control de anaqueles actualmente utilizados

    // Constructor - inicializa el inventario
    public Inventario() {
        productos = new ArrayList<Producto>();  // Crea una lista vacía de productos
        scanner = new Scanner(System.in);       // Crea el scanner para leer entrada
        this.presupuestoMaximo = 10000.0; // Establece presupuesto máximo por defecto
        this.totalAnaqueles = 1000;       // Establece 1000 anaqueles disponibles por defecto
        this.presupuestoUtilizado = 0.0;   // Inicializa presupuesto utilizado en 0
        this.anaquelesUtilizados = 0;      // Inicializa anaqueles utilizados en 0
    }
    // Getters para las restricciones
    public double getPresupuestoMaximo() { return presupuestoMaximo; } // Devuelve el presupuesto máximo
    public int getTotalAnaqueles() { return totalAnaqueles; } // Devuelve el total de anaqueles disponibles
    public double getPresupuestoUtilizado() { return presupuestoUtilizado; } // Devuelve el presupuesto utilizado
    public int getAnaquelesUtilizados() { return anaquelesUtilizados; } // Devuelve los anaqueles utilizados
    // Setters para modificar las restricciones
    public void setPresupuestoMaximo(double presupuesto) {
        this.presupuestoMaximo = presupuesto;  // Establece nuevo presupuesto máximo
    }
    public void setTotalAnaqueles(int anaqueles) {
        this.totalAnaqueles = anaqueles;  // Establece nuevo total de anaqueles
    }
    // Metodo para agregar un producto a la lista con validación de restricciones
    public void agregarProducto(Producto producto) {
        // Validar restricción de anaqueles - el producto ocupa X anaqueles fijos
        int nuevosAnaquelesUtilizados = anaquelesUtilizados + producto.getAnaquelesOcupados();
        if (nuevosAnaquelesUtilizados > totalAnaqueles) {  // Verifica si excede los anaqueles disponibles
            System.out.println("Error: No hay suficientes anaqueles disponibles");
            System.out.println("Anaqueles disponibles: " + (totalAnaqueles - anaquelesUtilizados));
            return;  // Sale del metodo sin agregar el producto
        }
        productos.add(producto);  // Agrega el producto a la lista
        anaquelesUtilizados = nuevosAnaquelesUtilizados;  // Actualiza los anaqueles utilizados
        System.out.println("Producto agregado exitosamente:");  // Mensaje de confirmación
        System.out.println("Codigo: " + producto.getCodigo());   // Muestra código
        System.out.println("Nombre: " + producto.getNombre());   // Muestra nombre
        System.out.println("Precio: $" + producto.getPrecio());  // Muestra precio
        System.out.println("Cantidad inicial: " + producto.getCantidad() + " unidades"); // Muestra cantidad inicial
        System.out.println("Anaqueles ocupados: " + producto.getAnaquelesOcupados() + " anaqueles"); // Muestra anaqueles ocupados
        System.out.println("Presupuesto utilizado actual: $" + presupuestoUtilizado + "/$" + presupuestoMaximo); // Muestra estado actual
    }
    // Metodo principal que muestra el menú y controla el flujo del programa
    public void mostrarMenuPrincipal() {
        boolean continuar = true;  // Variable para controlar el bucle del menú
        while (continuar) {  // Bucle que se repite hasta que el usuario elija salir
            // Muestra las opciones del menú con información de restricciones
            System.out.println("\n=== SISTEMA DE GESTION DE INVENTARIO ===");
            System.out.println("Presupuesto: $" + presupuestoUtilizado + "/$" + presupuestoMaximo);
            System.out.println("Anaqueles usados: " + anaquelesUtilizados + "/" + totalAnaqueles + " anaqueles");
            System.out.println("1. Agregar nuevo producto");
            System.out.println("2. Buscar producto");
            System.out.println("3. Actualizar stock");
            System.out.println("4. Vender producto");
            System.out.println("5. Ver productos que necesitan reponer");
            System.out.println("6. Mostrar todos los productos");
            System.out.println("7. Configurar restricciones");
            System.out.println("8. Programar reabastecimiento");
            System.out.println("9. Salir");
            System.out.print("Seleccione una opcion: ");
            String opcion = scanner.nextLine();  // Lee la opción que elige el usuario
            // Switch para ejecutar la opción seleccionada
            switch (opcion) {
                case "1":
                    agregarProductoDesdeConsola();  // Llama al metodo para agregar producto
                    break;
                case "2":
                    // VALIDADOR: Solo permite buscar si hay productos
                    if (productos.isEmpty()) {
                        System.out.println("Error: No hay productos registrados");
                    } else {
                        buscarProducto();  // Llama al metodo para buscar producto
                    }
                    break;
                case "3":
                    // VALIDADOR: Solo permite actualizar stock si hay productos
                    if (productos.isEmpty()) {
                        System.out.println("Error: No hay productos registrados");
                    } else {
                        actualizarStock();  // Llama al metodo para actualizar stock
                    }
                    break;
                case "4":
                    // VALIDADOR: Solo permite vender si hay productos
                    if (productos.isEmpty()) {
                        System.out.println("Error: No hay productos registrados");
                    } else {
                        venderProducto();  // Llama al metodo para vender producto
                    }
                    break;
                case "5":
                    // VALIDADOR: Solo permite ver reposición si hay productos
                    if (productos.isEmpty()) {
                        System.out.println("Error: No hay productos registrados");
                    } else {
                        mostrarProductosReponer();  // Llama al metodo para mostrar productos a reponer
                    }
                    break;
                case "6":
                    // VALIDADOR: Solo permite mostrar si hay productos
                    if (productos.isEmpty()) {
                        System.out.println("Error: No hay productos registrados");
                    } else {
                        mostrarTodosProductos();  // Llama al metodo para mostrar todos los productos
                    }
                    break;
                case "7":
                    configurarRestricciones();  // Llama al metodo para configurar restricciones
                    break;
                case "8":
                    // VALIDADOR: Solo permite programar reabastecimiento si hay productos
                    if (productos.isEmpty()) {
                        System.out.println("Error: No hay productos registrados");
                    } else {
                        programarReabastecimiento();  // Llama al metodo para programar reabastecimiento
                    }
                    break;
                case "9":
                    continuar = false;  // Cambia la variable para salir del bucle
                    System.out.println("¡Hasta pronto!");  // Mensaje de despedida
                    break;
                default:
                    System.out.println("Opcion invalida");  // Mensaje para opción no válida
            }
        }
    }
    // Metodo para configurar restricciones del sistema con validación
    public void configurarRestricciones() {
        System.out.println("\n--- CONFIGURAR RESTRICCIONES ---");
        // Configuración del presupuesto máximo
        System.out.print("Presupuesto maximo actual: $" + presupuestoMaximo);
        System.out.print("\nNuevo presupuesto maximo: $");
        try {
            double nuevoPresupuesto = Double.parseDouble(scanner.nextLine());  // Lee el nuevo presupuesto
            if (nuevoPresupuesto > 0) {  // Valida que el presupuesto sea positivo
                if (nuevoPresupuesto < presupuestoUtilizado) {
                    System.out.println("Error: No se puede establecer un presupuesto menor al utilizado actualmente");
                    System.out.println("Presupuesto utilizado actualmente: $" + presupuestoUtilizado);
                    System.out.println("Nuevo presupuesto propuesto: $" + nuevoPresupuesto);
                    System.out.println("Diferencia: $" + (presupuestoUtilizado - nuevoPresupuesto));
                    System.out.println("Debe liberar presupuesto o establecer un valor mayor o igual a: $" + presupuestoUtilizado);
                    return;  // Sale del metodo sin cambiar el presupuesto
                }
                presupuestoMaximo = nuevoPresupuesto;  // Actualiza el presupuesto máximo
                System.out.println("Presupuesto actualizado: $" + presupuestoMaximo);
                System.out.println("Presupuesto utilizado: $" + presupuestoUtilizado + "/$" + presupuestoMaximo);
            } else {
                System.out.println("Error: El presupuesto debe ser mayor a 0");
            }
        } catch (NumberFormatException e) {
            // Si hay error en la conversión de números, muestra mensaje
            System.out.println("Error: Ingrese un valor numerico valido");
        }

        // Configuración del total de anaqueles disponibles
        System.out.print("Total de anaqueles disponibles actual: " + totalAnaqueles + " anaqueles");
        System.out.print("\nNuevo total de anaqueles disponibles: ");
        try {
            int nuevosAnaqueles = Integer.parseInt(scanner.nextLine());  // Lee el nuevo total de anaqueles
            if (nuevosAnaqueles > 0) {  // Valida que los anaqueles sean positivos
                if (nuevosAnaqueles < anaquelesUtilizados) {
                    System.out.println("Error: No se puede establecer un numero de anaqueles menor al utilizado actualmente");
                    System.out.println("Anaqueles utilizados actualmente: " + anaquelesUtilizados);
                    System.out.println("Nuevo total de anaqueles propuesto: " + nuevosAnaqueles);
                    System.out.println("Diferencia: " + (anaquelesUtilizados - nuevosAnaqueles) + " anaqueles");
                    System.out.println("Debe liberar anaqueles o establecer un valor mayor o igual a: " + anaquelesUtilizados);
                    return;  // Sale del metodo sin cambiar los anaqueles
                }
                totalAnaqueles = nuevosAnaqueles;  // Actualiza el total de anaqueles
                System.out.println("Total de anaqueles actualizado: " + totalAnaqueles + " anaqueles");
                System.out.println("Anaqueles utilizados: " + anaquelesUtilizados + "/" + totalAnaqueles + " anaqueles");
            } else {
                System.out.println("Error: El numero de anaqueles debe ser mayor a 0");
            }
        } catch (NumberFormatException e) {
            // Si hay error en la conversión de números, muestra mensaje
            System.out.println("Error: Ingrese un valor numerico valido");
        }
    }
    // Metodo para programar reabastecimiento de productos
    public void programarReabastecimiento() {
        System.out.println("\n--- PROGRAMAR REABASTECIMIENTO ---");
        System.out.print("Ingrese el codigo del producto: ");
        String codigo = scanner.nextLine();  // Lee el código del producto
        Producto producto = buscarProductoPorCodigo(codigo);  // Busca el producto
        if (producto != null) {  // Si encontró el producto
            System.out.println("Producto: " + producto.getNombre());  // Muestra el nombre
            System.out.println("Stock actual: " + producto.getCantidad());  // Muestra stock actual
            System.out.println("Stock minimo: " + producto.getStockMinimo());  // Muestra stock mínimo
            System.out.println("Tiempo de entrega: " + producto.getTiempoEntrega() + " dias");  // Muestra tiempo de entrega
            System.out.print("Ingrese la fecha de reabastecimiento (YYYY-MM-DD): ");
            String fechaReabastecimiento = scanner.nextLine();  // Lee la fecha de reabastecimiento
            producto.setFechaProximoReabastecimiento(fechaReabastecimiento);  // Establece la fecha
            System.out.println("Reabastecimiento programado para: " + fechaReabastecimiento);
        } else {
            System.out.println("Error: Producto no encontrado");  // Mensaje si no existe
        }
    }
    // Metodo para agregar un nuevo producto pidiendo datos por consola
    public void agregarProductoDesdeConsola() {
        System.out.println("\n--- AGREGAR NUEVO PRODUCTO ---");
        System.out.print("Ingrese el codigo del producto: ");
        String codigo = scanner.nextLine();  // Lee el código del producto
        // VALIDADOR: Verifica si el código ya existe
        if (buscarProductoPorCodigo(codigo) != null) {
            System.out.println("Error: Ya existe un producto con ese codigo");
            return;  // Sale del metodo sin agregar el producto
        }
        System.out.print("Ingrese el nombre del producto: ");
        String nombre = scanner.nextLine();  // Lee el nombre del producto
        System.out.print("Ingrese el precio del producto: ");
        String precioStr = scanner.nextLine();  // Lee el precio como texto
        System.out.print("Ingrese el stock minimo: ");
        String stockMinStr = scanner.nextLine();  // Lee el stock mínimo como texto
        System.out.print("Ingrese el tiempo de entrega (dias): ");
        String tiempoStr = scanner.nextLine();  // Lee el tiempo de entrega como texto
        System.out.print("Ingrese cuantos anaqueles ocupa este producto: ");
        String anaquelesStr = scanner.nextLine();  // Lee los anaqueles ocupados como texto
        try {
            // Convierte los textos a números
            double precio = Double.parseDouble(precioStr);      // Convierte texto a double
            int stockMinimo = Integer.parseInt(stockMinStr);    // Convierte texto a int
            int tiempoEntrega = Integer.parseInt(tiempoStr);    // Convierte texto a int (tiempo entrega)
            int anaquelesOcupados = Integer.parseInt(anaquelesStr); // Convierte texto a int (anaqueles ocupados)
            // Validaciones adicionales para valores positivos
            if (precio <= 0 || stockMinimo < 0 || tiempoEntrega < 0 || anaquelesOcupados <= 0) {
                System.out.println("Error: Todos los valores deben ser positivos");
                return;  // Sale del metodo si hay valores inválidos
            }
            // Crea el nuevo producto con los datos ingresados
            Producto nuevoProducto = new Producto(codigo, nombre, precio, stockMinimo, tiempoEntrega, anaquelesOcupados);
            agregarProducto(nuevoProducto);  // Agrega el producto al inventario
        } catch (NumberFormatException e) {
            // Si hay error en la conversión de números, muestra mensaje
            System.out.println("Error: Ingrese valores numericos validos");
        }
    }
    // Metodo para buscar un producto por su código
    public void buscarProducto() {
        System.out.println("\n--- BUSCAR PRODUCTO ---");
        System.out.print("Ingrese el codigo del producto a buscar: ");
        String codigo = scanner.nextLine();  // Lee el código a buscar
        Producto producto = buscarProductoPorCodigo(codigo);  // Busca el producto
        if (producto != null) {  // Si encontró el producto
            System.out.println("=== PRODUCTO ENCONTRADO ===");
            producto.mostrarInfo();  // Muestra la información del producto
            System.out.println("Necesita reponer: " + (producto.necesitaReponer() ? "SI" : "NO"));  // Muestra si necesita reponer
            System.out.println("Necesita reponer urgente: " + (producto.necesitaReponerUrgente() ? "SI" : "NO"));  // Muestra si necesita reponer urgentemente
        } else {
            System.out.println("Producto no encontrado");  // Mensaje si no existe
        }
    }
    // Metodo para actualizar el stock de un producto
    public void actualizarStock() {
        System.out.println("\n--- ACTUALIZAR STOCK ---");
        System.out.print("Ingrese el codigo del producto: ");
        String codigo = scanner.nextLine();  // Lee el código del producto
        Producto producto = buscarProductoPorCodigo(codigo);  // Busca el producto
        if (producto != null) {  // Si encontró el producto
            System.out.println("Producto: " + producto.getNombre());  // Muestra el nombre
            System.out.println("Precio por unidad: $" + producto.getPrecio());  // Muestra precio por unidad
            System.out.println("Stock actual: " + producto.getCantidad());  // Muestra stock actual
            System.out.print("Ingrese la cantidad a agregar: ");
            String cantidadStr = scanner.nextLine();  // Lee la cantidad a agregar
            try {
                int cantidad = Integer.parseInt(cantidadStr);  // Convierte texto a número
                if (cantidad <= 0) {
                    System.out.println("Error: La cantidad debe ser mayor a 0");
                    return;
                }
                double costoAgregar = cantidad * producto.getPrecio(); // Calcula el costo total
                double nuevoPresupuesto = presupuestoUtilizado + costoAgregar; // Calcula nuevo presupuesto
                if (nuevoPresupuesto > presupuestoMaximo) {  // Verifica si excede el presupuesto
                    System.out.println("Error: Excede el presupuesto disponible");
                    System.out.println("Presupuesto disponible: $" + (presupuestoMaximo - presupuestoUtilizado));
                    System.out.println("Costo de esta compra: $" + costoAgregar);
                    System.out.println("Puede agregar maximo: " + (int)((presupuestoMaximo - presupuestoUtilizado) / producto.getPrecio()) + " unidades");
                    return;  // Sale del metodo sin agregar stock
                }
                // Si pasa todas las validaciones, agrega el stock
                producto.agregarStock(cantidad); // Llama al metodo para agregar stock al producto
                presupuestoUtilizado = nuevoPresupuesto;
                System.out.println("Stock actualizado exitosamente");
                System.out.println("Presupuesto utilizado: $" + presupuestoUtilizado + "/$" + presupuestoMaximo);
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un numero valido");  // Mensaje de error
            }
        } else {
            System.out.println("Producto no encontrado");  // Mensaje si no existe
        }
    }
    // Metodo para vender un producto (reducir stock)
    public void venderProducto() {
        System.out.println("\n--- VENDER PRODUCTO ---");
        System.out.print("Ingrese el codigo del producto a vender: ");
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
                // Verifica que haya suficiente stock antes de vender
                if (cantidad > producto.getCantidad()) {
                    System.out.println("Error: No hay suficiente stock para vender");
                    System.out.println("Stock disponible: " + producto.getCantidad());
                    return;  // Sale del metodo sin vender
                }
                // Validar que la cantidad sea positiva
                if (cantidad <= 0) {
                    System.out.println("Error: La cantidad debe ser mayor a 0");
                    return;
                }
                producto.venderProducto(cantidad); // Vende el producto (actualiza la cantidad del producto)
                // Los anaqueles se mantienen reservados para ese producto
                System.out.println("Venta realizada exitosamente"); // Muestra confirmación
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un numero valido");  // Mensaje de error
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
            System.out.println("No hay productos que necesitan reponer");  // Mensaje
        } else {
            System.out.println("Productos que necesitan reponer (" + paraReponer.size() + "):");
            for (int i = 0; i < paraReponer.size(); i++) {  // Recorre la lista temporal
                Producto producto = paraReponer.get(i);  // Obtiene cada producto
                producto.mostrarInfo();  // Muestra su información
                System.out.println("-----------------------------");  // Separador
            }
        }
    }
    // Metodo para mostrar todos los productos del inventario
    public void mostrarTodosProductos() {
        System.out.println("\n--- TODOS LOS PRODUCTOS ---");
        System.out.println("Total de productos: " + productos.size());
        if (productos.isEmpty()) {  // Si no hay productos
            System.out.println("No hay productos registrados");  // Mensaje
        } else {
            for (int i = 0; i < productos.size(); i++) {  // Recorre todos los productos
                Producto producto = productos.get(i);  // Obtiene cada producto
                producto.mostrarInfo();  // Muestra su información
                System.out.println("-----------------------------");  // Separador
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