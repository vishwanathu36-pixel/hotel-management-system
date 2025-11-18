package hotel.management.system;

//import com.mysql.cj.protocol.Resultset;
import java.awt.Choice;
import static java.awt.Color.BLACK;
import static java.awt.Color.WHITE;
import java.awt.Font;
//import java.awt.Image;
import java.awt.event.ActionEvent;
import java.sql.ResultSet;
import java.awt.event.ActionListener;
//import java.sql.SQLException;
//import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTable;
//import net.proteanit.sql.DbUtils;
//import java.sql.*;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import net.proteanit.sql.DbUtils;



public class Pickup extends JFrame implements ActionListener{
    JTable table;
    JButton back,submit;
    Choice typeofcar;
    JCheckBox available;
    Pickup(){
        getContentPane().setBackground(WHITE);
        setLayout(null);
        
        JLabel text = new JLabel("PickUp Services");
        text.setBounds(400,10,200,30);
        text.setFont(new Font("TAHOMA",Font.PLAIN,20));
        add(text);
        
        JLabel bedtype = new JLabel("Type of Car");
        bedtype.setBounds(50,100,100,20);
        add(bedtype);
        
        typeofcar = new Choice();
        typeofcar.setBounds(150,100,200,25);
        add(typeofcar);
        
        try{
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from driver");
            while(rs.next()){
                typeofcar.add(rs.getString("brand"));
            }
        }catch(Exception e){
            e.printStackTrace();
        }

        
        /*available = new JCheckBox("Only Display Available");
        available.setBounds(650,100,200,20);
        available.setBackground(WHITE);
        add(available);
        */
        
        
      
        JLabel l1 = new JLabel("Name");
        l1.setBounds(30,160,100,20);
        add( l1);
       
        
        
        JLabel l2 = new JLabel("Age");
        l2.setBounds(200,160,100,20);
        add(l2);
        
        JLabel l3 = new JLabel("Gender");
        l3.setBounds(330,170,100,20);
        add(l3);
        
        JLabel l4 = new JLabel("Company");
        l4.setBounds(460,170,100,20);
        add(l4);
        
        JLabel l5 = new JLabel("Brand");
        l5.setBounds(630,170,100,20);
        add(l5);
        
        JLabel l6 = new JLabel("Availability");
        l6.setBounds(740,170,100,20);
        add(l6);
        
        JLabel l7 = new JLabel("Location");
        l7.setBounds(890,170,100,20);
        add(l7);
        
        
        
        table = new JTable();
        table.setBounds(0,200,1000,300);
        add(table);
        
        try{
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from driver");
            table.setModel(DbUtils.resultSetToTableModel(rs));
        }catch (Exception e){
            e.printStackTrace();
        }
        
        submit = new JButton("Submit");
        submit.setBounds(200,500,100,20);
        submit.setBackground(BLACK);
        submit.setForeground(WHITE);
        submit.addActionListener(this);
        add(submit);
        
        back = new JButton("Back");
        back.setBounds(400,500,100,20);
        back.setBackground(BLACK);
        back.setForeground(WHITE);
        back.addActionListener(this);
        add(back);
        
        
        
        setBounds(300,100,1000,600);
        setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent ae){
        if (ae.getSource() == submit){
            try{
                String query = "select * from driver where brand = '"+typeofcar.getSelectedItem()+"'"; 
                
                Conn conn = new Conn();
                ResultSet rs;
                rs = conn.s.executeQuery(query);
                table.setModel(DbUtils.resultSetToTableModel(rs));
            }catch(Exception e){
                e.printStackTrace();
            }
        }else{
            setVisible(false);
            new Reception();
        }
    }
    
    
    
    public static void main(String [] args){
        new Pickup();
    }
        
    
}
