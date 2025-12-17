
package bus_ssytem_management.VIEW;
import bus_ssytem_management.acessorios.RoundedBorder;
import bus_ssytem_management.acessorios.RoundedButton;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.*;

public class INTERFACE7_PROJECTO implements ActionListener,MouseListener{
     JButton btn1;JButton btn2;JButton btn3;
     JButton btn4;JButton btn5;
     JFrame frame;
     public INTERFACE7_PROJECTO(){
         frame = new JFrame("");
                frame.setResizable(false);
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
         Toolkit tk = Toolkit.getDefaultToolkit();
         Dimension screenSize = tk.getScreenSize();
         int screenHeight = screenSize.height;
         int screenWidth = screenSize.width;
         frame.setLocation(screenWidth / 6, screenHeight / 55);
                
                
                
        Container main_container = frame.getContentPane(); 
                   JPanel painelGeral = new JPanel(new BorderLayout());
                       btn1 = new JButton(new ImageIcon(("src\\ICONS\\NagiIcon.png")));
                       btn1.setPreferredSize(new Dimension(200,180));
                       btn1.addMouseListener(this);
                       btn1.setBorder(new RoundedBorder(10));
                       btn1.addActionListener(this);
                       btn2 = new JButton(new ImageIcon(("src\\ICONS\\CityLinkIcon.png")));
                       btn2.setPreferredSize(new Dimension(200,180));
                       btn2.addMouseListener(this);
                       btn2.addActionListener(this);
                       btn2.setBorder(new RoundedBorder(10));
                       btn3 = new JButton(new ImageIcon(("src\\ICONS\\EtragoIcon.png")));
                       btn3.setPreferredSize(new Dimension(200,180)); 
                       btn3.addMouseListener(this);
                       btn3.setBorder(new RoundedBorder(10));
                       btn3.addActionListener(this);
                    JPanel butoes = new JPanel(new GridBagLayout());
                    GridBagConstraints gbc1 = new GridBagConstraints();
                           gbc1.gridx = 0;
                           gbc1.gridy = 0;butoes.add(btn1,gbc1);gbc1.insets = new Insets(10,10,10,10);
                           gbc1.gridx = 0;
                           gbc1.gridy = 1;butoes.add(btn2,gbc1);
                           gbc1.gridx = 0;
                           gbc1.insets = new Insets(0,10,30,10);
                           gbc1.gridy = 2;butoes.add(btn3,gbc1);
                           butoes.setBackground(new Color(207,216,207)); 
                           JPanel painelAux = new JPanel();
                                  painelAux.add(butoes);
                                  painelAux.setBackground(new Color(207,216,207)); 
                           JPanel painelAux2 = new JPanel(new GridBagLayout());
                                  painelAux2.setBackground(new Color(188,213,189)); 
                                  GridBagConstraints gbc = new GridBagConstraints();
                                                    
                            JLabel label = new JLabel(new ImageIcon(("src\\ICONS\\rBus.png")));
                            JLabel label2 = new JLabel("Bem-Vindo ao SIGTROPA,");
                            JLabel label3 = new JLabel("Caro Passageiro!");
                                   label3.setForeground(new Color(235,70,0));
                                   label3.setFont(new Font("Cascadia Mono",Font.BOLD,12));
                                   label2.setFont(new Font("Cascadia Mono",Font.BOLD,12));
                                    gbc.gridx = 0;
                                    gbc.gridy = 0;
                                    gbc.insets = new Insets(0,0,10,10);
                                painelAux2.add(label,gbc);
                                    gbc.gridx = 0;
                                    gbc.gridy = 1;
                                painelAux2.add(label2,gbc);
                                    gbc.gridx = 0;
                                    gbc.gridy = 2;
                                painelAux2.add(label3,gbc);
                                    gbc.gridx = 0;
                                    gbc.gridy = 3;
                                painelAux2.add(new JLabel(new ImageIcon("src\\ICONS\\PointingLeft.png")),gbc);
                      JPanel painel2 = new JPanel(new BorderLayout());
                              btn4 = new JButton("CADASTRAR-SE");
                                     btn4.setPreferredSize(new Dimension(130,50));
                                     btn4.setBorder(new RoundedBorder(10));
                                     btn4.addActionListener(this);
                              btn5 = new RoundedButton("         ");
                              btn5.addActionListener(this);
                              btn5.setIcon((new ImageIcon("src\\ICONS\\BackIcon2.png")));
                             painel2.add(btn4,BorderLayout.EAST);
                             painel2.add(btn5,BorderLayout.WEST);
                             painel2.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
                            painel2.setBackground(new Color(158,188,210));
           painelGeral.setBackground(new Color(207,216,207));                
           painelGeral.add(painelAux2,BorderLayout.EAST);
           painelGeral.add(painelAux,BorderLayout.WEST);
           painelGeral.add(painel2,BorderLayout.SOUTH);
           
          main_container.add(painelGeral);
           frame.pack();
           frame.setVisible(true);   
         
    }
     public static void main(String[] args) {
        new INTERFACE7_PROJECTO();    
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if(ae.getSource() == btn4){
            frame.setVisible(false);
            new INTERFACE4_PROJECTO();
        }
        if(ae.getSource() == btn5){
            frame.setVisible(false);
            new INTERFACE3_PROJECTO();
        }
        if(ae.getSource() == btn1){
           frame.setVisible(false);
           new transportadoraNagi();
        }
        if(ae.getSource() == btn2){
           frame.setVisible(false);
           new transportadoraCityLink();
        }
        if(ae.getSource() == btn3){
           frame.setVisible(false);
           new transportadoraEtrago();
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
           btn1.setSize(210,190);
        }
         if(me.getSource() == btn2){
           btn2.setSize(210,190);
        }
         if(me.getSource() == btn3){
           btn3.setSize(210,190);
        }
    }

    @Override
    public void mouseExited(MouseEvent me) {
        if(me.getSource() == btn1){
            btn1.setSize(200,180);
            btn1.setBackground(Color.LIGHT_GRAY);
        }
        if(me.getSource() == btn2){
           btn2.setSize(200,180);
           btn2.setBackground(Color.LIGHT_GRAY);
        }
        if(me.getSource() == btn3){
           btn3.setSize(200,180);
           btn3.setBackground(Color.LIGHT_GRAY);
        }
    }
        
   
}
