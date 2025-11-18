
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



public class CustomerInfo extends JFrame implements ActionListener{
    JTable table;
    JButton back;
    CustomerInfo(){
        getContentPane().setBackground(WHITE);
        setLayout(null);
        
        
        JLabel l1 = new JLabel("Document Type");
        l1.setBounds(10,10,100,20);
        add(l1);
        
        JLabel l2 = new JLabel("Document No");
        l2.setBounds(150,10,100,20);
        add(l2);
        
        JLabel l3 = new JLabel("Name");
        l3.setBounds(280,10,100,20);
        add(l3);
        
        JLabel l4 = new JLabel("Gender");
        l4.setBounds(400,10,100,20);
        add(l4);
        
        JLabel l5 = new JLabel("Country");
        l5.setBounds(520,10,100,20);
        add(l5);
        
        JLabel l6 = new JLabel("Room No");
        l6.setBounds(640,10,100,20);
        add(l6);
        
        JLabel l7 = new JLabel("Time");
        l7.setBounds(780,10,100,20);
        add(l7);
        
        JLabel l8 = new JLabel("Deposit");
        l8.setBounds(880,10,100,20);
        add(l8);
        
        table = new JTable();
        table.setBounds(0,40,1000,400);
        add(table);
        
        try{
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from customer");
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
        new CustomerInfo();
    }
        
    
}
