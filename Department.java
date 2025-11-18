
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



public class Department extends JFrame implements ActionListener{
    JTable table;
    JButton back;
    Department(){
        getContentPane().setBackground(WHITE);
        setLayout(null);
        
        
        
        JLabel l1 = new JLabel("Department");
        l1.setBounds(100,10,100,30);
        add(l1);
        
        JLabel l2 = new JLabel("Budget");
        l2.setBounds(370,10,100,30);
        add(l2);
        
       
        
        table = new JTable();
        table.setBounds(10,50,700,350);
        add(table);
        
        try{
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from department");
            table.setModel(DbUtils.resultSetToTableModel(rs));
        }catch (Exception e){
            e.printStackTrace();
        }
        
        back = new JButton("Back");
        back.setBounds(280,400,120,30);
        back.setForeground(WHITE);
        back.setBackground(BLACK);
        back.addActionListener(this);
        add(back);
        
        setBounds(400,200,700,480);
        setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent ae){
        //if(ae.getSource() == back){
            setVisible(false);
            new Reception();
    }
    
    public static void main(String [] args){
        new Department();
    }
        
    
}
