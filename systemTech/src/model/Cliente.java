package model;
import java.io.Serializable;
public class Cliente implements Serializable {

    private String nome;
    private String numBi;
    private String bairro;
    private int numTelefone;


    public Cliente(String nome, String numBi, String bairro, int numTelefone) {
        this.nome = nome;
        this.numBi = numBi;
        this.bairro = bairro;
        this.numTelefone = numTelefone;
    }
    
    @Override
       public String toString() {
          return nome; 
        }

    public Cliente() {
        
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getNumBi() {
        return numBi;
    }
    public void setNumBi(String numBi) {
        this.numBi = numBi;
    }
    public String getBairro() {
        return bairro;
    }
    public void setBairro(String bairro) {
        this.bairro = bairro;
    }
    public int getNumTelefone() {
        return numTelefone;
    }
    public void setNumTelefone(int numTelefone) {
        this.numTelefone = numTelefone;
    }

    public static void add(Cliente clientes) {
        
    }
    


}