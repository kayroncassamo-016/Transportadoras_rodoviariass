package bus_ssytem_management.VIEW;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public class INTERFACE1_PROJECTO implements ActionListener{
     JButton btn1;
     JButton btn2;
     JFrame frame;
    INTERFACE1_PROJECTO() {
      frame = new JFrame("");
        
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
              
         Toolkit tk = Toolkit.getDefaultToolkit();
          Dimension screenSize = tk.getScreenSize();
          int screenHeight = screenSize.height;
          int screenWidth = screenSize.width;
          frame.setLocation(screenWidth / 20, screenHeight / 50);
         
            frame.setResizable(false);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
           
            //Container main_container = frame.getContentPane();
          
            JPanel panel1 = new JPanel(new GridBagLayout());
                GridBagConstraints gbc = new GridBagConstraints();
                gbc.gridx = 0;
                gbc.gridy = 0;
           JLabel label = new JLabel(new ImageIcon("src\\BUSES-PICS\\fts-editeds.png"));
                  
                  JPanel panel2 = new JPanel(new GridBagLayout());
                          GridBagConstraints gbc1 = new GridBagConstraints();
                            gbc1.gridx = 0;
                            gbc1.gridy = 0;
                  JLabel label1 = new JLabel(new ImageIcon("src\\ICONS\\ADMIN.png"));
                           panel2.add(label1,gbc1);
                            gbc1.gridx = 1;
                            gbc1.gridy = 0;
                  JLabel label2 = new JLabel(new ImageIcon("src\\ICONS\\clientee.png"));
                            panel2.add(label2,gbc1);
                            panel2.setBackground(new Color(0,0,0,0));
                   btn1 = new JButton("Admin");
                        btn1.setForeground(new Color(0,102,102));
                        btn1.setBackground(Color.WHITE);
                        btn1.setPreferredSize(new Dimension(100,50));
                        btn1.setFont(new Font("Cascadia Mono",Font.BOLD,15));
                        btn1.addActionListener(this);
                          gbc1.gridx = 0;
                          gbc1.gridy = 1;
                         panel2.add(btn1,gbc1);
                  btn2 = new JButton("User"); 
                         btn2.setForeground(new Color(0,102,102));
                         btn2.setBackground(Color.WHITE);
                         btn2.setPreferredSize(new Dimension(100,50));
                         btn2.setFont(new Font("Cascadia Mono",Font.BOLD,15));
                         btn2.addActionListener(this);
                         gbc1.insets = new Insets(20,20,20,20);
                         gbc1.gridx = 1;
                         gbc1.gridy = 1;
                         panel2.add(btn2,gbc1);
                  
                panel1.add(panel2,gbc);
                
                panel1.add(label,gbc);
   
             
            frame.add(panel1);
            frame.pack();
            frame.setVisible(true);
    }
     
    public static void main(String[] args) {
        new INTERFACE1_PROJECTO();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
          if(e.getSource() == btn1){
              frame.setVisible(false);
              new INTERFACE2_PROJECTO();
             }
           if(e.getSource() == btn2){
             frame.setVisible(false);
             new INTERFACE3_PROJECTO();
        }
    }
}       
