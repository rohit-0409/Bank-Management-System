//handles deposit and withdrawl

import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

public class AmountFrame extends JFrame {

    Account account;
    JTextField amountTextField;
    String cardNumber,pinNumber,transactionTypeName;
    JButton actionbtn,backBtn;

    String depositTitle = "Please enter the amount to deposit";
    String withdrawlTitle = "Please enter the amount to withdrawl";

    AmountFrame(String transactionType,String cardNo,String pinNo,Account acc){

        account = acc;
        transactionTypeName = transactionType;
        cardNumber = cardNo;
        pinNumber = pinNo;

        setSize(new Dimension(800,800));
        setMinimumSize(new Dimension(800,800));

        JPanel bgImage = createResponsivePanel("src/icons/atm.jpg");
        add(bgImage);
        bgImage.setLayout(null);

        JPanel container = getPanel(null);
        scaleChildComponent(bgImage,container);
        bgImage.add(container);

        container.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;

        String title = transactionType.equals("deposit")?depositTitle:withdrawlTitle;
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Roboto",Font.BOLD,15));
        titleLabel.setForeground(new Color(255,255,255));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        gbc.weightx = 1;
        gbc.weighty = 2.5;
        container.add(titleLabel,gbc);

        amountTextField = new JTextField();
        amountTextField.setFont(new Font("Roboto",Font.BOLD,15));
        amountTextField.setHorizontalAlignment(SwingConstants.CENTER);

        gbc.gridy = 1;
        container.add(amountTextField,gbc);

        JPanel menuPanel = getPanel(new Color(255,0,0));
        menuPanel.setLayout(new BorderLayout());

        gbc.gridy = 2;
        gbc.weighty = 5;
        gbc.insets = new Insets(10,0,0,0);
        container.add(menuPanel,gbc);

        JPanel rightPanel = getPanel(new Color(0,0,0));
        menuPanel.add(rightPanel,BorderLayout.EAST);
        rightPanel.setLayout(new GridBagLayout());

        String actionName = transactionTypeName.equals("deposit")?"Deposit":"Withdrawl";
        actionbtn = new JButton(actionName);
        actionbtn.setFont(new Font("Roboto",Font.BOLD,15));

        backBtn = new JButton("Back");
        backBtn.setFont(new Font("Roboto",Font.BOLD,15));

        gbc.weighty = .5;
        gbc.gridy = 0;
        rightPanel.add(actionbtn,gbc);

        gbc.gridy = 1;
        rightPanel.add(backBtn,gbc);

        double balance = account.getBalance()==-1?0: account.getBalance();
        String text = "Balance: "+balance;

        JLabel currentBalanceLabel = new JLabel(text);
        currentBalanceLabel.setForeground(new Color(255,255,255));
        currentBalanceLabel.setFont(new Font("Roboto",Font.BOLD,10));
        menuPanel.add(currentBalanceLabel,BorderLayout.WEST);

        handleMenuBtns(currentBalanceLabel);

        setVisible(true);
    }

    private void handleMenuBtns(JLabel currentBalanceLabel){
        backBtn.addActionListener(e -> {
            setVisible(false);
            new Transection(cardNumber,pinNumber);
        });

        actionbtn.addActionListener(e -> {

            double amount;

            try {
                amount = Double.parseDouble(amountTextField.getText());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null,"Invalid amount");
                return; // Stop here if the input is invalid
            }

            if (transactionTypeName.equals("deposit")) {
                account.deposit(amount);
                currentBalanceLabel.setText("Balance: "+account.getBalance());
            } else if (transactionTypeName.equals("withdrawl")) {
                account.withdraw(amount);
                currentBalanceLabel.setText("Balance: "+account.getBalance());
            } else {
                System.out.println("Unknown transaction type: " + transactionTypeName);
            }
        });
    }

    private void updateChild(Component parent, Component child) {
        int x = (int) (parent.getWidth() * 0.20);
        int y = (int) (parent.getHeight() * 0.33);

        int width = (int) (parent.getWidth() * 0.35);
        int height = (int) (parent.getHeight() * 0.25);

        child.setBounds(x, y, width, height);
//        System.out.println("updateChild size and pos");
    }

    private void scaleChildComponent(Component parent, Component child) {
        parent.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                updateChild(parent, child);
            }
        });

        updateChild(parent, child); // Initial positioning
    }

    private JPanel createResponsivePanel(String imagePath){
        Image image = new ImageIcon(imagePath).getImage();

        return new JPanel(){
            @Override
            protected void paintComponent(Graphics g){
                super.paintComponent(g);
                g.drawImage(image,0,0,getWidth(),getHeight(),this);
            }
        };
    }

    private JPanel getPanel(Color color){
        if (color == null)
            color = new Color(0,0,255);
        JPanel panel = new JPanel();
//        panel.setBackground(color);
        panel.setOpaque(false);
        return panel;
    }

//    public static void main(String[] args){
//        Account acc = new Account("11","11");
//        new AmountFrame("deposit","cardNo","pin",);
//    }
}
