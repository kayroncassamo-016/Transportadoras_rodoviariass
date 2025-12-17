package bus_ssytem_management.VIEW;

import bus_ssytem_management.Controller.Passageiro_Controller;
import bus_ssytem_management.acessorios.DateChooser;
import static com.sun.javafx.tk.Toolkit.getToolkit;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.*;

public class AdicionarPassageiro implements ActionListener,KeyListener,MouseListener{
       JFrame frame;
       JButton btn3,btnDateChooser,btnTimeChooser;  
       JButton btn1,btn4,btn5,btn6,btn7;
       JTextField tf,tf2,tf3,tf4,tf6,tf7,textF,textIdade;
       JRadioButton M,F; ;
       JComboBox cb,cbx1,cbx2;
       ButtonGroup btn,btng ;
       
       Passageiro_Controller pc;
       
       JCheckBox[] checkBoxes1 = {new JCheckBox("A1"),new JCheckBox("A2"),
       new JCheckBox("A3"),new JCheckBox("A4"),new JCheckBox("A5"),new JCheckBox("A6"),new JCheckBox("A7"),
       new JCheckBox("A8"),new JCheckBox("A9"),new JCheckBox("A10"),new JCheckBox("A11"),new JCheckBox("A12"),
       new JCheckBox("A13"),new JCheckBox("A14"),new JCheckBox("A15"),new JCheckBox("A16"),new JCheckBox("A17"),
       new JCheckBox("A18"),new JCheckBox("A19"),new JCheckBox("A20")};
       
