
package bus_ssytem_management.CONTROLLER;

import bus_ssytem_management.MODEL.DAO.BDconexao;
import bus_ssytem_management.MODEL.DAO.ViagemDAO;
import bus_ssytem_management.MODEL.negocio.Viagem;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class Viagem_Controller {
    
    ViagemDAO vdao = new ViagemDAO();
    private Connection conexao;
    
    public Viagem_Controller(){}
        
    public boolean cadastrarViagem(int idTrajecto,String Trajecto,float distancia_Percorrida,String transportadora) {
            if((Trajecto!= null)&& (distancia_Percorrida >= 100 && distancia_Percorrida <=3500)&&
             (!(transportadora.equalsIgnoreCase("")))){
              Viagem v = new Viagem(idTrajecto,Trajecto,distancia_Percorrida,transportadora);
              
            int  a = JOptionPane.showConfirmDialog(null, "Deseja cadastrar o viagem?" );//estilizar JOptionPane  
            if (a == JOptionPane.YES_OPTION){ 
                vdao.inserir(v); 
                return true;
         }
        }
    
    return false;
    }
    
    public int gerarID(){
            try {
               this.conexao = BDconexao.getConnection();
          
            
             String sql = "SELECT idTrajecto from viagem where idTrajecto =(SELECT MAX(idTrajecto) from Viagem);";
               PreparedStatement ps = conexao.prepareStatement(sql);
               ResultSet rs = ps.executeQuery();
               int idTrajecto;
               
             while(rs.next()){
                 idTrajecto = rs.getInt(1);
                 
                 return (idTrajecto+1);
             }       
             
            ps.close(); 
         }
          catch (SQLException ex) {
              //JOptionPane.showMessageDialog(null,"ERRO DE CONEXÃO!");
            Logger.getLogger(Viagem_Controller.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
             //JOptionPane.showMessageDialog(null,"ERRO DE CONEXÃO!");
            Logger.getLogger(Viagem_Controller.class.getName()).log(Level.SEVERE, null, ex);
        }    
      
        return 5001;
     }
    
    public JTable mostrarTabela(){
        JTable Table = new JTable();
        Table = vdao.mostrarTabela();
        return Table;
    }
    
     public void carregarTabela(JTable table)
    {
        vdao.carregarTabelaViagem(table);
      
       
    }
    
    
    public static boolean isNumeric(String strNum) {
    if (strNum == null) {
        return false;
    }
    try {
        double d = Double.parseDouble(strNum);
    }catch (NumberFormatException nfe) {
        return false;
    }
    return true;
    }
      public float conversor(String str){
        float convert;
        if((isNumeric(str))){
          convert = Float.parseFloat(str);
          return convert;
        }
        return 0;
    }
      public float conversorInt(String str){
        int convert;
        if((isNumeric(str))){
          convert = Integer.parseInt(str);
          return convert;
        }
        return 0;
    }
      
    public String nomeTextFieldMessage(){
        return "Preencha este campo!";
    } 
    public String distanciaTextFieldMessage(){
       return "Preencha este campo!";
    } 
   
    
      public boolean actualizarViagem(int idTrajecto,String Trajecto,float distancia_Percorrida,String transportadora){
          
            if((Trajecto!= null)&& (distancia_Percorrida >= 100 && distancia_Percorrida <=3500)&&
             (!(transportadora.equalsIgnoreCase("")))){
              Viagem v = new Viagem(idTrajecto,Trajecto,distancia_Percorrida,transportadora);
               vdao.actualizar(v);
              return true;
            } else {   
                return false;
           }
        }

       public boolean remover(int idTrajecto){
        
        vdao.apagar(idTrajecto);
        return true;
    }
    /*  public DefaultTableModel model(){
         DefaultTableModel model = vdao.Model();
             return model;
      } */
}

