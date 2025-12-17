
package bus_ssytem_management.VIEW;
import javax.swing.*;
import java.awt.*;
import bus_ssytem_management.Controller.Passageiro_Controller;
import bus_ssytem_management.acessorios.RoundedBorder;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableModel;

public class PassageiroCadastrados implements ActionListener,MouseListener {
      
       JFrame frame;
       JButton btn3;
       JButton btn1;
       JTextField tf;
       JTextField tf2;
       JButton actualizar,voltar,salvar,apagar;
       JTable tb;
       Passageiro_Controller pcontroller = new Passageiro_Controller();
     public PassageiroCadastrados(){
         
          frame = new JFrame("");
          frame.setResizable(false);
          frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
          Toolkit tk = Toolkit.getDefaultToolkit();
          Dimension screenSize = tk.getScreenSize();
          int screenHeight = screenSize.height;
          int screenWidth = screenSize.width;
          frame.setLocation(screenWidth / 6, screenHeight / 8);
          
            Container main_container = frame.getContentPane(); 
                      main_container.setBackground(Color.WHITE);
            JPanel painelGeral = new JPanel(new BorderLayout()); 
                   painelGeral.setBackground(Color.WHITE);
                   GridBagConstraints gbc1 = new GridBagConstraints();
                                 gbc1.gridx = 0;
                                 gbc1.gridy = 0; 
                 
               JPanel painelTable = new JPanel(new GridLayout(1,1));
                      painelTable.setBorder(BorderFactory.createEmptyBorder(20, 60, 10, 10));
                      painelTable.setBackground(Color.WHITE); 
               tb = pcontroller.mostrarTabela();
               DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
                    centerRenderer.setHorizontalAlignment(JLabel.CENTER);
               tb.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
               tb.getColumnModel().getColumn(1).setCellRenderer(centerRenderer);
               tb.getColumnModel().getColumn(2).setCellRenderer(centerRenderer);
               tb.getColumnModel().getColumn(3).setCellRenderer(centerRenderer);
               tb.getColumnModel().getColumn(4).setCellRenderer(centerRenderer);
               tb.getColumnModel().getColumn(5).setCellRenderer(centerRenderer);
               
               tb.getColumnModel().getColumn(0).setPreferredWidth(95);
               tb.getColumnModel().getColumn(1).setPreferredWidth(150);
               tb.getColumnModel().getColumn(2).setPreferredWidth(90);
               tb.getColumnModel().getColumn(3).setPreferredWidth(90);
               tb.getColumnModel().getColumn(4).setPreferredWidth(100);
               tb.getColumnModel().getColumn(5).setPreferredWidth(200);
               tb.setRowHeight(40);
               tb.setEnabled(false);
               
               JTableHeader th = tb.getTableHeader();
                            th.setFont(new Font("Cascadia Mono",Font.BOLD,11));
                            th.setBackground(new Color(73,165,165));
               JScrollPane sp = new JScrollPane(tb);
                      sp.setPreferredSize(new Dimension(770,210));
                       painelTable.add(sp);
                       
                      JPanel Label = new JPanel ();
                             Label.setBackground(Color.WHITE);
               Label.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
               JLabel label = new JLabel("PASSAGEIROS CADASTRADOS");       
                      label.setFont(new Font("Cascadia Mono",Font.PLAIN,15));
                      Label.add(label);
                      JPanel butoes = new JPanel(new BorderLayout());
                             butoes.setBackground(Color.WHITE);
                             butoes.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
                             actualizar = new JButton("Actualizar");
                             salvar = new JButton("Salvar");
                             voltar = new JButton(new ImageIcon("src\\ICONS\\return.png"));
                             voltar.setBorder(new RoundedBorder(5));
                             voltar.setBackground(Color.WHITE);
                             apagar = new JButton("Apagar");
                             JPanel butoesSalvar_Actualizar = new JPanel(new FlowLayout());
                                    butoesSalvar_Actualizar.setBackground(Color.WHITE);
                                    butoesSalvar_Actualizar.add(salvar);
                                    butoesSalvar_Actualizar.add(actualizar);
                                    butoesSalvar_Actualizar.add(apagar);
                             salvar.addActionListener(this);
                             actualizar.addActionListener(this);
                             voltar.addActionListener(this);
                             apagar.addActionListener(this);
                             butoes.add(butoesSalvar_Actualizar,BorderLayout.EAST);
                             butoes.add(voltar,BorderLayout.WEST);
                             
                     JPanel painelRodape = new JPanel();
                            painelRodape.setBackground(Color.WHITE);
                            JLabel label2 = new JLabel("2022 © Copyright|SIGTROPA|All Rights Reserved");
                                   label2.setFont(new Font("Cascadia Mono",Font.BOLD,12));
                            painelRodape.add(label2);
                      JPanel painelAux = new JPanel(new BorderLayout());
                             painelAux.add(butoes,BorderLayout.NORTH);
                             painelAux.add(painelRodape,BorderLayout.SOUTH);
          painelGeral.add(painelTable,BorderLayout.CENTER);
          painelGeral.add(Label,BorderLayout.NORTH);
          painelGeral.add(painelAux,BorderLayout.SOUTH);
          main_container.add(painelGeral);
          
           frame.setSize(850,600);
           frame.setVisible(true);
     }
     public static void main(String[] args) {
        new PassageiroCadastrados();
    }
    
    @Override
    public void actionPerformed(ActionEvent ae) {
        if(ae.getSource()== voltar){
            frame.setVisible(false);
            new INTERFACE_menuPRINCIPAL();
        }
        if(ae.getSource()== actualizar){
            tb.setEnabled(true); 
            
        }
        if(ae.getSource()== salvar){
            tb.setEnabled(false); 
            TableModel tm = tb.getModel();
                for (int i = 0; i < tm.getRowCount(); i++) {
                  for (int j = 0; j < tm.getColumnCount(); j++) {
                      
        int selectedData1 = pcontroller.conversor ((String) tm.getValueAt(i, j));       
        String selectedData2 = (String) tm.getValueAt(i, j+1);
        String selectedData3 = (String) tm.getValueAt(i, j+2);
        int selectedData4 =  pcontroller.conversor ((String) tm.getValueAt(i, j+3));
        int selectedData5 =  pcontroller.conversor ((String) tm.getValueAt(i, j+4));
        String selectedData6 = (String) tm.getValueAt(i, j+5);
        
        pcontroller.actualizarPassageiro(selectedData1,selectedData2,selectedData3,selectedData4,selectedData5,selectedData6);
              break;
            }
         }
      }
      if(ae.getSource()== apagar){
          int IdPassageiro = Integer.parseInt(JOptionPane.showInputDialog("Seleccione o ID do passageiro que pretende apagar:" ));
           TableModel tm = tb.getModel();
                   
        for (int i = 0; i < tm.getRowCount(); i++) {
            Object value = tb.getValueAt(i, 0);

            int idTabela;
            
           
            if (value instanceof Integer) {
                idTabela = (Integer) value;
            } else {
                idTabela = pcontroller.conversor(value.toString());
            }

            if (IdPassageiro == idTabela) {
                pcontroller.remover(IdPassageiro);
                pcontroller.carregarTabela(tb);
                break;
            }
        }
      }
    }

    @Override
    public void mouseClicked(MouseEvent me) {
        
    }

    @Override
    public void mousePressed(MouseEvent me) {
        
    }

    @Override
    public void mouseReleased(MouseEvent me) {
        
    }

    @Override
    public void mouseEntered(MouseEvent me) {
        
    }

    @Override
    public void mouseExited(MouseEvent me) {
        
    }
}
