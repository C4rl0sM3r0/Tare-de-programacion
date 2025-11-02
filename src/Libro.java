// Clase: Libro
// Autor: Carlos Mero
// Objetivo: Aplicar encapsulación, constructores y métodos públicos/privados.

public class Libro {

    // ====== Atributos privados ======
    private String titulo;
    private String autor;
    private double precio;
    private int stock;

    // ====== Constructor ======
    public Libro(String titulo, String autor, double precio, int stock) {
        this.titulo = titulo;
        this.autor = autor;
        this.precio = precio;
        this.stock = stock;
    }

    // ====== Métodos get de solo lectura ======
    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    // ====== Setter ======
    // Permite cambiar el precio solo si es positivo
    public void setPrecio(double precio) {
        if (precio > 0) {
            this.precio = precio;
            System.out.println("El nuevo precio del libro \"" + titulo + "\" es $" + precio);
        } else {
            System.out.println("Error: el precio debe ser positivo.");
        }
    }

    // ====== Método para vender ======
    // Reduce el stock si hay suficientes unidades
    public void vender(int cantidad) {
        if (cantidad > 0 && cantidad <= stock) {
            stock -= cantidad;
            System.out.println("Venta realizada de " + cantidad + " ejemplar(es) de \"" + titulo + "\"");
        } else {
            System.out.println("Error: no hay suficiente stock para la venta.");
        }
    }

    // ====== Método para mostrar información ======
    public void mostrarInformacion() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Precio: $" + precio);
        System.out.println("Stock disponible: " + stock);
        System.out.println("----------------------------");
    }
}
