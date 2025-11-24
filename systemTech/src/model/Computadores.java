package model;
import java.io.Serializable;

public class Computadores implements Serializable {

    private int numSerie;
    private String marca;
    private String modelo;
    private String processador;
    private String memoria;
    private String tamanhoDisco;
    private double preco;
    private boolean estado;

    
    public Computadores() {
    }

    public Computadores(int numSerie, String marca, String modelo, String processador, String memoria,
            String tamanhoDisco, double preco, boolean estado) {
        this.numSerie = numSerie;
        this.marca = marca;
        this.modelo = modelo;
        this.processador = processador;
        this.memoria = memoria;
        this.tamanhoDisco = tamanhoDisco;
        this.preco = preco;
        this.estado = estado;
    }

    @Override
    public String toString() {
        return modelo;
    }

    public int getNumSerie() {
        return numSerie;
    }

    public void setNumSerie(int numSerie) {
        this.numSerie = numSerie;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getProcessador() {
        return processador;
    }

    public void setProcessador(String processador) {
        this.processador = processador;
    }

    public String getMemoria() {
        return memoria;
    }

    public void setMemoria(String memoria) {
        this.memoria = memoria;
    }

    public String getTamanhoDisco() {
        return tamanhoDisco;
    }

    public void setTamanhoDisco(String tamanhoDisco) {
        this.tamanhoDisco = tamanhoDisco;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public static void add(Computadores computadores) {
        
    }
}
