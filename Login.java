package hotel.management.system;

import static java.awt.Color.BLACK;
import static java.awt.Color.WHITE;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import java.sql.*;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;

public class Login extends JFrame implements ActionListener{
    
    JTextField username;
    JPasswordField password;
    JButton login, cancel;
    Login(){
        getContentPane().setBackground(WHITE);
        
        setLayout(null);
        
        JLabel user = new JLabel("Username      :");
        user.setBounds(40,20,100,30);
        add(user);
        
        username = new JTextField();
        username.setBounds(150 , 20 , 150 , 30);
        add(username);
        
        JLabel pass = new JLabel("Password       :");
        pass.setBounds(40,70,100,30);
        add(pass);
        
        password = new JPasswordField();
        password.setBounds(150 , 70 , 150 , 30);
        add(password);
        
        login = new JButton("LOGIN");
        login.setBounds(40,150, 100,30);
        login.setBackground(BLACK);
        login.setForeground(WHITE);
        login.addActionListener(this);
        add(login);
        
        cancel = new JButton("CANCEL");
        cancel.setBounds(180,150, 100,30);
        cancel.setBackground(BLACK);
        cancel.setForeground(WHITE);
        cancel.addActionListener(this);
        add(cancel);
        
        //JButton back = new JButton("BACK");
        //back.setBounds(40,200, 100,30);
        //back.setBackground(BLACK);
        //back.setForeground(WHITE);
        //add(back);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/second.jpg"));
        Image i2 = i1.getImage().getScaledInstance(200 , 200 ,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(350,10,200,200);
        add(image);

        setBounds(500 , 200 , 600 , 300 );
        setVisible(true);      
        
    }
    @Override
        public void actionPerformed(ActionEvent ae){
            if (ae.getSource() == login){
                String user = username.getText();
                String pass = password.getText();
                
                try{
                    Conn c= new Conn();   

                    String query = "select  * from login where username = '" + user + "' and password = '" + pass + "'";
                    ResultSet rs = c.s.executeQuery(query);
                    
                    if(rs.next()){
                        setVisible(false);
                        new Dashboard();
                    }else{
                        JOptionPane.showMessageDialog(null, "Invalid usernmae or password");
                    }
                            
                }catch (Exception e){
                    e.printStackTrace();
                }
            }else if (ae.getSource() == cancel){
                setVisible(false);
            }
            
        }
        
         public static void main(String[] args){
        Login login = new Login();
    }
}





