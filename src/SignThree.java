import com.mysql.cj.PreparedQuery;
import com.mysql.cj.exceptions.StreamingNotifiable;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.sql.PreparedStatement;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Random;

public class SignThree extends JFrame {

    JPanel header,body;
    JRadioButton savingAccountRB,currentAccountRB,fixedDepositAccountRB,recurringDepositAccountRB,
    atmCardRB,internetBankingRB,mobileBankingRB,alertsRB,chequeBookRB,estatementRB;
    JButton submitBtn,cancelBtn;
    String cardNo,pinNo;
    long formNo;

    Font defaultFont = new Font("Roboto",Font.BOLD,40);

    GridBagConstraints gbc = new GridBagConstraints();

    SignThree(long number){
        formNo = number;

        gbc.fill = GridBagConstraints.BOTH;

        setSize(new Dimension(800,800));
        setMinimumSize(new Dimension(800,800));
        setLayout(new GridBagLayout());

        header = createPanel(null);
        body = createPanel(new Color(0,255,0));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1;
        gbc.weighty = .15;
        add(header,gbc);

        gbc.gridy = 1;
        gbc.weighty = .85;
        add(body,gbc);

        //header
        header.setLayout(new BorderLayout());

        JLabel title = new JLabel("Page 3: Account Details");
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setFont(defaultFont);
        title.setPreferredSize(new Dimension(0,0));
        header.add(title,BorderLayout.CENTER);

        //body
        body.setLayout(new GridBagLayout());
        body.setPreferredSize(new Dimension(0,0));

        createAccountTypeSelector();
        createCardNoAndPinPanel(1,"Card Number:","Your 16 digit card numbe",false);
        createCardNoAndPinPanel(2,"Pin:","Your 4 digit pin",true);
        createServiceRequiredPanel();
        createFooter();
        handleMenu();

        setVisible(true);
    }

    private void handleMenu(){

        submitBtn.addActionListener(e -> submit());

        cancelBtn.addActionListener(e -> {
            setVisible(false);
        });
    }

    private void submit(){

        String query = "insert into signupThree values(?,?,?,?,?,?,?,?,?,?)";
        String bankQuery = "insert into bank values(?,?,?,?,?)";

        String accountType,atmCard,internetBanking,mobileBanking,alerts,chequeBook,estatements;
        accountType = null;
        atmCard = null;
        internetBanking = null;
        mobileBanking = null;
        alerts = null;
        chequeBook = null;
        estatements = null;

        if (savingAccountRB.isSelected())
            accountType = "saving";
        else if (fixedDepositAccountRB.isSelected())
            accountType = "fixed deposit";
        else if (currentAccountRB.isSelected())
            accountType = "current account";
        else if (recurringDepositAccountRB.isSelected())
            accountType = "recurring deposit";

        atmCard = atmCardRB.isSelected()? "yes":"no";
        internetBanking = internetBankingRB.isSelected()? "yes":"no";
        mobileBanking = mobileBankingRB.isSelected()? "yes":"no";
        alerts = alertsRB.isSelected()? "yes":"no";
        chequeBook = chequeBookRB.isSelected()? "yes":"no";
        estatements = estatementRB.isSelected()? "yes":"no";

        try {
            Conn con = new Conn();
            PreparedStatement ps = con.c.prepareStatement(query);
            ps.setLong(1,formNo);
            ps.setString(2,accountType);
            ps.setString(3,cardNo);
            ps.setString(4,pinNo);
            ps.setString(5,atmCard);
            ps.setString(6,internetBanking);
            ps.setString(7,mobileBanking);
            ps.setString(8,alerts);
            ps.setString(9,chequeBook);
            ps.setString(10,estatements);

            ps.executeUpdate();

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

            String dateTime = LocalDateTime.now().format(formatter);

            PreparedStatement ps2 = con.c.prepareStatement(bankQuery);
            ps2.setString(1,cardNo);
            ps2.setString(2,pinNo);
            ps2.setString(3,String.valueOf(0));
            ps2.setString(4,dateTime);

            String transactionInfo = "account created";
            ps2.setString(5,accountType);

            ps2.executeUpdate();

            JOptionPane.showMessageDialog(null,"Submitted");
            System.out.println(ps);
        }catch (Exception e){
            throw new RuntimeException(e);
        }

        setVisible(false);
    }

