public class Reporte {

    // Método sin retorno (Procedimiento)
    public void generarEncabezado() {
        System.out.println("=== REPORTE DE SISTEMA v2.0 ===");
    }

    // Método con retorno (Función)
    public String obtenerCuerpo() {
        return "Este es el contenido detallado del reporte solicitado.";
    }

    // Ejercicio 2.3: Argumentos variables (Var-args)
    public void imprimirSecciones(String... secciones) {
        if (secciones.length == 0) {
            System.out.println("El reporte no tiene secciones adicionales.");
            return;
        }
        
        System.out.println("Secciones incluidas:");
        for (String seccion : secciones) {
            System.out.println("- " + seccion);
        }
    }
}
