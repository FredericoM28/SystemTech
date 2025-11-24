package model;
import java.io.Serializable;
import java.util.Date;

public class Venda implements Serializable {
    private Cliente cliente;
    private Computadores computador;
    private String dataVenda;
    private double valorTotal;
    private double precoVenda; 

    public Venda(Cliente cliente, Computadores computador, String dataVenda, double valorTotal) {
        this.cliente = cliente;
        this.computador = computador;
        this.dataVenda = dataVenda;
        this.valorTotal = valorTotal;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Computadores getComputador() {
        return computador;
    }

    public void setComputador(Computadores computador) {
        this.computador = computador;
    }

    public String getDataVenda() {
        return dataVenda;
    }

    public void setDataVenda(String dataVenda) {
        this.dataVenda = dataVenda;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public double getPrecoVenda() {
    return precoVenda;
}
}
