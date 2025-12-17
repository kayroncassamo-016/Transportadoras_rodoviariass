
package bus_ssytem_management.VIEW;

import bus_ssytem_management.CONTROLLER.AdminController;
import bus_ssytem_management.acessorios.RoundedBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableModel;

public class INTERFACE_menuPRINCIPAL implements MouseListener,ActionListener {
    JButton btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9, btn10, btn11, butao1, butao2,
     butao3,butao4,butao5,butao6;
    JFrame frame ;
    JPanel painelGeral, painelLateral,pContaAdministrador,pAdicionardmin, pAddAdmin,pContaAdmin;
    Container main_container;
    JTable tb;
    TableModel model;
    JPanel painelTable;
    AdminController aController = new AdminController(); 
     JTextField tf5 ;
     JPasswordField tf6;
    public INTERFACE_menuPRINCIPAL(){
            frame = new JFrame("");
            frame.setResizable(false);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            
            
         Toolkit tk = Toolkit.getDefaultToolkit();
          Dimension screenSize = tk.getScreenSize();
          int screenHeight = screenSize.height;
          int screenWidth = screenSize.width;
          frame.setLocation(screenWidth / 20, screenHeight / 20);
         
            
            main_container = frame.getContentPane(); 
            
            painelGeral = new JPanel(new BorderLayout());
                JPanel painel1 = new JPanel(new GridBagLayout());
                      GridBagConstraints gbc = new GridBagConstraints();
                             gbc.anchor = GridBagConstraints.FIRST_LINE_START;
                             gbc.insets = new Insets(5,10,10,10);
                       painel1.setBorder(BorderFactory.createTitledBorder("Serviços")); 
                            btn1 = new JButton(new ImageIcon("src\\ICONS\\transport.png"));
                            btn1.setPreferredSize(new Dimension(200,150));
                            btn1.setBorder(new RoundedBorder(20));
                            btn1.addMouseListener(this);
                            btn1.addActionListener(this);
                             gbc.gridx = 0;
                             gbc.gridy = 0;
                          painel1.add(btn1,gbc);
                            btn2 = new JButton(new ImageIcon("src\\ICONS\\vehicle.png"));
                            btn2.setPreferredSize(new Dimension(200,150));
                            btn2.setBorder(new RoundedBorder(20));
                            btn2.addActionListener(this);
                             gbc.gridx = 1;
                             gbc.gridy = 0;
                              btn2.addMouseListener(this);
                          painel1.add(btn2,gbc);
                          
                           btn3 = new JButton(new ImageIcon("src\\ICONS\\mtDriver.png"));
                           btn3.setPreferredSize(new Dimension(200,150));
                           btn3.setBorder(new RoundedBorder(20));
                           btn3.addActionListener(this);
                             gbc.gridx = 2;
                             gbc.gridy = 0;
                              btn3.addMouseListener(this);
                          painel1.add(btn3,gbc);
                   
                        btn4 = new JButton(new ImageIcon("src\\ICONS\\mecIcon.png"));
                        btn4.addActionListener(this);
                        btn4.setPreferredSize(new Dimension(200,150));
                        btn4.setBorder(new RoundedBorder(20));
                          gbc.gridx = 3;
                          gbc.gridy = 0;
                           btn4.addMouseListener(this);
                        painel1.add(btn4,gbc); 
            ////////////////////****LINHA 2*******///////////////////////////////
                          gbc.insets = new Insets(0,5,5,5);
                          gbc.anchor = GridBagConstraints.CENTER;
                          gbc.gridx = 0;
                          gbc.gridy = 1;
                JLabel label1 = new JLabel("Transportadoras");
                       label1.setFont(new Font("Cascadia Mono",Font.BOLD,12));
                       painel1.add(label1,gbc); 
                          gbc.gridx = 1;
                          gbc.gridy = 1;
                JLabel label2 = new JLabel("Machimbombos");
                       label2.setFont(new Font("Cascadia Mono",Font.BOLD,12));
                       painel1.add(label2,gbc); 
                          gbc.gridx = 2;
                          gbc.gridy = 1;
                JLabel label3 = new JLabel("Motoristas");
                       label3.setFont(new Font("Cascadia Mono",Font.BOLD,12));
                       painel1.add(label3,gbc);
                          gbc.gridx = 3;
                          gbc.gridy = 1;
                JLabel label4 = new JLabel("Mecânicos");
                       label4.setFont(new Font("Cascadia Mono",Font.BOLD,12));
                       painel1.add(label4,gbc);
            /******************************FIM DO PAINEL1******************/
            JPanel painel2 = new JPanel(new GridBagLayout());
                      GridBagConstraints gbc1 = new GridBagConstraints();
                             gbc1.anchor = GridBagConstraints.FIRST_LINE_START;
                             gbc1.insets = new Insets(4,10,10,10);
                       painel2.setBorder(BorderFactory.createTitledBorder("Viagens")); 
                     btn5 = new JButton(new ImageIcon("src\\ICONS\\v.png"));
                            btn5.setPreferredSize(new Dimension(420,150));
                             gbc1.gridx = 0;
                             gbc1.gridy = 0;
                              btn5.addMouseListener(this);
                              btn5.addActionListener(this);
                              btn5.setBorder(new RoundedBorder(10));
                          painel2.add(btn5,gbc1);
                          
                            btn8 = new JButton(new ImageIcon("src\\ICONS\\pass.png"));
                            btn8.setPreferredSize(new Dimension(420,150));
                            btn8.setBorder(new RoundedBorder(20));
                             gbc1.gridx = 1;
                             gbc1.gridy = 0;
                              btn8.addMouseListener(this);
                              btn8.addActionListener(this);
                          painel2.add(btn8,gbc1);
                          
                ////////////////////****LINHA 2*******///////////////////////////////
                          gbc1.insets = new Insets(0,5,5,5);
                          gbc1.anchor = GridBagConstraints.CENTER;
                          gbc1.gridx = 0;
                          gbc1.gridy = 1;
                JLabel label5 = new JLabel("Viagens Disponíveis ");
                       label5.setFont(new Font("Cascadia Mono",Font.BOLD,12));
                       painel2.add(label5,gbc1); 
                          gbc1.gridx = 1;
                          gbc1.gridy = 1;
                JLabel label8 = new JLabel("Ver Passageiros");
                       label8.setFont(new Font("Cascadia Mono",Font.BOLD,12));
                       painel2.add(label8,gbc1);           
                          
        /********************************FimPainel 2*******************************************/              
                    JPanel painel3 = new JPanel(new GridBagLayout());
                      GridBagConstraints gbc2 = new GridBagConstraints();
                             gbc2.anchor = GridBagConstraints.FIRST_LINE_START;
                             gbc2.insets = new Insets(10,10,10,10);
                       painel3.setBorder(BorderFactory.createTitledBorder("Passageiros")); 
                          
                        btn9 = new JButton(new ImageIcon("src\\ICONS\\passPlus.png"));
                            btn9.setPreferredSize(new Dimension(420,150));
                            btn9.setBorder(new RoundedBorder(20));
                             gbc2.gridx = 0;
                             gbc2.gridy = 0;
                             btn9.addMouseListener(this);
                             btn9.addActionListener(this);
                          painel3.add(btn9,gbc2);
                         btn11 = new JButton(new ImageIcon("src\\ICONS\\bagagem.png"));
                            btn11.setPreferredSize(new Dimension(420,150));
                             gbc2.gridx = 1;
                             gbc2.gridy = 0;
                            btn11.addMouseListener(this);
                            btn11.addActionListener(this);
                            btn11.setBorder(new RoundedBorder(20));
                          painel3.add(btn11,gbc2);
                    //*/    
               ////////////////////****LINHA 2*******///////////////////////////////
                          gbc2.insets = new Insets(0,5,5,5);
                          gbc2.anchor = GridBagConstraints.CENTER;
                          
                          gbc2.gridx = 0;
                          gbc2.gridy = 1;
                JLabel label9 = new JLabel("Adicionar Passageiro");
                       label9.setFont(new Font("Cascadia Mono",Font.BOLD,12));
                       painel3.add(label9,gbc2); 
                          gbc2.gridx = 1;
                          gbc2.gridy = 1;
                JLabel label12 = new JLabel("Bagagens");
                       label12.setFont(new Font("Cascadia Mono",Font.BOLD,12));
                       painel3.add(label12,gbc2);     
                       
         painelLateral = new JPanel(new BorderLayout());
               painelLateral.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
                  GridBagConstraints gbc3 = new GridBagConstraints();
                       gbc3.gridx = 0;
                       gbc3.gridy = 0;
                    JLabel lB = new JLabel(new ImageIcon("ImageIcon.png")); 
                    JLabel lB1 = new JLabel("Bem-Vindo,");
                    JLabel lB2 = new JLabel("Caro Administrador do SIGTROPA!");
                    JLabel lB3 = new JLabel("© Copyright,2022|SIGTROPA|All Rights Reserved");
                           lB1.setFont(new Font("Cascadia Mono",Font.PLAIN,12));  
                           lB2.setFont(new Font("Cascadia Mono",Font.PLAIN,12)); 
                           lB3.setFont(new Font("Cascadia Mono",Font.PLAIN,12));
                           JPanel painelAux = new JPanel(new GridBagLayout());
                           painelAux.add(lB,gbc3);
                           gbc3.gridx = 0;
                           gbc3.gridy = 1; painelAux.add(lB1,gbc3);
                           gbc3.gridx = 0;
                           gbc3.gridy = 2;
                           painelAux.add(lB2,gbc3);
                           
                           gbc3.gridx = 0;
                           gbc3.gridy = 4;
                           JPanel painelAux2 = new JPanel(new GridLayout(4,1,3,10));
                                  butao1 = new JButton("Home");
                                  butao1.setBackground(new Color(210, 241, 205));
                                  butao1.setBorder(new RoundedBorder(20));
                                  butao1.addActionListener(this);
                                  butao3 = new JButton("Administradores");
                                  butao3.setBorder(new RoundedBorder(20));
                                  butao3.setContentAreaFilled(false);
                                  butao3.addActionListener(this);
                                 
                                  butao6 = new JButton("Sair");
                                         butao6.setBorder(new RoundedBorder(20));
                                         butao6.setContentAreaFilled(false);
                                         butao6.addActionListener(this);
                                         butao1.setPreferredSize(new Dimension(295,50)); 
                                         
                                  painelAux2.add(butao1);
                                  painelAux2.add(butao3);
                                  painelAux2.add(butao6);
                                  JPanel painelAux3 = new JPanel();
                                         painelAux3.add(painelAux2);
                           painelLateral.add(painelAux,BorderLayout.NORTH);
                           painelLateral.add(painelAux3,BorderLayout.CENTER);
                           painelLateral.add(lB3,BorderLayout.SOUTH);
                      
           painelGeral.add(painel1,BorderLayout.NORTH);
           painelGeral.add(painel2,BorderLayout.CENTER);
           painelGeral.add(painel3,BorderLayout.SOUTH);
           main_container.add(painelGeral,BorderLayout.EAST);  
           main_container.add(painelLateral,BorderLayout.WEST);
           frame.pack();
           frame.setVisible(true);    
    
    //painelContaAdministrador
         pContaAdministrador = new JPanel(new GridBagLayout());
         pContaAdministrador.setBackground(new Color(223,236,233));
         pContaAdministrador.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
         pAdicionardmin =  new JPanel(new BorderLayout());
          pAdicionardmin.setBorder(BorderFactory.createTitledBorder("Cadastro do Administrador")); 
               GridBagConstraints gbc5 = new GridBagConstraints();
                     
                     gbc5.gridx = 0;
                     gbc5.gridy = 0;
                     gbc5.insets = new Insets(10,50,10,5);
                     gbc5.ipady = 10;
                         
                     JLabel lTitulo1 = new JLabel("LOGIN FORM");
                   
                            lTitulo1.setFont(new Font("Cascadia Mono",Font.BOLD,20));
                            JPanel painel7 = new JPanel(new BorderLayout()); ;
                                   painel7.add(lTitulo1,BorderLayout.NORTH);
                      pContaAdministrador.add(painel7,gbc5);  
                      gbc5.gridx = 0;
                      gbc5.gridy = 1;
                                  
                        JLabel lSubTitulo1 = new JLabel("Cadastro do Administrador");
                                JPanel painel8 = new JPanel(new BorderLayout()); ;
                        lSubTitulo1.setFont(new Font("Cascadia Mono",Font.ROMAN_BASELINE,15));
                                     painel8.add(lSubTitulo1,BorderLayout.NORTH);
                                     painel7.setBackground(new Color(0,0,0,0));
                                     painel8.setBackground(new Color(0,0,0,0));
                                painel7.add(painel8,BorderLayout.CENTER);
                        
                             pContaAdministrador.add(painel7,gbc5);
                            
                    gbc5.gridx = 0;
                    gbc5.gridy = 2;  
           
                    JPanel flowLayout3 = new JPanel(new FlowLayout());
                                flowLayout3.add(new JLabel(new ImageIcon("src\\ICONS\\password-icon-image.png")),BorderLayout.CENTER);
                                  tf5 = new JTextField(15);
                          tf5.setText("Email");
                          tf5.setEnabled(false);
                          tf5.addMouseListener(this);
                flowLayout3.add(tf5);
                flowLayout3.setBackground(new Color(0,0,0,0));
                 pContaAdministrador.add(flowLayout3,gbc5);
                    JPanel flowLayout4 = new JPanel(new FlowLayout()); 
                    gbc5.gridx = 0;
                    gbc5.gridy = 3;  
                           flowLayout4.add(new JLabel(new ImageIcon("src\\ICONS\\LOCK.png")),BorderLayout.CENTER);
                               tf6 = new JPasswordField(15); 
                                      tf6.setEnabled(false);
                                      tf6.setText("Password");
                                      tf6.setEchoChar(tf6.isEnabled()? (Character)  UIManager.get("PasswordField.echoChar"):'\u0000');
                                      tf6.addMouseListener(this);
                           flowLayout4.add(tf6);
                           flowLayout4.setBackground(new Color(0,0,0,0));

                           pContaAdministrador.add(flowLayout4,gbc5);
                                gbc5.gridx = 1;
                                gbc5.gridy = 4;

                                tb = new JTable(); 
                                tb = aController.mostrarTabela();
                                DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
                                     centerRenderer.setHorizontalAlignment(JLabel.CENTER);
                                tb.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
                                tb.getColumnModel().getColumn(1).setCellRenderer(centerRenderer);

                                tb.getColumnModel().getColumn(0).setPreferredWidth(200);
                                tb.getColumnModel().getColumn(1).setPreferredWidth(200);
                                painelTable = new JPanel();
                                tb.setRowHeight(40);
                                tb.setEnabled(false);
                                model = tb.getModel();
                                JTableHeader th = tb.getTableHeader();
                                             th.setFont(new Font("Cascadia Mono",Font.BOLD,11));
                                JScrollPane sp = new JScrollPane(tb);
                                       sp.setPreferredSize(new Dimension(880,100));
                                        painelTable.add(sp);
                                
                           pAdicionardmin.add(pContaAdministrador,BorderLayout.NORTH);
                           pAdicionardmin.add(painelTable,BorderLayout.CENTER);
                           
       
    }
    
