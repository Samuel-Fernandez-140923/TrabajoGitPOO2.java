package proyectoupn;

import java.util.ArrayList;

public class TrabajoGitPOO2 {
    // 3. COLECCIONES: Usamos un ArrayList para almacenar dinámicamente los clientes
    private static ArrayList<Cliente> listaClientes = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("--- SISTEMA DE GESTIÓN DE CLIENTES (SEMANA 5) ---\n");

        // 2. MANEJO DE ERRORES: Estructura Try-Catch para atrapar excepciones en vivo
        try {
            System.out.println("[Procesando registros de prueba...]");
            
            // Probamos la Sobrecarga 1 (Registro Básico sin correo electrónico)
            registrarCliente(1409, "Samuel Fernandez"); 
            
            // Probamos la Sobrecarga 2 (Registro Completo incluyendo correo electrónico)
            registrarCliente(2026, "Jimena Cardenas", "jimena@upn.pe"); 
            
            // Forzamos un error para validar el Try-Catch (Dejando el email vacío)
            System.out.println("\n[Intentando registro inválido para validar el Try-Catch...]");
            registrarCliente(3030, "Carlos Lopez", ""); 

        } catch (IllegalArgumentException e) {
            // Aquí se interceptará el error si el correo no cumple los requisitos
            System.out.println("\n>>> EXCEPCIÓN DETECTADA Y CONTROLADA: " + e.getMessage());
        }

        // MOSTRAR COLECCIÓN: Imprimimos los datos guardados en el ArrayList
        System.out.println("\n--- REPORTE FINAL DE CLIENTES EN MEMORIA ---");
        for (Cliente c : listaClientes) {
            System.out.println(c);
        }
    }

    // 1. SOBRECARGA DE MÉTODOS - Opción 1: Recibe solo ID y Nombre (Asigna correo por defecto)
    public static void registrarCliente(int id, String nombre) {
        String correoAutomatico = nombre.toLowerCase().replace(" ", "") + "@upn.pe";
        Cliente nuevoCliente = new Cliente(id, nombre, correoAutomatico);
        listaClientes.add(nuevoCliente); // Guarda en la colección
        System.out.println("✔ Cliente guardado (Método Básico): " + nombre);
    }

    // 1. SOBRECARGA DE MÉTODOS - Opción 2: Recibe ID, Nombre y Correo (Valida campos)
    public static void registrarCliente(int id, String nombre, String email) {
        if (email == null || email.trim().isEmpty()) {
            // Dispara el error que será atrapado por el Try-Catch superior
            throw new IllegalArgumentException("El correo electrónico obligatorio no puede estar vacío.");
        }
        Cliente nuevoCliente = new Cliente(id, nombre, email);
        listaClientes.add(nuevoCliente); // Guarda en la colección
        System.out.println("✔ Cliente guardado (Método Completo): " + nombre);
    }
}