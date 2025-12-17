
package bus_ssytem_management.MODEL.negocio;

public class Machimbombo {
    String matricula,transportadora;
    int capacidade_lotacao;

    public Machimbombo(String matricula, String transportadora, int capacidade_lotacao) {
        this.matricula = matricula;
        this.transportadora = transportadora;
        this.capacidade_lotacao = capacidade_lotacao;
    }
    public Machimbombo(){
         
    }
    
    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getTransportadora() {
        return transportadora;
    }

    public void setTransportadora(String transportadoraAderida) {
        this.transportadora = transportadoraAderida;
    }

    public int getCapacidade_lotacao() {
        return capacidade_lotacao;
    }

    public void setCapacidade_lotacao(int capacidade_lotacao) {
        this.capacidade_lotacao = capacidade_lotacao;
    }
    
}
