import javax.swing.*;
import java.awt.*;

public class JavaTrainingProjectMain extends JFrame {

    JFrame frame;
    JPanel p1;
    JLabel l1, l2, l3, l4, l5, l6;
    JButton b1, b2, b3, b4 , b5;
    JComboBox c1, c2, c3, c4;
//hang man
    public static void main(String[] args) {
        new JavaTrainingProjectMain();
    }

    JavaTrainingProjectMain() {
        frame = new JFrame("Menu Bar");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 800);

        p1 = new JPanel();
        p1.setPreferredSize(new Dimension(800, 800));
        p1.setBackground(Color.red);
        p1.setLayout(null);

        l1 = new JLabel("WELCOME");
        l1.setForeground(new Color(0x00FF00));
        l1.setFont(new Font("MV Boli", Font.BOLD, 15));
        l1.setBackground(Color.black);

        l1.setOpaque(true);
        l1.setBounds(300, 50, 300, 50);
        p1.add(l1);

        l2 = new JLabel("Quiz");
        l2.setForeground(new Color(0x00FF00));
        l2.setFont(new Font("MV Boli", Font.BOLD, 15));
        l2.setBackground(Color.black);
        l2.setOpaque(true);
        l2.setBounds(160, 150, 100, 50);
        p1.add(l2);

        c1 = new JComboBox(new String[]{"Java"});
        c1.setBounds(270, 165, 150, 30);
        p1.add(c1);

        b1 = new JButton("Submit");
        b1.setBounds(430, 165, 100, 30);
        p1.add(b1);

        l3 = new JLabel("Book Links");
        l3.setForeground(new Color(0x00FF00));
        l3.setFont(new Font("MV Boli", Font.BOLD, 15));
        l3.setBackground(Color.black);
        l3.setOpaque(true);
        l3.setBounds(160, 210, 100, 50);
        p1.add(l3);

        c2 = new JComboBox(new String[]{"java"});
        c2.setBounds(270, 225, 150, 30);
        p1.add(c2);

        b2 = new JButton("Submit");
        b2.setBounds(430, 225, 100, 30);
        p1.add(b2);

        l4 = new JLabel("Games");
        l4.setForeground(new Color(0x00FF00));
        l4.setFont(new Font("MV Boli", Font.BOLD, 15));
        l4.setBackground(Color.black);
        l4.setOpaque(true);
        l4.setBounds(160, 270, 100, 50);
        p1.add(l4);

        c3 = new JComboBox(new String[]{"snake"});
        c3.setBounds(270, 285, 150, 30);
        p1.add(c3);

        b3 = new JButton("Submit");
        b3.setBounds(430, 285, 100, 30);
        p1.add(b3);

        l5 = new JLabel("Feedback");
        l5.setForeground(new Color(0x00FF00));
        l5.setFont(new Font("MV Boli", Font.BOLD, 15));
        l5.setBackground(Color.black);
        l5.setOpaque(true);
        l5.setBounds(160, 330, 100, 50);
        p1.add(l5);

        c4 = new JComboBox(new String[]{"feedback"});
        c4.setBounds(270, 345, 150, 30);
        p1.add(c4);

        b4 = new JButton("Submit");
        b4.setBounds(430, 345, 100, 30);
        p1.add(b4);

        b5 = new JButton("Back");
        b5.setBounds(430, 405, 100, 30);
        p1.add(b5);

        l6 = new JLabel("Bye");
        l6.setForeground(new Color(0x00FF00));
        l6.setFont(new Font("MV Boli", Font.BOLD, 15));
        l6.setBackground(Color.black);
        l6.setOpaque(true);
        l6.setBounds(300, 500, 300, 50);
        p1.add(l6);

        frame.add(p1);
        frame.pack();

        b1.addActionListener(e -> {
            l6.setText("Moving to Quiz Window :) ");
            l1.setText("Bye Hope to see you Again :D ");
            try {
                Thread.sleep(3000);
            } catch (InterruptedException ex) {
                throw new RuntimeException(ex);
            }
//            this.dispose();
            new Quiz1();
                });
        b2.addActionListener(e -> {
            l6.setText("Book Window available soon :) ");
            l1.setText("Still in update :D ");
        });
        b3.addActionListener(e -> {
            l6.setText("Game Window available soon :) ");
            l1.setText("Still in update :D ");
        });
        b4.addActionListener(e -> {
            l6.setText("Moving to FeedBack Window :) ");
            l1.setText("Bye Hope to see you Again :D ");
            try {
                Thread.sleep(3000);
            } catch (InterruptedException ex) {
                throw new RuntimeException(ex);
            }

            new FeedBack1();
        });
        b5.addActionListener(e -> {
            l1.setText("Moving Back to Previous window :)");
            l6.setText("Bye Hope to see you again :D");
                    try {
                        Thread.sleep(2000);
                    } catch (InterruptedException ex) {
                        throw new RuntimeException(ex);
                    }
                    new LoginWindow();
        }
                );
        frame.setVisible(true);
    }
}






















