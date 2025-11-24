package controller;

import java.util.ArrayList;
import java.util.List;

import model.Cliente;
import model.Computadores;
import model.Venda;
import controller.FicheiroObjeto;  

public class Controller {

    private List<Computadores> computadores;
    private List<Cliente> clientes;
    private List<Venda> vendas;

    private final String caminhoComputadores = "computadores.data";
    private final String caminhoClientes = "clientes.data";
    private final String caminhoVendas = "vendas.data";

    public Controller() {
        // Carrega os dados do arquivo ao iniciar
        computadores = FicheiroObjeto.carregar(caminhoComputadores);
        clientes = FicheiroObjeto.carregar(caminhoClientes);
        vendas = FicheiroObjeto.carregar(caminhoVendas);
    }

    // Computadores
    public void registrarComputador(Computadores computador) {
        computadores.add(computador);
        salvarComputadores();
    }

    public List<Computadores> listarComputadores() {
        return computadores;
    }

    public void atualizarComputador(int index, Computadores computador) {
        if (index >= 0 && index < computadores.size()) {
            computadores.set(index, computador);
            salvarComputadores();
        }
    }

    public void eliminarComputador(int index) {
        if (index >= 0 && index < computadores.size()) {
            computadores.remove(index);
            salvarComputadores();
        }
    }

    private void salvarComputadores() {
        FicheiroObjeto.gravar(caminhoComputadores, (ArrayList<Computadores>) computadores);
    }

    // Clientes
    public void registrarCliente(Cliente cliente) {
        clientes.add(cliente);
        salvarClientes();
    }

    public List<Cliente> listarClientes() {
        return clientes;
    }

    public void atualizarCliente(int index, Cliente cliente) {
        if (index >= 0 && index < clientes.size()) {
            clientes.set(index, cliente);
            salvarClientes();
        }
    }

    public void eliminarCliente(int index) {
        if (index >= 0 && index < clientes.size()) {
            clientes.remove(index);
            salvarClientes();
        }
    }

    private void salvarClientes() {
        FicheiroObjeto.gravar(caminhoClientes, (ArrayList<Cliente>) clientes);
    }

    // Vendas
    public void registrarVenda(Venda venda) {
        vendas.add(venda);
        salvarVendas();
    }

    public List<Venda> listarVendas() {
        return vendas;
    }

    public void atualizarVenda(int index, Venda venda) {
        if (index >= 0 && index < vendas.size()) {
            vendas.set(index, venda);
            salvarVendas();
        }
    }

    public void eliminarVenda(int index) {
        if (index >= 0 && index < vendas.size()) {
            vendas.remove(index);
            salvarVendas();
        }
    }

    private void salvarVendas() {
        FicheiroObjeto.gravar(caminhoVendas, (ArrayList<Venda>) vendas);
    }
}
