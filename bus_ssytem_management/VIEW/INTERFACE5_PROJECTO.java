
package bus_ssytem_management.VIEW;
import bus_ssytem_management.Relatorio.Relatorio;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class INTERFACE5_PROJECTO implements ActionListener{
     JTextField tf1,tf2,tf3,tf4,tf5,tf6,tf7,tf8;
     JButton btn1,btn3 ;
     JFrame frame;
       public INTERFACE5_PROJECTO(){
           
            frame = new JFrame("");
            frame.setResizable(false);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            
            Toolkit tk = Toolkit.getDefaultToolkit();
            Dimension screenSize = tk.getScreenSize();
            int screenHeight = screenSize.height;
            int screenWidth = screenSize.width;
            frame.setLocation(screenWidth / 6, screenHeight / 6);
            
            
            Container main_container = frame.getContentPane(); 
                   JPanel painelGeral = new JPanel(new BorderLayout());
                   painelGeral.setBorder(BorderFactory.createTitledBorder("TRANSPORT TICKET")); 
                   
            JPanel sub_Painel = new JPanel(new GridBagLayout());
                   GridBagConstraints gbc = new GridBagConstraints();
                   gbc.anchor = GridBagConstraints.FIRST_LINE_START;
                        gbc.gridx = 0;
                        gbc.insets = new Insets(15,5,5,5);
                        gbc.gridy = 0;
                        
                    sub_Painel.add(new JLabel("ID: "),gbc); 
                    
                        gbc.gridx = 1;
                        gbc.gridy = 0;
                        tf1 = new JTextField(15);
                           
                    sub_Painel.add(tf1,gbc);
                        gbc.gridx = 0;
                        gbc.gridy = 1;
                    sub_Painel.add(new JLabel("Nome: "),gbc);
                        gbc.gridx = 1;
                        gbc.gridy = 1;
                        tf2 = new JTextField(15);
                    sub_Painel.add(tf2,gbc);
                        gbc.gridx = 0;
                        gbc.gridy = 2;
                    sub_Painel.add(new JLabel("Destino: "),gbc);
                        gbc.gridx = 1;
                        gbc.gridy = 2;
                        tf3 = new JTextField(15);
                    sub_Painel.add(tf3,gbc);
                        gbc.gridx = 0;
                        gbc.gridy = 3;
                    sub_Painel.add(new JLabel("Horário: "),gbc);
                        gbc.gridx = 1;
                        gbc.gridy = 3;
                         tf4 = new JTextField(15);
                    sub_Painel.add(tf4,gbc);
                        gbc.gridx = 0;
                        gbc.gridy = 4;
                    sub_Painel.add(new JLabel("Data: "),gbc);
                         tf5 = new JTextField(15);
                        gbc.gridx = 1;
                        gbc.gridy = 4;
                    sub_Painel.add(tf5,gbc);
                        gbc.gridx = 0;
                        gbc.gridy = 5;
                        
                    sub_Painel.add(new JLabel("Transportadora: "),gbc);
                        gbc.gridx = 1;
                        gbc.gridy = 5;
                         tf6 = new JTextField(15);
                    sub_Painel.add(tf6,gbc);
                        gbc.gridx = 0;
                        gbc.gridy = 6;
                        
                    
                    sub_Painel.add(new JLabel("LUGAR NO.: "),gbc);
                        gbc.gridx = 1;
                        gbc.gridy = 6;
                     tf7 = new JTextField(15);
                    sub_Painel.add(tf7,gbc); 
                        gbc.gridx = 0;
                        gbc.gridy = 7;
                    sub_Painel.add(new JLabel("Valor: "),gbc);
                        gbc.gridx = 1;
                        gbc.gridy = 7;
                        tf8 = new JTextField(15);
                    sub_Painel.add(tf8,gbc);
        /*****************************PAINEL BUTOES******************************************************/
                    JPanel painelButoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));
                    btn1 = new JButton(new ImageIcon("src\\ICONS\\IMPRESS.png"));
                       
                         btn1.setText("Imprimir");
                         btn1.addActionListener(this);
                         btn3 = new JButton(/*new ImageIcon("src\\ICONS\\Cancel.png")*/);
                               btn3.setText("Voltar");
                               btn3.setPreferredSize(new Dimension(100,44));
                               btn3.addActionListener(this);
                            painelButoes.add(btn1);
                       
                            painelButoes.add(btn3);
         /**********************************PAINEL LATERAL***********************************************/
                  JPanel painelLateral = new JPanel(new BorderLayout());
                     JPanel labelPanel = new JPanel(new FlowLayout(FlowLayout.CENTER)); 
                         JLabel label1 = new JLabel("TRANSPORT TICKET");
                                label1.setFont(new Font("Cascadia Mono",Font.BOLD,15));
                                      labelPanel.add(label1);
                         JLabel label2 = new JLabel(new ImageIcon("src\\ICONS\\TICKET-BUS.png")); 
                                JPanel labelPanel2 = new JPanel(new FlowLayout(FlowLayout.CENTER));
                                       labelPanel2.add(label2);
                    painelLateral.setBorder(BorderFactory.createLineBorder(new Color(229, 131, 92)));
                    painelLateral.add(labelPanel,BorderLayout.NORTH);
                    painelLateral.add(labelPanel2,BorderLayout.CENTER);
                
        
            painelGeral.add(sub_Painel,BorderLayout.WEST);
            painelGeral.add(painelButoes,BorderLayout.SOUTH);
            painelGeral.add(painelLateral,BorderLayout.EAST);
            main_container.add(painelGeral);
           frame.pack();
           frame.setVisible(true);
       }
       public static void main(String[] args) {
        new INTERFACE5_PROJECTO();
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if(ae.getSource()== btn1){
            Relatorio r = new Relatorio();
                r.ImprimirRelatorio(tf1.getText(),tf2.getText(),tf3.getText(),tf4.getText(),tf5.getText(),tf6.getText(),
                tf7.getText(),tf8.getText());
        }
        if(ae.getSource() == btn3){
            new INTERFACE4_PROJECTO();
            frame.dispose();
        }
    }
}
