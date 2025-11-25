package hotel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
        
public class Login extends JFrame implements ActionListener {
    
    JTextField username;
    JPasswordField password;
    JButton login,cancel;
    
    Login(){
       // getContentPane().setBackground(Color.WHITE);
        
        setLayout(null);
        
        JLabel user=new JLabel("Username");
        user.setBounds(230,300,100,30);
        user.setFont(new Font("serif",Font.PLAIN,20));
        add(user);
        
        username=new JTextField();
        username.setBounds(450,300,250,40);
        username.setFont(new Font("serif",Font.PLAIN,20));
        add(username);
        
         JLabel pass=new JLabel("Password");
        pass.setBounds(230,450,100,30);
        pass.setFont(new Font("serif",Font.PLAIN,20));
        add(pass);
        
         password=new JPasswordField ();
        password.setBounds(450,450,250,40);
        password.setFont(new Font("serif",Font.PLAIN,20));
        add(password);
        
        login=new JButton("Login");
        login.setBounds(200,600,250,60);
        login.setBackground(Color.BLACK);
        login.setForeground(Color.WHITE);
        login.setFont(new Font("serif",Font.PLAIN,20));
        login.addActionListener(this);
        add(login);
        
        cancel=new JButton("Cancel");
        cancel.setBounds(480,600,220,60);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.setFont(new Font("serif",Font.PLAIN,20));
        cancel.addActionListener(this);
        add(cancel);
        
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/second.jpg"));
        Image i2=i1.getImage().getScaledInstance(600, 600, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(800,150,600,600);
        add(image);
        
        setBounds(0,0,1550,1000);
        setVisible(true);
        }
    
        public void actionPerformed(ActionEvent ae){
           if(ae.getSource() == login){
              String user = username.getText();
              String pass = password.getText();
              
              try{
                 Conn c=new Conn();
                 
                 String query="select * from login where username = '" + user + "' and password = '" + pass +"'";
                 
                ResultSet rs = c.s.executeQuery(query);
                
                if(rs.next()){
                    setVisible(false);
                    new Dashboard();
                }else{
                    JOptionPane.showMessageDialog(null,"Invalid username or password");
                    setVisible(false);
                }
              }catch(Exception e){
                  e.printStackTrace();
              }

           }else if(ae.getSource() == cancel){
               setVisible(false);
           } 
            
        }    
    
    public static void main(String[]args){
        new Login();
    }
}
