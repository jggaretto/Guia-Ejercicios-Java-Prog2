public class App {
    public static void main(String[] args) {
        // Una prueba de var-args
        Reporte rep = new Reporte();
        rep.imprimirSecciones("Entrada", "Proceso", "Salida");
        rep.imprimirSecciones(); // Caso vacío

        // Una prueba de sobrecarga
        Usuario u1 = new Usuario("Juan", 22);
        u1.actualizarPerfil("jggaretto@gmail.com");
        u1.actualizarPerfil("jggaretto@gmail.com", 12345678);
        
        // Una prueba de encapsulación
        CuentaBancaria cuenta = new CuentaBancaria("JCG-123", 1000);
        cuenta.depositar(-50); // Tendría mostrar error de validación
    }
}

