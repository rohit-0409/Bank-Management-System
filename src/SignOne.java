import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.lang.reflect.Field;
import java.util.Random;

public class SignOne extends JFrame {


    SignOne(){

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;

        setSize(800,800);
        setMinimumSize(new Dimension(800,800));
        setLayout(new GridBagLayout());

        JPanel headerPanel = createPanel(new Color(255,0,0));
        JPanel bodyPanel = createPanel(new Color(9,255,0));

//        headerPanel.setBorder(createBorder());
//        bodyPanel.setBorder(createBorder());

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weighty = .15;
        gbc.weightx = 1;
        add(headerPanel,gbc);

        gbc.gridy = 1;
        gbc.weighty = .85;
        add(bodyPanel,gbc);

        //header

        long formId = getId();

        headerPanel.setLayout(new BoxLayout(headerPanel,BoxLayout.Y_AXIS));
        JLabel title = new JLabel("Application Form no: "+ formId);
        JLabel description = new JLabel("Page 1: Personal Details");

//        title.setBorder(createBorder());
//        description.setBorder(createBorder());

        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        description.setAlignmentX(Component.CENTER_ALIGNMENT);

        title.setPreferredSize(new Dimension(0,0));
        description.setPreferredSize(new Dimension(0,0));

        title.setFont(new Font("Roboto",Font.BOLD,40));
        description.setFont(new Font("Roboto",Font.BOLD,25));

        headerPanel.add(title);
        headerPanel.add(Box.createVerticalStrut(20));
        headerPanel.add(description);

        //body
        bodyPanel.setLayout(new BoxLayout(bodyPanel,BoxLayout.Y_AXIS));

        JPanel namePanel = createRow("Name:",false);
        JPanel fnPanel = createRow("Father's Name:",false);
        JPanel dobPanel = createRow("Date Of Birth:",true);
        JPanel genderPanel = createRow("Gender:",true);
        JPanel emailPanel = createRow("Email:",false);
        JPanel maritalPanel = createRow("Martial Status:",true);
        JPanel addressPanel = createRow("Address:",false);
        JPanel cityPanel = createRow("City:",false);
        JPanel statePanel = createRow("State:",false);
        JPanel pinCodePanel = createRow("Pin Code:",false);

        JPanel nextPanel = createPanel(new Color(255,0,0));

        bodyPanel.add(namePanel);
        bodyPanel.add(fnPanel);
        bodyPanel.add(dobPanel);
        bodyPanel.add(genderPanel);
        bodyPanel.add(emailPanel);
        bodyPanel.add(maritalPanel);
        bodyPanel.add(addressPanel);
        bodyPanel.add(cityPanel);
        bodyPanel.add(statePanel);
        bodyPanel.add(pinCodePanel);
        bodyPanel.add(nextPanel);

        JButton nextBtn = new JButton("Next");
        nextBtn.setFont(new Font("Roboto",Font.BOLD,15));
//        nextBtn.setBackground(new Color(255,255,255));
        nextBtn.setForeground(new Color(0,0,255));

        nextPanel.add(nextBtn);
        nextBtn.addActionListener(e -> handleNext(bodyPanel,formId));
        setVisible(true);
    }

    Random ran = new Random();
    private long getId(){
        return Math.abs(ran.nextLong()%5000+1000);
    }
    private JPanel createPanel(Color color){
        if(color == null){
            color = new Color(0,0,0);
        }
        JPanel panel = new JPanel();
//        panel.setBackground(color);
        return panel;
    }

    private Border createBorder(){
        return BorderFactory.createLineBorder(new Color(0,0,0),4);
    }

