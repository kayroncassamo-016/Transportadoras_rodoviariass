package bus_ssytem_management.acessorios;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.text.*;
import java.util.Calendar;
public class DateChooser
{
  JButton[] btn = new JButton[49];
            
  int month = Calendar.getInstance().get(Calendar.MONTH);
  int year =  Calendar.getInstance().get(Calendar.YEAR);;
  JLabel lbl = new JLabel("",JLabel.CENTER);
  String day = "";
  JDialog d;
  
public DateChooser()
  {
    
    d = new JDialog();
    d.setModal(true);
    d.setResizable(false);
    String[] header = {"Sun","Mon","Tue","Wed","Thur","Fri","Sat"};
    JPanel midPanel = new JPanel(new GridLayout(7,7));
  
    for(int x = 0; x < btn.length; x++)
    {
      final int selection = x;
      btn[x] = new JButton();
      btn[x].setContentAreaFilled(false);
    
      if(x>6)
          btn[x].addActionListener(new ActionListener(){
           
              public void actionPerformed(ActionEvent ae){
          
        day = btn[selection].getActionCommand();
        d.dispose();
            }
        }
          );
            if(x < 7){
                btn[x].setFont(new Font("Cascadia Mono",Font.PLAIN,8)); 
                btn[x].setText(header[x]);}
              midPanel.add(btn[x]);
            }
    JPanel lowPanel = new JPanel(new GridLayout(1,3));
           lowPanel.setBorder(BorderFactory.createEmptyBorder(5,5,5,5));
    JButton prevBtn = new JButton("<< Previous");
    prevBtn.addActionListener(new ActionListener(){
        
      public void actionPerformed(ActionEvent ae){
        month--;
        setDates();
      }
    }
    );
    lowPanel.add(prevBtn);
    lowPanel.add(lbl);
    JButton nextBtn = new JButton("Next >> ");
    nextBtn.addActionListener(new ActionListener(){
      public void actionPerformed(ActionEvent ae){
        month++;setDates();}});
    lowPanel.add(nextBtn);
  
        d.add(midPanel,BorderLayout.CENTER);

        d.add(lowPanel,BorderLayout.SOUTH);

        d.pack();
       d.setLocationRelativeTo(null);
        setDates();
        d.setVisible(true);

  }
  public void setDates()
    {
    for(int x = 7; x < btn.length; x++) btn[x].setText("");
       SimpleDateFormat sdf = new SimpleDateFormat("MMMM yyyy");
       Calendar cal = Calendar.getInstance();
       
      cal.set(year,month,1);
      int dayOfWeek = cal.get(Calendar.DAY_OF_WEEK);
    
      int daysInMonth = cal.getActualMaximum(Calendar.DAY_OF_MONTH);
    
      for(int x = 6 + dayOfWeek , day = 1; day <= daysInMonth; x++, day++) 
        btn[x].setText(""+day);
        lbl.setText(sdf.format(cal.getTime()));

        d.setTitle("");
    }
    
public String displayDatePicked()
  {

if(day.equals("")) 
    return day;
      SimpleDateFormat sdf = new SimpleDateFormat("EEEE d MMMM, yyyy");
      Calendar cal = Calendar.getInstance();
      cal.set(year,month,Integer.parseInt(day));
      
    return sdf.format(cal.getTime());
 
  }
}


/*


class Testing
{
  public void buildGUI()
  {
    JLabel startLbl = new JLabel("Start Date:");
    JLabel endLbl = new JLabel("End Date:");
    final JLabel startDate = new JLabel("                                                                ",JLabel.CENTER);
    final JLabel endDate = new JLabel("",JLabel.CENTER);
    JButton startBtn = new JButton("...");
    JButton endBtn = new JButton("...");
    startBtn.setMargin(new Insets(0,0,0,0));
    endBtn.setMargin(new Insets(0,0,0,0));
    JPanel leftPanel = new JPanel(new GridLayout(2,1));
    JPanel midPanel = new JPanel(new GridLayout(2,1));
    JPanel rightPanel = new JPanel(new GridLayout(2,1));
    leftPanel.add(startLbl);
    leftPanel.add(endLbl);
    midPanel.add(startDate);
    midPanel.add(endDate);
    rightPanel.add(startBtn);
    rightPanel.add(endBtn);
    final JFrame f = new JFrame();
    f.getContentPane().add(leftPanel,BorderLayout.WEST);
    f.getContentPane().add(midPanel,BorderLayout.CENTER);
    f.getContentPane().add(rightPanel,BorderLayout.EAST);
    f.pack();
    f.setLocationRelativeTo(null);
    f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    f.setVisible(true);
    startBtn.addActionListener(new ActionListener(){
      public void actionPerformed(ActionEvent ae){
        startDate.setText(new DateChooser(f).displayDatePicked());
      }
    });
    endBtn.addActionListener(new ActionListener(){
      public void actionPerformed(ActionEvent ae){
        endDate.setText(new DateChooser(f).displayDatePicked());
      }
    });
  }
  public static void main(String[] args)
  {
    SwingUtilities.invokeLater(new Runnable(){
      public void run(){
        new Testing().buildGUI();
      }
    });
  }
}*/
