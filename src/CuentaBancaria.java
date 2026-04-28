public class CuentaBancaria {
    // Atributos privados
    private double saldo;
    private String numeroCuenta;

    public CuentaBancaria(String numeroCuenta, double saldoInicial) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldoInicial;
    }

    // Interfaz segura
    public void depositar(double monto) {
        if (monto > 0) {
            this.saldo += monto;
            System.out.println("Depósito exitoso. Nuevo saldo: " + saldo);
        } else {
            System.out.println("Error: El monto a depositar debe ser positivo.");
        }
    }

    // Getter: Devuelve el saldo
    public double getSaldo() {
        return saldo;
    }
}