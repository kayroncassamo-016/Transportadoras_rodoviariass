
package bus_ssytem_management.CONTROLLER;

import bus_ssytem_management.MODEL.DAO.AdminDAO;
import bus_ssytem_management.MODEL.DAO.BDconexao;
import bus_ssytem_management.MODEL.DAO.MecanicoDAO;
import bus_ssytem_management.MODEL.negocio.Admin;
import bus_ssytem_management.MODEL.negocio.Mecanico;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JTable;

public class AdminController {
    AdminDAO adao = new AdminDAO();
    private Connection conexao;
    
    public AdminController(){}
        
     public boolean cadastrarAdministrador(int Password,String email) {
         if((email!= null && Password > 20210000)){
             Admin ad = new Admin(Password,email);
            int  a = JOptionPane.showConfirmDialog(null, "Deseja cadastrar o mecanico?" );//estilizar JOptionPane  
            if (a == JOptionPane.YES_OPTION){ 
                adao.inserir(ad);
                return true;
            }
            
         }return false;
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
    
    public JTable mostrarTabela(){
        JTable Table = new JTable();
        Table = adao.mostrarTabela();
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
      public boolean actualizarAdministrador(int Password,String email) {
         if((email!= null && Password > 20210000)){
             Admin ad = new Admin(Password,email);
                adao.inserir(ad);
                return true;
            }
            return false;
         }
        
       public boolean remover(int Password){
        
        adao.apagar(Password);
        return true;
    }
       
    
  
}

