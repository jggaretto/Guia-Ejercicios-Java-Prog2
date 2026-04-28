public class Usuario {
    private String nombre;
    private int edad;
    private String correo;
    private int telefono;

    //SOBRECARGA DE CONSTRUCTORES
    
    // 1. Constructor por defecto
    public Usuario() {
        this.nombre = "Anónimo";
    }

    // 2. Solo nombre
    public Usuario(String nombre) {
        this.nombre = nombre;
    }

    // 3. Nombre y edad
    public Usuario(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    //SOBRECARGA DE MÉTODOS

    public void actualizarPerfil(String correo) {
        this.correo = correo;
        System.out.println("Correo actualizado a: " + correo);
    }

    public void actualizarPerfil(String correo, int telefono) {
        this.correo = correo;
        this.telefono = telefono;
        System.out.println("Correo y teléfono actualizados.");
    }
}