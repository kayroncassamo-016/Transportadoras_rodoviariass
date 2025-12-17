
package bus_ssytem_management.MODEL.DAO;


import bus_ssytem_management.MODEL.negocio.Viagem;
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

public class ViagemDAO {
    private Connection conexao;
    
    public ViagemDAO(){
        try {
            this.conexao = BDconexao.getConnection();
        } catch (SQLException ex) {
            Logger.getLogger(ViagemDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(ViagemDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    public void inserir(Viagem v){
        String sql = "INSERT INTO viagem(idTrajecto,trajecto,distanciaPercorrida,transportadora) VALUES(?,?,?,?)";
        try {
            PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setInt(1, v.getIdTrajecto());
            ps.setString(2, v.getTrajecto());
            ps.setFloat(3,v.getDistanciaPercorrida());
            ps.setString(4, v.getTransportadora());
            ps.executeUpdate();
            ps.close();
            } catch (SQLException ex){
            Logger.getLogger(ViagemDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public void carregarTabelaViagem(JTable tb) {
    
    try (Connection conn = BDconexao.getConnection()) {
        String sql = "SELECT * FROM viagem";
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        
        DefaultTableModel model = (DefaultTableModel) tb.getModel();
        model.setRowCount(0); // limpa a tabela antes de atualizar
        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getInt("IdTrajecto"),
                rs.getString("trajecto"),
                rs.getFloat("distanciaPercorrida"),
                rs.getString("transportadora")
            });
        }
    } catch (Exception e) {
       
    }
 
}
    
    public void actualizar(Viagem v) {
        try {
            String sql = "UPDATE viagem SET trajecto = ?, distanciaPercorrida = ?,transportadora = ?"
                    + " WHERE idTrajecto = ?";
            PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setString(1, v.getTrajecto());
            ps.setFloat(2,v.getDistanciaPercorrida());
            ps.setString(3, v.getTransportadora());
            ps.setInt(4, v.getIdTrajecto());
            ps.executeUpdate();
            ps.close();
        } catch (SQLException ex) {
            Logger.getLogger(ViagemDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    public void apagar (int idTrajecto){
        String sql = "DELETE FROM Viagem WHERE idTrajecto = ?";
        try{ 
         PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setInt(1, idTrajecto);
            ps.executeUpdate();
            ps.close();
        } catch (SQLException ex) {
            Logger.getLogger(ViagemDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    public List<Viagem> todos(){
        try {
            String sql = "SELECT * from viagem";
            PreparedStatement ps = conexao.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            List<Viagem> lista = new ArrayList<>();
            while(rs.next()){
                Viagem v = new Viagem();
                ps.setInt(1, v.getIdTrajecto());
                ps.setString(2, v.getTrajecto());
                ps.setFloat(3,v.getDistanciaPercorrida());
                ps.setString(4, v.getTransportadora());
                lista.add(v);
            }
            return lista;
            
        } catch (SQLException ex){
            Logger.getLogger(MecanicoDAO.class.getName()).log(Level.SEVERE, null, ex);
            return new ArrayList<>();
        }
    }
    public JTable mostrarTabela(){
          JTable tb = new JTable();
          try {
               this.conexao = BDconexao.getConnection();
               String sql = "SELECT * from viagem";
               PreparedStatement ps = conexao.prepareStatement(sql);
               ResultSet rs = ps.executeQuery();
               ResultSetMetaData rsmd = rs.getMetaData();
               DefaultTableModel model =(DefaultTableModel)tb.getModel();
               
               int cols = rsmd.getColumnCount();
               String [] colName = new String[cols];
               for (int i = 0; i < cols; i++) 
                  colName[i] = rsmd.getColumnName(i+1);
               
               model.setColumnIdentifiers(colName);
               
                String idTrajecto,trajecto,Distancia_a_Percorrer,transportadora;
                    
               
                //String [] rows = {idTrajecto,trajecto, Distancia_a_Percorrer ,transportadora};
                   while(rs.next()){
                      idTrajecto = rs.getString(1);
                      trajecto = rs.getString(2);
                      Distancia_a_Percorrer = rs.getString(3);
                      transportadora = rs.getString(4);
                      
                    String [] row = {idTrajecto,trajecto, Distancia_a_Percorrer ,transportadora};
                     model.addRow(row);
                }
                  ps.close();
            }
          
            catch(SQLException e){
               Logger.getLogger(ViagemDAO.class.getName()).log(Level.SEVERE, null, e);
        } catch (ClassNotFoundException ex) {
               Logger.getLogger(ViagemDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
          return tb;
    }
    /*
    public DefaultTableModel Model (){
        JTable tb = new JTable();
        DefaultTableModel model = null;
          try {
               this.conexao = BDconexao.getConnection();
               String sql = "SELECT * from viagem";
               PreparedStatement ps = conexao.prepareStatement(sql);
               ResultSet rs = ps.executeQuery();
               ResultSetMetaData rsmd = rs.getMetaData();
               model =(DefaultTableModel)tb.getModel();
               
               int cols = rsmd.getColumnCount();
               String [] colName = new String[cols];
               for (int i = 0; i < cols; i++) 
                  colName[i] = rsmd.getColumnName(i+1);
               
               model.setColumnIdentifiers(colName);
               
                String idTrajecto,trajecto,Distancia_a_Percorrer,transportadora;
                   while(rs.next()){
                      idTrajecto = rs.getString(1);
                      trajecto = rs.getString(2);
                      Distancia_a_Percorrer = rs.getString(3);
                      transportadora = rs.getString(4);
                      
                    String [] row = {idTrajecto,trajecto, Distancia_a_Percorrer ,transportadora};
                     model.addRow(row);
                }
                  ps.close();
            }
            catch(SQLException e){
               Logger.getLogger(ViagemDAO.class.getName()).log(Level.SEVERE, null, e);
        } catch (ClassNotFoundException ex) {
               Logger.getLogger(ViagemDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return model;
    }*/
    
}