    public AdicionarPassageiro(){
       
            btng = new ButtonGroup();
            btng.add(checkBoxes1[0]);
            btng.add(checkBoxes1[1]);
            btng.add(checkBoxes1[2]);
            btng.add(checkBoxes1[3]);
            btng.add(checkBoxes1[4]);
            btng.add(checkBoxes1[5]);
            btng.add(checkBoxes1[6]);
            btng.add(checkBoxes1[7]);
            btng.add(checkBoxes1[8]);
            btng.add(checkBoxes1[9]);
            btng.add(checkBoxes1[10]);
            btng.add(checkBoxes1[11]);
            btng.add(checkBoxes1[12]);
            btng.add(checkBoxes1[13]);
            btng.add(checkBoxes1[14]);
            btng.add(checkBoxes1[15]);
            btng.add(checkBoxes1[16]);
            btng.add(checkBoxes1[17]);
            btng.add(checkBoxes1[18]);
            btng.add(checkBoxes1[19]);
            
           checkBoxes1[0].setActionCommand("A1");
           checkBoxes1[1].setActionCommand("A2");
           checkBoxes1[2].setActionCommand("A3");
           checkBoxes1[3].setActionCommand("A4");
           checkBoxes1[4].setActionCommand("A5");
           checkBoxes1[5].setActionCommand("A6");
           checkBoxes1[6].setActionCommand("A7");
           checkBoxes1[7].setActionCommand("A8");
           checkBoxes1[8].setActionCommand("A9");
           checkBoxes1[9].setActionCommand("A10");
           checkBoxes1[10].setActionCommand("A11");
           checkBoxes1[11].setActionCommand("A12");
           checkBoxes1[12].setActionCommand("A13");
           checkBoxes1[13].setActionCommand("A14");
           checkBoxes1[14].setActionCommand("A15");
           checkBoxes1[15].setActionCommand("A16");
           checkBoxes1[16].setActionCommand("A17");
           checkBoxes1[17].setActionCommand("A18");
           checkBoxes1[18].setActionCommand("A19");
           checkBoxes1[19].setActionCommand("A20");
        /*   checkBoxes1[0].addActionListener(this);
           checkBoxes1[1].addActionListener(this);
           checkBoxes1[2].addActionListener(this);
           checkBoxes1[3].addActionListener(this);
           checkBoxes1[4].addActionListener(this);
           checkBoxes1[5].addActionListener(this);
           checkBoxes1[6].addActionListener(this);
           checkBoxes1[7].addActionListener(this);
           checkBoxes1[8].addActionListener(this);
           checkBoxes1[9].addActionListener(this);
           checkBoxes1[10].addActionListener(this);
           checkBoxes1[11].addActionListener(this);
           checkBoxes1[12].addActionListener(this);
           checkBoxes1[13].addActionListener(this);
           checkBoxes1[14].addActionListener(this);
           checkBoxes1[15].addActionListener(this);
           checkBoxes1[16].addActionListener(this);
           checkBoxes1[17].addActionListener(this);
           checkBoxes1[18].addActionListener(this);
           checkBoxes1[19].addActionListener(this);
                     */
        pc = new Passageiro_Controller();
        frame = new JFrame("");
        Toolkit tk = Toolkit.getDefaultToolkit();
         Dimension screenSize = tk.getScreenSize();
         int screenHeight = screenSize.height;
         int screenWidth = screenSize.width;
         frame.setLocation(screenWidth / 6, screenHeight / 6);
         frame.setResizable(false);
         frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            Container main_container = frame.getContentPane(); 
          
            JPanel painelGeral = new JPanel(new BorderLayout());
                   painelGeral.setBorder(BorderFactory.createTitledBorder("Informação do Passageiro")); 
                   
            JPanel sub_Painel = new JPanel(new GridBagLayout());
                   GridBagConstraints gbc = new GridBagConstraints();
                   gbc.anchor = GridBagConstraints.FIRST_LINE_START;
                        gbc.gridx = 0;
                        gbc.gridy = 0;
                        gbc.insets = new Insets(15,5,5,5);
                    sub_Painel.add(new JLabel("  ID: "),gbc); 
                        gbc.gridx = 1;
                        gbc.gridy = 0;
                        tf = new JTextField(15);
                        tf.setText(Integer.toString(pc.gerarID()));
                        tf.setEnabled(false);
                    sub_Painel.add(tf,gbc);
                        gbc.gridx = 0;
                        gbc.gridy = 1;
                    sub_Painel.add(new JLabel("Nome: "),gbc);
                        gbc.gridx = 1;
                        gbc.gridy = 1;
                          tf2 = new JTextField(23);
                          tf2.setText("");
                          tf2.setFont(new Font("Cascadia Mono",Font.ROMAN_BASELINE,12));
                          tf2.addMouseListener(this);
                    sub_Painel.add(tf2,gbc);
                        gbc.gridx = 0;
                        gbc.gridy = 2;
                    sub_Painel.add(new JLabel("Idade: "),gbc);
                        gbc.gridx = 1;
                        gbc.gridy = 2;
                          tf3 = new JTextField(23);
                          tf3.setText("");
                          tf3.setFont(new Font("Cascadia Mono",Font.ROMAN_BASELINE,12));
                          tf3.addMouseListener(this);
                          
                    sub_Painel.add(tf3,gbc);
                        gbc.gridx = 0;
                        gbc.gridy = 3;
                    sub_Painel.add(new JLabel("Sexo: "),gbc);
                        gbc.gridx = 1;
                        gbc.gridy = 3;
                         btn = new ButtonGroup();
                         M = new JRadioButton("M");
                         M.setActionCommand("M");
                         F = new JRadioButton("F");
                         F.setActionCommand("F");
                            btn.add(M);
                            btn.add(F);
                   JPanel genero = new JPanel();
                   genero.setBackground(Color.WHITE);
                   genero.add(M);
                   genero.add(F);
                  sub_Painel.add(genero,gbc);
                       gbc.gridx = 0;
                       gbc.gridy = 4;
                    sub_Painel.add(new JLabel("Código Postal: "),gbc);
                        gbc.gridx = 1;
                        gbc.gridy = 4; 
                          tf4 = new JTextField(23);
                          
                          tf4.setFont(new Font("Cascadia Mono",Font.ROMAN_BASELINE,12));
                          //tf4 = new JTextField(15);
                          tf4.setText("");
                          tf4.addMouseListener(this);
                    sub_Painel.add(tf4,gbc);
                  
                        gbc.gridx = 0;
                        gbc.gridy = 5;
                    sub_Painel.add(new JLabel("Transportadora: "),gbc);
                        gbc.gridx = 1;
                        gbc.gridy = 5;
                         cb = new JComboBox();
                                    cb.setPreferredSize(new Dimension(168,20));
                                    cb.addItem("");
                                    cb.addItem("Nagi Investimentos");
                                    cb.addItem("CityLink");
                                    cb.addItem("Etrago");
                    sub_Painel.add(cb,gbc);
                    
                        gbc.gridx = 0;
                        gbc.gridy = 6;
                    sub_Painel.add(new JLabel("Destino: "),gbc);
                                    cbx1 = new JComboBox();
                                    cbx1.setPreferredSize(new Dimension(168,20));
                                    cbx1.addItem("");
                                    cbx1.addItem("Quelimane");
                                    cbx1.addItem("Tete");
                                    cbx1.addItem("Beira");
                                    cbx1.addItem("Chimoio");
                                    cbx1.addItem("Inhambane");
                                    cbx1.addItem("Nampula");
                                    cbx1.addItem("Pemba");
                                    cbx1.addItem("Cabo Delgado");
                                    cbx1.addItem("Gaza");
                        gbc.gridx = 1;
                        gbc.gridy = 6;
                    sub_Painel.add(cbx1,gbc);
                        gbc.gridx = 0;
                        gbc.gridy = 7;
                    sub_Painel.add(new JLabel("Data: "),gbc);
                        gbc.gridx = 1;
                        gbc.gridy = 7;
                        
                         textF = new JTextField(11);
                         textF.setEditable(false);
                         btnDateChooser = new JButton("...");
                         btnDateChooser.addActionListener(this);
                         btnDateChooser.setContentAreaFilled(false);
                         btnDateChooser.setPreferredSize(new Dimension(20,20));
                         
                         JPanel textField_with_button = new JPanel(new FlowLayout());
                                 textField_with_button.setBorder(BorderFactory.createLoweredBevelBorder());
                                 textField_with_button.add(textF);
                                 textField_with_button.add(btnDateChooser);
                                 
                    sub_Painel.add(textField_with_button,gbc);
                       
                        gbc.gridx = 0;
                        gbc.gridy = 8;
                    sub_Painel.add(new JLabel("Horário: "),gbc);
                        gbc.gridx = 1;
                        gbc.gridy = 8;
                        
                        cbx2 = new JComboBox();
                                    cbx2.setPreferredSize(new Dimension(168,20));
                                    cbx2.addItem("");
                                    cbx2.addItem("9:00am - 1:00pm");
                                    cbx2.addItem("2:00pm - 6:00pm");
                                    cbx2.addItem("1:00pm - 5:00pm");
                                    cbx2.addItem("4:00am - 8:00am");
                                    cbx2.addItem("3:00pm - 7:00pm");
                                    cbx2.addItem("6:00am - 10:00am");
                                    cbx2.addItem("12:00am - 4:00pm");
                                    cbx2.addItem("9:00am - 1:00pm");
                                    cbx2.addItem("8:00am - 12:00am"); 
                                    cbx2.addActionListener(this);
                    sub_Painel.add(cbx2,gbc);
                    
                        gbc.gridx = 0;
                        gbc.gridy = 9;
                    sub_Painel.add(new JLabel("Preço: "),gbc);
                        gbc.gridx = 1;
                        gbc.gridy = 9;
                       
                       tf7 = new JTextField(15);
                      
                       tf3.addKeyListener(this);
                       
                       tf7.setEditable(false);
                    sub_Painel.add(tf7,gbc);
        
                JPanel painel_Aux = new JPanel();
                       painel_Aux.add(sub_Painel);
               /*****************PAINEL BUTOES****************/
                JPanel painel_butoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));
                        btn1 =new JButton("Salvar");
                        btn1.addActionListener(this); 
                        btn3 = new JButton("Voltar");
                        btn3.addActionListener(this);
                            painel_butoes.add(btn1);
                            painel_butoes.add(btn3);
    /********************************PAINEL BUTOES E PAINEL SEATS****************************************/
               /*********************CRIACAO DE PAINÉIS COM CHECKBOXES*****/
               JPanel painel_seats = new JPanel(new GridLayout(5,4,1,1));
                    
                        painel_seats.add(checkBoxes1[0]);
                        painel_seats.add(checkBoxes1[1]);
                        painel_seats.add(checkBoxes1[2]);   
                        painel_seats.add(checkBoxes1[3]); 
                        painel_seats.add(checkBoxes1[4]); 
                        painel_seats.add(checkBoxes1[5]); 
                        painel_seats.add(checkBoxes1[6]);
                        painel_seats.add(checkBoxes1[7]); 
                        painel_seats.add(checkBoxes1[8]); 
                        painel_seats.add(checkBoxes1[9]);
                        painel_seats.add(checkBoxes1[10]);
                        painel_seats.add(checkBoxes1[11]); 
                        painel_seats.add(checkBoxes1[12]);
                        painel_seats.add(checkBoxes1[13]); 
                        painel_seats.add(checkBoxes1[14]); 
                        painel_seats.add(checkBoxes1[15]); 
                        painel_seats.add(checkBoxes1[16]);
                        painel_seats.add(checkBoxes1[17]);
                        painel_seats.add(checkBoxes1[18]);
                        painel_seats.add(checkBoxes1[19]);
                        
                    JPanel painelSeatss = new JPanel();
                           painel_seats.setBorder(BorderFactory.createLineBorder(Color.lightGray));
                       painelSeatss.add(painel_seats);
                       
            /*******************************PAINEL GERAL LATERAL*******************/                
                 JPanel painelLateralButoes = new JPanel(new GridLayout(4,1,3,7));
                        painelLateralButoes.setBorder(BorderFactory.createLineBorder(Color.lightGray));
                                        btn4 = new JButton("RESET");
                                        btn4.addActionListener(this);;
                                        //btn6 = new JButton("PRÓXIMO >>");
                                       // btn6.addActionListener(this);
                                        //btn7 = new JButton("<< ANTERIOR");
                                        //btn7.addActionListener(this);
                        painelLateralButoes.add(btn4);
                       // painelLateralButoes.add(btn6);
                        //painelLateralButoes.add(btn7);
                        JPanel painelLaterall = new JPanel();
                               painelLaterall.add(painelLateralButoes);
            /************************PAINEL PARA LABEL*******************/ 
            JPanel label = new JPanel(new FlowLayout(FlowLayout.LEFT));
                              JLabel label1 = new JLabel("LUGARES DISPONÍVEIS: ");
                                     label1.setFont(new Font("Cascadia Mono",Font.ROMAN_BASELINE,15));
                                     label.add(label1);
               JPanel painelGeralLateral = new JPanel(new BorderLayout());
                          painelGeralLateral.setBorder(BorderFactory.createLineBorder(Color.GRAY));
                             
                          painelGeralLateral.add(label,BorderLayout.NORTH);
                          painelGeralLateral.add(painelLaterall,BorderLayout.EAST);
                          painelGeralLateral.add(painelSeatss,BorderLayout.WEST);
                          
                painelGeralLateral.add(new JLabel(new ImageIcon("src\\ICONS\\iconp.png")),BorderLayout.SOUTH);
                          
           painelGeral.add(painelGeralLateral,BorderLayout.EAST);            
           painelGeral.add(painel_Aux,BorderLayout.WEST);
           painelGeral.add(painel_butoes,BorderLayout.SOUTH);
           
           main_container.add(painelGeral);
         
           frame.setVisible(true);
           frame.pack();
           frame.setVisible(true);
    }                             
    
    public static void main(String[] args) {
        new AdicionarPassageiro();
    }
    
    @Override
    public void actionPerformed(ActionEvent ae) {
          pc = new Passageiro_Controller();     
                
        if(ae.getSource() == btn3){
         new INTERFACE_menuPRINCIPAL();
           frame.setVisible(false);
        }
        if(ae.getSource() == btn1) {
            if(!(tf.getText().equals("") ||
            tf2.getText().equalsIgnoreCase("") ||
            tf3.getText().equalsIgnoreCase("")||tf4.getText().equalsIgnoreCase("")||btn.getSelection()== null)){
                
                  int convert1 = pc.conversor(tf.getText());
                  int convert2 = pc.conversor(tf3.getText());
                  int convert3 = pc.conversor(tf4.getText());
              
                String choice = btn.getSelection().getActionCommand();
                
               if(pc.cadastrarPassageiro(convert1,tf2.getText(),choice,convert2,convert3,(String)cb.getSelectedItem())== true){
                    AdicionarBilhete I5 = new AdicionarBilhete(); 
                    frame.setVisible(false);  
                    I5.tf1.setText(tf.getText());
                    I5.tf2.setText(tf2.getText());
                    I5.tf3.setText((String)cbx1.getSelectedItem());
                    I5.tf4.setText((String)cbx2.getSelectedItem());
                    I5.tf5.setText(textF.getText());
                    I5.tf6.setText((String)cb.getSelectedItem());
                    I5.tf7.setText(btng.getSelection().getActionCommand());
                    I5.tf8.setText(tf7.getText());
                    
                    I5.tf1.setEnabled(false);
                    I5.tf2.setEnabled(false);
                    I5.tf3.setEnabled(false);
                    I5.tf4.setEnabled(false);
                    I5.tf5.setEnabled(false);
                    I5.tf6.setEnabled(false);
                    I5.tf7.setEnabled(false);
                    I5.tf8.setEnabled(false);
               }
            }
           else {
                 if (tf2.getText().equalsIgnoreCase("")){
                 tf2.setText(pc.nomeTextFieldMessage());
                 tf2.setForeground(Color.RED);
                 tf2.setFont(new Font("Cascadia Mono",Font.ITALIC,11));
                 }
                 if (tf3.getText().equalsIgnoreCase("")){
                 tf3.setText(pc.idadeTextFieldMessage());
                 tf3.setForeground(Color.RED);
                 tf3.setFont(new Font("Cascadia Mono",Font.ITALIC,11));
                 }
                 if(tf4.getText().equalsIgnoreCase("")){
                 tf4.setText(pc.codigoPostaltextFieldMessage());
                 tf4.setForeground(Color.RED);
                 tf4.setFont(new Font("Cascadia Mono",Font.ITALIC,11));
                }
        }   }
        if(ae.getSource() == btnDateChooser){
           textF.setText(new DateChooser().displayDatePicked());
        }
        if(ae.getSource()== btn4){
          tf2.setText("");
          tf3.setText("");
          tf4.setText("");
          textF.setText("");
          tf4.setText("");
          tf7.setText("");
          btn.clearSelection();
          btng.clearSelection();
          cbx2.setSelectedItem("");
          cbx1.setSelectedItem("");
          cb.setSelectedItem("");
        }
        if(ae.getSource()== btn6){
            new AdicionarPassageiro();
            frame.setVisible(false);
            
        }
        if(ae.getSource()== btn7){
              
        }
        
  
    }
    @Override
    public void keyTyped(KeyEvent ke) {
       
    }
    
    @Override
    public void keyPressed(KeyEvent ke) {
      
    }
    
    @Override
    public void keyReleased(KeyEvent ke) {
        pc = new Passageiro_Controller();
        tf7.setText((pc.gerarPreco(tf3.getText())));  
    }    
    
    @Override
    public void mouseClicked(MouseEvent me) {
        pc = new Passageiro_Controller();
        if(me.getSource() == tf2){
          if(tf2.getText().equalsIgnoreCase(pc.nomeTextFieldMessage())){
           tf2.setText(""); 
           tf2.setFont(new Font("Cascadia Mono",Font.ROMAN_BASELINE,12));
           tf2.setForeground(Color.BLACK);
          }
        }
        if(me.getSource() == tf3){
         if(tf3.getText().equalsIgnoreCase(pc.idadeTextFieldMessage())){
          tf3.setText(""); 
          tf3.setFont(new Font("Cascadia Mono",Font.ROMAN_BASELINE,12));
          tf3.setForeground(Color.BLACK);
        }}
        
       if(me.getSource() == tf4){
         if(tf4.getText().equalsIgnoreCase(pc.codigoPostaltextFieldMessage())){
          tf4.setText("");  
          tf4.setFont(new Font("Cascadia Mono",Font.ROMAN_BASELINE,12));
          tf4.setForeground(Color.BLACK);
        }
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
    }

    @Override
    public void mouseExited(MouseEvent me) {
        
    }
}
    
         
           
