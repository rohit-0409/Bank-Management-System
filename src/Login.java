import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Login extends JFrame {

    JTextField cardNoTextField,pinTextField;

    Login(){

        setSize(800,600);
        setMinimumSize(new Dimension(800,600));

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel,BoxLayout.Y_AXIS));

        JPanel header = new JPanel();
        header.setBackground(new Color(20,20,20,20));

        JPanel body = new JPanel();

        header.setPreferredSize(new Dimension(800,150));
        body.setPreferredSize(new Dimension(800,200));

        header.setLayout(new BoxLayout(header,BoxLayout.X_AXIS));

        ImageIcon titleIcon = new ImageIcon("src/icons/Safe Outline 256.png");
        Image scaled = titleIcon.getImage().getScaledInstance(120,120,Image.SCALE_SMOOTH);
        titleIcon = new ImageIcon(scaled);
        JLabel icon = new JLabel(titleIcon);

        JLabel titleText = new JLabel("Regi Bank");
        titleText.setFont(new Font("Roboto",Font.BOLD,100));

        mainPanel.add(header);
        mainPanel.add(body);

        header.add(Box.createHorizontalGlue());

        header.add(icon);
        header.add(Box.createHorizontalStrut(15));
        header.add(titleText);

        header.add(Box.createHorizontalGlue());

        System.out.println(header.getLayout());

        //-body work
        body.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridx = 0;                       // same column
        gbc.fill = GridBagConstraints.BOTH;  // stretch panels
        gbc.weightx = 1;                     // use full width


//-- panels

        JPanel cardPanel = cretePanel(new Color(0,0,255));
        JPanel pinPanel = cretePanel(new Color(0,255,0));
        JPanel actionPanel = cretePanel(new Color(255,255,0));


// card
        gbc.gridy = 0;      // row 0
        gbc.weighty = 0.15;  // 30% height
        body.add(cardPanel, gbc);

        cardPanel.setLayout(new GridLayout(1,2));

        JLabel cardTitle = new JLabel("Card No:");
        cardTitle.setFont(new Font("Roboto",Font.BOLD,60));
        cardTitle.setPreferredSize(new Dimension(0,0));
        cardTitle.setHorizontalAlignment(SwingConstants.CENTER);

        cardNoTextField = new JTextField();
        cardNoTextField.setFont(new Font("Roboto",Font.BOLD,40));
        cardNoTextField.setHorizontalAlignment(SwingConstants.CENTER);

        cardPanel.add(cardTitle);
        cardPanel.add(cardNoTextField);
// pin
        gbc.gridy = 1;      // row 1
        gbc.weighty = 0.15;  // 30% height
        body.add(pinPanel, gbc);

        pinPanel.setLayout(new GridLayout(1,2));

        JLabel pinTitle = new JLabel("Pin No:");
        pinTitle.setPreferredSize(new Dimension(0,0));
        pinTitle.setFont(new Font("Roboto",Font.BOLD,60));
        pinTitle.setHorizontalAlignment(SwingConstants.CENTER);

        pinTextField = new JTextField();
        pinTextField.setHorizontalAlignment(SwingConstants.CENTER);
//        pinTextField.setBorder(getBorder(null));
        pinTextField.setFont(new Font("Roboto",Font.BOLD,40));

        pinPanel.add(pinTitle);
        pinPanel.add(pinTextField);

// actions
        gbc.gridy = 2;      // row 2
        gbc.weighty = 0.7;  // 40% height
        body.add(actionPanel, gbc);

        gbc.weightx = 2;
        gbc.fill = GridBagConstraints.BOTH;

        actionPanel.setLayout(new GridBagLayout());

        JButton singInbtn = new JButton("Sign in");
        singInbtn.setFont(new Font("Roboto",Font.BOLD,20));
        singInbtn.setForeground(new Color(0,0,255));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = .5;
        gbc.weighty = 1;
        actionPanel.add(singInbtn,gbc);

        JButton clearBtn = new JButton("Clear");
        clearBtn.setFont(new Font("Roboto",Font.BOLD,20));
        clearBtn.setForeground(new Color(0,0,255));

        clearBtn.addActionListener(e -> {
            cardNoTextField.setText("");
            pinTextField.setText("");
        });

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = .5;
        gbc.weighty = 1;
        actionPanel.add(clearBtn,gbc);

        JButton signUpBtn = new JButton("Sign up");
        signUpBtn.setFont(new Font("Roboto",Font.BOLD,20));
        signUpBtn.setForeground(new Color(0,0,255));

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 1;
        gbc.weighty = 1;
        gbc.gridwidth = 2;
        actionPanel.add(signUpBtn,gbc);

        signUpBtn.addActionListener(e -> {
            setVisible(false);
            new SignOne();
        });

        singInbtn.addActionListener(e -> {
            if (cardNoTextField.getText().equals("") || pinTextField.getText().equals("")){
                JOptionPane.showMessageDialog(null,"Card Number or Pin can not be empty.");
                return;
            }

            try {
                Conn con = new Conn();

                String getCardQuery = "select * from bank where cardNo = ? and pin = ?";
                PreparedStatement ps = con.c.prepareStatement(getCardQuery);
                ps.setString(1,cardNoTextField.getText());
                ps.setString(2,pinTextField.getText());

                ResultSet rs = ps.executeQuery();
                System.out.println(rs);

                if (rs.next()){
                    setVisible(false);
                    new Transection(cardNoTextField.getText(),pinTextField.getText());
                }else
                    JOptionPane.showMessageDialog(null,"Invalid card number or pin.");

            }catch (Exception exception){
                throw new RuntimeException(exception);
            }
        });

        add(mainPanel);
        setVisible(true);
    }

    private static JPanel cretePanel(Color color){
        if(color == null){
            color = new Color(0,0,0);
        }
        JPanel panel = new JPanel();
//        panel.setBackground(color);
        return panel;
    }

    private static Border getBorder(Color color){
        return BorderFactory.createLineBorder(color,4);
    }

    public static void main(String []args){
        new Login();
    }

}
