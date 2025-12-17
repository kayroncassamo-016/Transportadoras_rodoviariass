
package bus_ssytem_management.MODEL.DAO;

import bus_ssytem_management.MODEL.negocio.Bagagem;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.sql.ResultSetMetaData;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class BagagemDAO {
    private Connection conexao;
    
    public  BagagemDAO (){
        try {
            this.conexao = BDconexao.getConnection();
        } catch (SQLException ex) {
            Logger.getLogger(BagagemDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(BagagemDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    public boolean inserir(Bagagem b) {
    String sqlVerificar = "SELECT idPassageiro FROM passageiro WHERE idPassageiro = ?";
    String sqlInserir = "INSERT INTO bagagem(idBagagem, nome, idPassageiro, transportadora) VALUES(?, ?, ?, ?)";

    PreparedStatement psVerificar = null;
    PreparedStatement psInserir = null;
    ResultSet rs = null;

    try {
        psVerificar = conexao.prepareStatement(sqlVerificar);
        psVerificar.setInt(1, b.getIdPassageiro());
        rs = psVerificar.executeQuery();

        if (rs.next()) {
            // Passageiro encontrado → Inserir bagagem
            psInserir = conexao.prepareStatement(sqlInserir);
            psInserir.setInt(1, b.getIdBagagem());
            psInserir.setString(2, b.getNome());
            psInserir.setInt(3, b.getIdPassageiro());
            psInserir.setString(4, b.getTransportadora());

            psInserir.executeUpdate();
            //JOptionPane.showMessageDialog(null, "Bagagem registrada com sucesso!");
            return true;
        } else {
            // Passageiro não existe → Não inserir
            //JOptionPane.showMessageDialog(null, "Erro: passageiro com ID " + b.getIdPassageiro() + " não existe.");
            return false;
        }

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null, "Erro ao cadastrar bagagem: " + ex.getMessage());
    } finally {
        // Fechar recursos manualmente
        try {
            if (rs != null) rs.close();
            if (psVerificar != null) psVerificar.close();
            if (psInserir != null) psInserir.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao fechar conexões: " + e.getMessage());
        }
    }
    return false;
}

    
    /*public void inserir(Bagagem b){
        String sql = "INSERT INTO bagagem(idBagagem,nome,idPassageiro,transportadora) VALUES(?,?,?,?)";
        
        try {
            PreparedStatement ps = conexao.prepareStatement(sql);
            //PreparedStatement ps2 = conexao.prepareStatement(sql_2);
            
            ps.setInt(1, b.getIdBagagem());
            ps.setString(2, b.getNome());
            ps.setInt(3, b.getIdPassageiro());
            ps.setString(4,b.getTransportadora());
            ps.setInt(1, b.getIdBagagem());
            
            ps.executeUpdate();
            ps.close();
            } catch (SQLException ex){
            //Logger.getLogger(BagagemDAO.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar bagagem. Passageiro nao foi encontrado.");
        }
    }*/
    public void actualizar(Bagagem b) {
        try {
            String sql = "UPDATE bagagem SET nome = ?, idPassageiro = ?,transportadora = ?"
                    + " WHERE idBagagem = ?";
            PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setInt(1, b.getIdBagagem());
            ps.setString(2, b.getNome());
            ps.setInt(3, b.getIdPassageiro());
            ps.setString(4,b.getTransportadora());
            ps.executeUpdate();
            ps.close();
         } catch (SQLException ex) {
            Logger.getLogger(BagagemDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public void carregarTabelaBagagem(JTable tb) {
    
    try (Connection conn = BDconexao.getConnection()) {
        String sql = "SELECT * FROM bagagem";
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        
        DefaultTableModel model = (DefaultTableModel) tb.getModel();
        model.setRowCount(0); // limpa a tabela antes de atualizar
        
        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getInt("IdBagagem"),
                rs.getString("nome"),
                rs.getInt("IdPassageiro"),
                rs.getString("transportadora")
            });
        }
    } catch (Exception e) {
       // JOptionPane.showMessageDialog(null, "Erro ao carregar tabela: " + e.getMessage());
    }
   // return tb;
}
    
    
    public void apagar (int idBagagem){
        String sql = "DELETE FROM Bagagem WHERE idBagagem = ?";
        try { 
         PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setInt(1, idBagagem);
            ps.executeUpdate();
            ps.close();
        } catch (SQLException ex) {
            Logger.getLogger(BagagemDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    public JTable mostrarTabela(){
          JTable tb = new JTable();
          try {
             //  Class.forName("com.mysql.jdbc.Driver");
               this.conexao = BDconexao.getConnection();
               String sql = "SELECT * from Bagagem";
               PreparedStatement ps = conexao.prepareStatement(sql);
               ResultSet rs = ps.executeQuery();
               ResultSetMetaData rsmd = rs.getMetaData();
               DefaultTableModel model =(DefaultTableModel)tb.getModel();
               
               int cols = rsmd.getColumnCount();
               String [] colName = new String[cols];
               for (int i = 0; i < cols; i++) 
                  colName[i] = rsmd.getColumnName(i+1);
               
               model.setColumnIdentifiers(colName);
               
                String id,nome,idPassageiro,transportadora;
                  while(rs.next()){
                      id = rs.getString(1);
                      nome = rs.getString(2);
                      idPassageiro = rs.getString(3);
                      transportadora = rs.getString(4);
                    String [] row = {id,nome,idPassageiro,transportadora};
                    model.addRow(row);
                 }
                  ps.close();
              }
          
            catch(SQLException e){
               Logger.getLogger(BagagemDAO.class.getName()).log(Level.SEVERE, null, e);
            } catch (ClassNotFoundException ex) {
               Logger.getLogger(BagagemDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
          return tb;
    }
    
}
