
package bus_ssytem_management.MODEL.negocio;


public class Mecanico {
    int idMecanico;
    String nome,transportadora;
    char sexo;

    public Mecanico(int idMecanico, String nome, String transportadora, char sexo) {
        this.idMecanico = idMecanico;
        this.nome = nome;
        this.transportadora = transportadora;
        this.sexo = sexo;
    }
    public Mecanico(){
        
    }
    
    public int getIdMecanico() {
        return idMecanico;
    }
    
    public void setIdMecanico(int idMecanico) {
        this.idMecanico = idMecanico;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTransportadora() {
        return transportadora;
    }

    public void setTransportadora(String transportadora) {
        this.transportadora = transportadora;
    }

    public char getSexo() {
        return sexo;
    }

    public void setSexo(char sexo) {
        this.sexo = sexo;
    }
    
}
