import com.mysql.cj.exceptions.StreamingNotifiable;

import java.awt.*;
import java.util.jar.JarEntry;
import javax.swing.*;
import javax.swing.border.Border;

public class SignTwo extends JFrame {

    JPanel header,body;
    JComboBox religionField,categoryField,incomeField,educationField,occupationField;
    JTextField panField,aadharField;
    JRadioButton seniorCitizenYesField,seniorCitizenNoField,existingAccountYesField,existingAccountNoField;

    SignTwo(long formno){

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;

        setSize(800,800);
        setLayout(new GridBagLayout());

        header = getPanel(new Color(255,0,0));
        body = getPanel(new Color(0,0,255));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weighty = .15;
        gbc.weightx = 1;
        add(header,gbc);

        gbc.gridy = 1;
        gbc.weighty = .85;
        add(body,gbc);

        //header

        header.setLayout(new BorderLayout());

        JLabel title = new JLabel("Page 2: Additional Details");
//        title.setBorder(getBorder());
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setFont(new Font("Roboto",Font.BOLD,40));
        title.setPreferredSize(new Dimension(0,0));
        title.setForeground(new Color(0,0,0));
        header.add(title,BorderLayout.CENTER);

        //body

        body.setLayout(new BoxLayout(body,BoxLayout.Y_AXIS));

        String[] religions = {"Hindu","Muslim","Christian","Other"};
        String[] categories = {"General","OBC","Other"};
        String[] incomes = {"<10K","<100K","<1M"};
        String[] educations = {"None","Graduate","Post Graduate","Other"};
        String[] occupations = {"Student","Self Employed","Other"};
//
        religionField = createDropdown("Religion:",religions);
        categoryField = createDropdown("Category:",categories);
        incomeField = createDropdown("Income:",incomes);
        educationField = createDropdown("Education:",educations);
        occupationField = createDropdown("Occupation:",occupations);
        panField = createTextField("Pan Number:");
        aadharField = createTextField("Aadhar Number:");
        createRadioOption("Senior Citizen:");
        createRadioOption("Existing Account:");

        JPanel nextPanel = getPanel(new Color(0,0,0));
        nextPanel.setPreferredSize(new Dimension(0,0));
        nextPanel.setMaximumSize(new Dimension(200,500));
        nextPanel.setOpaque(false);
        body.add(nextPanel);

        JButton nextButton = new JButton("Next");
        nextButton.setFont(new Font("Roboto",Font.BOLD,25));
        nextPanel.add(nextButton);

        nextButton.addActionListener(e -> handleNext(formno));

        setVisible(true);
    }

    private void handleNext(long formno){
        String religion = religionField.getSelectedItem().toString();
        String category = categoryField.getSelectedItem().toString();
        String income = incomeField.getSelectedItem().toString();
        String education = educationField.getSelectedItem().toString();
        String occupation = occupationField.getSelectedItem().toString();
        String panNo = panField.getText();
        String addharNo = aadharField.getText();
        String seniorCitizen = "no";
        String existingAccount = "no";

        if (seniorCitizenYesField.isSelected()){
            seniorCitizen = "yes";
        }

        if (existingAccountYesField.isSelected()){
            existingAccount = "yes";
        }

        String query = "insert into signupTwo values('"+
                formno+"','"+
                religion+"','"+
                category+"','"+
                income+"','"+
                education+"','"+
                occupation+"','"+
                panNo+"','"+
                addharNo+"','"+
                seniorCitizen+"','"+
                existingAccount + "')";

        try {
            Conn c = new Conn();
            c.s.executeUpdate(query);
        }catch (Exception e){
            throw new RuntimeException(e);
        }

        JOptionPane.showMessageDialog(null,"Submitted");
        setVisible(false);
        new SignThree(formno);
    }

    private JComboBox createDropdown(String titleName,String[] items){
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.gridy = 0;

        JPanel panel = createTitlePanel(titleName,gbc);
        panel.setPreferredSize(new Dimension(0,0));

        JComboBox<String> dropDown = new JComboBox<>();
        dropDown.setPreferredSize(new Dimension(0,0));
        dropDown.setFont(new Font("Roboto",Font.BOLD,15));
        ((JLabel)dropDown.getRenderer()).setHorizontalAlignment(SwingConstants.CENTER);

        for (String item : items)
            dropDown.addItem(item);

        gbc.gridx = 1;
        gbc.weightx = .7;
        panel.add(dropDown,gbc);

        body.add(panel);
        body.add(Box.createVerticalStrut(5));

        return dropDown;
    }

    private JTextField createTextField(String titleName){
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.gridy = 0;

        JPanel panel = createTitlePanel(titleName,gbc);
        panel.setPreferredSize(new Dimension(0,0));

        JTextField textField = new JTextField();
        textField.setPreferredSize(new Dimension(0,0));
        textField.setFont(new Font("Roboto",Font.BOLD,15));
        textField.setHorizontalAlignment(SwingConstants.CENTER);

        gbc.gridx = 1;
        gbc.weightx = .7;
        panel.add(textField,gbc);

        body.add(panel);
        body.add(Box.createVerticalStrut(5));

        return textField;
    }

    private void createRadioOption(String titleName){
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.gridy = 0;

        JPanel panel = createTitlePanel(titleName,gbc);
        panel.setPreferredSize(new Dimension(0,0));

        JPanel radioButtonsPanel = getPanel(null);
        radioButtonsPanel.setLayout(new GridLayout(1,2));
        radioButtonsPanel.setPreferredSize(new Dimension(0,0));

        gbc.weightx = .7;
        gbc.gridx = 1;
        panel.add(radioButtonsPanel,gbc);

        JRadioButton yes = new JRadioButton("Yes");
        yes.setFont(new Font("Roboto",Font.BOLD,15));

        JRadioButton no = new JRadioButton("No");
        no.setFont(new Font("Roboto",Font.BOLD,15));

        radioButtonsPanel.add(yes);
        radioButtonsPanel.add(no);

        body.add(panel);
        body.add(Box.createVerticalStrut(5));

       if (titleName.equals("Senior Citizen:")){
           seniorCitizenYesField = yes;
           seniorCitizenNoField = no;
       }else if (titleName.equals("Existing Account:")){
           existingAccountYesField = yes;
           existingAccountNoField = no;
       }

        ButtonGroup group = new ButtonGroup();
        group.add(yes);
        group.add(no);
    }

    private JPanel createTitlePanel(String titleName,GridBagConstraints gbc){

        JPanel panel = getPanel(null);
        panel.setPreferredSize(new Dimension(100,100));
        panel.setMaximumSize(new Dimension(600,600));
        panel.setLayout(new GridBagLayout());

        JLabel title = new JLabel(titleName);
        title.setPreferredSize(new Dimension(0,0));
        title.setFont(new Font("Roboto",Font.BOLD,25));

        gbc.weightx = .3;
        gbc.weighty = 1;
        gbc.gridx = 0;
        panel.add(title,gbc);

        return panel;
    }

    private JPanel getPanel(Color color){
        if (color == null)
            color = new Color(0,255,0);
        JPanel panel = new JPanel();
//        panel.setBackground(color);
        return panel;
    }

    private Border getBorder(){
        return BorderFactory.createLineBorder(new Color(0,0,0),4);
    }

}
