
package bus_ssytem_management.CONTROLLER.Validacao.ValidacaoLogins;

import bus_ssytem_management.MODEL.DAO.BDconexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class ValidacaoLogins {
     
    private Connection conexao;
    
    public ValidacaoLogins(){
        try {
            this.conexao = BDconexao.getConnection();
        } catch (SQLException ex) {
            Logger.getLogger(ValidacaoLogins.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(ValidacaoLogins.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    public boolean validarDados_Administrador(String password,String email){
       
        try {
            this.conexao = BDconexao.getConnection();
            
               String sql = "SELECT * from Admin";
               PreparedStatement ps = conexao.prepareStatement(sql);
               ResultSet rs = ps.executeQuery();
              
               String pWord,Email;
               
            while(rs.next()){
                 pWord = rs.getString(1);
                 Email = rs.getString(2);  
                
              if(password.equals(pWord) && email.equals(Email)){
                  JOptionPane.showMessageDialog(null,"EMAIL E PASSWORD CORRECTOS!");
                  return true;
              }
               else if (!(password.equals(pWord) || email.equals(Email))&& (!password.equals("Password")&&
                 !password.equalsIgnoreCase(" ") )     &&
                       (!email.equals("Email")&&!email.equalsIgnoreCase("   "
                              ))){
                   
                 JOptionPane.showMessageDialog(null,"EMAIL E PASSWORD INCORRECTOS!");
                  return false;  
              }
               else if(password.equals(pWord)&& !email.equals(Email)){
                  JOptionPane.showMessageDialog(null,"EMAIL INCORRECTO! DIGITE NOVAMENTE.");
                  return false;
              }
              else if (!password.equals(pWord)&& email.equals(Email)) {
                  JOptionPane.showMessageDialog(null,"PASSWORD INCORRECTO!DIGITE NOVAMENTE.");
                  return false; }
              
              else if (password.equalsIgnoreCase("Password")&& email.equalsIgnoreCase("Email")) {
                  JOptionPane.showMessageDialog(null,"PREENCHA OS DADOS, POR FAVOR!");
                  return false; 
              }
              
              
              
              
              else if (password.equalsIgnoreCase("Password")) {
                  JOptionPane.showMessageDialog(null,"PREENCHA O PASSWORRD, POR FAVOR!");
                  return false; 
              }
              else if (email.equalsIgnoreCase("Email")) {
                  JOptionPane.showMessageDialog(null,"PREENCHA O EMAIL, POR FAVOR!");
                  return false; 
              }
              
              
              
              }
              ps.close();
            } catch (SQLException ex) { 
                JOptionPane.showMessageDialog(null,"ERRO DE CONEXAO A BASE DE DADOS! ");
        } catch (ClassNotFoundException ex) {
               JOptionPane.showMessageDialog(null,"ERRO DE CONEXAO A BASE DE DADOS! ");
        }
       return false;
    }
    public boolean validarDados_Usuario(String password,String email){
      
          try {
            this.conexao = BDconexao.getConnection();
            
               String sql = "SELECT * from User";
               PreparedStatement ps = conexao.prepareStatement(sql);
               ResultSet rs = ps.executeQuery();
              
               String pWord,Email;
               
            while(rs.next()){
                 pWord = rs.getString(1);
                 Email = rs.getString(2);  
                
              if(password.equals(pWord) && email.equals(Email)){
                  JOptionPane.showMessageDialog(null,"EMAIL E PASSWORD CORRECTOS!");
                  return true;
              }
               else if (!(password.equals(pWord) || email.equals(Email))&& (!password.equals("Password")&&
                 !password.equalsIgnoreCase(" ") )     &&
                       (!email.equals("Email")&&!email.equalsIgnoreCase("   "
                              ))){
                   
                 JOptionPane.showMessageDialog(null,"EMAIL E PASSWORD INCORRECTOS!");
                  return false;  
              }
               else if(password.equals(pWord)&& !email.equals(Email)){
                  JOptionPane.showMessageDialog(null,"EMAIL INCORRECTO! DIGITE NOVAMENTE.");
                  return false;
              }
              else if (!password.equals(pWord)&& email.equals(Email)) {
                  JOptionPane.showMessageDialog(null,"PASSWORD INCORRECTO!DIGITE NOVAMENTE.");
                  return false; }
              
              else if (password.equalsIgnoreCase("Password")&& email.equalsIgnoreCase("Email")) {
                  JOptionPane.showMessageDialog(null,"PREENCHA OS DADOS, POR FAVOR!");
                  return false; 
              }
              
              
              
              
              else if (password.equalsIgnoreCase("Password")) {
                  JOptionPane.showMessageDialog(null,"PREENCHA O PASSWORRD, POR FAVOR!");
                  return false; 
              }
              else if (email.equalsIgnoreCase("Email")) {
                  JOptionPane.showMessageDialog(null,"PREENCHA O EMAIL, POR FAVOR!");
                  return false; 
              }
              
              
              
              }
              ps.close();
            } catch (SQLException ex) { 
                JOptionPane.showMessageDialog(null,"ERRO DE CONEXAO A BASE DE DADOS! ");
        } catch (ClassNotFoundException ex) {
               JOptionPane.showMessageDialog(null,"ERRO DE CONEXAO A BASE DE DADOS! ");
        }
       return false;
    }

    
    
    public String passwordFieldMessage()
    {
        return "Preencha o password";
    }
    public String emailFieldMessage(){
        return "Preencha o Email";
    }
}
