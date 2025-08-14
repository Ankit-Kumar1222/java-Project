import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.*;

public class FeedBack {


    public static void main(String[] args)
    {

        FeedBack1 obj = new FeedBack1();

    }

}


class FeedBack1 implements ChangeListener {

     String a;
    JFrame frame;
    JPanel panel;
    JLabel label;
    JSlider slider;
    JButton submit,back;


    FeedBack1(){

        frame = new JFrame("FeedBack");
        panel = new JPanel();
        label = new JLabel();
        slider = new JSlider(0,10,5);
        submit=new JButton("Submit");
        panel.setBackground(new Color(255,0,0));

        slider.setPreferredSize(new Dimension(400,200));

        slider.setPaintTicks(true);
        slider.setMinorTickSpacing(1);

        slider.setPaintTrack(true);
        slider.setMajorTickSpacing(2);

        slider.setPaintLabels(true);
        slider.setFont(new Font("MV Boli",Font.PLAIN,15));
        label.setFont(new Font("MV Boli",Font.PLAIN,25));
        submit.setFont(new Font("MV Boli",Font.PLAIN,25));


        submit.setForeground(new Color(255,0,255));
        submit.setBackground(new Color(0,0,0));
        submit.setBounds(500,500,40,40);
        submit.setFocusable(false);
        slider.setOrientation(SwingConstants.VERTICAL);

        back =new JButton("Back");
        back.setFont(new Font("MV Boli",Font.PLAIN,25));
        back.setForeground(new Color(255,0,255));
        back.setBackground(new Color(0,0,0));
        back.setBounds(500,500,40,40);
        back.setFocusable(false);




        label.setText("FeedBack = "+ slider.getValue());

        slider.addChangeListener(this);

        panel.add(slider);
        panel.add(label);
        frame.add(panel);
        panel.add(submit);
        panel.add(back);
        submit.addActionListener(e -> {
                    a = label.getText();
                    JOptionPane.showConfirmDialog(null,"FeedBack submitted","Notification",JOptionPane.OK_OPTION);
                }
                );
        back.addActionListener(e -> {
//            textarea.setText("Moving to Previous Window");
//            textfield.setText("Bye Bye ;)");
            try {
                Thread.sleep(2000);
            } catch (InterruptedException ex) {
                throw new RuntimeException(ex);
            }
            new JavaTrainingProjectMain();
        });
        frame.setSize(420,420);
        frame.setVisible(true);

    }

    @Override
    public void stateChanged(ChangeEvent e) {

        label.setText("Feedback = "+ slider.getValue());



    }

}

