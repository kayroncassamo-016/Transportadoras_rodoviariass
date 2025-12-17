
package bus_ssytem_management.CONTROLLER;

import bus_ssytem_management.MODEL.DAO.BDconexao;
import bus_ssytem_management.MODEL.DAO.MecanicoDAO;
import bus_ssytem_management.MODEL.negocio.Mecanico;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JTable;

public class Mecanico_Controller {
    MecanicoDAO mdao = new MecanicoDAO();
    private Connection conexao;
    
    public Mecanico_Controller(){}
        
     public boolean cadastrarMecanico(int idMecanico,String nome ,String ssexo,
            String transportadora) {
         char sexo = ssexo.charAt(0);
         if((nome!= null && nome.length()> 8 && nome.length()<= 30)&&(sexo =='M' || sexo =='F') && 
             (!(transportadora.equalsIgnoreCase("")))){
              Mecanico mec = new Mecanico(idMecanico,nome,transportadora,sexo);
            
            int  a = JOptionPane.showConfirmDialog(null, "Deseja cadastrar o mecanico?" );//estilizar JOptionPane  
            if (a == JOptionPane.YES_OPTION){ 
                mdao.inserir(mec);
                return true;
            }
            else {
                JOptionPane.showMessageDialog(null,"Mecânico não cadastrado!");
            }
         }/*
         else {
             if(ssexo.equalsIgnoreCase("") && transportadora.equalsIgnoreCase("")){
                   JOptionPane.showMessageDialog(null,"Seleccione o nome e a transportadora!");
                }
             
           if(ssexo.equalsIgnoreCase("")){
              JOptionPane.showMessageDialog(null,"Seleccione o sexo!");
            }
           else{
                if(transportadora.equalsIgnoreCase("")){
                     JOptionPane.showMessageDialog(null,"Seleccione a transportadora!");
                    }  
                }
            }
     */
         
         return false;
        }
    
     public int gerarID(){
         int idMecanico;
            try {
               this.conexao = BDconexao.getConnection();
             String sql = "SELECT idMecanico from Mecanico where idMecanico =(SELECT MAX(idMecanico) from Mecanico);";
               PreparedStatement ps = conexao.prepareStatement(sql);
               ResultSet rs = ps.executeQuery();
              
             while(rs.next()){
                 idMecanico = rs.getInt(1);
                 
                 return (idMecanico+1);
             }       
             
            ps.close(); 
         }
          catch (SQLException ex) {
              //JOptionPane.showMessageDialog(null,"ERRO DE CONEXÃO!");
            Logger.getLogger(Mecanico_Controller.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
             //JOptionPane.showMessageDialog(null,"ERRO DE CONEXÃO!");
            Logger.getLogger(Mecanico_Controller.class.getName()).log(Level.SEVERE, null, ex);
        }    
        idMecanico = 1001;
        return idMecanico;
     }
    public String nomeTextFieldMessage(){
        return "Preencha este campo!";
    } 
    public String idadeTextFieldMessage(){
       return "Preencha este campo!";
    } 
    public String codigoPostaltextFieldMessage(){
       return "Preencha este campo!";
    } 
    
    public boolean testaTextField(String textField){
        
        if(textField.length() <=8 || textField.length() > 30 ){
            JOptionPane.showMessageDialog(null,"Digite um nome entre 8  e 30 caracteres");
            return false;
        }
        
        return true;
    }
    
    public void carregarTabela(JTable table)
    {
        mdao.carregarTabelaMecanicos(table);
      
       
    }
  
    
    public JTable mostrarTabela(){
        JTable Table = new JTable();
        Table = mdao.mostrarTabela();
        return Table;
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
      public int conversor(String str){
        int convert;
        if((isNumeric(str))){
          convert = Integer.parseInt(str);
          return convert;
        }
        return 0;
    }
      public boolean actualizarMecanico(int idMecanico, String nome, String ssexo, String transportadora){
          char sexo = ssexo.charAt(0);
           if((nome!= null && nome.length()> 8 && nome.length()<= 30)&&(sexo =='M' || sexo =='F') && 
             (!(transportadora.equalsIgnoreCase("")))){
              Mecanico mec = new Mecanico(idMecanico,nome,transportadora,sexo);
               mdao.actualizar(mec);
              return true;
            } else {   
                return false;
           }
        }
       public boolean remover(int idMecanico){
        
        mdao.apagar(idMecanico);
        return true;
    }
       
    
  
}
