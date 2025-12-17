
package bus_ssytem_management.MODEL.DAO;

import bus_ssytem_management.MODEL.negocio.Machimbombo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.sql.ResultSetMetaData;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class MachimbomboDAO {
    private Connection conexao;
    
    public MachimbomboDAO(){
        try {
            this.conexao = BDconexao.getConnection();
        } catch (SQLException ex) {
            Logger.getLogger(MachimbomboDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(MachimbomboDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    public void inserir(Machimbombo machimbombo){
        String sql = "INSERT INTO machimbombo(matricula,capacidade_lotacao,transportadora) VALUES(?,?,?)";
        try {
            PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setString(1, machimbombo.getMatricula());
            ps.setInt(2, machimbombo.getCapacidade_lotacao());
            ps.setString(3, machimbombo.getTransportadora());
            ps.executeUpdate();
            ps.close();
            } catch (SQLException ex){
            Logger.getLogger(MachimbomboDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        ///carregarTabelaMachimbombos();
    }
    

public void carregarTabelaMachimbombos(JTable tb) {
    
    try (Connection conn = BDconexao.getConnection()) {
        String sql = "SELECT * FROM machimbombo";
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        
        DefaultTableModel model = (DefaultTableModel) tb.getModel();
        model.setRowCount(0); // limpa a tabela antes de atualizar
        
        while (rs.next()) {
            
            model.addRow(new Object[]{
                rs.getString("matricula"),
                rs.getString("transportadora"),
                rs.getInt("capacidade_lotacao")
            });
        }
    } catch (Exception e) {
       // JOptionPane.showMessageDialog(null, "Erro ao carregar tabela: " + e.getMessage());
    }
   // return tb;
}

    
    
    
    
    public void actualizar(Machimbombo machimbombo) {
        try {
            String sql = "UPDATE machimbombo SET matricula =?, capacidade_lotacao = ?,transportadora = ?"
                    + " WHERE matricula = ?";
            PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setString(1, machimbombo.getMatricula());
            ps.setInt(2, machimbombo.getCapacidade_lotacao());
            ps.setString(3, machimbombo.getTransportadora());
            ps.setString(4, machimbombo.getMatricula());
            ps.executeUpdate();
            ps.close();
        } catch (SQLException ex) {
            Logger.getLogger(MachimbomboDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    public void apagar (String matricula){
        String sql = "DELETE FROM Machimbombo WHERE matricula = ?";
        try{ 
         PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setString(1, matricula);
            ps.executeUpdate();
            ps.close();
        } catch (SQLException ex) {
            Logger.getLogger(MachimbomboDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    public List<Machimbombo> todos(){
        try {
            String sql = "SELECT * from machimbombo";
            PreparedStatement ps = conexao.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            List<Machimbombo> lista = new ArrayList<>();
            while(rs.next()){
                Machimbombo machimbombo = new Machimbombo();
                ps.setString(1, machimbombo.getMatricula());
                ps.setInt(2, machimbombo.getCapacidade_lotacao());
                ps.setString(3, machimbombo.getTransportadora());
                lista.add(machimbombo);
            }
            return lista;
            
        } catch (SQLException ex){
            Logger.getLogger(MachimbomboDAO.class.getName()).log(Level.SEVERE, null, ex);
            return new ArrayList<>();
        }
    }
    public JTable mostrarTabela(){
          JTable tb = new JTable();
          try {
               this.conexao = BDconexao.getConnection();
               String sql = "SELECT * from machimbombo";
               PreparedStatement ps = conexao.prepareStatement(sql);
               ResultSet rs = ps.executeQuery();
               ResultSetMetaData rsmd = rs.getMetaData();
               DefaultTableModel model =(DefaultTableModel)tb.getModel();
               
               int cols = rsmd.getColumnCount();
               String [] colName = new String[cols];
               for (int i = 0; i < cols; i++) 
                  colName[i] = rsmd.getColumnName(i+1);
               
               model.setColumnIdentifiers(colName);
               
                String matricula,capacidade_lotacao,transportadora;
                    
                   while(rs.next()){
                      matricula = rs.getString(1);
                      capacidade_lotacao = rs.getString(2);
                      transportadora = rs.getString(3);
                      
                    String [] row = {matricula,capacidade_lotacao,transportadora};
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

