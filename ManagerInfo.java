
package hotel.management.system;

//import com.mysql.cj.protocol.Resultset;
import static java.awt.Color.BLACK;
import static java.awt.Color.WHITE;
//import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
//import java.sql.SQLException;
//import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTable;
import net.proteanit.sql.DbUtils;
import java.sql.*;
import javax.swing.JButton;



public class ManagerInfo extends JFrame implements ActionListener{
    JTable table;
    JButton back;
    ManagerInfo(){
        getContentPane().setBackground(WHITE);
        setLayout(null);
        
        
        JLabel l1 = new JLabel("Name");
        l1.setBounds(20,10,100,20);
        add(l1);
        
        JLabel l2 = new JLabel("Age");
        l2.setBounds(160,10,100,20);
        add(l2);
        
        JLabel l3 = new JLabel("Gender");
        l3.setBounds(280,10,100,20);
        add(l3);
        
        JLabel l4 = new JLabel("Job");
        l4.setBounds(400,10,100,20);
        add(l4);
        
        JLabel l5 = new JLabel("Salary");
        l5.setBounds(520,10,100,20);
        add(l5);
        
        JLabel l6 = new JLabel("Phone No");
        l6.setBounds(640,10,100,20);
        add(l6);
        
        JLabel l7 = new JLabel("Email-ID");
        l7.setBounds(760,10,100,20);
        add(l7);
        
        JLabel l8 = new JLabel("Aadhar No");
        l8.setBounds(880,10,100,20);
        add(l8);
        
        table = new JTable();
        table.setBounds(0,40,1000,400);
        add(table);
        
        try{
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from employee where job = 'Manager'");
            table.setModel(DbUtils.resultSetToTableModel(rs));
        }catch (Exception e){
            e.printStackTrace();
        }
        
        back = new JButton("Back");
        back.setBounds(420,500,120,30);
        back.setBackground(BLACK);
        back.setForeground(WHITE);
        back.addActionListener(this);
        add(back);
        
        
        
        setBounds(300,200,1000,600);
        setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent ae){
        //if(ae.getSource() == back){
            setVisible(false);
            new Reception();
    }
    
    
    
    public static void main(String [] args){
        new ManagerInfo();
    }
        
    
}
