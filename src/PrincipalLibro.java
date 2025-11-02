// Clase principal para probar la clase Libro
// Autor: Carlos Mero

public class PrincipalLibro {
    public static void main(String[] args) {

        System.out.println("===== PRUEBA DE LA CLASE LIBRO =====");

        // Crear varios libros
        Libro libro1 = new Libro("Programación en Java", "James Gosling", 30.5, 10);
        Libro libro2 = new Libro("POO en Práctica", "Carlos Mero", 25.0, 5);
        Libro libro3 = new Libro("Aprendiendo GitHub", "Kimberly Romero", 20.0, 8);

        // Mostrar información inicial
        libro1.mostrarInformacion();
        libro2.mostrarInformacion();
        libro3.mostrarInformacion();

        // Actualizar precios
        libro1.setPrecio(35.0);
        libro2.setPrecio(-10.0); // no debe permitirlo

        // Realizar ventas
        libro1.vender(3);
        libro2.vender(6); // no hay suficiente stock
        libro3.vender(2);

        // Mostrar información final
        System.out.println("\n===== ESTADO FINAL DE LOS LIBROS =====");
        libro1.mostrarInformacion();
        libro2.mostrarInformacion();
        libro3.mostrarInformacion();

        System.out.println("=======================================");
    }
}
