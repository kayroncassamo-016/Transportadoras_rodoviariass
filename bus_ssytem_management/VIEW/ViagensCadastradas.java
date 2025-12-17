
package bus_ssytem_management.VIEW;
import bus_ssytem_management.CONTROLLER.Viagem_Controller;
import bus_ssytem_management.acessorios.RoundedBorder;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableModel;

public class ViagensCadastradas implements ActionListener,MouseListener {
       
       JFrame frame;
       JButton btn3;
       JButton btn1,btnCadastro;
       JTextField tf,tf2,textF1,textF2,textF3;
       JButton actualizar,salvar,apagar,voltar;
       JTable tb;
       JComboBox cb;
       TableModel model;
       Viagem_Controller vController = new Viagem_Controller();
       
       //DefaultTableModel model2 = vController.model();
     public ViagensCadastradas(){
          frame = new JFrame("");
          frame.setResizable(false);
          frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
          Toolkit tk = Toolkit.getDefaultToolkit();
          Dimension screenSize = tk.getScreenSize();
          int screenHeight = screenSize.height;
          int screenWidth = screenSize.width;
          frame.setLocation(screenWidth / 20, screenHeight / 10);
          
            
            Container main_container = frame.getContentPane(); 
                      main_container.setBackground(Color.WHITE);
            JPanel painelGeral = new JPanel(new BorderLayout()); 
                   painelGeral.setBackground(Color.WHITE);
                   GridBagConstraints gbc1 = new GridBagConstraints();
                                 gbc1.gridx = 0;
                                 gbc1.gridy = 0; 
                 
               JPanel painelTable = new JPanel(new GridLayout(1,1));
                      painelTable.setBackground(Color.WHITE);
             tb = new JTable(); 
               tb = vController.mostrarTabela();
               DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
                    centerRenderer.setHorizontalAlignment(JLabel.CENTER);
               tb.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
               tb.getColumnModel().getColumn(1).setCellRenderer(centerRenderer);
               tb.getColumnModel().getColumn(2).setCellRenderer(centerRenderer);
               tb.getColumnModel().getColumn(3).setCellRenderer(centerRenderer);
               
               
               tb.getColumnModel().getColumn(0).setPreferredWidth(95);
               tb.getColumnModel().getColumn(1).setPreferredWidth(150);
               tb.getColumnModel().getColumn(2).setPreferredWidth(90);
               tb.getColumnModel().getColumn(3).setPreferredWidth(90);
              
               tb.setRowHeight(40);
               tb.setEnabled(false);
               JTableHeader th = tb.getTableHeader();
                            th.setFont(new Font("Cascadia Mono",Font.BOLD,11));
                            th.setBackground(new Color(73,165,165));
               JScrollPane sp = new JScrollPane(tb);
                      sp.setPreferredSize(new Dimension(770,210));
                       painelTable.add(sp);
              
                      JPanel Label = new JPanel();
                             Label.setBackground(Color.WHITE);
               Label.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
               JLabel label = new JLabel("VIAGENS CADASTRADAS");       
                      label.setFont(new Font("Cascadia Mono",Font.PLAIN,15));
                      Label.add(label);
                      JPanel butoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));
                             butoes.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
                             butoes.setBackground(Color.WHITE);
                             actualizar = new JButton("Actualizar");
                             salvar = new JButton("Gravar ");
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
                             butoes.add(butoesSalvar_Actualizar,gbc1);
                             JPanel btnVoltar = new JPanel(new BorderLayout());
                                    btnVoltar.setBackground(Color.WHITE);
                                    btnVoltar.add(voltar,BorderLayout.WEST);
                             painelTable.add(butoes);
            JPanel painelCadastro = new JPanel(new GridBagLayout());
                   painelCadastro.setBackground(Color.WHITE);
                   painelCadastro.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
                   GridBagConstraints gbc = new GridBagConstraints();
                   gbc.anchor = GridBagConstraints.FIRST_LINE_START;
                        gbc.gridx = 0;
                        gbc.insets = new Insets(15,5,5,5);
                        gbc.gridy = 0;
                        
                        
                    painelCadastro.add(new JLabel("ID: "),gbc); 
                     
                        gbc.gridx = 1;
                        gbc.gridy = 0; 
                        textF1 = new JTextField(15);
                        textF1.setText(Integer.toString(vController.gerarID()));
                        textF1.setEnabled(false);
                        
                    painelCadastro.add(textF1,gbc);
                        gbc.gridx = 0;
                        gbc.gridy = 1;
                    painelCadastro.add(new JLabel("Trajecto: "),gbc);
                        gbc.gridx = 1;
                        gbc.gridy = 1;
                        textF2 = new JTextField(15);
                       // textF2.setFont(new Font("Cascadia Mono",Font.ROMAN_BASELINE,12));
                        textF2.setText("");
                        textF2.addMouseListener(this);
                    painelCadastro.add(textF2,gbc);
                        gbc.gridx = 0;
                        gbc.gridy = 2;
                    painelCadastro.add(new JLabel("Distância a percorrer: "),gbc);
                        gbc.gridx = 1;
                        gbc.gridy = 2;
                        textF3 = new JTextField(15);
                        textF3.setText("");
                       // textF3.setFont(new Font("Cascadia Mono",Font.ROMAN_BASELINE,12));
                        textF3.addMouseListener(this);
                    painelCadastro.add(textF3,gbc);
                        gbc.gridx = 0;
                        gbc.gridy = 3;
                    painelCadastro.add(new JLabel("Transportadora: "),gbc);
                        gbc.gridx = 1;
                        gbc.gridy = 3;
                                    cb = new JComboBox();
                                    cb.setPreferredSize(new Dimension(168,20));
                                    cb.addItem("");
                                    cb.addItem("Nagi Investimentos");
                                    cb.addItem("CityLink");
                                    cb.addItem("Etrago");
                    painelCadastro.add(cb,gbc);
                        gbc.gridx = 1;
                        gbc.gridy = 4;
                        gbc.anchor = GridBagConstraints.SOUTHEAST;
                        btnCadastro = new JButton(new ImageIcon("src\\ICONS\\plusI.png"));
                        btnCadastro.setPreferredSize(new Dimension(115,30));
                        btnCadastro.setBackground(Color.WHITE);
                        btnCadastro.setText("Registar");
                        btnCadastro.addActionListener(this);
                    JPanel btnCadastroPainel = new JPanel(new BorderLayout());
                           btnCadastroPainel.add(btnCadastro,BorderLayout.EAST);
                           
                    painelCadastro.add(btnCadastroPainel,gbc);
                    
                 JPanel painelIcone = new JPanel(new BorderLayout());
                     JPanel labelPanel = new JPanel(new FlowLayout(FlowLayout.CENTER)); 
                         JLabel label1 = new JLabel("TRANSPORT TICKET");
                                label1.setFont(new Font("Cascadia Mono",Font.BOLD,15));
                                      labelPanel.add(label1);
                         JLabel labelImage = new JLabel(new ImageIcon("src\\ICONS\\TICKET-BUS.png")); 
                                JPanel labelPanel2 = new JPanel(new FlowLayout(FlowLayout.CENTER));
                                       labelPanel2.add(labelImage);
                    painelIcone.setBorder(BorderFactory.createLineBorder(new Color(229, 131, 92)));
                    painelIcone.add(labelPanel,BorderLayout.NORTH);
                    painelIcone.add(labelPanel2,BorderLayout.CENTER);
                             
                             
                             
                      JPanel painelRodape = new JPanel();
                            painelRodape.setBackground(Color.WHITE);
                            JLabel label2 = new JLabel("2022 © Copyright|SIGTROPA|All Rights Reserved");
                                   label2.setFont(new Font("Cascadia Mono",Font.BOLD,12));
                            painelRodape.add(label2);
                       JPanel painelAux = new JPanel(new BorderLayout());
                             painelAux.setBackground(Color.WHITE);
                             painelAux.add(butoes,BorderLayout.NORTH);
                             painelAux.add(painelRodape,BorderLayout.SOUTH);
                             
                      JPanel painelGeralAuxiliar = new JPanel(new BorderLayout()); 
                             painelGeralAuxiliar.setBackground(Color.WHITE);
                             painelGeralAuxiliar.add(painelGeral,BorderLayout.EAST);
                      JPanel painelCadastroAuxiliar = new JPanel(new BorderLayout());
                             painelCadastroAuxiliar.setBackground(Color.WHITE);
                             painelCadastroAuxiliar.setBorder(BorderFactory.createTitledBorder("Registar Viagem:"));
                             painelCadastroAuxiliar.add(painelCadastro,BorderLayout.NORTH);
                             painelCadastroAuxiliar.add(btnVoltar,BorderLayout.SOUTH);
                             
          painelGeral.add(painelTable,BorderLayout.CENTER);
          painelGeral.add(Label,BorderLayout.NORTH);
          painelGeral.add(painelAux,BorderLayout.SOUTH);
          
          main_container.add(painelGeralAuxiliar,BorderLayout.EAST);
          main_container.add(painelCadastroAuxiliar,BorderLayout.WEST);
          
           frame.setSize(1200,600);
           frame.setVisible(true);
     }
     public static void main(String[] args) {
        new ViagensCadastradas();
    }
    
    @Override
    public void actionPerformed(ActionEvent ae) {
        if(ae.getSource()==voltar){
            frame.setVisible(false);
            new INTERFACE_menuPRINCIPAL();
          }
        if(ae.getSource() == actualizar){
           tb.setEnabled(true); 
          }
        
        if(ae.getSource()== salvar){
            tb.setEnabled(false); 
            TableModel tm = tb.getModel();
                for (int i = 0; i < tm.getRowCount(); i++) {
                  for (int j = 0; j < tm.getColumnCount(); j++) {
                      
        int selectedData1 = (int) vController.conversorInt((String) tm.getValueAt(i, j));       
        String selectedData2 = (String) tm.getValueAt(i, j+1); 
        float selectedData3 =  vController.conversor ((String) tm.getValueAt(i, j+2));
        String selectedData4 = (String) tm.getValueAt(i, j+3);
       
        vController.actualizarViagem(selectedData1,selectedData2,selectedData3,selectedData4);
              break;
            }
         }
      }
      if(ae.getSource()== apagar){
          int IdTrajecto = Integer.parseInt(JOptionPane.showInputDialog("Seleccione o ID da viagem que pretende apagar:" ));
           TableModel tm = tb.getModel();
                for (int i = 0; i < tm.getRowCount(); i++) {
            Object value = tb.getValueAt(i, 0);

            int idTabela;
            
            if (value instanceof Integer) {
                idTabela = (Integer) value;
            } else {
                idTabela = (int) vController.conversorInt(value.toString());
            }

            if (IdTrajecto == idTabela) {
                vController.remover(IdTrajecto);
                vController.carregarTabela(tb);
                break;
            }
        }
           } if(ae.getSource() == btnCadastro) {
            if(!(textF1.getText().equals("") ||
               textF2.getText().equalsIgnoreCase("")
                  || textF3.getText().equalsIgnoreCase(""))){
                
                int convert1 = (int) vController.conversorInt(textF1.getText());
                float convert2 = vController.conversor(textF3.getText());
                
                vController.cadastrarViagem(convert1, textF2.getText(),convert2,(String)cb.getSelectedItem());
                vController.carregarTabela(tb);
               // DefaultTableModel model = (DefaultTableModel) tb.getModel();
               // model.addRow(new Object[]{convert1, textF2.getText(), convert2, (String)cb.getSelectedItem()});

                textF1.setText(Integer.toString(vController.gerarID()));
                textF2.setText(""); 
                textF3.setText("");
                cb.setSelectedItem("");
        
           }
            else {
                 if(textF2.getText().equalsIgnoreCase("")){
                        textF2.setText(vController.nomeTextFieldMessage());
                        textF2.setForeground(Color.RED);
                        textF2.setFont(new Font("Cascadia Mono",Font.ITALIC,11)); }
                 if(textF3.getText().equalsIgnoreCase("")){
                        textF3.setText(vController.distanciaTextFieldMessage());
                        textF3.setForeground(Color.RED);
                        textF3.setFont(new Font("Cascadia Mono",Font.ITALIC,11));
                }
            }
        }
    }

    @Override
    public void mouseClicked(MouseEvent me) {
         if(me.getSource() == textF2){
          if(textF2.getText().equalsIgnoreCase(vController.nomeTextFieldMessage())){
           textF2.setText(""); 
           textF2.setFont(new Font("Cascadia Mono",Font.ROMAN_BASELINE,12));
           textF2.setForeground(Color.BLACK);
          }
         }
          if(me.getSource() == textF3){
            if(textF3.getText().equalsIgnoreCase(vController.nomeTextFieldMessage())){
              textF3.setText(""); 
              textF3.setFont(new Font("Cascadia Mono",Font.ROMAN_BASELINE,12));
              textF3.setForeground(Color.BLACK);
           }}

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
       
    

  

