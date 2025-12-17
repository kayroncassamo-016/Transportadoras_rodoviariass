
package bus_ssytem_management.CONTROLLER;
import bus_ssytem_management.MODEL.DAO.BDconexao;
import bus_ssytem_management.MODEL.DAO.MotoristaDAO;
import bus_ssytem_management.MODEL.negocio.Motorista;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JTable;

public class Motorista_Controller {
    MotoristaDAO mdao = new MotoristaDAO();
    private Connection conexao;
    
    public Motorista_Controller(){}
        
    
    
      public boolean cadastrarMotorista(int idMecanico,String nome ,String ssexo,
            String transportadora) {
         char sexo = ssexo.charAt(0);
         if((nome!= null && (nome.length()> 8 && nome.length()<= 30))&&(sexo =='M' || sexo =='F') && 
             (!(transportadora.equalsIgnoreCase("")))){
              Motorista mot = new Motorista(idMecanico,nome,sexo,transportadora);
            
            int  a = JOptionPane.showConfirmDialog(null, "Deseja cadastrar o mecanico?" );//estilizar JOptionPane  
            if (a == JOptionPane.YES_OPTION){ 
                mdao.inserir( mot);
                return true;
            }
         }
         else 
         {
          testaTextField(nome);
         }
         
         
         return false;
        }
    
     public int gerarID(){
            try {
               this.conexao = BDconexao.getConnection();
             String sql = "SELECT idMotorista from Motorista where idMotorista  =(SELECT MAX(idMotorista ) from Motorista);";
               PreparedStatement ps = conexao.prepareStatement(sql);
               ResultSet rs = ps.executeQuery();
               int idMotorista ;
               
             while(rs.next()){
                 idMotorista  = rs.getInt(1);
                 
                 return (idMotorista+1);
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
      
        return 2001;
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
            return true;
        }
        
        return false;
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
      public boolean actualizarMotorista(int idMotorista, String nome, String ssexo,String transportadora){
         char sexo = ssexo.charAt(0);
            if((nome!= null)&&(sexo =='M' || sexo =='F') && 
             (!(transportadora.equalsIgnoreCase("")))){
              Motorista mot = new Motorista(idMotorista,nome,sexo,transportadora);
               mdao.actualizar(mot);
              return true;
            } else {   
                return false;
           }
        }

       public boolean remover(int idMotorista){
        mdao.apagar(idMotorista);
        return true;
    }
       
    
  
}