    public static void main(String[] args) {
        new INTERFACE_menuPRINCIPAL();
    }
    @Override
    public void actionPerformed(ActionEvent ae) {
        
        if(ae.getSource() == btn1){
            frame.setVisible(false);
             new Transportadoras();
        }
        if(ae.getSource() == butao1){
              painelGeral.setVisible(true);
              painelLateral.setVisible(true);
              butao3.setContentAreaFilled(false);
              butao6.setContentAreaFilled(false);
              butao1.setContentAreaFilled(true);
              butao1.setBackground(new Color(210, 241, 205));
        }
       if(ae.getSource() == butao2){
              main_container.remove(pAdicionardmin);
              pAdicionardmin.setVisible(false);
              painelGeral.setVisible(false);
              painelLateral.setVisible(true);
 
              butao1.setContentAreaFilled(false);
              butao3.setContentAreaFilled(false);
              butao6.setContentAreaFilled(false); 
       }
        if(ae.getSource() == butao3){ 
              main_container.add(pAdicionardmin);
              pAdicionardmin.setVisible(true);
              butao3.setContentAreaFilled(true);
              butao3.setBackground(new Color(210, 241, 205));
              painelGeral.setVisible(false);
              painelLateral.setVisible(true);
              butao1.setContentAreaFilled(false);
              butao6.setContentAreaFilled(false);
        }
        if(ae.getSource() == butao4){
              painelGeral.setVisible(false);
              painelLateral.setVisible(true);
              butao1.setContentAreaFilled(false);
              butao3.setContentAreaFilled(false);
              butao6.setContentAreaFilled(false);
             
        }
        if(ae.getSource() == btn2){
            new MachimbombosCadastrados();
            frame.setVisible(false);
        }
         if(ae.getSource() == btn3){
            new MotoristasCadastrados();
            frame.setVisible(false);
        }
          if(ae.getSource() == btn4){
            new MecanicosCadastrados();
            frame.setVisible(false);
        }
           if(ae.getSource() == btn5){
            new ViagensCadastradas();
            frame.setVisible(false);
        }
        if(ae.getSource() == butao6) {
              butao6.setBackground(new Color(210, 241, 205));
              new INTERFACE2_PROJECTO();
              frame.setVisible(false);
        }
        if(ae.getSource() == btn8){
            frame.setVisible(false);
            new PassageiroCadastrados();
        }
        if(ae.getSource() == btn9){
            frame.setVisible(false);
            new AdicionarPassageiro();
        }
        if(ae.getSource() == btn11){
            frame.setVisible(false);
            new BagagensCadastradas();
        }
        
}    
    @Override
    public void mouseClicked(MouseEvent me) {
       if(me.getSource() == btn1){
          btn1.setBackground(Color.ORANGE);
        } 
       if(me.getSource() == btn2){
           btn2.setBackground(Color.ORANGE);
       }
        if(me.getSource() == btn3){
           btn3.setBackground(Color.ORANGE);
       }
        if(me.getSource() == btn4){
           btn4.setBackground(Color.ORANGE);
       }
        if(me.getSource() == btn5){
           btn5.setBackground(Color.ORANGE);
       }
        if(me.getSource() == btn6){
           btn6.setBackground(Color.ORANGE);
       }
        if(me.getSource() == btn7){
           btn7.setBackground(Color.ORANGE);
       }
        if(me.getSource() == btn8){
           btn8.setBackground(Color.ORANGE);
       }
        if(me.getSource() == btn9){
           btn9.setBackground(Color.ORANGE);
       }
        if(me.getSource() == btn10){
           btn10.setBackground(Color.ORANGE);
       }
        if(me.getSource() == btn11){
           btn11.setBackground(Color.ORANGE);
       }
       
    }
    @Override
    public void mousePressed(MouseEvent me) {
           
    }
    