    private void createAccountTypeSelector(){
        JPanel container = createPanel(new Color(0,0,255));
//        container.setBorder(createBorder());
        container.setLayout(new BorderLayout());
        container.setPreferredSize(new Dimension(0,0));

        gbc.weighty = .25;
        gbc.weightx = 1;
        gbc.gridy = 0;

        body.add(container,gbc);

        JPanel titlePanel = createPanel(null);
//        titlePanel.setPreferredSize(new Dimension(0,0));
//        titlePanel.setBorder(createBorder());
        container.add(titlePanel,BorderLayout.NORTH);

        JLabel title = new JLabel("Account Type");
        title.setFont(new Font("Roboto",Font.BOLD,20));
        titlePanel.add(title);
//        title.setBorder(createBorder());

        JPanel options = new JPanel(new GridLayout(2, 2, 100, 15));

        savingAccountRB = new JRadioButton("Saving Account");
        fixedDepositAccountRB = new JRadioButton("Fixed Deposit Account");
        currentAccountRB = new JRadioButton("Current Account");
        recurringDepositAccountRB = new JRadioButton("Recurring Deposit Account");

        savingAccountRB.setFont(new Font("Roboto",Font.BOLD,15));
        fixedDepositAccountRB.setFont(new Font("Roboto",Font.BOLD,15));
        currentAccountRB.setFont(new Font("Roboto",Font.BOLD,15));
        recurringDepositAccountRB.setFont(new Font("Roboto",Font.BOLD,15));

        ButtonGroup group = new ButtonGroup();
        group.add(savingAccountRB);
        group.add(fixedDepositAccountRB);
        group.add(currentAccountRB);
        group.add(recurringDepositAccountRB);

        options.add(savingAccountRB);
        options.add(fixedDepositAccountRB);
        options.add(currentAccountRB);
        options.add(recurringDepositAccountRB);

        container.add(options,BorderLayout.CENTER);
        container.add(Box.createHorizontalStrut(40),BorderLayout.EAST);
        container.add(Box.createHorizontalStrut(40),BorderLayout.WEST);
    }

    private void createCardNoAndPinPanel(int coloumn,String title,String descrip,boolean isPinPanel){
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;

        JPanel container = createPanel(new Color(0,0,255));
//        container.setBorder(createBorder());
        container.setPreferredSize(new Dimension(0,0));
        container.setLayout(new GridBagLayout());

        gbc.weighty = .15;
        gbc.weightx = 1;
        gbc.gridy = coloumn;

        body.add(container,gbc);

        JPanel titlePanel = createPanel(null);
        JPanel textFieldPanel = createPanel(new Color(0,255,0));

        titlePanel.setPreferredSize(new Dimension(0,0));
        textFieldPanel.setPreferredSize(new Dimension(0,0));

        gbc.weightx = .3;
        gbc.gridx = 0;
        gbc.gridy = 0;
        container.add(titlePanel,gbc);

        gbc.gridx = 1;
        gbc.weightx = .7;
        container.add(textFieldPanel,gbc);

        titlePanel.setLayout(new BoxLayout(titlePanel,BoxLayout.Y_AXIS));
        JLabel titleLabel = new JLabel(title);
        JLabel descriptionLabel = new JLabel(descrip);

        titleLabel.setPreferredSize(new Dimension(0,0));
        descriptionLabel.setPreferredSize(new Dimension(0,0));

        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        descriptionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        titlePanel.add(Box.createVerticalStrut(10));
        titlePanel.add(titleLabel);
        titlePanel.add(descriptionLabel);

        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        descriptionLabel.setHorizontalAlignment(SwingConstants.CENTER);

        titleLabel.setFont(new Font("Roboto",Font.BOLD,30));
        descriptionLabel.setFont(new Font("Roboto",Font.PLAIN,15));

//        titleLabel.setBorder(createBorder());
//        descriptionLabel.setBorder(createBorder());

        textFieldPanel.setLayout(new BorderLayout());
        textFieldPanel.setPreferredSize(new Dimension(0,0));

        long number = isPinPanel? generatePin() : generateCardNo();

        if (isPinPanel)
            pinNo = String.valueOf(number);
        else
            cardNo = String.valueOf(number);

        String formatteddNo = formatCNo(number);
        JLabel cardNoLabel = new JLabel(formatteddNo);
//        cardNoLabel.setBorder(createBorder());
        cardNoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        cardNoLabel.setFont(new Font("Roboto",Font.BOLD,20));

        textFieldPanel.add(cardNoLabel,BorderLayout.CENTER);
    }

