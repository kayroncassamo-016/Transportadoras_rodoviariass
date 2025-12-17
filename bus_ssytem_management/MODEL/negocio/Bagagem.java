
package bus_ssytem_management.MODEL.negocio;

public class Bagagem {
    int idBagagem;
    String nome;
    int idPassageiro;
    String transportadora;
    
    public Bagagem(int idBagagem, String nome, int idPassageiro,String transportadora) {
        this.idBagagem = idBagagem;
        this.nome = nome;
        this.idPassageiro = idPassageiro;
        this.transportadora = transportadora;
    }

    public String getTransportadora() {
        return transportadora;
    }

    public void setTransportadora(String transportadora) {
        this.transportadora = transportadora;
    }

    public int getIdBagagem() {
        return idBagagem;
    }

    public void setIdBagagem(int idBagagem) {
        this.idBagagem = idBagagem;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdPassageiro() {
        return idPassageiro;
    }

    public void setIdPassageiro(int idPassageiro) {
        this.idPassageiro = idPassageiro;
    }

   
}
