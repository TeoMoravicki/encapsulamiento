package ejercicio1;

public class Billetera {
    private double saldo;

    public Billetera(double saldo){
        this.saldo = saldo;
    }

    public void cargarSaldo(double monto){
        if(monto > 0){
            this.saldo += monto;
        } else {
            System.out.println("El monto debe ser positivo");
        }
    }

    public boolean retirarSaldo(double monto){
        if(monto <= 0){
            System.out.println("El monto debe ser positivo");
            return false;
        }
        if(monto > this.saldo){
            System.out.println("Saldo insuficiente");
            return false;
        }
        this.saldo -= monto;
        return true;
    }

    public double getSaldo(){
        return saldo;
    }
}
