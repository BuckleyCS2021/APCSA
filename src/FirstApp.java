import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class FirstApp {

    public static void main(String[] args) {
        JFrame frame = new JFrame("First App");
        frame.setSize(500,500);
        frame.setLayout(null);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(frame.EXIT_ON_CLOSE);
        JButton button1 = new JButton("Click Me!");
// if using null layout, set position and size for components
// setBounds(x position, y position, width, height)
        button1.setBounds(200, 200, 100, 50);
        frame.add(button1);
    }
}
