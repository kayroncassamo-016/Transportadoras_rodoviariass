
package bus_ssytem_management.MODEL.negocio;

public class Viagem {
    int idTrajecto;
    String trajecto,transportadora;
    float distancia_A_Percorrer;

    public Viagem(int idTrajecto, String trajecto,  float distancia_A_Percorrer,String transportadora) {
        this.idTrajecto = idTrajecto;
        this.trajecto = trajecto;
        this.transportadora = transportadora;
        this.distancia_A_Percorrer= distancia_A_Percorrer;
    }

    public Viagem(){
        
    }
    
    public int getIdTrajecto() {
        return idTrajecto;
    }

    public void setIdTrajecto(int idTrajecto) {
        this.idTrajecto = idTrajecto;
    }

    public String getTrajecto() {
        return trajecto;
    }

    public void setTrajecto(String trajecto) {
        this.trajecto = trajecto;
    }

    public String getTransportadora() {
        return transportadora;
    }

    public void setTransportadora(String transportadora) {
        this.transportadora = transportadora;
    }

    public float getDistanciaPercorrida() {
        return distancia_A_Percorrer;
    }

    public void setDistanciaPercorrida(float distancia_A_Percorrer) {
        this.distancia_A_Percorrer =distancia_A_Percorrer;
    }
    
    
}
