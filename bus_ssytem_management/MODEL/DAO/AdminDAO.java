
package bus_ssytem_management.MODEL.DAO;


import bus_ssytem_management.MODEL.negocio.Admin;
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

public class AdminDAO {
    private Connection conexao;
    
    public AdminDAO(){
        try {
            this.conexao = BDconexao.getConnection();
        } catch (SQLException ex) {
            Logger.getLogger(AdminDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AdminDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    public void inserir(Admin ad){
        String sql = "INSERT INTO Admin(passwordAdmin,email) VALUES(?,?)";
        try {
            PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setInt(1, ad.getPasswordAdmin());
            ps.setString(2, ad.getEmail());
            ps.executeUpdate();
            ps.close();
            } catch (SQLException ex){
            Logger.getLogger(AdminDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    public void actualizar(Admin ad) {
        try {
            String sql = "UPDATE Admin SET passwordAdmin = ?,email = ? "
                    + " WHERE passwordAdmin  = ?";
            PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setInt(1, ad.getPasswordAdmin());
            ps.setString(2, ad.getEmail());
            ps.executeUpdate();
            ps.close();
        } catch (SQLException ex) {
            Logger.getLogger(AdminDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    public void apagar (int Password){
        String sql = "DELETE FROM Admin WHERE passwordAdmin = ?";
        try{ 
         PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setInt(1,Password);
            ps.executeUpdate();
            ps.close();
        } catch (SQLException ex) {
            Logger.getLogger(AdminDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    public List<Admin> todos(){
        try {
            String sql = "SELECT * from admin";
            PreparedStatement ps = conexao.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            List<Admin> lista = new ArrayList<>();
            while(rs.next()){
                Admin ad = new Admin();
                ps.setInt(1, ad.getPasswordAdmin());
                ps.setString(2, ad.getEmail());
                lista.add(ad);
            }
            return lista;
            
        } catch (SQLException ex){
            Logger.getLogger(AdminDAO.class.getName()).log(Level.SEVERE, null, ex);
            return new ArrayList<>();
        }
    }
    public JTable mostrarTabela(){
          JTable tb = new JTable();
          try {
               this.conexao = BDconexao.getConnection();
               String sql = "SELECT * from Admin";
               PreparedStatement ps = conexao.prepareStatement(sql);
               ResultSet rs = ps.executeQuery();
               ResultSetMetaData rsmd = rs.getMetaData();
               DefaultTableModel model =(DefaultTableModel)tb.getModel();
               
               int cols = rsmd.getColumnCount();
               String [] colName = new String[cols];
               for (int i = 0; i < cols; i++) 
                  colName[i] = rsmd.getColumnName(i+1);
               
               model.setColumnIdentifiers(colName);
                          
                     String email,PasswordAdmin; 
                   while(rs.next()){
                      PasswordAdmin = rs.getString(1);
                      email = rs.getString(2);
                      
                    String [] row = {PasswordAdmin ,email};
                     model.addRow(row);
                }
                  ps.close();
            }
          
            catch(SQLException e){
               Logger.getLogger(AdminDAO.class.getName()).log(Level.SEVERE, null, e);
        } catch (ClassNotFoundException ex) {
               Logger.getLogger(AdminDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
          return tb;
    }
    
}



