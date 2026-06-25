import javax.accessibility.AccessibleComponent;
import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.jar.JarEntry;

public class Transection extends JFrame {

    JButton depositBtn,fastCashBtn,pinChangeBtn,cashWithdrawlBtn,miniStatementBtn,balanceEnquiryBtn,exitBtn;
    String cardNumber, pinNumber;
    Account account;

    Transection(String cardNo,String pinNo){

        account = new Account(cardNo,pinNo);

        cardNumber = cardNo;
        pinNumber = pinNo;

        setSize(new Dimension(800,800));
        setMinimumSize(new Dimension(800,800));

        JPanel bgImage = createImagePanel("src/icons/atm.jpg");
        bgImage.setSize(new Dimension(200,200));
        add(bgImage);

        bgImage.setLayout(null);

        JPanel container = getJPanel(null);
        bgImage.add(container);
        container.setOpaque(false);
//
        int x = (int) (bgImage.getWidth() * 0.15);
        int y = (int) (bgImage.getHeight() * 0.2);
        container.setLocation(x, y);

        int sizex = (int) (bgImage.getWidth() * .4);
        int sizey = (int) (bgImage.getHeight() * .3);
        container.setSize(new Dimension(sizex,sizey));

        bgImage.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                int x = (int) (bgImage.getWidth() * 0.2);
                int y = (int) (bgImage.getHeight() * .33);

                container.setLocation(x, y);

                int sizex = (int) (bgImage.getWidth() * .35);
                int sizey = (int) (bgImage.getHeight() * .25);
                container.setSize(new Dimension(sizex,sizey));
            }
        });

        container.setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("Please select your Transaction");
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setFont(new Font("Roboto",Font.BOLD,15));
        titleLabel.setForeground(new Color(255,255,255));
//        titleLabel.setBorder(getBorder());
        container.add(titleLabel,BorderLayout.NORTH);

        JPanel leftPanel = getJPanel(new Color(0,255,0));
        leftPanel.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;

        gbc.weighty = 1;
        gbc.weightx = 1;
        gbc.gridx = 0;
        gbc.gridy = 0;

        depositBtn = new JButton("Deposit");
        fastCashBtn = new JButton("Fash Cash");
        pinChangeBtn = new JButton("Pin Change");

        depositBtn.setFont(new Font("Roboto",Font.BOLD,12));
        fastCashBtn.setFont(new Font("Roboto",Font.BOLD,12));
        pinChangeBtn.setFont(new Font("Roboto",Font.BOLD,12));

        gbc.insets = new Insets(10, 0, 0, 0);
        leftPanel.add(depositBtn,gbc);

        gbc.gridy = 1;
        leftPanel.add(fastCashBtn,gbc);

        gbc.gridy = 2;
        leftPanel.add(pinChangeBtn,gbc);

        container.add(leftPanel,BorderLayout.WEST);

        //rightPanel
        JPanel rightPanel = getJPanel(new Color(0,255,0));
        rightPanel.setLayout(new GridBagLayout());

        gbc.weighty = 1;
        gbc.weightx = 1;
        gbc.gridx = 0;
        gbc.gridy = 0;

        cashWithdrawlBtn = new JButton("Cash Withdrawl");
        miniStatementBtn = new JButton("Mini Statement");
        balanceEnquiryBtn = new JButton("Balance Enquiry");
        exitBtn = new JButton("Exit");

        cashWithdrawlBtn.setFont(new Font("Roboto",Font.BOLD,12));
        miniStatementBtn.setFont(new Font("Roboto",Font.BOLD,12));
        balanceEnquiryBtn.setFont(new Font("Roboto",Font.BOLD,12));
        exitBtn.setFont(new Font("Roboto",Font.BOLD,12));

        gbc.insets = new Insets(10, 0, 0, 0);
        rightPanel.add(cashWithdrawlBtn,gbc);

        gbc.gridy = 1;
        rightPanel.add(miniStatementBtn,gbc);

        gbc.gridy = 2;
        rightPanel.add(balanceEnquiryBtn,gbc);

        gbc.gridy = 3;
        rightPanel.add(exitBtn,gbc);

        container.add(rightPanel,BorderLayout.EAST);

        handleBtns();
        setVisible(true);
    }

    private void handleBtns(){

        exitBtn.addActionListener(e -> {
            setVisible(false);
        });

        depositBtn.addActionListener(e -> {
            setVisible(false);
            new AmountFrame("deposit",cardNumber,pinNumber,account);
        });

        cashWithdrawlBtn.addActionListener(e -> {
            setVisible(false);
            new AmountFrame("withdrawl",cardNumber,pinNumber,account);
        });
    }

    private JPanel createImagePanel(String imagePath) {

        Image image = new ImageIcon(imagePath).getImage();

        return new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(image, 0, 0, getWidth(), getHeight(), this);
            }
        };
    }

    private JPanel getJPanel(Color color){
        if (color == null)
            color = new Color(255,0,0);
        JPanel panel = new JPanel();
//        panel.setBackground(color);
        panel.setOpaque(false);
        return panel;
    }

    private Border getBorder(){
        return BorderFactory.createLineBorder(new Color(0,0,0),5);
    }

//    public static void main(String[] args){
//        new Transection();
//    }
}