    private void  createServiceRequiredPanel(){
        JPanel container = createPanel(new Color(0,0,255));
//        container.setBorder(createBorder());
        container.setLayout(new BorderLayout());
        container.setPreferredSize(new Dimension(0,0));

        gbc.weighty = .25;
        gbc.weightx = 1;
        gbc.gridy = 3;

        body.add(container,gbc);

        JPanel titlePanel = createPanel(null);
//        titlePanel.setPreferredSize(new Dimension(0,0));
//        titlePanel.setBorder(createBorder());
        container.add(titlePanel,BorderLayout.NORTH);

        JLabel title = new JLabel("Services Required:");
        title.setFont(new Font("Roboto",Font.BOLD,20));
        titlePanel.add(title);
//        title.setBorder(createBorder());

        JPanel options = new JPanel(new GridLayout(3, 3, 100, 15));

        atmCardRB = new JRadioButton("ATM CARD");
        internetBankingRB = new JRadioButton("Internet Banking");
        mobileBankingRB = new JRadioButton("Mobile Banking");
        alertsRB = new JRadioButton("EMAIL & SMS Alerts");
        chequeBookRB = new JRadioButton("Cheque Book");
        estatementRB = new JRadioButton("E-Statements");

        options.add(atmCardRB);
        options.add(internetBankingRB);
        options.add(mobileBankingRB);
        options.add(alertsRB);
        options.add(chequeBookRB);
        options.add(estatementRB);

        container.add(options,BorderLayout.CENTER);
        container.add(Box.createHorizontalStrut(40),BorderLayout.EAST);
        container.add(Box.createHorizontalStrut(40),BorderLayout.WEST);
    }

    private void createFooter(){
        JPanel container = createPanel(new Color(0,0,255));
//        container.setBorder(createBorder());
        container.setPreferredSize(new Dimension(0,0));
        container.setLayout(new BoxLayout(container,BoxLayout.Y_AXIS));
        gbc.weighty = .1;
        gbc.weightx = 1;
        gbc.gridy = 4;

        body.add(container,gbc);

        JRadioButton declareration = new JRadioButton("I hereby declare that the above entered details are correct to the best of my knowledge");
        declareration.setPreferredSize(new Dimension(0,0));
        declareration.setAlignmentX(Component.CENTER_ALIGNMENT);
        container.add(declareration);

        container.add(Box.createVerticalStrut(10));
        JPanel menuPanel = createPanel(null);
        menuPanel.setLayout(new BoxLayout(menuPanel,BoxLayout.X_AXIS));
        menuPanel.setPreferredSize(new Dimension(0,0));
        container.add(menuPanel);

        JButton submit = new JButton("Submit");
        submit.setFont(new Font("Roboto",Font.BOLD,15));
        submit.setPreferredSize(new Dimension(0,0));

        JButton cancel = new JButton("Cancel");
        cancel.setFont(new Font("Roboto",Font.BOLD,15));
        cancel.setPreferredSize(new Dimension(0,0));

        menuPanel.add(submit);
        menuPanel.add(Box.createHorizontalStrut(20));
        menuPanel.add(cancel);

        submitBtn = submit;
        cancelBtn = cancel;
    }

    private JPanel createPanel(Color color){
        if (color == null)
            color = new Color(255,0,0);
        JPanel panel = new JPanel();
//        panel.setBackground(color);
        return panel;
    }

    private int generatePin(){
        Random random = new Random();
        StringBuilder cardNumber = new StringBuilder();
        for(int i = 0; i < 4; i++) {
            cardNumber.append(random.nextInt(10));
        }
        return  Integer.parseInt(cardNumber.toString());
    }

    private long generateCardNo(){
        Random random = new Random();
        StringBuilder cardNumber = new StringBuilder();
        for(int i = 0; i < 16; i++) {
            cardNumber.append(random.nextInt(10));
        }
        return  Long.parseLong(cardNumber.toString());
    }

    private String formatCNo(long number){
        System.out.println(number);
        String cardNo = String.valueOf(number);
        char[] arr = cardNo.toCharArray();
        StringBuilder formattedCardNo = new StringBuilder();

        for (int i = 0; i < arr.length; i++) {
            char c = arr[i];
            if (i<=11)
                c = 'X';
            formattedCardNo.append(c);

            if ((i+1)%4==0 && i<arr.length-1){
                formattedCardNo.append("-");
            }
        }

        return formattedCardNo.toString();
    }

    private Border createBorder(){
        return BorderFactory.createLineBorder(new Color(0,0,0),4);
    }
//
//    public static void main(String[] args){
//        new SignThree(1);
//    }
}
