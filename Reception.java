package hotel.management.system;

import static java.awt.Color.BLACK;
import static java.awt.Color.WHITE;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class Reception extends JFrame implements ActionListener{
    
    JButton newCustomer,rooms,dept,allemployee,customers,manager,roomsearch,update,roomstatus,pickup,checkout,logout;
    
    Reception(){
        getContentPane().setBackground(WHITE);
        setLayout(null);
        
        newCustomer = new JButton("New Customer Form");
        newCustomer.setBounds(10,30,200,30);
        newCustomer.setFont(new Font("times of roman",Font.BOLD,16));
        newCustomer.setBackground(BLACK);
        newCustomer.setForeground(WHITE);
        newCustomer.addActionListener(this);
        add(newCustomer);
        
        rooms = new JButton("Rooms");
        rooms.setBounds(10,70,200,30);
        rooms.setBackground(BLACK);
        rooms.setForeground(WHITE);
        rooms.addActionListener(this);
        add(rooms);
        
        dept = new JButton("Department");
        dept.setBounds(10,110,200,30);
        dept.setBackground(BLACK);
        dept.setForeground(WHITE);
        dept.addActionListener(this);
        add(dept);
        
        allemployee = new JButton("AllEmployee");
        allemployee.setBounds(10,150,200,30);
        allemployee.setBackground(BLACK);
        allemployee.setForeground(WHITE);
        allemployee.addActionListener(this);
        add(allemployee);
        
        customers = new JButton("Customer Info");
        customers.setBounds(10,190,200,30);
        customers.setBackground(BLACK);
        customers.setForeground(WHITE);
        customers.addActionListener(this);
        add(customers);
        
        manager = new JButton("Manager");
        manager.setBounds(10,230,200,30);
        manager.setBackground(BLACK);
        manager.setForeground(WHITE);
        manager.addActionListener(this);
        add(manager);
        
        checkout = new JButton("Checkout");
        checkout.setBounds(10,270,200,30);
        checkout.setBackground(BLACK);
        checkout.setForeground(WHITE);
        checkout.addActionListener(this);
        add(checkout);
        
        update = new JButton("Update status");
        update.setBounds(10,310,200,30);
        update.setBackground(BLACK);
        update.setForeground(WHITE);
        update.addActionListener(this);
        add(update);
        
        roomstatus = new JButton("Update Room Status");
        roomstatus.setBounds(10,350,200,30);
        roomstatus.setBackground(BLACK);
        roomstatus.setForeground(WHITE);
        roomstatus.addActionListener(this);
        add(roomstatus);
        
        pickup = new JButton("Pickup Services");
        pickup.setBounds(10,390,200,30);
        pickup.setBackground(BLACK);
        pickup.setForeground(WHITE);
        pickup.addActionListener(this);
        add(pickup);
        
        roomsearch = new JButton("Search Room");
        roomsearch.setBounds(10,430,200,30);
        roomsearch.setBackground(BLACK);
        roomsearch.setForeground(WHITE);
        roomsearch.addActionListener(this);
        add(roomsearch);
        
        logout= new JButton("Logout");
        logout.setBounds(10,470,200,30);
        logout.setBackground(BLACK);
        logout.setForeground(WHITE);
        logout.addActionListener(this);
        add(logout);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/fourth.jpg"));
        JLabel image = new JLabel(i1);
        image.setBounds(250,30,500,470);
        add(image);

        
        
        setBounds(350,200,800,570);
        //setLayout(null);
        setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource() == newCustomer){
            setVisible(false);
            new AddCustomer();
        }else if (ae.getSource() == rooms){
            setVisible(false);
            new Room();
        }else if (ae.getSource() == dept){
            setVisible(false);
            new Department();
        }else if (ae.getSource() == allemployee){
            setVisible(false);
            new EmployeeInfo();
        }else if (ae.getSource() == customers){
            setVisible(false);
            new CustomerInfo();
        }else if (ae.getSource() == manager){
            setVisible(false);
            new ManagerInfo();
        }else if (ae.getSource() == roomsearch){
            setVisible(false);
            new SearchRoom();
        }else if(ae.getSource() == update){
            setVisible(false);
            new UpdateCheck();
        }else if (ae.getSource() == roomstatus){
           setVisible(false);
            new UpdateRoom();
        }else if (ae.getSource() == pickup){
            setVisible(false);
            new Pickup();
        }else if (ae.getSource() == checkout){
            setVisible(false);
            new CheckOut();
        }else if (ae.getSource() == logout){
            setVisible(false);
            System.exit(0);
        }
        
        
    }

    public static void main(String[] args){
        new Reception();
    }
    
}
