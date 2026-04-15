package org.example;

public class Bola {
    private String nome;
    private String cor;
    private double libras;
    private String material;
    private String esporte;

    Bola(){
        this.cor = "branco";
        this.material = "plastico";
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {

        this.nome = nome;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public double getLibras() {
        return libras;
    }

    public void setLibras(double libras) {
        this.libras = libras;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String getEsporte() {
        return esporte;
    }

    public void setEsporte(String esporte) {
        this.esporte = esporte;
    }
}
