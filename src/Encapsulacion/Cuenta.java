package Encapsulacion;

public class Cuenta {

    private String titular;
    private double saldo;

    
    public Cuenta(String titular, double saldo) {
        this.titular = titular;
        if (saldo >= 0) {
            this.saldo = saldo;
        } else {
            this.saldo = 0;
        }
    }
              public String getTitular() {
                             return titular;
    }

           public void setTitular(String titular) {
        this.titular = titular;
    }
    
           public double getSaldo() {
        return saldo;
    }
    
    public void setSaldo(double saldo) {
        if (saldo >= 0) {
            this.saldo = saldo;
        }
    }
   
    public void depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
        } else {
            System.out.println("Monto inválido");
        }
    }
   
    public void retirar(double monto) {
        if (monto > 0 && monto <= saldo) {
            saldo -= monto;
        } else {
            System.out.println("No se puede retirar ese monto");
        }
    }
   
    public void mostrar() {
        System.out.println("Titular: " + titular);
        System.out.println("Saldo: " + saldo);
    }
}