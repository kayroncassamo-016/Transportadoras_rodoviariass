
package bus_ssytem_management.VIEW;
import bus_ssytem_management.acessorios.RoundedButton;
import bus_ssytem_management.CONTROLLER.Validacao.ValidacaoLogins.ValidacaoLogins;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.*;


public class INTERFACE3_PROJECTO implements MouseListener,ActionListener{
    JTextField tf1;
    JPasswordField tf2;
    JButton btnVoltar,btnAvancar;
    JFrame frame;
    JButton btn;
    ValidacaoLogins vl = new ValidacaoLogins();
    public INTERFACE3_PROJECTO (){
       frame = new JFrame("");
              
            
         Toolkit tk = Toolkit.getDefaultToolkit();
          Dimension screenSize = tk.getScreenSize();
          int screenHeight = screenSize.height;
          int screenWidth = screenSize.width;
          frame.setLocation(screenWidth / 30, screenHeight / 60);
         
            frame.setResizable(false);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            
            Container main_container = frame.getContentPane();
          
            JPanel panel1 = new JPanel(new GridBagLayout());
                GridBagConstraints gbc = new GridBagConstraints();
                gbc.gridx = 0;
                gbc.gridy = 0;
             
               JLabel label = new JLabel(new ImageIcon("src\\BUSES-PICS\\USERS-PANEL.png"));  
                      
               JPanel panel2 = new JPanel(new GridBagLayout()); 
               GridBagConstraints gbc1 = new GridBagConstraints();
                    panel2.setBackground(new Color(1,1,1,0.7f));
                    panel2.setSize(500, 1000);
                     gbc1.gridx = 0;
                     gbc1.gridy = 0;
                     gbc1.insets = new Insets(10,50,10,5);
                     gbc1.ipady = 10;
                         
                     JLabel lTitulo = new JLabel("LOGIN FORM");
                   
                            lTitulo.setFont(new Font("Cascadia Mono",Font.BOLD,20));
                            JPanel painel3 = new JPanel(new BorderLayout()); ;
                                   painel3.add(lTitulo,BorderLayout.NORTH);
                     panel2.add(painel3,gbc1);  
                      gbc1.gridx = 0;
                      gbc1.gridy = 1;
                                  
                        JLabel lSubTitulo = new JLabel("User Login Panel");
                                JPanel painel4 = new JPanel(new BorderLayout()); ;
                        lSubTitulo.setFont(new Font("Cascadia Mono",Font.ROMAN_BASELINE,15));
                                     painel4.add(lSubTitulo,BorderLayout.NORTH);
                                     painel3.setBackground(new Color(0,0,0,0));
                                     painel4.setBackground(new Color(0,0,0,0));
                                painel3.add(painel4,BorderLayout.CENTER);
             
                            panel2.add(painel3,gbc1);
                    gbc1.gridx = 0;
                    gbc1.gridy = 2;  
           
                    JPanel flowLayout1 = new JPanel(new FlowLayout());
                flowLayout1.add(new JLabel(new ImageIcon("src\\ICONS\\password-icon-image.png")),BorderLayout.CENTER);
                 tf1 = new JTextField(15);
                          tf1.setText("Email");
                          tf1.setEnabled(false);
                          tf1.addMouseListener(this);
                flowLayout1.add(tf1);
                flowLayout1.setBackground(new Color(0,0,0,0));
                panel2.add(flowLayout1,gbc1);
                    JPanel flowLayout2 = new JPanel(new FlowLayout()); 
                    gbc1.gridx = 0;
                    gbc1.gridy = 3;  
                           flowLayout2.add(new JLabel(new ImageIcon("src\\ICONS\\LOCK.png")),BorderLayout.CENTER);
                           tf2 = new JPasswordField(15);
                                      tf2.setEnabled(false);
                                      tf2.setEchoChar(tf2.isEnabled()? (Character)  UIManager.get("PasswordField.echoChar"):'\u0000'); 
                                      tf2.setText("Password");
                                      tf2.addMouseListener(this);
                           flowLayout2.add(tf2);
                           flowLayout2.setBackground(new Color(0,0,0,0));

                           panel2.add(flowLayout2,gbc1);
                
                     btn = new JButton("Login");
                     btn.setFont(new Font("Cascadia Mono",Font.LAYOUT_RIGHT_TO_LEFT,13));
                     btn.addActionListener(this);
                   gbc1.gridx = 1;
                   gbc1.gridy = 4;
               
                       panel2.add(btn,gbc1);   
            panel1.add(panel2,gbc);
            panel1.add(label,gbc);
            
            gbc.gridx = 0;
            gbc.gridy = 1;
                  JLabel label3 = new JLabel(new ImageIcon("src\\BUSES-PICS\\USERS-PANEL.png"));  
                         label3.setPreferredSize(new Dimension(900,30));
                 
                        btnVoltar = new RoundedButton("      ");
                        btnAvancar = new RoundedButton("      ");
                                btnVoltar.addActionListener(this);
                                btnVoltar.setIcon(new ImageIcon("src\\ICONS\\seta.png")); 
                                btnAvancar.setIcon(new ImageIcon("src\\ICONS\\setaFRENTE.png"));
                                
                                btnAvancar.addActionListener(this);
                                btnAvancar.setEnabled(false);
                        JPanel panellButaoLeft = new JPanel(new FlowLayout(FlowLayout.LEFT));
                        JPanel panellButaoRight = new JPanel(new FlowLayout(FlowLayout.RIGHT));      
                               panellButaoLeft.add(btnVoltar);
                               panellButaoRight.add(btnAvancar);
                               
              JPanel panellButoesSul = new JPanel(new BorderLayout());
                     panellButoesSul.add(panellButaoLeft,BorderLayout.WEST);
                     panellButoesSul.add(panellButaoRight,BorderLayout.EAST);
                     
            main_container.add(panel1,BorderLayout.CENTER);
            main_container.add(panellButoesSul,BorderLayout.SOUTH);
            frame.pack();
            frame.setVisible(true);
           
}
    public static void main(String[] args) {
        new INTERFACE3_PROJECTO ();
    }

    @Override
    public void mouseClicked(MouseEvent me) {
        if(me.getSource() == tf1){
             tf1.setText("");
             tf1.setEnabled(true);
        }
        else if (me.getSource() == tf2){
            tf2.setText("");
            tf2.setEnabled(true);
            tf2.setEchoChar(tf2.isEnabled()? (Character)  UIManager.get("PasswordField.echoChar"):'\u0000');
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

    @Override
    public void actionPerformed(ActionEvent ae) {
        if(ae.getSource() == btnVoltar){
            new INTERFACE1_PROJECTO(); 
            frame.setVisible(false);
    }
       if(ae.getSource()== btn){
          if(vl.validarDados_Usuario(tf2.getText(),tf1.getText()) == true)  
            if(!(tf2.getText().equalsIgnoreCase("")) || tf1.getText().equalsIgnoreCase("")){
               btnAvancar.setEnabled(true);
           }
        else {
           if(tf2.getText().equalsIgnoreCase("")){
              tf2.setText(vl.passwordFieldMessage()) ;
          }
           if(tf1.getText().equalsIgnoreCase("")){
               tf1.setText(vl.emailFieldMessage());
          }
       }
           
  }       if(btnAvancar.isEnabled()){
              if(ae.getSource() == btnAvancar){
                  new INTERFACE7_PROJECTO();
                  frame.setVisible(false);
            }
        }
    }
}
   