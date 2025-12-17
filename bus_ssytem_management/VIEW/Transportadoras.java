
package bus_ssytem_management.VIEW;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.*;
import bus_ssytem_management.acessorios.RoundedBorder;
import bus_ssytem_management.acessorios.RoundedButton;
public class Transportadoras implements ActionListener,MouseListener {
       JButton btn1,btn2,btn3,btn4;JFrame frame;
        public Transportadoras(){
            frame = new JFrame("");
            frame.setResizable(false);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            
         Toolkit tk = Toolkit.getDefaultToolkit();
          Dimension screenSize = tk.getScreenSize();
          int screenHeight = screenSize.height;
          int screenWidth = screenSize.width;
          frame.setLocation(screenWidth / 20, screenHeight / 10);
            
            Container main_container = frame.getContentPane(); 
            
            JPanel painelGeral = new JPanel(new BorderLayout());
                   painelGeral.setBorder(BorderFactory.createTitledBorder("Informação de transportadoras")); 
                   painelGeral.setBackground(Color.white);
           JPanel painelEsquerdo = new JPanel(new GridBagLayout());
                  painelEsquerdo.setBorder(BorderFactory.createLineBorder(Color.GRAY));
                  painelEsquerdo.setBackground(Color.white);
                        btn1 = new JButton("VER NAGI");
                        btn1.setPreferredSize(new Dimension(200,100));
                        btn1.addMouseListener(this);
                        btn1.addActionListener(this);
                        btn1.setBorder(new RoundedBorder(10));
                        btn2 = new JButton("VER ETRAGO");
                        btn2.setPreferredSize(new Dimension(200,100));
                        btn2.addMouseListener(this);
                        btn2.addActionListener(this);
                        btn2.setBorder(new RoundedBorder(10));
                        btn3 = new JButton("VER CITYLINK");
                        btn3.setBorder(new RoundedBorder(10));
                        btn3.addMouseListener(this);
                        btn3.addActionListener(this);
                        btn3.setPreferredSize(new Dimension(200,100));
                        btn4 = new RoundedButton("        ");
                        btn4.addActionListener(this);
                        btn4.setIcon((new ImageIcon("src\\ICONS\\bBackIcon.png")));
                GridBagConstraints gbc = new GridBagConstraints();
                        gbc.gridx = 0;
                        gbc.gridy = 0;
                        gbc.insets = new Insets(10,10,10,10);
                  painelEsquerdo.add(btn1,gbc);
                        gbc.gridx = 0;
                        gbc.gridy = 1;
                  painelEsquerdo.add(btn2,gbc); 
                        gbc.gridx = 0;
                        gbc.gridy = 2;
                  painelEsquerdo.add(btn3,gbc);
                        gbc.gridx = 0;
                        gbc.gridy = 3;
                  painelEsquerdo.add(btn4,gbc);
                  painelEsquerdo.setBackground(Color.white);
           JPanel painelDireito = new JPanel(new BorderLayout());
                  painelDireito.setBorder(BorderFactory.createLineBorder(Color.GRAY));
                  painelDireito.setBackground(Color.white);
                  JLabel label1 = new JLabel();
                      label1.setFont(new Font("Cascadia Mono",Font.BOLD,11));
                      label1.setForeground(new Color(232,36,62));
                     
                      label1.setText("\"A Nagi Investmentos é uma empresa de transportes sediada em Maputo em Moçambique."
                              + "É melhor embarcar nos ônibus da rodoviária" );
                  JLabel label2 = new JLabel();
                       label2.setFont(new Font("Cascadia Mono",Font.BOLD,11));
                       label2.setForeground(new Color(232,36,62));
                     
                       label2.setText(" em vez de pegar o ônibus na estrada porque os assentos não serão garantidos.A Nagi Investment OS oferece serviços"
                          );
                  JLabel label3 = new JLabel();
                         label3.setFont(new Font("Cascadia Mono",Font.BOLD,11));
                         label3.setForeground(new Color(232,36,62));
                     
                       label3.setText("que incluem ar-condicionado, TV e serviço de banheiro.A empresa de transporte é especificamente baseada no transporte ");
                  JLabel label4 = new JLabel();
                       label4.setFont(new Font("Cascadia Mono",Font.BOLD,11));
                       label4.setForeground(new Color(232,36,62));
                     
                       label4.setText(" de pessoas por via terrestre. A Nagi Investment OS faz rotas de Maputo para os seguintes destinos: Nampula, Pemba,"
                               + "Quelimane,");
                       
                  JLabel label5 = new JLabel();
                       label5.setFont(new Font("Cascadia Mono",Font.BOLD,11));
                       label5.setForeground(new Color(232,36,62));
                     
                       label5.setText(" Tete, Beira e Nacala.\"");
                            
                  JLabel label6 = new JLabel("\"O serviço de transporte Etrago é um dos melhores fornecedores de autocarros modernos de Moçambique. "
                          + "Representa-se com o claro" );
                        
                        label6.setFont(new Font("Cascadia Mono",Font.BOLD,11));
                        label6.setForeground(new Color(2,123,183));
                     
                  JLabel label7 = new JLabel("objetivo de ser líder no mercado nacional "
                          + "e forte concorrente regional no transporte seguro de pessoas ");
                        label7.setFont(new Font("Cascadia Mono",Font.BOLD,11));
                        label7.setForeground(new Color(2,123,183));
                     
                  JLabel label8 = new JLabel("e mercadorias por via terrestre. Os autocarros Etrago estão baseados em Maputo e operam nas principais cidades de Moçambique");
                        label8.setFont(new Font("Cascadia Mono",Font.BOLD,11));
                        label8.setForeground(new Color(2,123,183));
                     
                  JLabel label9 = new JLabel("As facilidades disponíveis nos ônibus Etrago incluem ar-condicionado, TV e serviço de toalete.\"");
                         label9.setFont(new Font("Cascadia Mono",Font.BOLD,11));
                         label9.setForeground(new Color(2,123,183));
                     
                  JLabel label10 = new JLabel("Na empresa de transporte CityLink existem diferentes modalidades de "
                          + "transporte que vão desde poltronas reclináveis até carros");
                         label10.setFont(new Font("Cascadia Mono",Font.BOLD,11));
                         label10.setForeground(new Color(210,115,19));
                     
                  JLabel label11 = new JLabel("com camas para uma viagem mais confortável com uma equipe de atendentes profissionais que atenderão");
                          
                         label11.setFont(new Font("Cascadia Mono",Font.BOLD,11));
                         label11.setForeground(new Color(210,115,19));
                     
                   JLabel label12 = new JLabel("suas necessidades para garantir total satisfação e comodidade.");
                          label12.setFont(new Font("Cascadia Mono",Font.BOLD,11));
                          label12.setForeground(new Color(210,115,19));
                     
                    JLabel label13 = new JLabel("© Copyright 2022|SIGTROPA|All Rights Reserved");
                          label13.setFont(new Font("Cascadia Mono",Font.BOLD,12));
                      
                       
                JPanel Label = new JPanel(new GridBagLayout());
                        GridBagConstraints gbc1 = new GridBagConstraints();
                        gbc1.gridx = 0;
                        gbc1.gridy = 0;
                        gbc1.insets = new Insets(10,10,10,10);
                        gbc1.anchor = GridBagConstraints.FIRST_LINE_START;
                      Label.add(label1,gbc1);
                        gbc1.gridx = 0;
                        gbc1.gridy = 1;
                      Label.add(label2,gbc1);
                        gbc1.gridx = 0;
                        gbc1.gridy = 2;
                     Label.add(label3,gbc1);
                        gbc1.gridx = 0;
                        gbc1.gridy = 3;
                     Label.add(label4,gbc1);
                        gbc1.gridx = 0;
                        gbc1.gridy = 4;
                     Label.add(label5,gbc1);
                        gbc1.gridx = 0;
                        gbc1.gridy = 5;
                     Label.add(label6,gbc1);
                        gbc1.gridx = 0;
                        gbc1.gridy = 6;
                     Label.add(label7,gbc1);
                        gbc1.gridx = 0;
                        gbc1.gridy = 7;
                     Label.add(label8,gbc1);
                        gbc1.gridx = 0;
                        gbc1.gridy = 8;
                     Label.add(label9,gbc1);
                        gbc1.gridx = 0;
                        gbc1.gridy = 9;
                     Label.add(label10,gbc1);
                        gbc1.gridx = 0;
                        gbc1.gridy = 10;
                     Label.add(label11,gbc1);
                        gbc1.gridx = 0;
                        gbc1.gridy = 11;
                     Label.add(label12,gbc1);
                        gbc1.gridx = 0;
                        gbc1.gridy = 12;
                     Label.add(label13,gbc1);
            painelDireito.add(Label,BorderLayout.NORTH);
           painelGeral.add(painelEsquerdo,BorderLayout.WEST);  
           painelGeral.add(painelDireito,BorderLayout.EAST);   
           main_container.add(painelGeral);  
           frame.pack();
           frame.setVisible(true);    
}
    public static void main(String[] args) {
        new Transportadoras();
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if(ae.getSource() == btn4){
            frame.setVisible(false);
            new INTERFACE_menuPRINCIPAL();
        }
        if(ae.getSource() == btn1){
            frame.setVisible(false);
            new transportadoraDetalhes();
        }
        if(ae.getSource() == btn2){
            frame.setVisible(false);
            new transportadoraDetalhes3();
        }
        if(ae.getSource() == btn3){
            frame.setVisible(false);
            new transportadoraDetalhes2();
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
        if(me.getSource() == btn1){
           btn1.setSize(205,110);
        }
         if(me.getSource() == btn2){
           btn2.setSize(205,110);
        }
         if(me.getSource() == btn3){
           btn3.setSize(205,110);
        }
    }

    @Override
    public void mouseExited(MouseEvent me) {
         if(me.getSource() == btn1){
           btn1.setSize(200,100);
        }
         if(me.getSource() == btn2){
           btn2.setSize(200,100);
        }
         if(me.getSource() == btn3){
           btn3.setSize(200,100);
        }
    }
}

