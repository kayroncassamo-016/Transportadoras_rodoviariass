
package bus_ssytem_management.MODEL.DAO;


import bus_ssytem_management.MODEL.negocio.Motorista;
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

public class MotoristaDAO {
    private Connection conexao;
    
    public MotoristaDAO(){
        try {
            this.conexao = BDconexao.getConnection();
        } catch (SQLException ex) {
            Logger.getLogger(MotoristaDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(MotoristaDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    public void inserir(Motorista motorista){
        String sql = "INSERT INTO motorista(idMotorista,nome,sexo,transportadora) VALUES(?,?,?,?)";
        try {
            PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setInt(1, motorista.getIdMotorista());
            ps.setString(2, motorista.getNome());
            String s = Character.toString(motorista.getSexo());
            ps.setString(3,s);
            ps.setString(4, motorista.getTransportadora());
            ps.executeUpdate();
            ps.close();
            } catch (SQLException ex){
            Logger.getLogger(MotoristaDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    public void actualizar(Motorista motorista) {
        try {
            String sql = "UPDATE motorista SET  nome = ?, sexo = ?,transportadora = ?"
                    + " WHERE idMotorista = ?";
            PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setString(1, motorista.getNome());
            String s = Character.toString(motorista.getSexo());
            ps.setString(2,s);
            ps.setString(3, motorista.getTransportadora());
            ps.setInt(4, motorista.getIdMotorista());
            ps.executeUpdate();
            ps.close();
        } catch (SQLException ex) {
            Logger.getLogger(MotoristaDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public void carregarTabelaMecanicos(JTable tb) {
    
    try (Connection conn = BDconexao.getConnection()) {
        String sql = "SELECT * FROM motorista";
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        
        DefaultTableModel model = (DefaultTableModel) tb.getModel();
        model.setRowCount(0); 
        
        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getInt("IdMotorista"),
                rs.getString("nome"),    
                rs.getString("sexo"),
                rs.getString("transportadora")
            
            });
        }
    } catch (Exception e) {
       // JOptionPane.showMessageDialog(null, "Erro ao carregar tabela: " + e.getMessage());
    }
   // return tb;
}
    
    public void apagar (int idMotorista){
        String sql = "DELETE FROM Motorista WHERE idMotorista = ?";
        try{ 
         PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setInt(1, idMotorista);
            ps.executeUpdate();
            ps.close();
        } catch (SQLException ex) {
            Logger.getLogger(MotoristaDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    public List<Motorista> todos(){
        try {
            String sql = "SELECT * from motorista";
            PreparedStatement ps = conexao.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            List<Motorista> lista = new ArrayList<>();
            while(rs.next()){
                Motorista motorista = new Motorista();
                ps.setInt(1, motorista.getIdMotorista());
                ps.setString(2, motorista.getNome());
               String s = Character.toString(motorista.getSexo());
                ps.setString(3,s);
                ps.setString(4, motorista.getTransportadora());
                lista.add(motorista);
            }
            return lista;
            
        } catch (SQLException ex){
            Logger.getLogger(MotoristaDAO.class.getName()).log(Level.SEVERE, null, ex);
            return new ArrayList<>();
        }
    }
    public JTable mostrarTabela(){
          JTable tb = new JTable();
          try{
               this.conexao = BDconexao.getConnection();
               String sql = "SELECT * from motorista";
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
               Logger.getLogger(MotoristaDAO.class.getName()).log(Level.SEVERE, null, e);
        } catch (ClassNotFoundException ex) {
               Logger.getLogger(MotoristaDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
          return tb;
    }
    
}