    private JPanel createRow(String titleName,boolean skipFields){
        JPanel panel = createPanel(new Color(255,0,0));
        panel.setPreferredSize(new Dimension(100,100));
        panel.setMaximumSize(new Dimension(600,600));
        panel.setName(titleName);

        panel.setLayout(new GridBagLayout());

        JLabel title = new JLabel(titleName);
        title.setPreferredSize(new Dimension(0,0));
        title.setFont(new Font("Roboto",Font.BOLD,20));
//        title.setBorder(createBorder());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = .3;
        gbc.weighty = 1;
        panel.add(title,gbc);

        if(!skipFields){

            JTextField field = new JTextField();
            field.setFont(new Font("Roboto",Font.BOLD,20));

            gbc.gridx = 1;
            gbc.weightx = .7;
            panel.add(field,gbc);
        }

        if (titleName.equals("Date Of Birth:")){
            JPanel datePanel = createPanel(new Color(0,255,0));
            datePanel.setName("DatePanel");
            datePanel.setPreferredSize(new Dimension(0,0));
            gbc.gridx = 1;
            gbc.weightx = .7;

            panel.add(datePanel,gbc);

            datePanel.setLayout(new GridLayout(1,3));

            JComboBox<Integer> date = new JComboBox<>();
            JComboBox<Integer> month = new JComboBox<>();
            JComboBox<Integer> year = new JComboBox<>();

            date.setName("date");
            month.setName("month");
            year.setName("year");

            ((JLabel)date.getRenderer()).setHorizontalAlignment(SwingConstants.CENTER);
            ((JLabel)month.getRenderer()).setHorizontalAlignment(SwingConstants.CENTER);
            ((JLabel)year.getRenderer()).setHorizontalAlignment(SwingConstants.CENTER);

            datePanel.add(date);
            datePanel.add(month);
            datePanel.add(year);

            for (int i = 1;i<32;i++)
                date.addItem(i);

            for (int i = 1;i<13;i++)
                month.addItem(i);

            for (int i = 1950;i<2027;i++)
                year.addItem(i);
        }

        if (titleName.equals("Gender:")) {

            JPanel radioBtnsPanel = createPanel(new Color(0, 255, 0));
            radioBtnsPanel.setName("GenderRadioButtonPanel");
            radioBtnsPanel.setLayout(new GridLayout(1, 2));
            radioBtnsPanel.setPreferredSize(new Dimension(0, 0));
            gbc.gridx = 1;
            gbc.weightx = .7;

            panel.add(radioBtnsPanel, gbc);

            JRadioButton male = new JRadioButton("Male");
            male.setFont(new Font("Roboto", Font.BOLD, 15));
            male.setOpaque(true);
            male.setName("Male");
//            male.setBorder(createBorder());

            JRadioButton female = new JRadioButton("Female");
            female.setFont(new Font("Roboto", Font.BOLD, 15));
            female.setPreferredSize(new Dimension(0, 0));
            female.setOpaque(true);
            female.setName("Female");
//            female.setBorder(createBorder());

            radioBtnsPanel.add(male);
            radioBtnsPanel.add(female);

            ButtonGroup buttonGroup = new ButtonGroup();
            buttonGroup.add(male);
            buttonGroup.add(female);
        }

        if (titleName.equals("Martial Status:")) {

            JPanel radioBtnsPanel = createPanel(new Color(0, 255, 0));
            radioBtnsPanel.setName("MartialRadioButtonPanel");
            radioBtnsPanel.setLayout(new GridLayout(1, 2));
            radioBtnsPanel.setPreferredSize(new Dimension(0, 0));
            gbc.gridx = 1;
            gbc.weightx = .7;

            panel.add(radioBtnsPanel, gbc);

            JRadioButton married = new JRadioButton("Married");
            married.setFont(new Font("Roboto", Font.BOLD, 15));
            married.setOpaque(true);
            married.setName("Married");
//            married.setBorder(createBorder());

            JRadioButton unmarried = new JRadioButton("Unmarried");
            unmarried.setFont(new Font("Roboto", Font.BOLD, 15));
            unmarried.setPreferredSize(new Dimension(0, 0));
            unmarried.setOpaque(true);
            unmarried.setName("Unmarried");
//            unmarried.setBorder(createBorder());

            JRadioButton other = new JRadioButton("Other");
            other.setFont(new Font("Roboto", Font.BOLD, 15));
            other.setPreferredSize(new Dimension(0, 0));
            other.setOpaque(true);
            other.setName("Other");
//            other.setBorder(createBorder());

            radioBtnsPanel.add(married);
            radioBtnsPanel.add(unmarried);
            radioBtnsPanel.add(other);

            ButtonGroup buttonGroup = new ButtonGroup();
            buttonGroup.add(married);
            buttonGroup.add(unmarried);
            buttonGroup.add(other);
        }
        return panel;
    }

    private Component getField(
            JPanel panel,
            Class<?> fieldClass,
            String panelName)
    {
        for(Component c : panel.getComponents()){

            if(fieldClass.isInstance(c) &&
                    (panelName == null || panelName.equals(c.getName()))) {
                return c;
            }
        }

        return null;
    }

