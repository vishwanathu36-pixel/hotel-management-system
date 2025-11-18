package hotel.management.system;

//import com.mysql.cj.protocol.Resultset;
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



public class SearchRoom extends JFrame implements ActionListener{
    JTable table;
    JButton back,submit;
    JComboBox typecombo;
    JCheckBox available;
    SearchRoom(){
        getContentPane().setBackground(WHITE);
        setLayout(null);
        
        JLabel text = new JLabel("Search For Room");
        text.setBounds(400,10,200,30);
        text.setFont(new Font("TAHOMA",Font.PLAIN,20));
        add(text);
        
        JLabel bedtype = new JLabel("Room Bed Type");
        bedtype.setBounds(50,100,100,20);
        add(bedtype);
        
        String typeOptions[] = { "Single Bed" , "Double Bed"};
        typecombo = new JComboBox(typeOptions);
        typecombo.setBounds(150,100,150,20);
        typecombo.setBackground(WHITE);
        add(typecombo);
        
        available = new JCheckBox("Only Display Available");
        available.setBounds(650,100,200,20);
        available.setBackground(WHITE);
        add(available);
        
        
        
      
        JLabel l1 = new JLabel("Room Number");
        l1.setBounds(30,170,100,20);
        add(l1);
       
        
        
        JLabel l2 = new JLabel("Availability");
        l2.setBounds(250,170,100,20);
        add(l2);
        
        JLabel l3 = new JLabel("Status");
        l3.setBounds(450,170,100,20);
        add(l3);
        
        JLabel l4 = new JLabel("Price");
        l4.setBounds(650,170,100,20);
        add(l4);
        
        JLabel l5 = new JLabel("Bed Type");
        l5.setBounds(850,170,100,20);
        add(l5);
        
        table = new JTable();
        table.setBounds(0,200,1000,300);
        add(table);
        
        try{
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from room");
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
                String query1 = "select * from room where bed_type = '"+typecombo.getSelectedItem()+"'"; 
                String query2 = "select * from room where availability = 'Available' AND bed_type = '"+typecombo.getSelectedItem()+"'";
                
                Conn conn = new Conn();
                ResultSet rs;
                if (available.isSelected()){
                    rs = conn.s.executeQuery(query2);
                }else{
                    rs = conn.s.executeQuery(query1);
                }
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
        new SearchRoom();
    }
        
    
}
