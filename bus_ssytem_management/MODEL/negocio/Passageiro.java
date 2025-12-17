
package bus_ssytem_management.MODEL.negocio;


public class Passageiro {
    private int idPassageiro,codigoPostal,idade;
    private String nome,transportadoraAderida;
    private char Sexo;

    public Passageiro() {
    }

    public Passageiro(int idPassageiro,String nome ,char Sexo,int idade, int codigoPostal, String transportadoraAderida) {
        this.idPassageiro = idPassageiro;
        this.codigoPostal = codigoPostal;
        this.nome = nome;
        this.idade = idade;
        this.transportadoraAderida = transportadoraAderida;
        this.Sexo = Sexo;
    }

    public int getIdPassageiro() {
        return idPassageiro;
    }
    
    public void setIdPassageiro(int idPassageiro) {
        this.idPassageiro = idPassageiro;
    }

    public int getCodigoPostal() {
        return codigoPostal;
    }

    public void setCodigoPostal(int codigoPostal) {
        this.codigoPostal = codigoPostal;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getTransportadoraAderida() {
        return transportadoraAderida;
    }

    public void setTransportadoraAderida(String transportadoraAderida) {
        this.transportadoraAderida = transportadoraAderida;
    }

    public char getSexo() {
        return Sexo;
    }

    public void setSexo(char Sexo) {
        this.Sexo = Sexo;
    }

}
