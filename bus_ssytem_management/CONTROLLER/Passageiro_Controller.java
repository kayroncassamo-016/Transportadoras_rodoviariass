
package bus_ssytem_management.Controller;
import bus_ssytem_management.MODEL.DAO.BDconexao;
import bus_ssytem_management.MODEL.negocio.Passageiro;
import bus_ssytem_management.MODEL.DAO.PassageiroDAO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JTable;

public class Passageiro_Controller {
    PassageiroDAO pdao = new PassageiroDAO();
    private Connection conexao;
    
    public Passageiro_Controller(){}
     
    public boolean cadastrarPassageiro(int idPassageiro,String nome ,String ssexo,int idade, int codigoPostal,
            String transportadoraAderida) {
         char sexo = ssexo.charAt(0);
        try {
         if((nome!= null && nome.length()> 8 && nome.length()<= 25)&&(sexo =='M' || sexo =='F') && 
           (transportadoraAderida!="")&&(codigoPostal > 1100) && idade >= 0){
             
          Passageiro p = new Passageiro(idPassageiro,nome,sexo,idade,codigoPostal,transportadoraAderida);
            
            int  a = JOptionPane.showConfirmDialog(null, "Deseja cadastrar o passageiro?" );//estilizar JOptionPane  
            if (a == JOptionPane.YES_OPTION){ 
                pdao.inserir(p);
                JOptionPane.showMessageDialog(null, "Passageiro cadastrado com sucesso!");
                return true;
               }
            if (a == JOptionPane.NO_OPTION){ 
                JOptionPane.showMessageDialog(null, "Passageiro nao cadastrado!");
                return false;
               }
            
           
       }else if(nome.length()> 25 || nome.length()< 8){
            JOptionPane.showMessageDialog(null, "Digite o nome do passageiro com o mínimo 8 caracteres e máximo 25 caracteres!");
       }
       if(ssexo.equalsIgnoreCase("")){
            JOptionPane.showMessageDialog(null, "Seleccione o sexo do passageiro!");
       }
       
        else {
            JOptionPane.showMessageDialog(null, "Digite os dados novamente!");
         }
         
         } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Erro no cadastro de dados!");
        }
        return false; 
   }
    
    
    
    
    public String gerarPreco(String strIdade){
      
      if(strIdade.equalsIgnoreCase("")){
           return " ";
         }  
      if(!(isNumeric(strIdade))){
          JOptionPane.showMessageDialog(null,"Digite um número de 0-9");
      }
     else {
       int Idade = Integer.parseInt(strIdade);
       if(Idade >= 0 && Idade <= 15 ){
           return "1250,00 MZN";
       }
       else if(Idade <= 25){
           return "2000,00 MZN";
       }   
       else if(Idade <= 49){
           return "2350,00 MZN";
       }
       else if(Idade > 51 && Idade <= 100){
           return "2500,00 MZN";
       }
    } 
        return null;
    }
    
    public int gerarID(){
            try {
               this.conexao = BDconexao.getConnection();
          
            
             String sql = "SELECT idPassageiro from Passageiro where idPassageiro =(SELECT MAX(IdPassageiro) from Passageiro);";
               PreparedStatement ps = conexao.prepareStatement(sql);
               ResultSet rs = ps.executeQuery();
               int idPassageiro;
               
             while(rs.next()){
                 idPassageiro = rs.getInt(1);
                 
                 return (idPassageiro+1);
             }       
             
            ps.close(); 
         }
          catch (SQLException ex) {
              //JOptionPane.showMessageDialog(null,"ERRO DE CONEXÃO!");
            Logger.getLogger(Passageiro_Controller.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
             //JOptionPane.showMessageDialog(null,"ERRO DE CONEXÃO!");
            Logger.getLogger(Passageiro_Controller.class.getName()).log(Level.SEVERE, null, ex);
        }    
      
        return 9001;
     }
    
    
    public void carregarTabela(JTable table)
    {
        pdao.carregarTabelaPassageiros(table);
        
    }
  
    
    public String nomeTextFieldMessage(){
        return "Preencha este espaço!";
    } 
    public String idadeTextFieldMessage(){
       return "Preencha este espaço!";
    } 
    public String codigoPostaltextFieldMessage(){
       return "Preencha este espaço!";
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
        if(!(isNumeric(str))){
            if(!(str.equalsIgnoreCase(idadeTextFieldMessage()))){
              JOptionPane.showMessageDialog(null,"Digite um número de 0-9");
            }
        }
        else {
          convert = Integer.parseInt(str);
          return convert;
        }
        return 0;
    }
    
    public boolean actualizarPassageiro(int idPassageiro,String nome ,String ssexo,int idade, int codigoPostal,
            String transportadoraAderida){
           
        char sexo = ssexo.charAt(0);
         if((nome!= null && nome.length()> 8 && nome.length()<= 30)&&(sexo =='M' || sexo =='F') && 
           (!(transportadoraAderida.equalsIgnoreCase("")))&&(codigoPostal > 1000) && idade >= 0){
             
          Passageiro p = new Passageiro(idPassageiro,nome,sexo,idade,codigoPostal,transportadoraAderida);
                pdao.actualizar(p);
                return true;
            } else {   
                return false;
         }
      }
    public boolean remover(int IdPassageiro){
        
        pdao.apagar(IdPassageiro);
        return true;
    }
    
    public JTable mostrarTabela(){
        JTable Table = new JTable();
        Table = pdao.mostrarTabela();
        return Table;
    }
    
    
 }
 
    