    @Override
    public void mouseReleased(MouseEvent me) {
        
    }
    @Override
    public void mouseEntered(MouseEvent me) {
        if(me.getSource() == btn1){
           btn1.setSize(210,160);
        }
         if(me.getSource() == btn2){
           btn2.setSize(210,160);
        }
         if(me.getSource() == btn3){
           btn3.setSize(210,160);
        }
         if(me.getSource() == btn4){
           btn4.setSize(210,160);
        } 
         if(me.getSource() == btn5){
           btn5.setSize(430,160);
        }
         if(me.getSource() == btn6){
           btn6.setSize(430,160);
        } 
         if(me.getSource() == btn7){
           btn7.setSize(430,160);
        }
         if(me.getSource() == btn8){
           btn8.setSize(430,160);
        }
         if(me.getSource() == btn9){
           btn9.setSize(430,160);
        }
         if(me.getSource() == btn10){
           btn10.setSize(210,160);
        }
         if(me.getSource() == btn11){
           btn11.setSize(430,160);
        }
        
    }

    @Override
    public void mouseExited(MouseEvent me) {
        if(me.getSource() == btn1){
            btn1.setSize(200,150);
            btn1.setBackground(Color.LIGHT_GRAY);
        }
        if(me.getSource() == btn2){
           btn2.setSize(200,150);
           btn2.setBackground(Color.LIGHT_GRAY);
        }
        if(me.getSource() == btn3){
           btn3.setSize(200,150);
           btn3.setBackground(Color.LIGHT_GRAY);
        }
        if(me.getSource() == btn4){
           btn4.setSize(200,150);
           btn4.setBackground(Color.LIGHT_GRAY);
        }
        if(me.getSource() == btn5){
           btn5.setSize(420,150);
           btn5.setBackground(Color.LIGHT_GRAY);
        }
        if(me.getSource() == btn6){
           btn6.setSize(420,150);
           btn6.setBackground(Color.LIGHT_GRAY);
        }
        if(me.getSource() == btn7){
           btn7.setSize(420,150);
           btn7.setBackground(Color.LIGHT_GRAY);
        }
        if(me.getSource() == btn8){
           btn8.setSize(420,150);
           btn8.setBackground(Color.LIGHT_GRAY);
        }
        if(me.getSource() == btn9){
           btn9.setSize(420,150);
           btn9.setBackground(Color.LIGHT_GRAY);
        }
        if(me.getSource() == btn10){
           btn10.setSize(200,150);
           btn10.setBackground(Color.LIGHT_GRAY);
        }
        if(me.getSource() == btn11){
           btn11.setSize(420,150);
           btn11.setBackground(Color.LIGHT_GRAY);
        }
    }
  
}