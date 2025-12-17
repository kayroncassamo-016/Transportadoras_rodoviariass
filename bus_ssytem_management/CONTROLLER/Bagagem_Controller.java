/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bus_ssytem_management.CONTROLLER;

import bus_ssytem_management.MODEL.DAO.BDconexao;
import bus_ssytem_management.MODEL.DAO.BagagemDAO;
import bus_ssytem_management.MODEL.negocio.Bagagem;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JTable;

public class Bagagem_Controller {
     BagagemDAO bdao = new BagagemDAO();
    private Connection conexao;
    
    public Bagagem_Controller(){}
     
    public boolean cadastrarBagagem(int idBagagem,String nome ,int idPassageiro,String transportadora) {
       
         if((nome!= null && nome.length()> 8 && nome.length()<= 25)){
             
          Bagagem b = new Bagagem(idBagagem,nome,idPassageiro,transportadora);
            
            int  a = JOptionPane.showConfirmDialog(null, "Deseja cadastrar a bagagem?" );//estilizar JOptionPane  
            if (a == JOptionPane.YES_OPTION){ 
                if(bdao.inserir(b)) 
                {
                    JOptionPane.showMessageDialog(null, "bagagem cadastrada com sucesso!");
                    return true;
                }
                else 
                {
                    JOptionPane.showMessageDialog(null, "Erro: passageiro com ID " + b.getIdPassageiro() + " não existe.");
                }
               }
            if (a == JOptionPane.NO_OPTION){ 
                JOptionPane.showMessageDialog(null, "bagagem não cadastrada!");
                return false;
               }
            
         }
         else {
             if(nome.length() <= 8 ){
                 JOptionPane.showMessageDialog(null, "Digite o nome com numero de caracteres entre 8 e 25!");
             }
         }
      
    return false;
            }
  
    
    public int gerarID(){
            try {
               this.conexao = BDconexao.getConnection();
          
            
             String sql = "SELECT idBagagem from Bagagem where idBagagem =(SELECT MAX(IdBagagem) from Bagagem);";
               PreparedStatement ps = conexao.prepareStatement(sql);
               ResultSet rs = ps.executeQuery();
               int idBagagem;
               
             while(rs.next()){
                 idBagagem = rs.getInt(1);
                 
                 return (idBagagem+1);
             }       
             
            ps.close(); 
         }
          catch (SQLException ex) {
              //JOptionPane.showMessageDialog(null,"ERRO DE CONEXÃO!");
            Logger.getLogger( Bagagem_Controller.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
             //JOptionPane.showMessageDialog(null,"ERRO DE CONEXÃO!");
            Logger.getLogger( Bagagem_Controller.class.getName()).log(Level.SEVERE, null, ex);
        }    
      
        return 3001;
     }
    public String TextFieldMessage(){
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
            if(!(str.equalsIgnoreCase(TextFieldMessage()))){
            //  JOptionPane.showMessageDialog(null,"Digite um número de 0-9");
            }
        }
        else {
          convert = Integer.parseInt(str);
          return convert;
        }
        return 0;
    }
    public void carregarTabela(JTable table)
    {
        bdao.carregarTabelaBagagem(table);
       
    }
   
    public boolean actualizarBagagem(int idBagagem,String nome ,int idPassageiro,String transportadora) {
       
         if((nome!= null && nome.length()> 8 && nome.length()<= 25)&& idPassageiro>1000){
             
          Bagagem b = new Bagagem(idBagagem,nome,idPassageiro,transportadora);
          bdao.actualizar(b);
                return true;
            } else {   
                return false;
         }
      }
    public boolean remover(int IdBagagem){
        
        bdao.apagar(IdBagagem);
        return true;
    }
    
    public JTable mostrarTabela(){
        JTable Table = new JTable();
        Table = bdao.mostrarTabela();
        return Table;
    }
    
    
 }

