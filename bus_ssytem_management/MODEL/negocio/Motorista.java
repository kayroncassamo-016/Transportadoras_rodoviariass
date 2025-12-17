package bus_ssytem_management.MODEL.negocio;

public class Motorista {
    int idMotorista;
    String nome,transportadora;
    char sexo;

    public Motorista(int idMotorista, String nome,char sexo, String transportadora ) {
        this.idMotorista = idMotorista;
        this.nome = nome;
        this.sexo = sexo;
        this.transportadora = transportadora;
    }
    public Motorista(){
        
    }

    public int getIdMotorista() {
        return idMotorista;
    }

    public void setIdMotorista(int idMotorista) {
        this.idMotorista = idMotorista;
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
