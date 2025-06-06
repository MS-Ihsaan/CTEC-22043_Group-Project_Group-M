import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class FormFrame extends JFrame implements ActionListener {
    private static final int FRAME_WIDTH = 1000;
    private static final int FRAME_HEIGHT = 650;
    private static final int FRAME_X_ORIGIN = 50;
    private static final int FRAME_Y_ORIGIN = 10;

    JTextField nameTextField, mobileTextField;
    JRadioButton male, female;
    ButtonGroup gender;
    JComboBox<String> daysCombo, monthsCombo, yearsCombo;
    JTextArea addressTextArea, formOutput;
    JCheckBox terms;
    JButton submitButton, resetButton;
    JLabel error, success;

    //  SET FRAME PROPERTIES
    public FormFrame() {
        setTitle("Registration Form");
        setSize(FRAME_WIDTH, FRAME_HEIGHT);
        setResizable(true);
        setLocation(FRAME_X_ORIGIN, FRAME_Y_ORIGIN);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

//  SET FORM HEADING
        JLabel titleLabel1 = new JLabel("Registration Form");
        titleLabel1.setFont(new Font("Calibre", Font.PLAIN, 30));
        titleLabel1.setBounds(350,15,300,40);
        add(titleLabel1);

//  NAME
        JLabel nameLabel1 = new JLabel("Name");
        nameLabel1.setFont(new Font("Calibre", Font.PLAIN, 20));
        nameLabel1.setBounds(70,100,200,20);
        add(nameLabel1);

        nameTextField = new JTextField();
        nameTextField.setFont(new Font("Calibre", Font.PLAIN, 18));
        nameTextField.setBounds(160,100,250,20);
        add(nameTextField);

//  MOBILE
        JLabel mobileLabel = new JLabel("Mobile");
        mobileLabel.setFont(new Font("Calibre", Font.PLAIN, 20));
        mobileLabel.setBounds(70,150,200,20);
        add(mobileLabel);

        mobileTextField = new JTextField();
        mobileTextField.setFont(new Font("Calibre", Font.PLAIN, 18));
        mobileTextField.setBounds(160,150,200,20);
        add(mobileTextField);

//  GENDER
        JLabel genderLabel = new JLabel("Gender");
        genderLabel.setFont(new Font("Calibre", Font.PLAIN, 20));
        genderLabel.setBounds(70,200,200,20);
        add(genderLabel);

        //  RADIO BUTTON FOR MALE
        male = new JRadioButton("Male");
        male.setSelected(true);
        male.setFont(new Font("Calibre", Font.PLAIN, 20));
        male.setBounds(160,200,70,20);
        add(male);

        //  RADIO BUTTON FOR FEMALE
        female = new JRadioButton("Female");
        female.setSelected(true);
        female.setFont(new Font("Calibre", Font.PLAIN, 20));
        female.setBounds(240,200,100,20);
        add(female);

//  GROUPING RADIO BUTTONS
        gender = new ButtonGroup();
        gender.add(male);
        gender.add(female);

//  DOB
        JLabel dobLabel = new JLabel("DOB");
        dobLabel.setFont(new Font("Calibre", Font.PLAIN, 20));
        dobLabel.setBounds(70,250,300,20);
        add(dobLabel);

//  DOB->DAYS
        String[] days = new String[31];
        for (int i = 0; i < 31; i++){
            days[i] = Integer.toString(i+1);
        }
        daysCombo = new JComboBox(days);
        daysCombo.setBounds(160,250,60,20);
        add(daysCombo);

//  DOB->MONTHS
        String [] months={
                "Jan", "Feb", "Mar", "Apr", "May", "Jun",
                "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        monthsCombo = new JComboBox (months);
        monthsCombo.setBounds(220,250,60,20);
        add(monthsCombo);

//  DOB->YEARS
        String[] years = new String[31];
        for (int i = 0; i < 31; i++){
            years[i] = Integer.toString(1995 + i);
        }
        yearsCombo = new JComboBox(years);
        yearsCombo.setBounds(290,250,60,20);
        add(yearsCombo);

//  ADDRESS
        JLabel addressLabel = new JLabel("Address");
        addressLabel.setFont(new Font("Calibre", Font.PLAIN, 20));
        addressLabel.setBounds(70,300,200,20);
        add(addressLabel);

        addressTextArea = new JTextArea();
        addressTextArea.setFont(new Font("Calibre", Font.PLAIN, 18));
        addressTextArea.setBounds(160,300,250,100);
        addressTextArea.setLineWrap(true);
        add(addressTextArea);

//  TERMS AND CONDITIONS CHECKBOX
        terms = new JCheckBox("Accept Terms And Conditions.");
        terms.setFont(new Font("Calibre", Font.PLAIN, 20));
        terms.setBounds(120,425,300,30);
        add(terms);

//  SUBMIT BUTTON
        submitButton = new JButton("Submit");
        submitButton.setBounds(160,475,100,30);
        submitButton.addActionListener(this);
        add(submitButton);
//  RESET BUTTON
        resetButton = new JButton("Reset");
        resetButton.setBounds(300,475,100,30);
        resetButton.addActionListener(this);
        add(resetButton);

//  FORM OUTPUT DISPLAY
        formOutput = new JTextArea();
        formOutput.setBounds(500,100,410,425);
        formOutput.setEditable(false);
        add(formOutput);

//  ERROR MESSAGE FOR NOT ACCEPTING TERMS AND CONDITIONS
        error = new JLabel();
        error.setText("Please accept the terms & conditions..");
        error.setBounds(120,525,350,30);
        error.setFont(new Font("Calibre", Font.PLAIN, 20));
        error.setVisible(false);
        add(error);

//  REGISTRATION SUCCESS MESSAGE
        success = new JLabel();
        success.setText("Registration Successfully..");
        success.setBounds(120,525,250,30);
        success.setFont(new Font("Calibre", Font.PLAIN, 20));
        success.setVisible(false);
        add(success);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submitButton){ //SUBMIT BUTTON ACTION PERFORMED
            if (terms.isSelected()) {   //TERMS AND CONDITION CHECKBOX CLICKED
                String name = nameTextField.getText();
                String mobile = mobileTextField.getText();
                String gender = male.isSelected() ? "Male" : female.isSelected() ? "Female" : "Not Selected";
                String dob = daysCombo.getSelectedItem() + "/" + monthsCombo.getSelectedItem() + "/" + yearsCombo.getSelectedItem();
                String address = addressTextArea.getText();

                String data = "Name: " + name + "\nMobile: " + mobile + "\nGender: " + gender + "\nDOB: " + dob + "\nAddress: " + address;

                formOutput.setText(data);   //SET USER INPUTS AS STRING TO OUTPUT TEXTAREA
                error.setVisible(false);
                success.setVisible(true);
                repaint();
            }
            else {  //TERMS AND CONDITION CHECKBOX NOT CLICKED
                success.setVisible(false);
                error.setVisible(true);
                repaint();
            }

        } else if (e.getSource() == resetButton) {  //RESET BUTTON ACTION PERFORMED
            nameTextField.setText("");
            mobileTextField.setText("");
            gender.clearSelection();
            daysCombo.setSelectedIndex(0);
            monthsCombo.setSelectedIndex(0);
            yearsCombo.setSelectedIndex(0);
            addressTextArea.setText("");
            terms.setSelected(false);
            formOutput.setText("");
            error.setVisible(false);
            success.setVisible(false);
        }
    }
}

public class RegistraionForm {
    public static void main(String[] args) {
        FormFrame formFrame = new FormFrame();
        formFrame.setVisible(true);
    }
}

