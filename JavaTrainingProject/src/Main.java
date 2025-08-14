/*import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.*;
import java.util.Date;

public class Main {
    public static JLabel l1, l4; //here issue

    public static void main(String[] args) {

        JFrame frame = new JFrame();
        frame.setTitle("LOGIN PAGE");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500);
        frame.setLayout(new BorderLayout(10, 10));
        frame.setVisible(true);

            JPanel panel1 = new JPanel();
            JPanel panel2 = new JPanel();
            JPanel panel3 = new JPanel();
            JPanel panel4 = new JPanel();
            JPanel panel5 = new JPanel();

            panel1.setBackground(Color.red);
            panel2.setBackground(Color.green);
            panel3.setBackground(Color.yellow);
            panel4.setBackground(Color.magenta);
            panel5.setBackground(Color.white);


            //PANEL 1 LAYOUT

            panel1.setLayout(null);
            l1 = new JLabel("SIMPLE LOGIN WINDOW", SwingConstants.CENTER);
            panel1.add(l1);
            l1.setForeground(new Color(0x00FF00));
            l1.setFont(new Font("MV Boli", Font.BOLD, 15));
            l1.setBackground(Color.black);
            l1.setOpaque(true);
            l1.setBounds(160, 50, 1220, 50);


            panel5.setLayout(new BorderLayout());

            panel1.setPreferredSize(new Dimension(100, 100));
            panel2.setPreferredSize(new Dimension(150, 100));
            panel3.setPreferredSize(new Dimension(150, 100));
            panel4.setPreferredSize(new Dimension(100, 100));
            panel5.setPreferredSize(new Dimension(100, 100));

            //------------- sub panels --------------------

            JPanel panel6 = new JPanel();
            JPanel panel7 = new JPanel();
            JPanel panel8 = new JPanel();
            JPanel panel9 = new JPanel();
            JPanel panel10 = new JPanel();

            panel6.setBackground(Color.pink);
            panel7.setBackground(Color.blue);
            panel8.setBackground(Color.gray);
            panel9.setBackground(Color.cyan);
            panel10.setBackground(Color.orange);

            panel5.setLayout(new BorderLayout());

            panel6.setPreferredSize(new Dimension(80, 80));
            panel7.setPreferredSize(new Dimension(80, 80));
            panel8.setPreferredSize(new Dimension(80, 80));
            panel9.setPreferredSize(new Dimension(80, 80));
            panel10.setPreferredSize(new Dimension(80, 80));

            panel5.add(panel6, BorderLayout.NORTH);
            panel5.add(panel7, BorderLayout.SOUTH);
            panel5.add(panel8, BorderLayout.WEST);
            panel5.add(panel9, BorderLayout.EAST);
            panel5.add(panel10, BorderLayout.CENTER);

            //------------- sub panels --------------------

            frame.add(panel1, BorderLayout.NORTH);
            frame.add(panel2, BorderLayout.WEST);
            frame.add(panel3, BorderLayout.EAST);
            frame.add(panel4, BorderLayout.SOUTH);
            frame.add(panel5, BorderLayout.CENTER);
            //PANEL6 LAYOUT LOWER PART
            panel6.setLayout(null);
            JLabel l2 = new JLabel("ENTER CREDENTIALS", SwingConstants.CENTER);
            panel6.add(l2);
            l2.setForeground(new Color(0xFFA500));
            l2.setFont(new Font("MV Boli", Font.BOLD, 15));
            l2.setBackground(Color.black);
            l2.setOpaque(true);
            l2.setBounds(80, 30, 1058, 50);

            //PANEL4 LAYOUT LOWER PART
            panel4.setLayout(null);
            JLabel l3 = new JLabel("Hello ,Notifications here :) ", SwingConstants.CENTER);
            panel4.add(l3);
            l3.setForeground(new Color(0x00FF00));
            l3.setFont(new Font("MV Boli", Font.BOLD, 15));
            l3.setBackground(Color.black);
            l3.setOpaque(true);
            l3.setBounds(160, 0, 1220, 50);


            //PANEL7 LAYOUT LOWER PART
            panel7.setLayout(null);
            l4 = new JLabel("Hello :D) ", SwingConstants.CENTER);
            panel7.add(l4);
            l4.setForeground(new Color(0xFFA500));
            l4.setFont(new Font("MV Boli", Font.BOLD, 15));
            l4.setBackground(Color.black);
            l4.setOpaque(true);
            l4.setBounds(80, 0, 1058, 50);

            //now Panel10 for button textfield ,label;
            panel10.setLayout(null);
            JLabel user = new JLabel("Enter UserName : ");
            user.setForeground(new Color(0xcc00ff));
            user.setFont(new Font("MV Boli", Font.BOLD, 15));
            user.setBackground(Color.black);
            user.setOpaque(true);


            JLabel pass = new JLabel("Enter PassWord : ");
            pass.setForeground(new Color(0xcc00ff));
            pass.setFont(new Font("MV Boli", Font.BOLD, 15));
            pass.setBackground(Color.black);
            pass.setOpaque(true);


            JButton create = new JButton("CREATE");
            create.setFont(new Font("Comic Sans", Font.BOLD, 15));
            create.setForeground(Color.magenta);
            create.setBackground(Color.black);
            create.setBorder(BorderFactory.createEtchedBorder());


            JButton login = new JButton("LOGIN");
            login.setFont(new Font("Comic Sans", Font.BOLD, 15));
            login.setForeground(Color.magenta);
            login.setBackground(Color.black);
            login.setBorder(BorderFactory.createEtchedBorder());


            JTextField id = new JTextField(20);
            id.setFont(new Font("Consolas", Font.PLAIN, 15));
            id.setForeground(new Color(0x00FF00));
            id.setBackground(Color.black);
            id.setCaretColor(Color.white);


            JPasswordField pss = new JPasswordField(20);
            pss.setFont(new Font("Consolas", Font.PLAIN, 15));
            pss.setForeground(new Color(0x00FF00));
            pss.setBackground(Color.black);
            pss.setCaretColor(Color.white);


            user.setBounds(50, 50, 150, 25); // x, y, width, height
            id.setBounds(200, 50, 200, 25);
            pass.setBounds(50, 100, 150, 25);
            pss.setBounds(200, 100, 200, 25);
            create.setBounds(100, 150, 100, 30);
            login.setBounds(250, 150, 100, 30);

            panel10.add(user);
            panel10.add(id);
            panel10.add(pass);
            panel10.add(pss);
            panel10.add(create);
            panel10.add(login);

            frame.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    l1.setText("WELCOME TO LOGIN PAGE");
                }
            });

            frame.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseExited(MouseEvent e) {
                    l1.setText("BYE BYE HOPE TO SEE YOU AGAIN");
//                try {
//                    Thread.sleep(2000);
//                } catch (InterruptedException ex) {
//                    throw new RuntimeException(ex);
//                }
//                l1.setText("SIMPLE LOGIN WINDOW");
                }
            });


            KeyboardFocusManager.getCurrentKeyboardFocusManager().addKeyEventDispatcher(e -> {
                if (e.getID() == KeyEvent.KEY_TYPED || e.getID() == KeyEvent.KEY_PRESSED) {
                    l4.setText("Don't let others see what you type");


                }
                return false;
            });
            KeyboardFocusManager.getCurrentKeyboardFocusManager().addKeyEventDispatcher(e -> {
                if (e.getID() == KeyEvent.KEY_RELEASED) {
                    l4.setText("Thanks for info");


                }
                return false;
            });


            create.addActionListener(e -> {
                String username = id.getText().trim();
                String password = new String(pss.getPassword()).trim();

                if (username.isEmpty() || password.isEmpty()) {
                    l4.setText("Please enter both username and password.");
                    return;
                }

                try {
                    Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/dbp", "root", "12345678");

                    // Check if username already exists in credentials table
                    String checkSql = "SELECT * FROM credentials WHERE username=?";
                    PreparedStatement checkStmt = conn.prepareStatement(checkSql);
                    checkStmt.setString(1, username);
                    ResultSet resultSet = checkStmt.executeQuery();

                    if (resultSet.next()) {
                        l4.setText("Username already exists. Please choose a different one.");
                        l3.setText("Hello ,Notifications here :) ");
                    } else {
                        // Insert new user into credentials table
                        String insertSql = "INSERT INTO credentials (username, password, created_at) VALUES (?, ?, ?)";
                        PreparedStatement insertStmt = conn.prepareStatement(insertSql);
                        insertStmt.setString(1, username);
                        insertStmt.setString(2, password);
                        insertStmt.setTimestamp(3, new Timestamp(new Date().getTime()));
                        insertStmt.executeUpdate();

                        // Insert or update last login in login_history table
                        String loginSql = "INSERT INTO login_history (username, last_login) VALUES (?, ?) ";
                        PreparedStatement loginStmt = conn.prepareStatement(loginSql);
                        loginStmt.setString(1, username);
                        loginStmt.setTimestamp(2, new Timestamp(new Date().getTime()));
                        loginStmt.executeUpdate();

                        l3.setText("Account created successfully.");
                        l4.setText("Moving to next Window ");
                        l1.setText("SIMPLE LOGIN WINDOW");
                        try {
                            Thread.sleep(5000);
                        } catch (InterruptedException ex) {
                            throw new RuntimeException(ex);
                        }

                        new JavaTrainingProjectMain();
                        try {
                            Thread.sleep(2000);
                        } catch (InterruptedException ex) {
                            throw new RuntimeException(ex);
                        }
                        frame.dispose();
                    }

                    conn.close();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                    l4.setText("Failed to create account. Please try again.");
                }
            });

            login.addActionListener(e -> {
                String username = id.getText().trim();
                String password = new String(pss.getPassword()).trim();

                if (username.isEmpty() || password.isEmpty()) {
                    l4.setText("Please enter both username and password.");
                    return;
                }

                try {
                    Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/dbp", "root", "12345678");

                    // Verify username and password in credentials table
                    String verifySql = "SELECT * FROM credentials WHERE username=? AND password=?";
                    PreparedStatement verifyStmt = conn.prepareStatement(verifySql);
                    verifyStmt.setString(1, username);
                    verifyStmt.setString(2, password);
                    ResultSet resultSet = verifyStmt.executeQuery();

                    if (resultSet.next()) {
                        // Update last login in login_history table
                        String updateSql = "UPDATE login_history SET last_login=? WHERE username=?";
                        PreparedStatement updateStmt = conn.prepareStatement(updateSql);
                        updateStmt.setTimestamp(1, new Timestamp(new Date().getTime()));
                        updateStmt.setString(2, username);
                        updateStmt.executeUpdate();

                        l3.setText("Login successful!");
                        l4.setText("Moving to Next Window");
                        l1.setText("SIMPLE LOGIN WINDOW");
                        try {
                            Thread.sleep(2000);
                        } catch (InterruptedException ex) {
                            throw new RuntimeException(ex);
                        }
                        new JavaTrainingProjectMain();
//                        new Quiz1();

                    } else {
                        l3.setText("Invalid username or password. Please try again or create an account.");
                    }

                    conn.close();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                    l3.setText("Login failed. Please try again.");
                }
            });
        }
    }
    */
