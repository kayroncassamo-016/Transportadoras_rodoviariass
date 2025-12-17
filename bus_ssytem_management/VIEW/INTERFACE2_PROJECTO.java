
package bus_ssytem_management.VIEW;
import bus_ssytem_management.CONTROLLER.Validacao.ValidacaoLogins.ValidacaoLogins;
import bus_ssytem_management.acessorios.RoundedButton;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.*;

public class INTERFACE2_PROJECTO implements MouseListener,ActionListener{
      JTextField tf1;
      JPasswordField tf2;
      JButton btnVoltar,btnAvancar,btn;
      JFrame frame;
      ValidacaoLogins vl = new ValidacaoLogins();
   public  INTERFACE2_PROJECTO(){
     frame = new JFrame("");
             
            
         Toolkit tk = Toolkit.getDefaultToolkit();
          Dimension screenSize = tk.getScreenSize();
          int screenHeight = screenSize.height;
          int screenWidth = screenSize.width;
          frame.setLocation(screenWidth / 20, screenHeight / 50);
         
            frame.setResizable(false);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
           
            Container main_container = frame.getContentPane();
          
            JPanel panel1 = new JPanel(new GridBagLayout());
                GridBagConstraints gbc = new GridBagConstraints();
                gbc.gridx = 0;
                gbc.gridy = 0;
                
               JLabel label = new JLabel(new ImageIcon("src\\BUSES-PICS\\ADMIN_LOGIN.png"));  
                      
               JPanel panel2 = new JPanel(new GridBagLayout()); 
               GridBagConstraints gbc1 = new GridBagConstraints();
                    panel2.setBackground(new Color(1,1,1,0.7f));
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
                                  
                        JLabel lSubTitulo = new JLabel("Admin Login Panel");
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
                   gbc1.gridx = 1;
                   gbc1.gridy = 4;
                   
                  btn = new JButton("Login");
                  btn.addActionListener(this);
                        btn.setFont(new Font("Cascadia Mono",Font.LAYOUT_RIGHT_TO_LEFT,13));
                       JPanel butao = new JPanel(new BorderLayout());
                              butao.add(btn, BorderLayout.EAST);
                              
                        panel2.add(butao,gbc1);        
                     
            panel1.add(panel2,gbc);   
            panel1.add(label,gbc);
                 gbc.gridx = 0;
                 gbc.gridy = 1;
                  JLabel label3 = new JLabel(new ImageIcon("src\\BUSES-PICS\\ADMIN_LOGIN.png"));  
                         label3.setPreferredSize(new Dimension(900,30));
                 
                        
                        btnVoltar = new RoundedButton("       ");
                        btnAvancar = new RoundedButton("       ");
                                btnAvancar.setEnabled(false);
                                btnVoltar.addActionListener(this);
                                btnAvancar.addActionListener(this);
                                btnVoltar.setIcon(new ImageIcon("src\\ICONS\\BACKNN.png")); 
                                btnAvancar.setIcon(new ImageIcon("src\\ICONS\\forth.png")); 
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
         new INTERFACE2_PROJECTO();
    }
//EVENTOS
    @Override
    public void mouseClicked(MouseEvent me) {
        if(me.getSource() == tf1 && !tf1.isEnabled()){
             tf1.setText("");
             tf1.setEnabled(true);
        }
        else if (me.getSource() == tf2 && !tf2.isEnabled()){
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
        if(ae.getSource() == btnVoltar) {
            new INTERFACE1_PROJECTO(); 
            frame.setVisible(false);
        }
        if(ae.getSource()== btn){
           if(vl.validarDados_Administrador(tf2.getText(),tf1.getText()) == true)  
             btnAvancar.setEnabled(true);
        }
        if(btnAvancar.isEnabled()){
            if(ae.getSource() == btnAvancar){
            INTERFACE_menuPRINCIPAL menu =  new INTERFACE_menuPRINCIPAL();
                 menu.tf5.setText(tf1.getText());
                 menu.tf6.setText(tf2.getText());
                frame.setVisible(false);
            }
          }
        }
        
      
   }

