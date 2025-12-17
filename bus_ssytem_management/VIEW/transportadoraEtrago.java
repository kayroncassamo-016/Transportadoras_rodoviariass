package bus_ssytem_management.VIEW;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import bus_ssytem_management.acessorios.RoundedBorder;
public class transportadoraEtrago implements ActionListener{
    JTextField tf1,tf2;
    JTextArea ta;
    JButton btn1,btn3;
    JLabel sLabel;
    JFrame frame;
    public transportadoraEtrago(){
            frame = new JFrame("");
            frame.setResizable(false);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            Toolkit tk = Toolkit.getDefaultToolkit();
          Dimension screenSize = tk.getScreenSize();
          int screenHeight = screenSize.height;
          int screenWidth = screenSize.width;
          frame.setLocation(screenWidth / 4, screenHeight / 8);
            
            Container main_container = frame.getContentPane(); 
            
        JPanel painelGeral = new JPanel(new BorderLayout()); painelGeral.setBackground(Color.WHITE);
        JPanel sub_Painel = new JPanel(new GridBagLayout()); sub_Painel.setBackground(Color.WHITE);   
        
                GridBagConstraints gbc = new GridBagConstraints();
                      gbc.anchor = GridBagConstraints.FIRST_LINE_START;
                      gbc.insets =new Insets(10,10,10,10);
                      gbc.gridx = 0;
                      gbc.gridy = 0;
                    sub_Painel.add(new JLabel("Nome: "),gbc);
                      gbc.gridx = 1;
                      gbc.gridy = 0;
                      tf1 = new JTextField(15);
                      tf1.setText("Etrago Mozambique,Inc");
                      tf1.setEditable(false);
                   sub_Painel.add(tf1,gbc);
                      gbc.gridx = 0;
                      gbc.gridy = 1;
                    sub_Painel.add(new JLabel("Endereço: "),gbc);
                      gbc.gridx = 1;
                      gbc.gridy = 1;
                      ta = new JTextArea();
                      ta.setPreferredSize(new Dimension(160,100));
                      ta.setLineWrap(true);
                      ta.setEnabled(false);
                      ta.setText("Avenida Acordos de Lusaka nr.1941,1100, Maputo, Mozambique");
                    sub_Painel.add(ta,gbc);
                      gbc.gridx = 0;
                      gbc.gridy = 2;
                    sub_Painel.add(new JLabel("Coordenadas: "),gbc);
                      gbc.gridx = 1;
                      gbc.gridy = 2;
                     JLabel label = new JLabel(); 
                            label.setText("<html><a href =''> -25.9255117749,32.5768935498</a><html>");
                    sub_Painel.add(label,gbc);
                      gbc.gridx = 0;
                      gbc.gridy = 3;
                    sub_Painel.add(new JLabel("Telefone: "),gbc);
                      gbc.gridx = 1;
                      gbc.gridy = 3;
                  JTextField tf4 = new JTextField(15);
                             tf4.setText("+258 84 599 8551");
                             tf4.setEnabled(false);
                    sub_Painel.add(tf4,gbc);
                      gbc.gridx = 0;
                      gbc.gridy = 4;
                    sub_Painel.add(new JLabel("Email: "),gbc);
                      gbc.gridx = 1;
                      gbc.gridy = 4;
                      JTextField tf5 = new JTextField(15);
                             tf5.setText("Info.colorlib@gmail.com");
                             tf5.setEnabled(false);
                    sub_Painel.add(tf5,gbc);
                      gbc.gridx = 0;
                      gbc.gridy = 5;
                    sub_Painel.add(new JLabel("Social: "),gbc);
                      gbc.gridx = 1;
                      gbc.gridy = 5;
                      JLabel label2 = new JLabel();
                             label2.setText("<html><a href =''>facebook.com/1456410824635795</a><html>");
                    sub_Painel.add(label2,gbc);
                      gbc.gridx = 0;
                      gbc.gridy = 6;
                    sub_Painel.add(new JLabel("WebSite: "),gbc);
                      gbc.gridx = 1;
                      gbc.gridy = 6;
                      JLabel label3 = new JLabel();
                             label3.setText("<html><a href =''>etrago.co.mz</a><html>");
                    sub_Painel.add(label3,gbc);
               JLabel label4 = new JLabel("<html><b>Onde está a Transportadora Etrago?</b><br>" +
                            "Etrago is located at:Avenida Acordos de Lusaka,nr.1941,1100,<br> Maputo, Mozambique.<br>" +
                            "<br>" +
                            "<b>Qual o telefone da companhia Etrago?</b><br>" +
                            "Telemóvel: +258 84 599 8551<br>" +
                            "<br>" +
                            "<b>Onde estão as coordenadas da companhia Etrago?</b><br>" +
                            "<b>Latitude</b>: -25.9255117749<br>" +
                            "<b>Longitude:</b> 32.5768935498");
                      label4.setFont(new Font("Cascadia Mono",Font.PLAIN,12));
                   JPanel Label = new JPanel(new BorderLayout());
                          Label.setBackground(Color.WHITE); 
                          Label.add(label4,BorderLayout.WEST);
                          Label.setBorder(BorderFactory.createEmptyBorder(5,5, 5, 5));
            JPanel PainelButoes = new JPanel(new BorderLayout());
                   PainelButoes.setBorder(BorderFactory.createEmptyBorder(5,5, 5, 5));
                   PainelButoes.setBackground(Color.WHITE);
                   sLabel = new JLabel("Siga-nos: ");
                   sLabel.setFont(new Font("Cascadia Mono",Font.PLAIN,12));
                JPanel labels = new JPanel(new FlowLayout());
                       labels.setBackground(Color.WHITE); 
                       JLabel labelSocial1 = new JLabel(new ImageIcon("src\\ICONS\\facebookIcon.png"));
                       JLabel labelSocial2 = new JLabel(new ImageIcon("src\\ICONS\\InstagramIcon.png"));
                              labels.add(sLabel);
                              labels.add(labelSocial1);
                              labels.add(labelSocial2);      
                   btn3 = new JButton(new ImageIcon("src\\ICONS\\return.png"));
                   btn3.setContentAreaFilled(false);
                   btn3.addActionListener(this);
                  btn3.setBorder(new RoundedBorder(7));
                   PainelButoes.add(btn3,  BorderLayout.WEST);
                   PainelButoes.add(labels,BorderLayout.EAST);
                   
            JPanel painelAux = new JPanel(new BorderLayout());
                   painelAux.setBackground(Color.WHITE); 
                   painelAux.add(new JLabel(new ImageIcon("src\\ICONS\\eIcon.png")),BorderLayout.EAST);
                   painelAux.add(sub_Painel,BorderLayout.WEST);
           painelGeral.add( painelAux,BorderLayout.NORTH);
           painelGeral.add(PainelButoes,BorderLayout.SOUTH);
           painelGeral.add(Label,BorderLayout.CENTER);
           main_container.add(painelGeral);  
           frame.pack();
           frame.setVisible(true);    
    }
    public static void main(String[] args) {
         new transportadoraEtrago();
    }
    @Override 
    public void actionPerformed(ActionEvent ae) {
        if(ae.getSource() == btn3){
           frame.setVisible(false);
           new INTERFACE7_PROJECTO();
        }
    }
    
}
  
