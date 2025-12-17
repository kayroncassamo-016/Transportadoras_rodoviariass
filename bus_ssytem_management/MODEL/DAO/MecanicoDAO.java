
package bus_ssytem_management.MODEL.DAO;


import bus_ssytem_management.MODEL.negocio.Mecanico;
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

public class MecanicoDAO {
    private Connection conexao;
    
    public MecanicoDAO(){
        try {
            this.conexao = BDconexao.getConnection();
        } catch (SQLException ex) {
            Logger.getLogger(MecanicoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(MecanicoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    public void inserir(Mecanico mecanico){
        String sql = "INSERT INTO mecanico(idMecanico,nome,sexo,transportadora) VALUES(?,?,?,?)";
        try {
            PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setInt(1, mecanico.getIdMecanico());
            ps.setString(2, mecanico.getNome());
            String s = Character.toString(mecanico.getSexo());
            ps.setString(3,s);
            ps.setString(4, mecanico.getTransportadora());
            ps.executeUpdate();
            ps.close();
            } catch (SQLException ex){
            Logger.getLogger(MecanicoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    public void carregarTabelaMecanicos(JTable tb) {
    
    try (Connection conn = BDconexao.getConnection()) {
        String sql = "SELECT * FROM mecanico";
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        
        DefaultTableModel model = (DefaultTableModel) tb.getModel();
        model.setRowCount(0); // limpa a tabela antes de atualizar
        
        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getInt("IdMecanico"),
                rs.getString("nome"),
                rs.getString("transportadora"),
                rs.getString("sexo")
            });
        }
    } catch (Exception e) {
       // JOptionPane.showMessageDialog(null, "Erro ao carregar tabela: " + e.getMessage());
    }
   // return tb;
}
    
    
    public void actualizar(Mecanico mecanico) {
        try {
            String sql = "UPDATE mecanico SET  nome = ?, sexo = ?,transportadora = ?"
                    + " WHERE idMecanico = ?";
            PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setString(1, mecanico.getNome());
            String s = Character.toString(mecanico.getSexo());
            ps.setString(2,s);
            ps.setString(3, mecanico.getTransportadora());
            ps.setInt(4, mecanico.getIdMecanico());
            ps.executeUpdate();
            ps.close();
        } catch (SQLException ex) {
            Logger.getLogger(MecanicoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    public void apagar (int idMotorista){
        String sql = "DELETE FROM Mecanico WHERE idMecanico = ?";
        try{ 
         PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setInt(1, idMotorista);
            ps.executeUpdate();
            ps.close();
        } catch (SQLException ex) {
            Logger.getLogger(MecanicoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    public List<Mecanico> todos(){
        try {
            String sql = "SELECT * from mecanico";
            PreparedStatement ps = conexao.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            List<Mecanico> lista = new ArrayList<>();
            while(rs.next()){
                Mecanico mecanico = new Mecanico();
                ps.setInt(1, mecanico.getIdMecanico());
                ps.setString(2, mecanico.getNome());
               String s = Character.toString(mecanico.getSexo());
                ps.setString(3,s);
                ps.setString(4, mecanico.getTransportadora());
                lista.add(mecanico);
            }
            return lista;
            
        } catch (SQLException ex){
            Logger.getLogger(MecanicoDAO.class.getName()).log(Level.SEVERE, null, ex);
            return new ArrayList<>();
        }
    }
    public JTable mostrarTabela(){
          JTable tb = new JTable();
          try{
               this.conexao = BDconexao.getConnection();
               String sql = "SELECT * from mecanico";
               PreparedStatement ps = conexao.prepareStatement(sql);
               ResultSet rs = ps.executeQuery();
               ResultSetMetaData rsmd = rs.getMetaData();
               DefaultTableModel model =(DefaultTableModel)tb.getModel();
               
               int cols = rsmd.getColumnCount();
               String [] colName = new String[cols];
               for (int i = 0; i < cols; i++) 
                  colName[i] = rsmd.getColumnName(i+1);
               
               model.setColumnIdentifiers(colName);
               
                String idMotorista,Nome,Sexo,transportadora;
                    
                   while(rs.next()){
                      idMotorista = rs.getString(1);
                      Nome = rs.getString(2);
                      Sexo = rs.getString(3);
                      transportadora = rs.getString(4);
                      
                    String [] row = {idMotorista,Nome, Sexo ,transportadora};
                     model.addRow(row);
                }
                  ps.close();
            }
          
            catch(SQLException e){
               Logger.getLogger(MecanicoDAO.class.getName()).log(Level.SEVERE, null, e);
        } catch (ClassNotFoundException ex) {
               Logger.getLogger(MecanicoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
          return tb;
    }
    
}



