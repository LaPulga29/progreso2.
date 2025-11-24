package Alternativa2;

public class MainAlt2 {
    // Metodo principal - punto de entrada del programa
    public static void main(String[] args) {
        Inventario sistema = new Inventario();  // Crea el objeto del sistema

        // Mensaje de bienvenida
        System.out.println("BIENVENIDO AL SISTEMA DE GESTIÓN DE INVENTARIO");
        System.out.println("Este sistema le permitirá:");
        System.out.println("• Registrar nuevos productos");
        System.out.println("• Controlar el stock");
        System.out.println("• Realizar ventas");
        System.out.println("• Gestionar reabastecimiento");

        sistema.mostrarMenuPrincipal();  // Inicia el menú principal del sistema
    }
}
