package config;

public class testconexion {
    public static void main(String[] args) {
        conexcion cn = new conexcion();
        if (cn.getConexion() != null) {
            System.out.println("Conexión exitosa a la base de datos!");
        } else {
            System.out.println("Error en la conexión.");
        }
    }
}