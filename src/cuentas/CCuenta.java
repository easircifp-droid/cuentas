
package cuentas;

/**
 * Clase que represneta cuenta bancaria básica
 * @author eeaparicio
 */
public class CCuenta {

    private String nombre;
    private String cuenta;
    private double saldo;
    private double tipoInteres;

    public CCuenta() {
    }

    public CCuenta(String nombre, String cuenta, double saldo, double tipoInteres) {
        this.nombre = nombre;
        this.cuenta = cuenta;
        this.saldo = saldo;
        this.tipoInteres = tipoInteres;
    }

    public double estado() {
        double saldoActual;

        saldoActual = this.saldo;

        return saldoActual;
    }

    public void retirar(double cantidad) {
        try {
            System.out.println("Retiro en cuenta: " + cantidad);

            if (cantidad <= 0) {
                throw new IllegalArgumentException("No se puede retirar una cantidad negativa");
            }

            if (estado() < cantidad) {
                throw new IllegalArgumentException("No hay suficiente saldo");
            }

            this.saldo = this.saldo - cantidad;
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public void ingresar(double cantidad) {
        try {
            System.out.println("Ingreso en cuenta: " + cantidad);

            if (cantidad < 0) {
                throw new IllegalArgumentException("No se puede ingresar una cantidad negativa");
            }

            this.saldo = this.saldo + cantidad;
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCuenta() {
        return this.cuenta;
    }

    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }

    public double getSaldo() {
        return this.saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double getTipoInteres() {
        return this.tipoInteres;
    }

    public void setTipoInteres(double tipoInteres) {
        this.tipoInteres = tipoInteres;
    }
}
