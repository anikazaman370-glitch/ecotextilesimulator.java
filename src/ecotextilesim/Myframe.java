package ecotextilesim;
import javax.swing.*;
import java.awt.*;
public class Myframe extends JFrame {
Myframe()
{
    this.setTitle("Eco-Textile Simulator");
    this.setSize(1280, 720);
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    this.setResizable(false);
    this.setLayout(new BorderLayout());
    ImageIcon icon = new ImageIcon("logo.png.jpeg");
    this.setIconImage(icon.getImage());


    this.getContentPane().setBackground(new Color(20, 87, 65));


    JLabel heading = new JLabel("Welcome To Eco-Textile Simulator");
    heading.setFont(new Font("Verdana", Font.BOLD, 55));
    heading.setForeground(Color.WHITE);
    heading.setHorizontalAlignment(JLabel.CENTER);
    heading.setVerticalAlignment(JLabel.TOP);

    this.add(heading, BorderLayout.NORTH);

    this.setVisible(true);
}
}
