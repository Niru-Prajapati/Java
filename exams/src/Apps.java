import javax.swing.*;
public class Apps{
    public static void main(String[] args) {
        JFrame f=new JFrame();
        JTextField nameField;
        JTextField passwordField;
        JButton loginButton;
        JButton registerButton;
        f.setTitle("Login");

        JLabel nameLabel=new JLabel("User");
        nameLabel.setBounds(20,20,100,25);
        nameField=new JTextField();
        nameField.setBounds(140,20,200,25);
        f.add(nameLabel);
        f.add(nameField);

        JLabel passwordLabel=new JLabel("Password");
        passwordLabel.setBounds(20,60,100,30);
        passwordField=new JTextField();
        passwordField.setBounds(140,60,200,25);
        f.add(passwordLabel);
        f.add(passwordField);

        loginButton=new JButton("login");
        loginButton.setBounds(140,380,100,25);
        f.add(loginButton);

        registerButton=new JButton("register");
        registerButton.setBounds(240,380,100,25);
        f.add(registerButton);

        f.setSize(400,500);
        f.setLayout(null);
        f.setVisible(true);

    }
}
