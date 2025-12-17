
package bus_ssytem_management.MODEL.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import bus_ssytem_management.MODEL.negocio.Passageiro;
import java.sql.ResultSetMetaData;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class PassageiroDAO {
    private Connection conexao;
    
    public PassageiroDAO(){
        try {
            this.conexao = BDconexao.getConnection();
        } catch (SQLException ex) {
            Logger.getLogger(PassageiroDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(PassageiroDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    public void inserir(Passageiro passageiro){
        String sql = "INSERT INTO passageiro(idPassageiro,nome,sexo,idade,codigo_Postal,transportadora_Aderida) VALUES(?,?,?,?,?,?)";
        try {
            PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setInt(1, passageiro.getIdPassageiro());
            ps.setString(2, passageiro.getNome());
            String s = Character.toString(passageiro.getSexo());
            ps.setString(3,s);
            ps.setInt(4, passageiro.getIdade());
            ps.setInt(5, passageiro.getCodigoPostal());
            ps.setString(6, passageiro.getTransportadoraAderida());
            ps.executeUpdate();
            ps.close();
            } catch (SQLException ex){
            Logger.getLogger(PassageiroDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    public void actualizar(Passageiro passageiro) {
        try {
            String sql = "UPDATE passageiro SET nome = ?, sexo = ?,idade = ?,codigo_Postal =?, transportadora_Aderida = ?"
                    + " WHERE idPassageiro = ?";
            PreparedStatement ps = conexao.prepareStatement(sql);
            
            ps.setString(1, passageiro.getNome()); 
            String s = Character.toString(passageiro.getSexo());
            ps.setString(2,s);
            ps.setInt(3, passageiro.getIdade());
            ps.setInt(4, passageiro.getCodigoPostal());
            ps.setString(5, passageiro.getTransportadoraAderida());
            ps.setInt(6, passageiro.getIdPassageiro());
            ps.executeUpdate();
            ps.close();
        } catch (SQLException ex) {
            Logger.getLogger(PassageiroDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public void carregarTabelaPassageiros(JTable tb) {
    
    try (Connection conn = BDconexao.getConnection()) {
        String sql = "SELECT * FROM passageiro";
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        
        DefaultTableModel model = (DefaultTableModel) tb.getModel();
        model.setRowCount(0); 
        
        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getInt("IdPassageiro"),
                rs.getString("nome"),    
                rs.getString("sexo"),
                rs.getInt("Idade"),
                rs.getInt("codigo_Postal"),
                rs.getString("transportadora_Aderida"),
            
            });
        }
    } catch (Exception e) {
       // JOptionPane.showMessageDialog(null, "Erro ao carregar tabela: " + e.getMessage());
    }
   // return tb;
}
    
    
    
    public void apagar (int idPassageiro){
        String sql = "DELETE FROM Passageiro WHERE idPassageiro = ?";
        try { 
         PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setInt(1, idPassageiro);
            ps.executeUpdate();
            ps.close();
        } catch (SQLException ex) {
            Logger.getLogger(PassageiroDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    public List<Passageiro> todos(){
        try {
            String sql = "SELECT * from passageiro";
            PreparedStatement ps = conexao.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            List<Passageiro> lista = new ArrayList<>();
            while(rs.next()){
                Passageiro p = new Passageiro();
                p.setIdPassageiro(rs.getInt("idPassageiro"));
                p.setNome(rs.getString("Nome"));
                String s = Character.toString(p.getSexo());
                ps.setString(3,s);
                p.setIdade(rs.getInt("Cidade"));
                p.setCodigoPostal(rs.getInt("Código Postal"));
                p.setTransportadoraAderida(rs.getString("Transportadora aderida"));
                lista.add(p);
            }
            return lista;
        } catch (SQLException ex){
            Logger.getLogger(PassageiroDAO.class.getName()).log(Level.SEVERE, null, ex);
            return new ArrayList<>();
        }
    }
    public JTable mostrarTabela(){
          JTable tb = new JTable();
          try {
             //  Class.forName("com.mysql.jdbc.Driver");
               this.conexao = BDconexao.getConnection();
               String sql = "SELECT * from Passageiro";
               PreparedStatement ps = conexao.prepareStatement(sql);
               ResultSet rs = ps.executeQuery();
               ResultSetMetaData rsmd = rs.getMetaData();
               DefaultTableModel model =(DefaultTableModel)tb.getModel();
               
               int cols = rsmd.getColumnCount();
               String [] colName = new String[cols];
               for (int i = 0; i < cols; i++) 
                  colName[i] = rsmd.getColumnName(i+1);
               
               model.setColumnIdentifiers(colName);
               
                String id,nome,sexo,idade,codigoPostal,transportadoraAderida;
                  while(rs.next()){
                      id = rs.getString(1);
                      nome = rs.getString(2);
                      sexo= rs.getString(3);
                      idade = rs.getString(4);
                      codigoPostal = rs.getString(5);
                      transportadoraAderida= rs.getString(6);
                      
                    String [] row = {id,nome,sexo,idade,codigoPostal,transportadoraAderida};
                    model.addRow(row);
                 }
                  ps.close();
              }
          
            catch(SQLException e){
               Logger.getLogger(PassageiroDAO.class.getName()).log(Level.SEVERE, null, e);
            } catch (ClassNotFoundException ex) {
               Logger.getLogger(PassageiroDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
          return tb;
    }
    
}
