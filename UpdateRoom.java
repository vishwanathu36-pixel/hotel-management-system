
package hotel.management.system;

import java.awt.Choice;
import static java.awt.Color.BLACK;
import static java.awt.Color.BLUE;
import static java.awt.Color.WHITE;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class UpdateRoom extends JFrame implements ActionListener{
    Choice ccustomer;
    JTextField tfroom,tfpaid,tfavailable,tfstatus,tfpending;
    JButton back,check,update;
    UpdateRoom(){
        getContentPane().setBackground(WHITE);
        setLayout(null);
        
        JLabel text = new JLabel("Update Room Status");
        text.setBounds(30,20,250,30);
        text.setFont(new Font("TAHOMA",Font.PLAIN,25));
        text.setForeground(BLUE);
        add(text);
        
        JLabel lblid = new JLabel("Customer ID");
        lblid.setBounds(30,80,100,20);
        add(lblid);
        
        ccustomer= new Choice();
        ccustomer.setBounds(200,80,150,25);
        add(ccustomer);
        
        try{
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from customer");
            while(rs.next()){
                ccustomer.add(rs.getString("number"));
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        
        JLabel lblroom = new JLabel("Room Number");
        lblroom.setBounds(30,130,100,20);
        add(lblroom);
        
        tfroom = new JTextField();
        tfroom.setBounds(200,130,150,20);
        add(tfroom);
        
        JLabel lblname = new JLabel("Availibility");
        lblname.setBounds(30,180,100,20);
        add(lblname);
        
        tfavailable = new JTextField();
        tfavailable.setBounds(200,180,150,20);
        add(tfavailable);
        
        JLabel lblcheckin = new JLabel("Cleaning Status");
        lblcheckin.setBounds(30,230,100,20);
        add(lblcheckin);
        
        tfstatus = new JTextField();
        tfstatus.setBounds(200,230,150,20);
        add(tfstatus);
        
        /*JLabel lblpaid = new JLabel("Amount Paid");
        lblpaid.setBounds(30,240,100,20);
        add(lblpaid);
        
        tfpaid = new JTextField();
        tfpaid.setBounds(200,240,150,20);
        add(tfpaid);
        
        JLabel lblpending = new JLabel("Amount Pending");
        lblpending.setBounds(30,280,100,20);
        add(lblpending);
        
        tfpending = new JTextField();
        tfpending.setBounds(200,280,150,20);
        add(tfpending);
        */
        check = new JButton("Check");
        check.setBounds(30,300,100,30);
        check.setForeground(WHITE);
        check.setBackground(BLACK);
        check.addActionListener(this);
        add(check);
        
        update = new JButton("Update");
        update.setBounds(150,300,100,30);
        update.setForeground(WHITE);
        update.setBackground(BLACK);
        update.addActionListener(this);
        add(update);
        
        
        
        back = new JButton("Back");
        back.setBounds(270,300,100,30);
        back.setForeground(WHITE);
        back.setBackground(BLACK);
        back.addActionListener(this);
        add(back);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/seventh.jpg"));
        Image i2 = i1.getImage().getScaledInstance(500,300,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(400,50,500,300);
        add(image);
        
        
        setBounds(300,150,980,450);
        setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource() == check){
            String id = ccustomer.getSelectedItem();
            String query = "select * from customer where number = '"+id+"'";
            
           try{
                Conn c = new Conn();
                ResultSet rs = c.s.executeQuery(query);
                while(rs.next()){
                    tfroom.setText(rs.getString("room"));
                    
                    //
                   // tfpaid.setText(rs.getString("deposit"));
                   // tfpending.setText(rs.getString("pending"));
                }
                
                ResultSet rs2 = c.s.executeQuery("select * from room where roomnumber = '"+tfroom.getText()+"'");
                while(rs2.next()){
                    tfavailable.setText(rs2.getString("availability"));
                    tfstatus.setText(rs2.getString("cleaning_status"));
                }
           }catch(Exception e){
                e.printStackTrace();
            }
            //setVisible(false);
            //new Reception();
        }else if(ae.getSource() == update){
            String number = ccustomer.getSelectedItem();
            String room = tfroom.getText();
            String available = tfavailable.getText();
            String status = tfstatus.getText();
            
            try{
                Conn c = new Conn();
                c.s.executeUpdate("update room set availability = '"+available+"',cleaning_status = '"+status+"' where roomnumber ='"+room+"'");
                
                JOptionPane.showMessageDialog(null,"Data Updated Successfully");
                
                setVisible(false);
                new Reception();
            }catch(Exception e){
                e.printStackTrace();
            }
            
            
        }else{
            setVisible(false);
            new Reception();    
        }
    }
    
    
    
    
    public static void main(String[] args){
        new UpdateRoom();
    }
}
