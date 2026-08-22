import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginForm extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JComboBox<String> cmbGender;
    private float cardOpacity = 0.0f;
    private Image bgImage;

    // =========================
    // COLORS
    // =========================

    // Text colors
    private final Color COLOR_TEXT_CREAM =
            new Color(248, 241, 233);

    private final Color COLOR_TEXT_MUTED =
            new Color(201, 182, 166);

    // Light input colors
    private final Color COLOR_INPUT_BG =
            new Color(245, 238, 230);

    private final Color COLOR_INPUT_TEXT =
            new Color(45, 32, 24);

    private final Color COLOR_INPUT_BORDER =
            new Color(220, 205, 190);

    // Light Golden Sign In
    private final Color COLOR_GOLD =
            new Color(230, 190, 90);

    private final Color COLOR_GOLD_HOVER =
            new Color(210, 165, 65);

    // Dark Green Create Account
    private final Color COLOR_GREEN =
            new Color(22, 101, 52);

    private final Color COLOR_GREEN_HOVER =
            new Color(16, 80, 42);


    public LoginForm() {

        setTitle("SMS Portal - Administrator Login");

        setSize(1100, 680);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setExtendedState(
                JFrame.MAXIMIZED_BOTH
        );

        setResizable(true);


        // =========================
        // LOAD BACKGROUND IMAGE
        // =========================

        try {

            File imgFile =
                    new File("C:\\Users\\U S E R\\Downloads\\Random-main\\Student management System\\Images\\login_bg.jpg");

            if (!imgFile.exists()) {
                imgFile =
                        new File("C:\\\\Users\\\\U S E R\\\\Downloads\\\\Random-main\\\\Student management System\\\\Images\\\\login_bg.jpg.png");
            }

            if (!imgFile.exists()) {
                imgFile =
                        new File("Images/bg.jpg");
            }

            if (imgFile.exists()) {

                bgImage =
                        new ImageIcon(
                                imgFile.getAbsolutePath()
                        ).getImage();
            }

        } catch (Exception ignored) {
        }


        // =========================
        // MAIN BACKGROUND
        // =========================

        JPanel mainBackground =
                new JPanel() {

                    @Override
                    protected void paintComponent(
                            Graphics g) {

                        super.paintComponent(g);

                        Graphics2D g2d =
                                (Graphics2D) g.create();

                        if (bgImage != null) {

                            g2d.drawImage(
                                    bgImage,
                                    0,
                                    0,
                                    getWidth(),
                                    getHeight(),
                                    this
                            );

                            g2d.setColor(
                                    new Color(
                                            18,
                                            12,
                                            9,
                                            160
                                    )
                            );

                            g2d.fillRect(
                                    0,
                                    0,
                                    getWidth(),
                                    getHeight()
                            );

                        } else {

                            GradientPaint gp =
                                    new GradientPaint(
                                            0,
                                            0,
                                            new Color(
                                                    20,
                                                    14,
                                                    11
                                            ),
                                            getWidth(),
                                            getHeight(),
                                            new Color(
                                                    38,
                                                    26,
                                                    20
                                            )
                                    );

                            g2d.setPaint(gp);

                            g2d.fillRect(
                                    0,
                                    0,
                                    getWidth(),
                                    getHeight()
                            );
                        }

                        g2d.dispose();
                    }
                };

        mainBackground.setLayout(
                new GridBagLayout()
        );


        // =========================
        // GLASS CARD
        // =========================

        JPanel card =
                new JPanel() {

                    @Override
                    protected void paintComponent(
                            Graphics g) {

                        Graphics2D g2 =
                                (Graphics2D) g.create();

                        g2.setRenderingHint(
                                RenderingHints.KEY_ANTIALIASING,
                                RenderingHints.VALUE_ANTIALIAS_ON
                        );

                        g2.setRenderingHint(
                                RenderingHints.KEY_STROKE_CONTROL,
                                RenderingHints.VALUE_STROKE_PURE
                        );

                        g2.setComposite(
                                AlphaComposite.getInstance(
                                        AlphaComposite.SRC_OVER,
                                        cardOpacity
                                )
                        );

                        int w = getWidth();
                        int h = getHeight();


                        // Shadow
                        g2.setColor(
                                new Color(
                                        0,
                                        0,
                                        0,
                                        110
                                )
                        );

                        g2.fillRoundRect(
                                4,
                                6,
                                w - 8,
                                h - 8,
                                26,
                                26
                        );


                        // Glass Body
                        g2.setColor(
                                new Color(
                                        35,
                                        24,
                                        18,
                                        210
                                )
                        );

                        g2.fillRoundRect(
                                2,
                                2,
                                w - 5,
                                h - 5,
                                24,
                                24
                        );


                        // Glass Border
                        g2.setColor(
                                new Color(
                                        240,
                                        225,
                                        210,
                                        65
                                )
                        );

                        g2.setStroke(
                                new BasicStroke(1.2f)
                        );

                        g2.drawRoundRect(
                                2,
                                2,
                                w - 5,
                                h - 5,
                                24,
                                24
                        );

                        g2.dispose();

                        super.paintComponent(g);
                    }
                };


        card.setOpaque(false);

        card.setPreferredSize(
                new Dimension(
                        400,
                        570
                )
        );

        card.setLayout(
                new BoxLayout(
                        card,
                        BoxLayout.Y_AXIS
                )
        );

        card.setBorder(
                new EmptyBorder(
                        32,
                        36,
                        32,
                        36
                )
        );


        // =========================
        // ICON
        // =========================

        JLabel lblIcon =
                new JLabel(
                        "☕",
                        SwingConstants.CENTER
                );

        lblIcon.setFont(
                new Font(
                        Font.SANS_SERIF,
                        Font.PLAIN,
                        42
                )
        );

        lblIcon.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );


        // =========================
        // TITLE
        // =========================

        JLabel lblTitle =
                new JLabel(
                        "Welcome Back",
                        SwingConstants.CENTER
                );

        lblTitle.setFont(
                new Font(
                        Font.SANS_SERIF,
                        Font.BOLD,
                        24
                )
        );

        lblTitle.setForeground(
                COLOR_TEXT_CREAM
        );

        lblTitle.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );


        // =========================
        // SUBTITLE
        // =========================

        JLabel lblSub =
                new JLabel(
                        "Administrator Control Portal",
                        SwingConstants.CENTER
                );

        lblSub.setFont(
                new Font(
                        Font.SANS_SERIF,
                        Font.PLAIN,
                        12
                )
        );

        lblSub.setForeground(
                COLOR_TEXT_MUTED
        );

        lblSub.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );


        // =========================
        // USERNAME
        // =========================

        JLabel lblUser =
                new JLabel("Username");

        lblUser.setFont(
                new Font(
                        Font.SANS_SERIF,
                        Font.BOLD,
                        12
                )
        );

        lblUser.setForeground(
                COLOR_TEXT_CREAM
        );

        txtUsername =
                createGlassTextField();


        // =========================
        // PASSWORD
        // =========================

        JLabel lblPass =
                new JLabel("Password");

        lblPass.setFont(
                new Font(
                        Font.SANS_SERIF,
                        Font.BOLD,
                        12
                )
        );

        lblPass.setForeground(
                COLOR_TEXT_CREAM
        );

        txtPassword =
                createGlassPasswordField();


        // =========================
        // GENDER
        // =========================

        JLabel lblGen =
                new JLabel("Gender");

        lblGen.setFont(
                new Font(
                        Font.SANS_SERIF,
                        Font.BOLD,
                        12
                )
        );

        lblGen.setForeground(
                COLOR_TEXT_CREAM
        );


        cmbGender =
                new JComboBox<>(
                        new String[]{
                                "Select",
                                "Male",
                                "Female"
                        }
                );

        cmbGender.setFont(
                new Font(
                        Font.SANS_SERIF,
                        Font.PLAIN,
                        13
                )
        );

        cmbGender.setBackground(
                COLOR_INPUT_BG
        );

        cmbGender.setForeground(
                COLOR_INPUT_TEXT
        );

        cmbGender.setFocusable(false);


        // Light dropdown renderer
        cmbGender.setRenderer(
                new DefaultListCellRenderer() {

                    @Override
                    public Component
                    getListCellRendererComponent(
                            JList<?> list,
                            Object value,
                            int index,
                            boolean isSelected,
                            boolean cellHasFocus) {

                        JLabel label =
                                (JLabel)
                                super
                                .getListCellRendererComponent(
                                        list,
                                        value,
                                        index,
                                        isSelected,
                                        cellHasFocus
                                );

                        label.setBackground(
                                isSelected
                                        ? new Color(
                                                230,
                                                215,
                                                200
                                        )
                                        : COLOR_INPUT_BG
                        );

                        label.setForeground(
                                COLOR_INPUT_TEXT
                        );

                        label.setBorder(
                                BorderFactory
                                .createEmptyBorder(
                                        5,
                                        8,
                                        5,
                                        8
                                )
                        );

                        return label;
                    }
                }
        );


        // =========================
        // SIGN IN BUTTON
        // LIGHT GOLDEN
        // =========================

        JButton btnLogin =
                createGlassButton(
                        "Sign In",
                        COLOR_GOLD,
                        COLOR_GOLD_HOVER
                );


        // =========================
        // CREATE ACCOUNT BUTTON
        // DARK GREEN
        // =========================

        JButton btnRegister =
                createGlassButton(
                        "Create New Account",
                        COLOR_GREEN,
                        COLOR_GREEN_HOVER
                );


        // =========================
        // ADD COMPONENTS
        // =========================

        card.add(lblIcon);

        card.add(
                Box.createRigidArea(
                        new Dimension(0, 4)
                )
        );

        card.add(lblTitle);

        card.add(lblSub);

        card.add(
                Box.createRigidArea(
                        new Dimension(0, 18)
                )
        );


        // Username Panel
        JPanel userPanel =
                new JPanel(
                        new BorderLayout(0, 4)
                );

        userPanel.setOpaque(false);

        userPanel.setMaximumSize(
                new Dimension(
                        330,
                        52
                )
        );

        userPanel.add(
                lblUser,
                BorderLayout.NORTH
        );

        userPanel.add(
                txtUsername,
                BorderLayout.CENTER
        );

        card.add(userPanel);


        card.add(
                Box.createRigidArea(
                        new Dimension(0, 8)
                )
        );


        // Password Panel
        JPanel passPanel =
                new JPanel(
                        new BorderLayout(0, 4)
                );

        passPanel.setOpaque(false);

        passPanel.setMaximumSize(
                new Dimension(
                        330,
                        52
                )
        );

        passPanel.add(
                lblPass,
                BorderLayout.NORTH
        );

        passPanel.add(
                txtPassword,
                BorderLayout.CENTER
        );

        card.add(passPanel);


        card.add(
                Box.createRigidArea(
                        new Dimension(0, 8)
                )
        );


        // Gender Panel
        JPanel genPanel =
                new JPanel(
                        new BorderLayout(0, 4)
                );

        genPanel.setOpaque(false);

        genPanel.setMaximumSize(
                new Dimension(
                        330,
                        52
                )
        );

        genPanel.add(
                lblGen,
                BorderLayout.NORTH
        );

        genPanel.add(
                cmbGender,
                BorderLayout.CENTER
        );

        card.add(genPanel);


        card.add(
                Box.createRigidArea(
                        new Dimension(0, 20)
                )
        );


        // Buttons
        card.add(btnLogin);

        card.add(
                Box.createRigidArea(
                        new Dimension(0, 10)
                )
        );

        card.add(btnRegister);


        mainBackground.add(card);

        setContentPane(
                mainBackground
        );


        // =========================
        // ENTER KEY LOGIN
        // =========================

        KeyAdapter enterKey =
                new KeyAdapter() {

                    @Override
                    public void keyPressed(
                            KeyEvent e) {

                        if (e.getKeyCode()
                                == KeyEvent.VK_ENTER) {

                            performLogin();
                        }
                    }
                };

        txtUsername.addKeyListener(
                enterKey
        );

        txtPassword.addKeyListener(
                enterKey
        );


        // =========================
        // BUTTON ACTIONS
        // =========================

        btnLogin.addActionListener(
                e -> performLogin()
        );

        btnRegister.addActionListener(
                e -> performRegister()
        );


        // Fade Animation
        startFadeInAnimation(card);
    }


    // =========================
    // FADE IN ANIMATION
    // =========================

    private void startFadeInAnimation(
            JPanel panel) {

        Timer fadeTimer =
                new Timer(
                        20,
                        null
                );

        fadeTimer.addActionListener(
                e -> {

                    cardOpacity += 0.05f;

                    if (cardOpacity >= 1.0f) {

                        cardOpacity = 1.0f;

                        fadeTimer.stop();
                    }

                    panel.repaint();
                }
        );

        fadeTimer.start();
    }


    // =========================
    // CREATE BUTTON
    // =========================

    private JButton createGlassButton(
            String text,
            Color baseColor,
            Color hoverColor) {

        JButton btn =
                new JButton(text) {

                    @Override
                    protected void paintComponent(
                            Graphics g) {

                        Graphics2D g2 =
                                (Graphics2D)
                                g.create();

                        g2.setRenderingHint(
                                RenderingHints
                                .KEY_ANTIALIASING,
                                RenderingHints
                                .VALUE_ANTIALIAS_ON
                        );

                        g2.setColor(
                                getModel()
                                .isRollover()
                                        ? hoverColor
                                        : baseColor
                        );

                        g2.fill(
                                new RoundRectangle2D.Double(
                                        0,
                                        0,
                                        getWidth(),
                                        getHeight(),
                                        10,
                                        10
                                )
                        );

                        g2.dispose();

                        super.paintComponent(g);
                    }
                };

        btn.setMaximumSize(
                new Dimension(
                        330,
                        38
                )
        );

        btn.setFont(
                new Font(
                        Font.SANS_SERIF,
                        Font.BOLD,
                        13
                )
        );

        btn.setForeground(
                Color.WHITE
        );

        btn.setContentAreaFilled(
                false
        );

        btn.setBorderPainted(
                false
        );

        btn.setFocusPainted(
                false
        );

        btn.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        btn.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        return btn;
    }


    // =========================
    // LIGHT USERNAME FIELD
    // =========================

    private JTextField
    createGlassTextField() {

        JTextField tf =
                new JTextField();

        tf.setFont(
                new Font(
                        Font.SANS_SERIF,
                        Font.PLAIN,
                        13
                )
        );

        tf.setBackground(
                COLOR_INPUT_BG
        );

        tf.setForeground(
                COLOR_INPUT_TEXT
        );

        tf.setCaretColor(
                COLOR_GOLD
        );

        tf.setBorder(
                BorderFactory
                .createCompoundBorder(
                        BorderFactory
                        .createLineBorder(
                                COLOR_INPUT_BORDER,
                                1
                        ),

                        BorderFactory
                        .createEmptyBorder(
                                6,
                                10,
                                6,
                                10
                        )
                )
        );

        return tf;
    }


    // =========================
    // LIGHT PASSWORD FIELD
    // =========================

    private JPasswordField
    createGlassPasswordField() {

        JPasswordField pf =
                new JPasswordField();

        pf.setFont(
                new Font(
                        Font.SANS_SERIF,
                        Font.PLAIN,
                        13
                )
        );

        pf.setBackground(
                COLOR_INPUT_BG
        );

        pf.setForeground(
                COLOR_INPUT_TEXT
        );

        pf.setCaretColor(
                COLOR_GOLD
        );

        pf.setBorder(
                BorderFactory
                .createCompoundBorder(
                        BorderFactory
                        .createLineBorder(
                                COLOR_INPUT_BORDER,
                                1
                        ),

                        BorderFactory
                        .createEmptyBorder(
                                6,
                                10,
                                6,
                                10
                        )
                )
        );

        return pf;
    }


    // =========================
    // LOGIN
    // =========================

    private void performLogin() {

        String username =
                txtUsername
                .getText()
                .trim();

        String password =
                new String(
                        txtPassword
                        .getPassword()
                ).trim();


        if (username.isEmpty()
                || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter Username and Password."
            );

            return;
        }


        try (
                Connection con =
                        DBConnection
                        .getConnection()
        ) {

            String sql =
                    "SELECT gender FROM admins " +
                    "WHERE username = ? " +
                    "AND password = ?";


            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(
                    1,
                    username
            );

            ps.setString(
                    2,
                    password
            );


            ResultSet rs =
                    ps.executeQuery();


            if (rs.next()) {

                String gender =
                        rs.getString(
                                "gender"
                        );

                dispose();

                new MainApp(
                        username,
                        gender
                ).setVisible(true);

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid credentials!",
                        "Login Failed",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (Exception ex) {

            ex.printStackTrace();
        }
    }


    // =========================
    // REGISTER
    // =========================

    private void performRegister() {

        String username =
                txtUsername
                .getText()
                .trim();

        String password =
                new String(
                        txtPassword
                        .getPassword()
                ).trim();

        String gender =
                cmbGender
                .getSelectedItem()
                .toString();


        if (username.isEmpty()
                || password.isEmpty()
                || gender.equals("Select")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill all fields."
            );

            return;
        }


        try (
                Connection con =
                        DBConnection
                        .getConnection()
        ) {

            String sql =
                    "INSERT INTO admins " +
                    "(username, password, gender) " +
                    "VALUES (?, ?, ?)";


            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(
                    1,
                    username
            );

            ps.setString(
                    2,
                    password
            );

            ps.setString(
                    3,
                    gender
            );


            ps.executeUpdate();


            JOptionPane.showMessageDialog(
                    this,
                    "Account Created Successfully!"
            );


        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Username already exists!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    // =========================
    // MAIN
    // =========================

    public static void main(
            String[] args) {

        SwingUtilities.invokeLater(
                () -> new LoginForm()
                        .setVisible(true)
        );
    }
}
