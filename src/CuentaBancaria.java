// Clase: CuentaBancaria
// Autor: Carlos Mero
// Objetivo: Aplicar encapsulación, constructores y métodos públicos/privados.

public class CuentaBancaria {

    // ====== Atributos privados ======
    private String numeroCuenta; // solo lectura una vez asignado
    private double saldo;
    private String titular;

    // ====== Constructor ======
    public CuentaBancaria(String numeroCuenta, double saldo, String titular) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
        this.titular = titular;
    }

    // ====== Método privado ======
    // Verifica que el monto sea positivo
    private boolean validarMonto(double monto) {
        return monto > 0;
    }

    // ====== Métodos públicos ======

    // Método para depositar dinero
    public void depositar(double monto) {
        if (validarMonto(monto)) {
            saldo += monto;
            System.out.println("Depósito exitoso de $" + monto);
        } else {
            System.out.println("Error: monto inválido para depósito.");
        }
    }

    // Método para retirar dinero si hay suficiente saldo
    public void retirar(double monto) {
        if (validarMonto(monto)) {
            if (saldo >= monto) {
                saldo -= monto;
                System.out.println("Retiro exitoso de $" + monto);
            } else {
                System.out.println("Error: fondos insuficientes.");
            }
        } else {
            System.out.println("Error: monto inválido para retiro.");
        }
    }

    // Método para consultar el saldo actual
    public double getSaldo() {
        return saldo;
    }

    // Método para mostrar datos de la cuenta
    public void mostrarDatos() {
        System.out.println("Titular: " + titular);
        System.out.println("Número de cuenta: " + numeroCuenta);
        System.out.println("Saldo actual: $" + saldo);
        System.out.println("---------------------------");
    }
}
