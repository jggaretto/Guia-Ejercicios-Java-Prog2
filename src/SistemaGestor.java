/**
 * La clase SistemaGestor es como el núcleo de configuración del sistema.
 * * @author TuNombre
 * @version 1.0
 */
public class SistemaGestor {

    // Ejercicio 1.2: Constante de clase
    // 'static' hace que pertenezca a la clase (no se duplica por cada objeto).
    // 'final' impide que el valor cambie tras su inicialización.
    public static final int MAX_CONEXIONES = 10;

    /*
    Bloque de configuración:
     */
    public void inicializar() {
        int pasoActual = 1; 
        System.out.println("Iniciando sistema en el paso: " + pasoActual);
    }

    public void mostrarLimite() {
        System.out.println("El límite de conexiones es: " + MAX_CONEXIONES);
        // Explicación:
        // MAX_CONEXIONES no puede ser reasignado (ej. MAX_CONEXIONES = 20 daría error de compilación).
        // Al ser static, accedemos a él como SistemaGestor.MAX_CONEXIONES sin instanciar la clase.
    }
}