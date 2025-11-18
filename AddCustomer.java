package hotel.management.system;

import java.awt.Choice;
import static java.awt.Color.BLACK;
import static java.awt.Color.WHITE;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import java.sql.*;
import java.util.Date;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class AddCustomer extends JFrame implements ActionListener{
    JComboBox comboid;
    JTextField tfnumber,tfname,tfcountry,tfdeposit;
    JRadioButton rbmale,rbfemale;
    Choice croom;
    JButton add,back;
    JLabel checkintime,lbltime;
    AddCustomer(){
        getContentPane().setBackground(WHITE);
        setLayout(null);
        
        JLabel text = new JLabel("NEW CUSTOMER FORM");
        text.setBounds(100,20,300,30);
        text.setFont(new Font("Raleway",Font.BOLD,20));
        add(text);
        
        JLabel lblid = new JLabel("ID");
        lblid.setBounds(35,80,100,20);
        lblid.setFont(new Font("Raleway",Font.PLAIN,20));
        lblid.setBackground(WHITE);
        add(lblid);
        
        String options[] = {"Aadhar Card","Passport","Driving License","Voter-id Card","Ration Card"};
        comboid = new JComboBox(options);
        comboid.setBackground(WHITE);
        comboid.setBounds(200,80,150,20);
        add(comboid);
        
        JLabel lblnumber = new JLabel("Number");
        lblnumber.setBounds(35,120,100,20);
        lblnumber.setFont(new Font("Raleway",Font.PLAIN,20));
        add(lblnumber);
        
        tfnumber = new JTextField();
        tfnumber.setBounds(200,120,150,20);
        add(tfnumber);
        
        JLabel lblname = new JLabel("Name");
        lblname.setBounds(35,160,100,25);
        lblname.setFont(new Font("Raleway",Font.PLAIN,20));
        add(lblname);
        
        tfname = new JTextField();
        tfname.setBounds(200,160,150,20);
        add(tfname);
        
        JLabel lblgender = new JLabel("Gender");
        lblgender.setBounds(35,200,100,25);
        lblgender.setFont(new Font("Raleway",Font.PLAIN,20));
        add(lblgender);
        
        rbmale = new JRadioButton("Male");
        rbmale.setBounds(200,200,60,25);
        rbmale.setBackground(WHITE);
        rbmale.setFont(new Font("Tahoma",Font.PLAIN,16));
        add(rbmale);
        
        rbfemale = new JRadioButton("Female");
        rbfemale.setBounds(270,200,100,25);
        rbfemale.setFont(new Font("Tahoma",Font.PLAIN,16));
        rbfemale.setBackground(WHITE);
        add(rbfemale);
        
        ButtonGroup bg = new ButtonGroup();
        bg.add(rbmale);
        bg.add(rbfemale);
        
        JLabel lblcountry = new JLabel("Country");
        lblcountry.setBounds(35,240,100,25);
        lblcountry.setFont(new Font("Raleway",Font.PLAIN,20));
        add(lblcountry);
        
        tfcountry = new JTextField();
        tfcountry.setBounds(200,240,150,20);
        add(tfcountry);
        
        JLabel lblallocatedroom = new JLabel("Room No");
        lblallocatedroom.setBounds(35,280,150,25);
        lblallocatedroom.setFont(new Font("Raleway",Font.PLAIN,20));
        add(lblallocatedroom);
        
        croom = new Choice();
        
        try{
            Conn conn = new Conn();
            String query = "select * from room where availability = 'available'";
            ResultSet rs = conn.s.executeQuery(query);
            while(rs.next()){
                croom.add(rs.getString("roomnumber")); 
            }
        } catch (Exception e){
            e.printStackTrace();
        }
        
        croom.setBounds(200,280,150,25);
        add(croom);
        
        
        //tfallocated = new JTextField();
        //tfallocated.setBounds(200,280,150,20);
        //add(tfallocated);
        
        
        //////////////////////////////////////////////////
        
        
        
        
        
        lbltime = new JLabel("Checkin Time");
        lbltime.setBounds(35,320,150,20);
        lbltime.setFont(new Font("Raleway",Font.PLAIN,20));
        add(lbltime);
        
        Date date = new Date();
        
        checkintime = new JLabel("" + date);
        checkintime.setBounds(200,320,150,25);
        checkintime.setFont(new Font("Raleway",Font.PLAIN,16));
        add(checkintime);
        
        
      //  tfcheck = new JTextField("" + date);
        //tfcheck.setBounds(200,320,150,20);
        //add(tfcheck);
        
        JLabel lbldeposit = new JLabel("Deposit");
        lbldeposit.setBounds(35,360,100,25);
        lbldeposit.setFont(new Font("Raleway",Font.PLAIN,20));
        add(lbldeposit);
        
        tfdeposit = new JTextField();
        tfdeposit.setBounds(200,360,150,25);
        add(tfdeposit);
        
        add = new JButton("Add");
        add.setBounds(50,420,120,30);
        add.setBackground(BLACK);
        add.setForeground(WHITE);
        add.addActionListener(this);
        //addcustomer.setFont(new Font("Raleway",Font.PLAIN,20));        
        add(add);
        
        back = new JButton("Back");
        back.setBounds(200,420,120,30);
        back.setBackground(BLACK);
        back.setForeground(WHITE);
        back.addActionListener(this);
        add(back);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/fifth.png"));
        Image i2 = i1.getImage().getScaledInstance(300,400,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(400,50,300,400);
        add(image);
        
        setBounds(350,200,800,550);
        setVisible(true);
        
    
    }
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource() == add){
            String id = (String)comboid.getSelectedItem();
            String number = tfnumber.getText();
            String name = tfname.getText();
            String gender = null;
            
            if(rbmale.isSelected()){
                gender = "Male";
            }else{
                gender = "Female";
                
            }
            String country = tfcountry.getText();
            String room = croom.getSelectedItem();
            String time = checkintime.getText();
            String deposit = tfdeposit.getText();
            
            try{
                String query = "insert into customer values('"+id+"','"+number+"','"+name+"','"+gender+"','"+country+"','"+room+"','"+time+"','"+deposit+"')";  
                String query2 = "update room set availability = 'occupied' where roomnumber = '"+room+"'";
                
                Conn conn = new Conn();
                
                conn.s.executeUpdate(query);
                conn.s.executeUpdate(query2);
                
                JOptionPane.showMessageDialog(null,"New Customer Added Successfully");
                
                setVisible(false);
                new Reception();
                
                
            }catch(Exception e){
                e.printStackTrace();
            }
    
        }else if(ae.getSource() == back){
            setVisible(false);
            new Reception();
            
        }
    }
    public static void main(String[] args){
        new AddCustomer();
        
    }

}