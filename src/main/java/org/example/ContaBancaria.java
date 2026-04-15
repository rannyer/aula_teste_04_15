package org.example;

public class ContaBancaria {
    private double saldo;

    public void depositar(double valor){
        if(valor > 0){
            this.saldo += valor;
        }else{
            System.out.println("Valor nao pode ser negativo");
        }
    }

    public void sacar(double valor){
        if(valor > 0 && valor <= this.saldo){
            this.saldo -= valor;
        }else{
            System.out.println("Saldo insuficiente");
        }
    }

    public double pegarSaldo(){
        return this.saldo;
    }

}
