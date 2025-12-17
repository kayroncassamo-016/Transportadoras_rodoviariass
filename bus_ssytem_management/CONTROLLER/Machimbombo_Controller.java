
package bus_ssytem_management.CONTROLLER;

import bus_ssytem_management.MODEL.DAO.MachimbomboDAO;
import bus_ssytem_management.MODEL.negocio.Machimbombo;
import java.sql.Connection;
import javax.swing.JOptionPane;
import javax.swing.JTable;

public class Machimbombo_Controller {
    MachimbomboDAO mdao = new MachimbomboDAO();
    private Connection conexao;
    
    public Machimbombo_Controller(){}
    
    public boolean cadastrarMachimbombo(String matricula,int capacidade_lotacao,String transportadora){
          
          if((matricula!= null && (matricula.length()==10))&&(capacidade_lotacao >= 10) &&(!(transportadora.equalsIgnoreCase("")))){
            Machimbombo m = new Machimbombo(matricula,transportadora,capacidade_lotacao);
             
            int  a = JOptionPane.showConfirmDialog(null, "Deseja cadastrar o machimbombo?" );//estilizar JOptionPane  
            if (a == JOptionPane.YES_OPTION){ 
                mdao.inserir(m);
                return true;
            
            } else {   
               return false;
           }
        }
        return false;
    
    }
    
    public String nomeTextFieldMessage(){
        return "Preencha este campo!";
    } 
    
    public void carregarTabela(JTable table)
    {
        mdao.carregarTabelaMachimbombos(table);
      //  return table;
        
       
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
        if(!(isNumeric(str))){
            if(!(str.equalsIgnoreCase(""))){
            }
        }
        else {
          convert = Integer.parseInt(str);
          return convert;
        }
        return 0;
    }
      
      public boolean actualizarMachimbombo(String matricula,int capacidade_lotacao,String transportadora){
          
          if(!matricula.equals("") /*&& matricula.length()>=8*//* &&(capacidade_lotacao >= 10)*/ &&(!(transportadora.equals("")))){
            Machimbombo m = new Machimbombo(matricula,transportadora,capacidade_lotacao);
            mdao.actualizar(m);
              return true;
          }
           else { 
              System.out.println("HSAH");
                return false;
           }
        } 
      
       public boolean remover(String matricula){
        
        mdao.apagar(matricula);
        return true;
    }
    
      
     }       