    private void handleNext(JPanel body,long formno){

        Component[] components = body.getComponents();

        String name = null;
        String fatherName = null;
        String dob = null;
        String gender = null;
        String email = null;
        String martial = null;
        String address = null;
        String city = null;
        String state = null;
        String pincode = null;

        for (Component c : components){
            String componentName = c.getName();
//            System.out.println(componentName+c);
            if (componentName == null){
                continue;
            }
            if (componentName.equals("Name:")){
                JTextField field = (JTextField)getField((JPanel) c, JTextField.class,null);
                name = field.getText();
            } else if (componentName.equals("Father's Name:")) {
                JTextField field = (JTextField)getField((JPanel) c, JTextField.class,null);
                fatherName = field.getText();
            }else if (componentName.equals("Email:")) {
                JTextField field = (JTextField)getField((JPanel) c, JTextField.class,null);
                email = field.getText();
            }else if (componentName.equals("Address:")) {
                JTextField field = (JTextField)getField((JPanel) c, JTextField.class,null);
                address = field.getText();
            }else if (componentName.equals("City:")) {
                JTextField field = (JTextField)getField((JPanel) c, JTextField.class,null);
                city = field.getText();
            }else if (componentName.equals("State:")) {
                JTextField field = (JTextField)getField((JPanel) c, JTextField.class,null);
                state = field.getText();
            }else if (componentName.equals("Pin Code:")) {
                JTextField field = (JTextField)getField((JPanel) c, JTextField.class,null);
                pincode = field.getText();
            }else if (componentName.equals("Date Of Birth:")) {
                JPanel datePanel = (JPanel)getField((JPanel) c, JPanel.class,"DatePanel");
                Component[] dateComps = datePanel.getComponents();

                String date = null;
                String month = null;
                String year = null;

                for(Component datec : dateComps){
                    JComboBox<?> combo = (JComboBox<?>) datec;
                    if(combo.getName().equals("date"))
                        date = combo.getSelectedItem().toString();
                    else if(combo.getName().equals("month"))
                        month = combo.getSelectedItem().toString();
                    else if(combo.getName().equals("year"))
                        year = combo.getSelectedItem().toString();
                }

                dob = date+"/"+month+"/"+year;

            } else if (componentName.equals("Gender:")) {
                JPanel radioBtnPanel = (JPanel)getField((JPanel) c,JPanel.class,"GenderRadioButtonPanel");
                Component[] buttons = radioBtnPanel.getComponents();

                for(Component btn : buttons){
                    System.out.println(btn.getName() + ((JRadioButton)btn).isSelected());
                    if(btn.getName().equals("Male")
                            && ((JRadioButton)btn).isSelected()){
                        gender = "Male";
                        break;
                    } else {
                        gender = "Female";
                    }
                }

            } else if (componentName.equals("Martial Status:")) {
                JPanel radioBtnPanel = (JPanel)getField((JPanel) c,JPanel.class,"MartialRadioButtonPanel");
                Component[] buttons = radioBtnPanel.getComponents();

                for(Component btn : buttons){
                    if(btn.getName().equals("Married")
                            && ((JRadioButton)btn).isSelected()){
                        martial = "Married";
                        break;
                    } else if (btn.getName().equals("Unmarried")
                            && ((JRadioButton)btn).isSelected()){
                        martial = "Unmarried";
                        break;
                    }else
                        martial = "Other";
                }

            }
        }

        System.out.println(formno + " "+name+ " "+fatherName+ " "+dob+ " "+gender+ " "+email+ " "+martial+ " "+address+ " "+city+ " "+state+ " "+pincode);
        String query =
                "insert into signup values('" +
                        formno + "','" +
                        name + "','" +
                        fatherName + "','" +
                        dob + "','" +
                        gender + "','" +
                        email + "','" +
                        martial + "','" +
                        address + "','" +
                        city + "','" +
                        state + "','" +
                        pincode + "')";

        try {
            Conn c = new Conn();
            c.s.executeUpdate(query);
        }catch (Exception e){
            throw new RuntimeException(e);
        }

//        System.out.println(query);
        JOptionPane.showMessageDialog(null,"Submitted");
        setVisible(false);

        new SignTwo(formno);
    }
//
//    public static void main(String[] args){
//        new SignOne();
//    }
}
