package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Aluno a1 =  new Aluno("Joao Java", "78MJ9","111.111.111-11");
        System.out.println("Nome: " + a1.nome);

        Aluno a2 = new Aluno();

        Paciente paciente = new Paciente(1, "Inglore Intellij","Muito simpatica", 1.70, 70);
        paciente.setNome("aaa");

        Scanner scan = new Scanner(System.in);

        ContaBancaria contaBancaria = new ContaBancaria();
        while (true){
            System.out.println("\n1) Depositar");
            System.out.println("2) Sacar");
            System.out.println("3) Ver Saldo");
            System.out.println("0) Sair");
            System.out.print(" > ");
            int menu = scan.nextInt();

            if(menu== 0) break;

            if(menu == 1){
                System.out.println("\n** DEPOSITO **\n");

                System.out.println("Quantos reais deseja depositar?");
                System.out.print(" > R$ ");
                double valor = scan.nextDouble();

                contaBancaria.depositar(valor);
            }else if(menu == 2){
                System.out.println("\n** SACAR **\n");

                System.out.println("Quantos reais deseja sacar?");
                System.out.print(" > R$ ");
                double valor = scan.nextDouble();

                contaBancaria.sacar(valor);

            }else if (menu == 3){
                System.out.println("\n** SALDO **\n");
                System.out.println("Saldo: R$ "+contaBancaria.pegarSaldo());

            }else{
                System.out.println("Entrada invalida");
            }

        }












    }
}