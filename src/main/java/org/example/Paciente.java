package org.example;

public class Paciente {
    private int id;
    private String nome;
    private String observacao;
    private double altura;
    private double peso;

    public Paciente(int id, String nome, String observacao, double altura, double peso) {
        this.id = id;
        this.nome = nome;
        this.observacao = observacao;
        this.altura = altura;
        this.peso = peso;
    }

    public String getNome(){
        return this.nome;
    }
    public void setNome(String nome){
        this.nome = nome;
    }

    public int getId() {
        return id;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        if(altura <0){
            this.altura = altura;
        }

    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }
}
