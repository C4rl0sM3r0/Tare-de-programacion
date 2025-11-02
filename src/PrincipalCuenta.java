// Clase principal para probar la clase CuentaBancaria
// Autor: Carlos Mero

public class PrincipalCuenta {
    public static void main(String[] args) {

        System.out.println("===== PRUEBA DE LA CLASE CUENTABANCARIA =====");

        // Crear dos cuentas bancarias
        CuentaBancaria cuenta1 = new CuentaBancaria("001", 500.0, "Carlos Mero");
        CuentaBancaria cuenta2 = new CuentaBancaria("002", 1000.0, "Kimberly Romero");

        // Mostrar datos iniciales
        cuenta1.mostrarDatos();
        cuenta2.mostrarDatos();

        // Realizar operaciones con cuenta1
        cuenta1.depositar(200);
        cuenta1.retirar(100);
        System.out.println("Saldo final de cuenta1: $" + cuenta1.getSaldo());
        System.out.println();

        // Realizar operaciones con cuenta2
        cuenta2.retirar(1200); // no debe permitir el retiro
        cuenta2.depositar(300);
        System.out.println("Saldo final de cuenta2: $" + cuenta2.getSaldo());

        System.out.println("==============================================");
    }
}
