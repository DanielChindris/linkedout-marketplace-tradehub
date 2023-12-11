package edu.Purdue.CS180.Gr2;

import edu.Purdue.CS180.Gr2.data.Customer;
import edu.Purdue.CS180.Gr2.data.RequestData;
import edu.Purdue.CS180.Gr2.data.Seller;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.Socket;
import java.util.ArrayList;

import static java.awt.AWTEventMulticaster.add;

//CURRENT VERSION
public class GUILibrary implements Runnable{
    //Fields

    private Socket s;

    private ObjectOutputStream send;

    private ObjectInputStream receive;

    private String globalEmail;

    private String globalPassword;

    private String globalType;

    private String recipientEmail;

    private String recipientPassword;

    //Constructor

    public GUILibrary() {
        try {
            this.s = new Socket("localhost", 2023);
            this.send = new ObjectOutputStream(s.getOutputStream());
            this.receive = new ObjectInputStream(s.getInputStream());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        this.globalEmail = "";
        this.globalPassword = "";
        this.globalType = "";
        this.recipientEmail = "";
        this.recipientPassword = "";
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new GUILibrary());


    }

    @Override
    public void run() {
        GUILibrary test = new GUILibrary();
        test.showMainMenu();
    }

    public void showWelcomeMessage() { //Very first GUI that introduces the user to the program
        JOptionPane.showMessageDialog(null, "When entering username information, " +
                        "No spaces or commas allowed! \"SIGN UP\" " +
                        "will create a new account with your email and information and \"LOG IN\" will use email" +
                        " and information to log you in!",
                "LinkedOut - WELCOME", JOptionPane.INFORMATION_MESSAGE);
    }

    public void showThankYouMessage() {
        JOptionPane.showMessageDialog(null, "Thank you for using: Linked-Out!!! :)" +
                        " Click \"OK\" to exit the program!",
                "LinkedOut - QUIT", JOptionPane.INFORMATION_MESSAGE);
    }

    public void showMainMenu() { //introduces the user to the main menu where they can decide between 3 options
        JFrame logInMenu = new JFrame("LinkedOut - MAIN MENU");
        logInMenu.setSize(800, 600);
        logInMenu.setLocation(565, 300);
        logInMenu.setResizable(false);
        logInMenu.setLayout(null);
        logInMenu.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        logInMenu.getContentPane().setBackground(new Color(141, 166, 204));

        //All Buttons, textFields, Labels
        JLabel title = new JLabel("LINKED-OUT");
        title.setFont(new Font("Monospaced", Font.BOLD, 70));

        JLabel description = new JLabel("Welcome to the MAIN MENU! Please enter your information: (3-14 characters max)");
        description.setFont(new Font("DialogInput", Font.ITALIC, 14));

        JLabel description2 = new JLabel("Next, select one of the options:");
        description2.setFont(new Font("DialogInput", Font.ITALIC,15));

        JLabel emailLabel = new JLabel("Email:");

        JTextField emailText = new JTextField(14);

        JLabel passwordLabel = new JLabel("Password:");

        JTextField passwordText = new JTextField(14);

        JButton signUpButton = new JButton("SIGN UP");

        JButton logInButton = new JButton("LOG IN");

        JButton quitButton = new JButton("QUIT");

        JButton whoAreWeButton = new JButton("LOG IN INFO");

        JCheckBox customerCheckBox = new JCheckBox("Customer:");

        JCheckBox sellerCheckBox = new JCheckBox("Seller");

        //Panels
        JPanel titlePanel = new JPanel();
        titlePanel.setBounds(50, 50, 700, 100);
        titlePanel.setLayout(new FlowLayout());
        titlePanel.setBackground(new Color(141, 166, 204));
        //titlePanel.setBackground(Color.cyan);

        JPanel descriptionUpPanel = new JPanel();
        descriptionUpPanel.setBounds(50, 150, 700, 50);
        descriptionUpPanel.setLayout(new FlowLayout());
        descriptionUpPanel.setBackground(new Color(141, 166, 204));
        //descriptionUpPanel.setBackground(Color.blue);

        //Text Fields

        JPanel userInformationPanel = new JPanel();
        userInformationPanel.setBounds(50, 200, 700, 50);
        userInformationPanel.setLayout(new FlowLayout());
        userInformationPanel.setBackground(new Color(141, 166, 204));
        //usernamePanel.setBackground(Color.ORANGE);

        JPanel descriptionUpPanel2 = new JPanel();
        descriptionUpPanel2.setBounds(50, 250, 700, 50);
        descriptionUpPanel2.setLayout(new FlowLayout());
        descriptionUpPanel2.setBackground(new Color(141, 166, 204));

        JPanel functionsPanel = new JPanel();
        functionsPanel.setBounds(150, 300, 500, 50);
        functionsPanel.setLayout(new GridLayout());
        functionsPanel.setBackground(new Color(141, 166, 204));

        JPanel otherPanel = new JPanel();
        otherPanel.setBounds(150, 350, 500, 50);
        otherPanel.setLayout(new GridLayout());
        otherPanel.setBackground(new Color(141, 166, 204));

        titlePanel.add(title);
        descriptionUpPanel.add(description);
        userInformationPanel.add(emailLabel);
        userInformationPanel.add(emailText);
        userInformationPanel.add(passwordLabel);
        userInformationPanel.add(passwordText);
        userInformationPanel.add(customerCheckBox);
        userInformationPanel.add(sellerCheckBox);
        descriptionUpPanel2.add(description2);
        functionsPanel.add(logInButton);
        functionsPanel.add(signUpButton);
        otherPanel.add(quitButton);
        otherPanel.add(whoAreWeButton);


        logInMenu.add(titlePanel);
        logInMenu.add(descriptionUpPanel);
        logInMenu.add(userInformationPanel);
        logInMenu.add(descriptionUpPanel2);
        logInMenu.add(functionsPanel);
        //logInMenu.add(artPanel);
        logInMenu.add(otherPanel);
        logInMenu.setVisible(true);

        signUpButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == signUpButton) {
                    String email = emailText.getText();
                    String password = passwordText.getText();
                    String type;
                    if (customerCheckBox.isSelected()) {
                        type = "Customer";
                    } else if (sellerCheckBox.isSelected()){
                        type = "Seller";
                    } else {
                        type = null;
                    }

                    if (emailText.getText().equals(passwordText.getText()))
                    {
                        JOptionPane.showMessageDialog(null, "Email and password cannot be the same!",
                                "LinkedOut - ERROR", JOptionPane.INFORMATION_MESSAGE);
                    } else if (type == null) {
                        JOptionPane.showMessageDialog(null, "type cannot be null!",
                                "LinkedOut - ERROR", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        RequestData requestData1 = new RequestData();
                        requestData1.setCommandType("ValidateEmail");
                        requestData1.setEmail(email);
                        //requestData1.setPassword(password);
                        //requestData1.setType(type);

                        RequestData requestData2 = new RequestData();
                        requestData2.setCommandType("ValidatePassword");
                        requestData2.setEmail(email);
                        requestData2.setPassword(password);
                        requestData2.setType(type);

                        RequestData requestData3 = new RequestData();
                        requestData3.setCommandType("CreateNewAccount");
                        requestData3.setEmail(email);
                        requestData3.setPassword(password);
                        requestData3.setType(type);

                        globalEmail = email;
                        globalPassword = password;
                        globalType = type;


                        try {
                            send.writeObject(requestData1);
                            send.flush();
                            String receivedEmailConfimrtaion = (String) receive.readObject();

                            System.out.println(receivedEmailConfimrtaion);

                            if (receivedEmailConfimrtaion.contains("Success")) {
                                send.writeObject(requestData2);
                                send.flush();
                                String receivedPasswordConfirmtaion = (String) receive.readObject();

                                System.out.println(receivedPasswordConfirmtaion);

                                if (receivedPasswordConfirmtaion.contains("Success")) {
                                    send.writeObject(requestData3);
                                    send.flush();
                                    String receivedSignUpConfimrtaion = (String) receive.readObject();

                                    System.out.println(receivedSignUpConfimrtaion);

                                    if (receivedSignUpConfimrtaion.contains("Error")) {
                                        JOptionPane.showMessageDialog(null, receivedSignUpConfimrtaion,
                                                "LinkedOut - ERROR", JOptionPane.INFORMATION_MESSAGE);
                                    } else {
                                        JOptionPane.showMessageDialog(null, "Account Sign Up Successful! Please enter your sign in " +
                                                        "information again to access the marketplace!",
                                                "LinkedOut - Store Selected", JOptionPane.INFORMATION_MESSAGE);
                                    }
                                } else {
                                    JOptionPane.showMessageDialog(null, receivedPasswordConfirmtaion,
                                            "LinkedOut - ERROR", JOptionPane.INFORMATION_MESSAGE);
                                }
                            } else {
                                JOptionPane.showMessageDialog(null, receivedEmailConfimrtaion,
                                        "LinkedOut - ERROR", JOptionPane.INFORMATION_MESSAGE);
                            }
                        } catch (IOException ex) {
                            throw new RuntimeException(ex);
                        } catch (ClassNotFoundException ex) {
                            throw new RuntimeException(ex);
                        }
                    }
                }
            }
        });

        logInButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == logInButton) {
                    String email = emailText.getText();
                    String password = passwordText.getText();
                    String type;
                    if (customerCheckBox.isSelected()) {
                        type = "Customer";
                    } else if (sellerCheckBox.isSelected()){
                        type = "Seller";
                    } else {
                        type = null;
                    }

                    RequestData requestData3 = new RequestData();
                    requestData3.setCommandType("LogIn");
                    requestData3.setEmail(email);
                    requestData3.setPassword(password);
                    requestData3.setType(type);

                    globalEmail = email;
                    globalPassword = password;
                    globalType = type;

                    if (emailText.getText().equals(passwordText.getText()))
                    {
                        JOptionPane.showMessageDialog(null, "Email and password cannot be the same!",
                                "LinkedOut - ERROR", JOptionPane.INFORMATION_MESSAGE);
                    } else if (type == null) {
                        JOptionPane.showMessageDialog(null, "type cannot be null!",
                                "LinkedOut - ERROR", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        if (globalType.equals("Customer")) {
                            try {
                                send.writeObject(requestData3);
                                send.flush();
                                String receivedSignUpConfimrtaion = (String) receive.readObject();
                                if (receivedSignUpConfimrtaion.contains("Error")) {
                                    JOptionPane.showMessageDialog(null, receivedSignUpConfimrtaion,
                                            "LinkedOut - ERROR", JOptionPane.INFORMATION_MESSAGE);
                                } else {
                                    showCustomerMainDashBoardPage(email);
                                    JOptionPane.showMessageDialog(null, "Log In SuccessFul! Welcome to your Dashboard",
                                            "LinkedOut - Store Selected", JOptionPane.INFORMATION_MESSAGE);
                                    logInMenu.dispose();
                                }
                            } catch (IOException ex) {
                                throw new RuntimeException(ex);
                            } catch (ClassNotFoundException ex) {
                                throw new RuntimeException(ex);
                            }
                        } else {
                            try {
                                send.writeObject(requestData3);
                                send.flush();
                                String receivedSignUpConfimrtaion = (String) receive.readObject();
                                if (receivedSignUpConfimrtaion.contains("Error")) {
                                    JOptionPane.showMessageDialog(null, receivedSignUpConfimrtaion,
                                            "LinkedOut - ERROR", JOptionPane.INFORMATION_MESSAGE);
                                } else {
                                    showSellerMainDashBoardPage(email);
                                    JOptionPane.showMessageDialog(null, "Log In SuccessFul! Welcome to your Dashboard",
                                            "LinkedOut - Store Selected", JOptionPane.INFORMATION_MESSAGE);
                                    logInMenu.dispose();
                                }
                            } catch (IOException ex) {
                                throw new RuntimeException(ex);
                            } catch (ClassNotFoundException ex) {
                                throw new RuntimeException(ex);
                            }
                        }
                    }
                }
            }
        });

        quitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == quitButton) {
                    System.out.println("Quit");
                    showThankYouMessage();
                    logInMenu.dispose();

                    //return a request
                }
            }
        });

        whoAreWeButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == whoAreWeButton) {
                    System.out.println("info");
                    showWelcomeMessage();
                    //return a request
                }
            }
        });
    }

    //CUSTOMER VIEW
    public void showCustomerMainDashBoardPage(String customerName) {
        JFrame customerMainDashBoard = new JFrame("LinkedOut - " + customerName + " DashBoard");
        customerMainDashBoard.setSize(1200, 630);
        customerMainDashBoard.setResizable(false);
        //customerMainDashBoard.setExtendedState(JFrame.MAXIMIZED_BOTH);

        System.out.println(customerMainDashBoard.getWidth());

        customerMainDashBoard.setLocation(0, 0);
        customerMainDashBoard.setLayout(null);
        customerMainDashBoard.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //customerMainDashBoard.getContentPane().setBackground(new Color(141, 166, 204));

        //Labels
        JLabel welcomeLabel = new JLabel("Welcome: " + customerName + "!");
        welcomeLabel.setFont(new Font("Serif", Font.ITALIC,15));
        JLabel conversationLabel = new JLabel("Conversation with: " + "bob");
        conversationLabel.setFont(new Font("DialogInput", Font.PLAIN,15));
        JLabel mainFunctionsLabel = new JLabel("  Main Functions & Settings:");
        mainFunctionsLabel.setFont(new Font("Monospaced", Font.BOLD, 10));
        JLabel viewLabel = new JLabel("View:");
        viewLabel.setFont(new Font("Serif", Font.BOLD,13));
        JLabel typeMessageLabel = new JLabel("type here:");
        typeMessageLabel.setFont(new Font("Dialog", Font.ITALIC, 13));
        JLabel messageFunctionsLabel = new JLabel("  Message Functions:");
        messageFunctionsLabel.setFont(new Font("Monospaced", Font.BOLD, 12));

        //Text Field
        JTextField textField = new JTextField(35);

        //Text Area
        JTextArea textArea = new JTextArea();
        textArea.setFont(new Font("Times New Roman", Font.PLAIN,15));
        JTextArea statsPage = new JTextArea();
        statsPage.setBackground(new Color(132, 192, 245));

        textArea.setEditable(false);

        //Scroll Bar
        JScrollPane scrollPane = new JScrollPane(textArea);
        JScrollPane scrollPane1 = new JScrollPane(statsPage);

        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        scrollPane1.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        scrollPane1.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        //List

        //Panels
        JPanel welcomeMessagePanel = new JPanel();
        welcomeMessagePanel.setBounds(0, 0, 400, 33);
        welcomeMessagePanel.setLayout(new FlowLayout());
        welcomeMessagePanel.setBackground(new Color(82, 170, 217));

        JPanel conversationPanel = new JPanel();
        conversationPanel.setBounds(400, 0, 600, 33);
        conversationPanel.setLayout(new FlowLayout());
        //welcomeMessage.setBackground(new Color(141, 166, 204));
        conversationPanel.setBackground(new Color(69, 150, 237));

        JPanel refreshPanel = new JPanel();
        refreshPanel.setBounds(1000, 0, 153, 33);
        refreshPanel.setLayout(new FlowLayout());
        //welcomeMessage.setBackground(new Color(141, 166, 204));
        refreshPanel.setBackground(new Color(62, 111, 163));


        JPanel functionPanel1 = new JPanel();
        functionPanel1.setBounds(0, 33, 198, 27);
        functionPanel1.setLayout(new GridLayout());
        functionPanel1.setBackground(new Color(62, 111, 163));

        JPanel functionPanel2 = new JPanel();
        functionPanel2.setBounds(0, 60, 198, 90);
        functionPanel2.setLayout(new FlowLayout());
        functionPanel2.setBackground(new Color(69, 150, 237));

        JPanel functionPanel3 = new JPanel();
        functionPanel3.setBounds(0, 150, 198, 90);
        functionPanel3.setLayout(new FlowLayout());
        functionPanel3.setBackground(new Color(69, 150, 237));

        JPanel functionPanel4 = new JPanel();
        functionPanel4.setBounds(0, 240, 198, 90);
        functionPanel4.setLayout(new FlowLayout());
        functionPanel4.setBackground(new Color(69, 150, 237));

        JPanel functionPanel5 = new JPanel();
        functionPanel5.setBounds(0, 330, 198, 90);
        functionPanel5.setLayout(new FlowLayout());
        functionPanel5.setBackground(new Color(69, 150, 237));

        JPanel functionPanel6 = new JPanel();
        functionPanel6.setBounds(0, 420, 198, 90);
        functionPanel6.setLayout(new FlowLayout());
        functionPanel6.setBackground(new Color(69, 150, 237));

        JPanel functionPanel7 = new JPanel();
        functionPanel7.setBounds(0, 510, 198, 90);
        functionPanel7.setLayout(new FlowLayout());
        functionPanel7.setBackground(new Color(69, 150, 237));

        JPanel separatorPanel = new JPanel();
        separatorPanel.setBounds(198, 33, 4, 567);
        separatorPanel.setBackground(Color.BLACK);

        JPanel viewPanel1 = new JPanel();
        viewPanel1.setBounds(202, 33, 198, 27);
        viewPanel1.setLayout(new FlowLayout());
        //welcomeMessage.setBackground(new Color(141, 166, 204));
        viewPanel1.setBackground(new Color(62, 111, 163));

        JPanel viewPanel2 = new JPanel();
        viewPanel2.setBounds(202, 60, 198, 540);
        viewPanel2.setLayout(new GridLayout());
        //viewPanel2.setBackground(new Color(62, 111, 163));
        viewPanel2.setBackground(new Color(132, 192, 245));

        JPanel textEntryPanel = new JPanel();
        textEntryPanel.setBounds(400, 567, 600, 33);
        textEntryPanel.setLayout(new FlowLayout());
        //welcomeMessage.setBackground(new Color(141, 166, 204));
        textEntryPanel.setBackground(new Color(222, 222, 222));

        JPanel messageLogPanel = new JPanel();
        messageLogPanel.setBounds(400, 33, 600, 533);
        messageLogPanel.setLayout(new GridLayout());
        //welcomeMessage.setBackground(new Color(141, 166, 204));
        messageLogPanel.setBackground(new Color(255,255,255));

        JPanel messageFunctionsPanel1 = new JPanel();
        messageFunctionsPanel1.setBounds(1000, 33, 153, 89);
        messageFunctionsPanel1.setLayout(new GridLayout());
        //welcomeMessage.setBackground(new Color(141, 166, 204));
        messageFunctionsPanel1.setBackground(new Color(132, 192, 245));

        JPanel messageFunctionsPanel2 = new JPanel();
        messageFunctionsPanel2.setBounds(1000, 122, 153, 89);
        messageFunctionsPanel2.setLayout(new FlowLayout());
        //welcomeMessage.setBackground(new Color(141, 166, 204));
        messageFunctionsPanel2.setBackground(new Color(132, 192, 245));

        JPanel messageFunctionsPanel3 = new JPanel();
        messageFunctionsPanel3.setBounds(1000, 211, 153, 89);
        messageFunctionsPanel3.setLayout(new FlowLayout());
        //welcomeMessage.setBackground(new Color(141, 166, 204));
        messageFunctionsPanel3.setBackground(new Color(132, 192, 245));

        JPanel messageFunctionsPanel4 = new JPanel();
        messageFunctionsPanel4.setBounds(1000, 301, 153, 89);
        messageFunctionsPanel4.setLayout(new FlowLayout());
        //welcomeMessage.setBackground(new Color(141, 166, 204));
        messageFunctionsPanel4.setBackground(new Color(132, 192, 245));

        JPanel messageFunctionsPanel5 = new JPanel();
        messageFunctionsPanel5.setBounds(1000, 390, 153, 89);
        messageFunctionsPanel5.setLayout(new FlowLayout());
        //welcomeMessage.setBackground(new Color(141, 166, 204));
        messageFunctionsPanel5.setBackground(new Color(132, 192, 245));

        JPanel messageFunctionsPanel6 = new JPanel();
        messageFunctionsPanel6.setBounds(1000, 478, 153, 89);
        messageFunctionsPanel6.setLayout(new FlowLayout());
        //welcomeMessage.setBackground(new Color(141, 166, 204));
        messageFunctionsPanel6.setBackground(new Color(132, 192, 245));

        JPanel sendPanel = new JPanel();
        sendPanel.setBounds(1000, 567, 153, 33);
        sendPanel.setLayout(new FlowLayout());
        //welcomeMessage.setBackground(new Color(141, 166, 204));
        sendPanel.setBackground(new Color(62, 111, 163));


        //Lists
        //DefaultListModel statsModel = new DefaultListModel();

        JList[] jLists = new JList[5];

        DefaultListModel introModel = new DefaultListModel();
        introModel.addElement("1. This is the");
        introModel.addElement("2. View Panel!");
        introModel.addElement("3. Select an Option");
        introModel.addElement("4. from the left");
        introModel.addElement("5. to Change Me!");

        JList introList = new JList(introModel);
        introList.setFont(new Font("Serif", Font.BOLD,15));
        introList.setBackground(new Color(132, 192, 245));

        ArrayList<String> listOfStores = new ArrayList<String>();
        for (int i = 0; i < 5; i++) {
            listOfStores.add("Big Store");
        }

        DefaultListModel storesModel = new DefaultListModel();
        for (int i = 0; i < listOfStores.size(); i++) {
            storesModel.addElement(listOfStores.get(i));
        }

        JList viewStoresList = new JList(storesModel);
        viewStoresList.setFont(new Font("Serif", Font.BOLD,15));
        viewStoresList.setBackground(new Color(132, 192, 245));


        //JList viewStoresList = null;

        DefaultListModel settingsModel = new DefaultListModel();
        settingsModel.addElement("1. Change Email");
        settingsModel.addElement("2. Change Password");
        settingsModel.addElement("3. Delete Account");

        JList viewSettingsList = new JList(settingsModel);
        viewSettingsList.setFont(new Font("Serif", Font.BOLD,15));
        viewSettingsList.setBackground(new Color(132, 192, 245));

        jLists[0] = introList;
        jLists[1] = viewStoresList;
        jLists[4] = viewSettingsList;

        MouseListener mouseListenerForSettings = new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 1) {


                    String selectedItem = (String) viewSettingsList.getSelectedValue();
                    // add selectedItem to your second list.
                    DefaultListModel model = (DefaultListModel) viewSettingsList.getModel();

                    JOptionPane.showMessageDialog(null, "You have selected the Setting: " + selectedItem,
                            "LinkedOut - Setting Selected", JOptionPane.INFORMATION_MESSAGE);

                    if (selectedItem.toString().equals("1. Change Email")) {
                        String newEmail = JOptionPane.showInputDialog(null, "What is your new Email?",
                                "LinkedOut - Change Email", JOptionPane.QUESTION_MESSAGE);
                        System.out.println(newEmail);

                        RequestData requestData1 = new RequestData();
                        requestData1.setCommandType("ValidateEmail");
                        requestData1.setEmail(newEmail);
                        requestData1.setPassword(globalPassword);
                        requestData1.setType(globalType);

                        RequestData requestData2 = new RequestData();
                        requestData2.setCommandType("ChangeEmail");
                        requestData2.setNewEmail(newEmail);
                        requestData2.setEmail(customerName);

                        try {
                            send.writeObject(requestData1);
                            send.flush();
                            String receivedEmailConfimrtaion = (String) receive.readObject();
                            if (receivedEmailConfimrtaion.contains("Success")) {
                                send.writeObject(requestData2);
                                send.flush();
                                String receivedEmailChangeConfimrtaion = (String) receive.readObject();
                                JOptionPane.showMessageDialog(null, receivedEmailChangeConfimrtaion + ". Now please Log In again with your new information!",
                                        "LinkedOut - Success", JOptionPane.INFORMATION_MESSAGE);
                                customerMainDashBoard.dispose();
                                showMainMenu();
                            } else {
                                JOptionPane.showMessageDialog(null, receivedEmailConfimrtaion,
                                        "LinkedOut - ERROR", JOptionPane.INFORMATION_MESSAGE);
                            }
                        } catch (IOException ex) {
                            throw new RuntimeException(ex);
                        } catch (ClassNotFoundException ex) {
                            throw new RuntimeException(ex);
                        }

                    } else if (selectedItem.toString().equals("2. Change Password")) {
                        String newPassword = JOptionPane.showInputDialog(null, "What is your new Password?",
                                "LinkedOut - Change Password", JOptionPane.QUESTION_MESSAGE);
                        System.out.println(newPassword);
                        RequestData requestData1 = new RequestData();
                        requestData1.setCommandType("ValidatePassword");
                        requestData1.setPassword(newPassword);

                        RequestData requestData2 = new RequestData();
                        requestData2.setCommandType("ChangePassword");
                        requestData2.setPassword(globalPassword);
                        requestData2.setNewPassword(newPassword);
                        requestData2.setEmail(customerName);

                        try {
                            send.writeObject(requestData1);
                            send.flush();
                            String receivedPasswordConfimrtaion = (String) receive.readObject();
                            if (receivedPasswordConfimrtaion.contains("Success")) {
                                send.writeObject(requestData2);
                                send.flush();
                                String receivedPasswordChangeConfimrtaion = (String) receive.readObject();
                                JOptionPane.showMessageDialog(null, receivedPasswordChangeConfimrtaion + ". Now please Log In again with your new information!",
                                        "LinkedOut - Success", JOptionPane.INFORMATION_MESSAGE);
                                customerMainDashBoard.dispose();
                                showMainMenu();
                            } else {
                                JOptionPane.showMessageDialog(null, receivedPasswordConfimrtaion,
                                        "LinkedOut - ERROR", JOptionPane.INFORMATION_MESSAGE);
                            }
                        } catch (IOException ex) {
                            throw new RuntimeException(ex);
                        } catch (ClassNotFoundException ex) {
                            throw new RuntimeException(ex);
                        }
                    } else if (selectedItem.toString().equals("3. Delete Account")) {
                        RequestData requestData1 = new RequestData();
                        requestData1.setCommandType("DeleteAccount");
                        requestData1.setEmail(customerName);
                        requestData1.setPassword(globalPassword);
                        requestData1.setType(globalType);

                        try {
                            send.writeObject(requestData1);
                            send.flush();
                            String receivedEmailChangeConfimrtaion = (String) receive.readObject();
                            JOptionPane.showMessageDialog(null, "Deleting Account. returning to Main Menu...",
                                    "LinkedOut - Delete Account", JOptionPane.INFORMATION_MESSAGE);
                            customerMainDashBoard.dispose();
                            showMainMenu();
                        } catch (IOException ex) {
                            throw new RuntimeException(ex);
                        } catch (ClassNotFoundException ex) {
                            throw new RuntimeException(ex);
                        }
                    }
                }
            }
        };
        viewSettingsList.addMouseListener(mouseListenerForSettings);



        //USE REVALIDATE

        /*
        private void setPanel(JPanel p) {
        add(p, BorderLayout.CENTER);
        revalidate();
    }
         */

        //Buttons
        JButton infoButton = new JButton("F&S INFO");
        infoButton.setPreferredSize(new Dimension(133, 47));
        infoButton.setFont(new Font("Serif", Font.ITALIC, 17));

        infoButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == infoButton) {
                    JOptionPane.showMessageDialog(null, "After selecting one of the options, the result of your selection " +
                                    "will appear in the \"View\" panel. Please make a selection within the \"View\" panel.",
                            "LinkedOut - Store Selected", JOptionPane.INFORMATION_MESSAGE);

                    //return a request
                }
            }
        });



        JButton viewStoresButton = new JButton("View Stores");
        viewStoresButton.setPreferredSize(new Dimension(133, 47));
        viewStoresButton.setFont(new Font("Serif", Font.ITALIC, 17));

        viewStoresButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == viewStoresButton) {

                    JOptionPane.showMessageDialog(null, "All of the stores are now viewable " +
                                     "in the \"View\" panel. Please select a store within the \"View\" panel.",
                            "LinkedOut - Store Selected", JOptionPane.INFORMATION_MESSAGE);


                    RequestData requestData1 = new RequestData();
                    requestData1.setCommandType("getStores");

                    try {
                        send.writeObject(requestData1);
                        send.flush();
                        //ArrayList<String> receivedStoresList = (ArrayList<String>) receive.readObject();
                        ArrayList<String> receivedStoresList = (ArrayList<String>) receive.readObject();
                        System.out.println(receive.readObject());
                        //System.out.println(receivedStoresList);

                        for (int i = 0; i < receivedStoresList.size(); i++) {
                            listOfStores.add(receivedStoresList.get(i));
                        }

                        DefaultListModel storesModel = new DefaultListModel();
                        for (int i = 0; i < receivedStoresList.size(); i++) {
                            storesModel.addElement(listOfStores.get(i));
                        }



                        JList newViewStoresList = new JList(storesModel);
                        newViewStoresList.setFont(new Font("Serif", Font.BOLD,15));
                        newViewStoresList.setBackground(new Color(132, 192, 245));



                        jLists[1] = newViewStoresList;
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    } catch (ClassNotFoundException ex) {
                        throw new RuntimeException(ex);
                    }

                    if (jLists[0].getParent() == viewPanel2) {
                        viewPanel2.remove(jLists[0]);
                    } else if (jLists[4].getParent() == viewPanel2) {
                        viewPanel2.remove(jLists[4]);
                    } else if (jLists[2].getParent() == viewPanel2) {
                        viewPanel2.remove(jLists[2]);
                    } else if (statsPage.getParent() == viewPanel2) {
                        viewPanel2.remove(statsPage);
                    }
                    viewPanel2.add(jLists[1]);


                    //viewPanel2.remove(jLists[0]);
                    //viewPanel2.remove(jLists[2]);
                    //viewPanel2.remove(statsPage);
                    //viewPanel2.remove(jLists[4]);
                    viewPanel2.add(jLists[1]);



                    customerMainDashBoard.revalidate();
                    customerMainDashBoard.repaint();
                    //return a request
                }
            }
        });

        MouseListener mouseListener = new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 1) {


                    String selectedItem = (String) viewStoresList.getSelectedValue();
                    // add selectedItem to your second list.
                    DefaultListModel model = (DefaultListModel) viewStoresList.getModel();

                    JOptionPane.showMessageDialog(null, "You have selected the Store: " + selectedItem,
                            "LinkedOut - Store Selected", JOptionPane.INFORMATION_MESSAGE);
                    RequestData requestData1 = new RequestData();
                    requestData1.setCommandType("getStores");

                    try {
                        send.writeObject(requestData1);
                        send.flush();
                        String receivedStoresList = (String) receive.readObject();
                        System.out.println(receivedStoresList);
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    } catch (ClassNotFoundException ex) {
                        throw new RuntimeException(ex);
                    }

                }
            }
        };
        viewStoresList.addMouseListener(mouseListener);


        JButton searchSellersButton = new JButton("Search Seller");
        searchSellersButton.setPreferredSize(new Dimension(133, 47));
        searchSellersButton.setFont(new Font("Serif", Font.ITALIC, 17));

        searchSellersButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == searchSellersButton) {

                    String[] testMessageLog = {"hello","hi", "What you up to?", "Nothing"};

                    String seller = JOptionPane.showInputDialog(null, "What is the Name of the Seller you are trying to contact?",
                            "LinkedOut - Search Customer", JOptionPane.QUESTION_MESSAGE);
                    System.out.println(seller);

                    RequestData requestData1 = new RequestData();
                    requestData1.setCommandType("ValidateEmail");
                    requestData1.setEmail(seller);

                    try {
                        send.writeObject(requestData1);
                        send.flush();
                        String receivedValidation = (String) receive.readObject();
                        System.out.println(receivedValidation);

                        if (receivedValidation.contains("Error: Email already in use!")) {
                            DefaultListModel searchModel = new DefaultListModel();
                            searchModel.addElement(seller);
                            JList foundSeller = new JList(searchModel);

                            jLists[2] = foundSeller;
                            recipientEmail = seller;

                            if (jLists[0].getParent() == viewPanel2) {
                                viewPanel2.remove(jLists[0]);
                            } else if (jLists[1].getParent() == viewPanel2) {
                                viewPanel2.remove(jLists[1]);
                            } else if (jLists[4].getParent() == viewPanel2) {
                                viewPanel2.remove(jLists[4]);
                            } else if (statsPage.getParent() == viewPanel2) {
                                viewPanel2.remove(statsPage);
                            }
                            viewPanel2.add(jLists[2]);

                            RequestData requestData = new RequestData();
                            requestData.setCommandType("getMessageLog");
                            requestData.setEmail1(customerName);
                            requestData.setEmail2(recipientEmail);
                            try {
                                send.writeObject(requestData);
                                send.flush();
                                String[] receivedMessageLog = (String[]) receive.readObject();
                                System.out.println(receivedMessageLog);

                                for (int i = 0; i < receivedMessageLog.length; i++) {
                                    textArea.append(receivedMessageLog[i]);
                                    textArea.append("\n\n");
                                }


                                /*
                                for (int i = 0; i < testMessageLog.length; i++) {
                                    textArea.append(testMessageLog[i]);
                                    textArea.append("\n\n");
                                }

                                 */


                            } catch (IOException ex) {
                                throw new RuntimeException(ex);
                            } catch (ClassNotFoundException ex) {
                                throw new RuntimeException(ex);
                            }

                            customerMainDashBoard.revalidate();
                            customerMainDashBoard.repaint();
                        } else {
                            JOptionPane.showMessageDialog(null, "Error, email doesn't already exist!",
                                    "LinkedOut - Error", JOptionPane.INFORMATION_MESSAGE);
                        }

                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    } catch (ClassNotFoundException ex) {
                        throw new RuntimeException(ex);
                    }
                    //return a request
                }
            }
        });



        JButton viewStatsButton = new JButton("View Stats");
        viewStatsButton.setPreferredSize(new Dimension(133, 47));
        viewStatsButton.setFont(new Font("Serif", Font.ITALIC, 17));

        viewStatsButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == viewStatsButton) {

                    JOptionPane.showMessageDialog(null, "All of the stats are now viewable " +
                                    "in the \"View\" panel.",
                            "LinkedOut - Store Selected", JOptionPane.INFORMATION_MESSAGE);

                    RequestData requestData = new RequestData();
                    requestData.setCommandType("GetStats");
                    requestData.setType("Customer");
                    requestData.setCustomer(new Customer(customerName, globalPassword));
                    try {
                        send.writeObject(requestData);
                        send.flush();
                        String receivedStats = (String) receive.readObject();
                        System.out.println(receivedStats);
                        statsPage.append(receivedStats);
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    } catch (ClassNotFoundException ex) {
                        throw new RuntimeException(ex);
                    }

                    //jLists[3] = statsPage;

                    viewPanel2.remove(jLists[0]);
                    viewPanel2.remove(jLists[1]);
                    viewPanel2.remove(jLists[2]);
                    viewPanel2.remove(jLists[4]);
                    viewPanel2.add(statsPage);

                    customerMainDashBoard.revalidate();
                    customerMainDashBoard.repaint();

                    //return a request
                }
            }
        });

        JButton viewSettingsButton = new JButton("View Settings");
        viewSettingsButton.setPreferredSize(new Dimension(133, 47));
        viewSettingsButton.setFont(new Font("Serif", Font.ITALIC, 17));

        viewSettingsButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (e.getSource() == viewSettingsButton) {

                    JOptionPane.showMessageDialog(null, "All of the settings are now viewable " +
                                    "in the \"View\" panel. Please select an option within the \"View\" panel.",
                            "LinkedOut - Store Selected", JOptionPane.INFORMATION_MESSAGE);

                    viewPanel2.remove(jLists[0]);
                    viewPanel2.remove(jLists[1]);
                    viewPanel2.remove(jLists[2]);
                    viewPanel2.remove(statsPage);
                    viewPanel2.add(jLists[4]);

                    customerMainDashBoard.revalidate();
                    customerMainDashBoard.repaint();

                    //return a request
                }
            }
        });


        JButton logOutButton = new JButton("Log Out");
        logOutButton.setPreferredSize(new Dimension(133, 47));
        logOutButton.setFont(new Font("Serif", Font.ITALIC, 17));

        logOutButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == logOutButton) {

                    JOptionPane.showMessageDialog(null, "Logging out, returning to main menu...",
                            "LinkedOut - Store Selected", JOptionPane.INFORMATION_MESSAGE);
                    customerMainDashBoard.dispose();
                    showMainMenu();

                    //return a request
                }
            }
        });

        JButton refreshButton = new JButton("Refresh");
        refreshButton.setPreferredSize(new Dimension(133, 20));
        refreshButton.setFont(new Font("Serif", Font.ITALIC,15));

        refreshButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == refreshButton) {
                    JOptionPane.showMessageDialog(null, "Refreshing...",
                            "LinkedOut - Refreshing...", JOptionPane.INFORMATION_MESSAGE);

                    viewPanel2.remove(viewStoresList);
                    viewPanel2.remove(searchSellersButton);

                    customerMainDashBoard.revalidate();
                    customerMainDashBoard.repaint();
                    //return a request
                }
            }
        });

        JButton sendButton = new JButton("Send");
        sendButton.setPreferredSize(new Dimension(133, 20));
        sendButton.setFont(new Font("Serif", Font.ITALIC,15));
        sendButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == sendButton) {

                    RequestData requestData = new RequestData();
                    requestData.setCommandType("SendMessageCommand");
                    requestData.setMessage(textField.getText());
                    requestData.setCustomer(new Customer(customerName, globalPassword));
                    requestData.setSeller(new Seller(recipientEmail, recipientPassword));
                    requestData.setType("customer");
                    String getTextField = textField.getText();
                    textArea.append(getTextField + "\n\n");

                    boolean success = false;
                    try {
                        send.writeObject(requestData);
                        send.flush();
                        String response = (String) receive.readObject();
                        System.out.println(response);
                        if (response.contains("Success")) {
                            success = true;
                        } else {
                            JOptionPane.showMessageDialog(null, "Message Failed to Send",
                                    "LinkedOut - Send", JOptionPane.INFORMATION_MESSAGE);
                        }
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    } catch (ClassNotFoundException ex) {
                        throw new RuntimeException(ex);
                    }

                    textArea.setText("");
                    RequestData requestData2 = new RequestData();
                    requestData2.setCommandType("getMessageLog");
                    requestData2.setEmail1(customerName);
                    requestData2.setEmail2(recipientEmail);
                    try {
                        send.writeObject(requestData2);
                        send.flush();
                        String[] receivedMessageLog = (String[]) receive.readObject();
                        System.out.println(receivedMessageLog);

                        for (int i = 0; i < receivedMessageLog.length; i++) {
                            textArea.append(receivedMessageLog[i]);
                            textArea.append("\n\n");
                        }
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    } catch (ClassNotFoundException ex) {
                        throw new RuntimeException(ex);
                    }
                    customerMainDashBoard.revalidate();
                    customerMainDashBoard.repaint();

                    if (success) {
                        JOptionPane.showMessageDialog(null, "Message Sent!",
                                "LinkedOut - Send", JOptionPane.INFORMATION_MESSAGE);
                    }
                    //return a request
                }
            }
        });

        JButton editButton = new JButton("Edit");
        editButton.setPreferredSize(new Dimension(133, 47));
        editButton.setFont(new Font("Serif", Font.ITALIC, 17));

        editButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == editButton) {
                    if (!recipientEmail.isEmpty()) {
                        String oldMessage = JOptionPane.showInputDialog(null, "Enter the Message you want to Edit:",
                                "LinkedOut - Edit", JOptionPane.INFORMATION_MESSAGE);
                        String newMessage = JOptionPane.showInputDialog(null, "Enter the new Message you want to send:",
                                "LinkedOut - Edit", JOptionPane.INFORMATION_MESSAGE);
                        RequestData requestData = new RequestData();
                        requestData.setCommandType("EditMessage");
                        requestData.setNewMessage(newMessage);
                        requestData.setOldMessage(oldMessage);
//                        requestData.setCurrentUser(new Customer(customerName, globalPassword));
                        requestData.setEmail1(customerName);
                        requestData.setEmail2(recipientEmail);
//                        requestData.setRecipient(new Seller(recipientEmail, recipientPassword));
                        boolean edited = false;
                        try {
                            send.writeObject(requestData);
                            send.flush();
                            String response = (String) receive.readObject();
                            System.out.println(response);
                            if (response.contains("Success"))
                                edited = true;
//                        statsPage.append(receivedStats);
                        } catch (IOException ex) {
                            throw new RuntimeException(ex);
                        } catch (ClassNotFoundException ex) {
                            throw new RuntimeException(ex);
                        }
                        if (edited)
                            JOptionPane.showMessageDialog(null, "Message Edited!",
                                    "LinkedOut - Edit", JOptionPane.INFORMATION_MESSAGE);
                        else {
                            JOptionPane.showMessageDialog(null, "Failed to Edit Message: please check that you entered " +
                                            "your old message correctly!",
                                    "LinkedOut - Edit", JOptionPane.INFORMATION_MESSAGE);
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "Please open a MessageLog first!",
                                "LinkedOut - Edit", JOptionPane.INFORMATION_MESSAGE);
                    }
                    textArea.setText("");
                    RequestData requestData = new RequestData();
                    requestData.setCommandType("getMessageLog");
                    requestData.setEmail1(customerName);
                    requestData.setEmail2(recipientEmail);
                    try {
                        send.writeObject(requestData);
                        send.flush();
                        String[] receivedMessageLog = (String[]) receive.readObject();
                        System.out.println(receivedMessageLog);

                        for (int i = 0; i < receivedMessageLog.length; i++) {
                            textArea.append(receivedMessageLog[i]);
                            textArea.append("\n\n");
                        }
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    } catch (ClassNotFoundException ex) {
                        throw new RuntimeException(ex);
                    }
                    customerMainDashBoard.revalidate();
                    customerMainDashBoard.repaint();
                    //return a request
                }
            }
        });


        JButton deleteButton = new JButton("Delete");
        deleteButton.setPreferredSize(new Dimension(133, 47));
        deleteButton.setFont(new Font("Serif", Font.ITALIC, 17));

        deleteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == deleteButton) {
                    if (!recipientEmail.isEmpty()) {
                        String deletion = JOptionPane.showInputDialog(null, "Enter the Message you want to Delete:",
                                "LinkedOut - Delete", JOptionPane.INFORMATION_MESSAGE);
                        RequestData requestData = new RequestData();
                        requestData.setCommandType("DeleteMessage");
                        requestData.setMessage(deletion);
//                        requestData.setCurrentUser(new Customer(customerName, globalPassword));
//                        requestData.setRecipient(new Seller(recipientEmail, recipientPassword));
                    requestData.setEmail1(customerName);
                    requestData.setEmail2(recipientEmail);
                        boolean deleted = false;
                        try {
                            send.writeObject(requestData);
                            send.flush();
                            String response = (String) receive.readObject();
                            System.out.println(response);
                            if (response.contains("Success"))
                                deleted = true;
//                            statsPage.append(receivedStats);
                        } catch (IOException ex) {
                            throw new RuntimeException(ex);
                        } catch (ClassNotFoundException ex) {
                            throw new RuntimeException(ex);
                        }
                        if (deleted) {
                            JOptionPane.showMessageDialog(null, "Message Deleted!",
                                    "LinkedOut - Delete", JOptionPane.INFORMATION_MESSAGE);
                        } else {
                            JOptionPane.showMessageDialog(null, "Message failed to be Deleted: Please check that you " +
                                            "entered the message you want to delete correctly",
                                    "LinkedOut - Delete", JOptionPane.INFORMATION_MESSAGE);
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "Please open a MessageLog first!",
                                "LinkedOut - Delete", JOptionPane.INFORMATION_MESSAGE);
                    }
                    textArea.setText("");
                    RequestData requestData = new RequestData();
                    requestData.setCommandType("getMessageLog");
                    requestData.setEmail1(customerName);
                    requestData.setEmail2(recipientEmail);
                    try {
                        send.writeObject(requestData);
                        send.flush();
                        String[] receivedMessageLog = (String[]) receive.readObject();
                        System.out.println(receivedMessageLog);

                        for (int i = 0; i < receivedMessageLog.length; i++) {
                            textArea.append(receivedMessageLog[i]);
                            textArea.append("\n\n");
                        }
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    } catch (ClassNotFoundException ex) {
                        throw new RuntimeException(ex);
                    }

                    customerMainDashBoard.revalidate();
                    customerMainDashBoard.repaint();
                    //return a request
                }
            }
        });


        JButton exportButton = new JButton("Export");
        exportButton.setPreferredSize(new Dimension(133, 47));
        exportButton.setFont(new Font("Serif", Font.ITALIC, 17));

        exportButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == exportButton) {
                   JOptionPane.showMessageDialog(null, "Exporting the Conversation to .txt...",
                            "LinkedOut - Delete", JOptionPane.INFORMATION_MESSAGE);
                    RequestData requestData = new RequestData();
                    requestData.setCommandType("ExportMessages");
                    requestData.setEmail(customerName);
                    requestData.setRecipient(new Seller(recipientEmail, recipientPassword));
                    try {
                        send.writeObject(requestData);
                        send.flush();
                        String receivedStats = (String) receive.readObject();
                        System.out.println(receivedStats);
                        statsPage.append(receivedStats);
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    } catch (ClassNotFoundException ex) {
                        throw new RuntimeException(ex);
                    }
                    JOptionPane.showMessageDialog(null, "Message Deleted!",
                            "LinkedOut - Send", JOptionPane.INFORMATION_MESSAGE);


                    customerMainDashBoard.revalidate();
                    customerMainDashBoard.repaint();
                    //return a request
                }
            }
        });


        JButton importButton = new JButton("Import");
        importButton.setPreferredSize(new Dimension(133, 47));
        importButton.setFont(new Font("Serif", Font.ITALIC, 17));

        importButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == importButton) {
                    JFileChooser fileChooser = new JFileChooser();

                    fileChooser.setDialogTitle("Choose a File");
                    int value = fileChooser.showOpenDialog(null);  // 0 if file is opened 1 if dialogue is cancelled
                    System.out.println(value);

                    File file = fileChooser.getSelectedFile();
                    System.out.println(file);

                    RequestData requestData = new RequestData();
                    requestData.setCommandType("ImportMessages");
                    requestData.setCustomer(new Customer(customerName, globalPassword));
                    requestData.setSeller(new Seller(recipientEmail, recipientPassword));
                    requestData.setFilename(file.getAbsolutePath());

                    try {
                        send.writeObject(requestData);
                        send.flush();

                        String result = (String) receive.readObject();
                        System.out.println(result);

                        if (result.contains("Error")) {
                            JOptionPane.showMessageDialog(null, result,
                                    "LinkedOut - Import", JOptionPane.INFORMATION_MESSAGE);
                        } else {
                            JOptionPane.showMessageDialog(null, "Import Successful!",
                                    "LinkedOut - Import", JOptionPane.INFORMATION_MESSAGE);
                        }

                        RequestData requestData1 = new RequestData();
                        requestData1.setCommandType("GetMessages");
                        requestData1.setCustomer(new Customer(customerName, globalPassword));
                        requestData1.setSeller(new Seller(recipientEmail, recipientPassword));

                        send.writeObject(requestData1);
                        send.flush();

                        String[] receivedMessages = (String[]) receive.readObject();

                        textArea.setText("");
                        for (String receivedMessage : receivedMessages) {
                            textArea.append(receivedMessage + "\n\n");
                        }
                    } catch (IOException | ClassNotFoundException ex) {
                        throw new RuntimeException(ex);
                    }

                    customerMainDashBoard.revalidate();
                    customerMainDashBoard.repaint();
                }
            }
        });


        JButton info2Button = new JButton("Msg Info");
        info2Button.setPreferredSize(new Dimension(133, 47));
        info2Button.setFont(new Font("Serif", Font.ITALIC, 17));

        info2Button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == info2Button) {
                    JOptionPane.showMessageDialog(null, "Send Messages via the " +
                                    "text Field next to \"type here.\" Click Refresh to update the conversation!",
                            "LinkedOut - Store Selected", JOptionPane.INFORMATION_MESSAGE);

                    //return a request
                }
            }
        });

        //Add all functions to Panels
        welcomeMessagePanel.add(welcomeLabel);
        conversationPanel.add(conversationLabel);
        functionPanel1.add(mainFunctionsLabel);
        viewPanel1.add(viewLabel);
        textEntryPanel.add(typeMessageLabel);
        textEntryPanel.add(textField);
        messageFunctionsPanel1.add(messageFunctionsLabel);

        //messageLogPanel.add(textArea);
        messageLogPanel.add(scrollPane);

        refreshPanel.add(refreshButton);

        functionPanel2.add(infoButton);
        functionPanel3.add(viewStoresButton);
        functionPanel4.add(searchSellersButton);
        functionPanel5.add(viewStatsButton);
        functionPanel6.add(viewSettingsButton);
        functionPanel7.add(logOutButton);

        messageFunctionsPanel2.add(editButton);
        messageFunctionsPanel3.add(deleteButton);
        messageFunctionsPanel4.add(importButton);
        messageFunctionsPanel5.add(exportButton);
        messageFunctionsPanel6.add(info2Button);

        sendPanel.add(sendButton);

        viewPanel2.add(jLists[0]);


        //Add all panels to the dashboard
        customerMainDashBoard.add(welcomeMessagePanel);
        customerMainDashBoard.add(conversationPanel);
        customerMainDashBoard.add(refreshPanel);


        customerMainDashBoard.add(functionPanel1);
        customerMainDashBoard.add(functionPanel2);
        customerMainDashBoard.add(functionPanel3);
        customerMainDashBoard.add(functionPanel4);
        customerMainDashBoard.add(functionPanel5);
        customerMainDashBoard.add(functionPanel6);
        customerMainDashBoard.add(functionPanel7);



        //customerMainDashBoard.add(functionPanel);

        customerMainDashBoard.add(viewPanel1);
        customerMainDashBoard.add(viewPanel2);

        customerMainDashBoard.add(separatorPanel);
        customerMainDashBoard.add(textEntryPanel);
        customerMainDashBoard.add(messageLogPanel);

        customerMainDashBoard.add(messageFunctionsPanel1);
        customerMainDashBoard.add(messageFunctionsPanel2);
        customerMainDashBoard.add(messageFunctionsPanel3);
        customerMainDashBoard.add(messageFunctionsPanel4);
        customerMainDashBoard.add(messageFunctionsPanel5);
        customerMainDashBoard.add(messageFunctionsPanel6);
        customerMainDashBoard.add(sendPanel);

        customerMainDashBoard.setVisible(true);
    }

    //SELLER VIEW
    public void showSellerMainDashBoardPage(String sellerName) {
        System.out.println("Seller class started!");
        JOptionPane.showMessageDialog(null, "Log In SuccessFul! Welcome to your Dashboard",
                "LinkedOut - Seller MainDashboard", JOptionPane.INFORMATION_MESSAGE);

        JFrame SellerMainDashBoard = new JFrame("LinkedOut - " + sellerName + " DashBoard");
        SellerMainDashBoard.setSize(1200, 630);
        SellerMainDashBoard.setResizable(false);
        //SellerMainDashBoard.setExtendedState(JFrame.MAXIMIZED_BOTH);

        System.out.println(SellerMainDashBoard.getWidth());

        SellerMainDashBoard.setLocation(0, 0);
        SellerMainDashBoard.setLayout(null);
        SellerMainDashBoard.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //SellerMainDashBoard.getContentPane().setBackground(new Color(141, 166, 204));

        //Labels
        JLabel welcomeLabel = new JLabel("Welcome: " + sellerName + "!");
        welcomeLabel.setFont(new Font("Serif", Font.ITALIC,15));
        JLabel conversationLabel = new JLabel("Conversation with: " + "bob");
        conversationLabel.setFont(new Font("DialogInput", Font.PLAIN,15));
        JLabel mainFunctionsLabel = new JLabel("  Main Functions & Settings:");
        mainFunctionsLabel.setFont(new Font("Monospaced", Font.BOLD, 10));
        JLabel viewLabel = new JLabel("View:");
        viewLabel.setFont(new Font("Serif", Font.BOLD,13));
        JLabel typeMessageLabel = new JLabel("type here:");
        typeMessageLabel.setFont(new Font("Dialog", Font.ITALIC, 13));
        JLabel messageFunctionsLabel = new JLabel("  Message Functions:");
        messageFunctionsLabel.setFont(new Font("Monospaced", Font.BOLD, 12));

        //Text Field

        JTextField textField = new JTextField(35);

        //Text Area
        JTextArea textArea = new JTextArea();
        textArea.setFont(new Font("Times New Roman", Font.PLAIN,15));
        JTextArea statsPage = new JTextArea();
        statsPage.setBackground(new Color(132, 192, 245));

        textArea.setEditable(false);

        //Scroll Bar
        JScrollPane scrollPane = new JScrollPane(textArea);
        JScrollPane scrollPane1 = new JScrollPane(statsPage);

        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        scrollPane1.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        scrollPane1.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        //List

        //Panels
        JPanel welcomeMessagePanel = new JPanel();
        welcomeMessagePanel.setBounds(0, 0, 400, 33);
        welcomeMessagePanel.setLayout(new FlowLayout());
        welcomeMessagePanel.setBackground(new Color(82, 170, 217));

        JPanel conversationPanel = new JPanel();
        conversationPanel.setBounds(400, 0, 600, 33);
        conversationPanel.setLayout(new FlowLayout());
        //welcomeMessage.setBackground(new Color(141, 166, 204));
        conversationPanel.setBackground(new Color(69, 150, 237));

        JPanel refreshPanel = new JPanel();
        refreshPanel.setBounds(1000, 0, 153, 33);
        refreshPanel.setLayout(new FlowLayout());
        //welcomeMessage.setBackground(new Color(141, 166, 204));
        refreshPanel.setBackground(new Color(62, 111, 163));


        JPanel functionPanel1 = new JPanel();
        functionPanel1.setBounds(0, 33, 198, 27);
        functionPanel1.setLayout(new GridLayout());
        functionPanel1.setBackground(new Color(62, 111, 163));

        JPanel functionPanel2 = new JPanel();
        functionPanel2.setBounds(0, 60, 198, 90);
        functionPanel2.setLayout(new FlowLayout());
        functionPanel2.setBackground(new Color(69, 150, 237));

        JPanel functionPanel3 = new JPanel();
        functionPanel3.setBounds(0, 150, 198, 90);
        functionPanel3.setLayout(new FlowLayout());
        functionPanel3.setBackground(new Color(69, 150, 237));

        JPanel functionPanel4 = new JPanel();
        functionPanel4.setBounds(0, 240, 198, 90);
        functionPanel4.setLayout(new FlowLayout());
        functionPanel4.setBackground(new Color(69, 150, 237));

        JPanel functionPanel5 = new JPanel();
        functionPanel5.setBounds(0, 330, 198, 90);
        functionPanel5.setLayout(new FlowLayout());
        functionPanel5.setBackground(new Color(69, 150, 237));

        JPanel functionPanel6 = new JPanel();
        functionPanel6.setBounds(0, 420, 198, 90);
        functionPanel6.setLayout(new FlowLayout());
        functionPanel6.setBackground(new Color(69, 150, 237));

        JPanel functionPanel7 = new JPanel();
        functionPanel7.setBounds(0, 510, 198, 90);
        functionPanel7.setLayout(new FlowLayout());
        functionPanel7.setBackground(new Color(69, 150, 237));

        JPanel separatorPanel = new JPanel();
        separatorPanel.setBounds(198, 33, 4, 567);
        separatorPanel.setBackground(Color.BLACK);

        JPanel viewPanel1 = new JPanel();
        viewPanel1.setBounds(202, 33, 198, 27);
        viewPanel1.setLayout(new FlowLayout());
        //welcomeMessage.setBackground(new Color(141, 166, 204));
        viewPanel1.setBackground(new Color(62, 111, 163));

        JPanel viewPanel2 = new JPanel();
        viewPanel2.setBounds(202, 60, 198, 540);
        viewPanel2.setLayout(new GridLayout());
        //viewPanel2.setBackground(new Color(62, 111, 163));
        viewPanel2.setBackground(new Color(132, 192, 245));

        JPanel textEntryPanel = new JPanel();
        textEntryPanel.setBounds(400, 567, 600, 33);
        textEntryPanel.setLayout(new FlowLayout());
        //welcomeMessage.setBackground(new Color(141, 166, 204));
        textEntryPanel.setBackground(new Color(222, 222, 222));

        JPanel messageLogPanel = new JPanel();
        messageLogPanel.setBounds(400, 33, 600, 533);
        messageLogPanel.setLayout(new GridLayout());
        //welcomeMessage.setBackground(new Color(141, 166, 204));
        messageLogPanel.setBackground(new Color(255,255,255));

        JPanel messageFunctionsPanel1 = new JPanel();
        messageFunctionsPanel1.setBounds(1000, 33, 153, 89);
        messageFunctionsPanel1.setLayout(new GridLayout());
        //welcomeMessage.setBackground(new Color(141, 166, 204));
        messageFunctionsPanel1.setBackground(new Color(132, 192, 245));

        JPanel messageFunctionsPanel2 = new JPanel();
        messageFunctionsPanel2.setBounds(1000, 122, 153, 89);
        messageFunctionsPanel2.setLayout(new FlowLayout());
        //welcomeMessage.setBackground(new Color(141, 166, 204));
        messageFunctionsPanel2.setBackground(new Color(132, 192, 245));

        JPanel messageFunctionsPanel3 = new JPanel();
        messageFunctionsPanel3.setBounds(1000, 211, 153, 89);
        messageFunctionsPanel3.setLayout(new FlowLayout());
        //welcomeMessage.setBackground(new Color(141, 166, 204));
        messageFunctionsPanel3.setBackground(new Color(132, 192, 245));

        JPanel messageFunctionsPanel4 = new JPanel();
        messageFunctionsPanel4.setBounds(1000, 301, 153, 89);
        messageFunctionsPanel4.setLayout(new FlowLayout());
        //welcomeMessage.setBackground(new Color(141, 166, 204));
        messageFunctionsPanel4.setBackground(new Color(132, 192, 245));

        JPanel messageFunctionsPanel5 = new JPanel();
        messageFunctionsPanel5.setBounds(1000, 390, 153, 89);
        messageFunctionsPanel5.setLayout(new FlowLayout());
        //welcomeMessage.setBackground(new Color(141, 166, 204));
        messageFunctionsPanel5.setBackground(new Color(132, 192, 245));

        JPanel messageFunctionsPanel6 = new JPanel();
        messageFunctionsPanel6.setBounds(1000, 478, 153, 89);
        messageFunctionsPanel6.setLayout(new FlowLayout());
        //welcomeMessage.setBackground(new Color(141, 166, 204));
        messageFunctionsPanel6.setBackground(new Color(132, 192, 245));

        JPanel sendPanel = new JPanel();
        sendPanel.setBounds(1000, 567, 153, 33);
        sendPanel.setLayout(new FlowLayout());
        //welcomeMessage.setBackground(new Color(141, 166, 204));
        sendPanel.setBackground(new Color(62, 111, 163));


        //Lists
        //DefaultListModel statsModel = new DefaultListModel();

        JList[] jLists = new JList[5];

        DefaultListModel introModel = new DefaultListModel();
        introModel.addElement("1. This is the");
        introModel.addElement("2. View Panel!");
        introModel.addElement("3. Select an Option");
        introModel.addElement("4. from the left");
        introModel.addElement("5. to Change Me!");

        JList introList = new JList(introModel);
        introList.setFont(new Font("Serif", Font.BOLD,15));
        introList.setBackground(new Color(132, 192, 245));

        ArrayList<String> listOfCustomers = new ArrayList<String>();
        for (int i = 0; i < 5; i++) {
            //TODO: make it add name of customer instead of big store
            listOfCustomers.add("Big Customer");
        }

        DefaultListModel customersModel = new DefaultListModel();
        for (int i = 0; i < listOfCustomers.size(); i++) {
            customersModel.addElement(listOfCustomers.get(i));
        }

        JList viewCustomersList = new JList(customersModel);
        viewCustomersList.setFont(new Font("Serif", Font.BOLD,15));
        viewCustomersList.setBackground(new Color(132, 192, 245));


        //JList viewStoresList = null;

        DefaultListModel settingsModel = new DefaultListModel();
        settingsModel.addElement("1. Change Email");
        settingsModel.addElement("2. Change Password");
        settingsModel.addElement("3. Delete Account");

        JList viewSettingsList = new JList(settingsModel);
        viewSettingsList.setFont(new Font("Serif", Font.BOLD,15));
        viewSettingsList.setBackground(new Color(132, 192, 245));

        jLists[0] = introList;
        jLists[1] = viewCustomersList;
        jLists[4] = viewSettingsList;

        MouseListener mouseListenerForSettings = new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 1) {


                    String selectedItem = (String) viewSettingsList.getSelectedValue();
                    // add selectedItem to your second list.
                    DefaultListModel model = (DefaultListModel) viewSettingsList.getModel();

                    JOptionPane.showMessageDialog(null, "You have selected the Setting: " + selectedItem,
                                                  "LinkedOut - Setting Selected", JOptionPane.INFORMATION_MESSAGE);

                    if (selectedItem.toString().equals("1. Change Email")) {
                        String newEmail = JOptionPane.showInputDialog(null, "What is your new Email?",
                                                                      "LinkedOut - Change Email", JOptionPane.QUESTION_MESSAGE);
                        System.out.println(newEmail);

                        RequestData requestData1 = new RequestData();
                        requestData1.setCommandType("ValidateEmail");
                        requestData1.setEmail(newEmail);
                        requestData1.setPassword(globalPassword);
                        requestData1.setType(globalType);

                        RequestData requestData2 = new RequestData();
                        requestData2.setCommandType("ChangeEmail");
                        requestData2.setNewEmail(newEmail);
                        requestData2.setEmail(sellerName);

                        try {
                            send.writeObject(requestData1);
                            send.flush();
                            String receivedEmailConfimrtaion = (String) receive.readObject();
                            if (receivedEmailConfimrtaion.contains("Success")) {
                                send.writeObject(requestData2);
                                send.flush();
                                String receivedEmailChangeConfimrtaion = (String) receive.readObject();
                                JOptionPane.showMessageDialog(null, receivedEmailChangeConfimrtaion + ". Now please Log In again with your new information!",
                                                              "LinkedOut - Success", JOptionPane.INFORMATION_MESSAGE);
                                SellerMainDashBoard.dispose();
                                showMainMenu();
                            } else {
                                JOptionPane.showMessageDialog(null, receivedEmailConfimrtaion,
                                                              "LinkedOut - ERROR", JOptionPane.INFORMATION_MESSAGE);
                            }
                        } catch (IOException ex) {
                            throw new RuntimeException(ex);
                        } catch (ClassNotFoundException ex) {
                            throw new RuntimeException(ex);
                        }

                    } else if (selectedItem.toString().equals("2. Change Password")) {
                        String newPassword = JOptionPane.showInputDialog(null, "What is your new Password?",
                                                                         "LinkedOut - Change Password", JOptionPane.QUESTION_MESSAGE);
                        System.out.println(newPassword);
                        RequestData requestData1 = new RequestData();
                        requestData1.setCommandType("ValidatePassword");
                        requestData1.setPassword(newPassword);

                        RequestData requestData2 = new RequestData();
                        requestData2.setCommandType("ChangePassword");
                        requestData2.setPassword(globalPassword);
                        requestData2.setNewPassword(newPassword);
                        requestData2.setEmail(sellerName);

                        try {
                            send.writeObject(requestData1);
                            send.flush();
                            String receivedPasswordConfimrtaion = (String) receive.readObject();
                            if (receivedPasswordConfimrtaion.contains("Success")) {
                                send.writeObject(requestData2);
                                send.flush();
                                String receivedPasswordChangeConfimrtaion = (String) receive.readObject();
                                JOptionPane.showMessageDialog(null, receivedPasswordChangeConfimrtaion + ". Now please Log In again with your new information!",
                                                              "LinkedOut - Success", JOptionPane.INFORMATION_MESSAGE);
                                SellerMainDashBoard.dispose();
                                showMainMenu();
                            } else {
                                JOptionPane.showMessageDialog(null, receivedPasswordConfimrtaion,
                                                              "LinkedOut - ERROR", JOptionPane.INFORMATION_MESSAGE);
                            }
                        } catch (IOException ex) {
                            throw new RuntimeException(ex);
                        } catch (ClassNotFoundException ex) {
                            throw new RuntimeException(ex);
                        }
                    } else if (selectedItem.toString().equals("3. Delete Account")) {
                        RequestData requestData1 = new RequestData();
                        requestData1.setCommandType("DeleteAccount");
                        requestData1.setEmail(sellerName);
                        requestData1.setPassword(globalPassword);
                        requestData1.setType(globalType);

                        try {
                            send.writeObject(requestData1);
                            send.flush();
                            String receivedEmailChangeConfimrtaion = (String) receive.readObject();
                            JOptionPane.showMessageDialog(null, "Deleting Account. returning to Main Menu...",
                                                          "LinkedOut - Delete Account", JOptionPane.INFORMATION_MESSAGE);
                            SellerMainDashBoard.dispose();
                            showMainMenu();
                        } catch (IOException ex) {
                            throw new RuntimeException(ex);
                        } catch (ClassNotFoundException ex) {
                            throw new RuntimeException(ex);
                        }
                    }
                }
            }
        };
        viewSettingsList.addMouseListener(mouseListenerForSettings);



        //USE REVALIDATE

        /*
        private void setPanel(JPanel p) {
        add(p, BorderLayout.CENTER);
        revalidate();
    }
         */

        //Buttons
        JButton infoButton = new JButton("Create Store");
        infoButton.setPreferredSize(new Dimension(133, 47));
        infoButton.setFont(new Font("Serif", Font.ITALIC, 17));

        infoButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == infoButton) {
                    JOptionPane.showMessageDialog(null, "After selecting one of the options, the result of your selection " +
                                                          "will appear in the \"View\" panel. Please make a selection within the \"View\" panel.",
                                                  "LinkedOut - Store Selected", JOptionPane.INFORMATION_MESSAGE);

                    //return a request
                }
            }
        });



        JButton viewStoresButton = new JButton("View Stores");
        viewStoresButton.setPreferredSize(new Dimension(133, 47));
        viewStoresButton.setFont(new Font("Serif", Font.ITALIC, 17));

        viewStoresButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == viewStoresButton) {

                    JOptionPane.showMessageDialog(null, "All of the stores are now viewable " +
                                                          "in the \"View\" panel. Please select a store within the \"View\" panel.",
                                                  "LinkedOut - Store Selected", JOptionPane.INFORMATION_MESSAGE);


                    RequestData requestData1 = new RequestData();
                    requestData1.setCommandType("getStores");

                    try {
                        send.writeObject(requestData1);
                        send.flush();
                        //ArrayList<String> receivedStoresList = (ArrayList<String>) receive.readObject();
                        ArrayList<String> receivedStoresList = (ArrayList<String>) receive.readObject();
                        System.out.println(receive.readObject());
                        //System.out.println(receivedStoresList);

                        for (int i = 0; i < receivedStoresList.size(); i++) {
                            listOfStores.add(receivedStoresList.get(i));
                        }

                        DefaultListModel storesModel = new DefaultListModel();
                        for (int i = 0; i < receivedStoresList.size(); i++) {
                            storesModel.addElement(listOfStores.get(i));
                        }



                        JList newViewStoresList = new JList(storesModel);
                        newViewStoresList.setFont(new Font("Serif", Font.BOLD,15));
                        newViewStoresList.setBackground(new Color(132, 192, 245));



                        jLists[1] = newViewStoresList;
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    } catch (ClassNotFoundException ex) {
                        throw new RuntimeException(ex);
                    }

                    if (jLists[0].getParent() == viewPanel2) {
                        viewPanel2.remove(jLists[0]);
                    } else if (jLists[4].getParent() == viewPanel2) {
                        viewPanel2.remove(jLists[4]);
                    } else if (jLists[2].getParent() == viewPanel2) {
                        viewPanel2.remove(jLists[2]);
                    } else if (statsPage.getParent() == viewPanel2) {
                        viewPanel2.remove(statsPage);
                    }
                    viewPanel2.add(jLists[1]);


                    //viewPanel2.remove(jLists[0]);
                    //viewPanel2.remove(jLists[2]);
                    //viewPanel2.remove(statsPage);
                    //viewPanel2.remove(jLists[4]);
                    viewPanel2.add(jLists[1]);



                    SellerMainDashBoard.revalidate();
                    SellerMainDashBoard.repaint();
                    //return a request
                }
            }
        });

        MouseListener mouseListener = new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 1) {


                    String selectedItem = (String) viewStoresList.getSelectedValue();
                    // add selectedItem to your second list.
                    DefaultListModel model = (DefaultListModel) viewStoresList.getModel();

                    JOptionPane.showMessageDialog(null, "You have selected the Store: " + selectedItem,
                                                  "LinkedOut - Store Selected", JOptionPane.INFORMATION_MESSAGE);
                    RequestData requestData1 = new RequestData();
                    requestData1.setCommandType("getStores");

                    try {
                        send.writeObject(requestData1);
                        send.flush();
                        String receivedStoresList = (String) receive.readObject();
                        System.out.println(receivedStoresList);
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    } catch (ClassNotFoundException ex) {
                        throw new RuntimeException(ex);
                    }

                }
            }
        };
        viewStoresList.addMouseListener(mouseListener);


        JButton searchSellersButton = new JButton("Search Seller");
        searchSellersButton.setPreferredSize(new Dimension(133, 47));
        searchSellersButton.setFont(new Font("Serif", Font.ITALIC, 17));

        searchSellersButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == searchSellersButton) {

                    String[] testMessageLog = {"hello","hi", "What you up to?", "Nothing"};

                    String seller = JOptionPane.showInputDialog(null, "What is the Name of the Seller you are trying to contact?",
                                                                "LinkedOut - Search Customer", JOptionPane.QUESTION_MESSAGE);
                    System.out.println(seller);

                    RequestData requestData1 = new RequestData();
                    requestData1.setCommandType("ValidateEmail");
                    requestData1.setEmail(seller);

                    try {
                        send.writeObject(requestData1);
                        send.flush();
                        String receivedValidation = (String) receive.readObject();
                        System.out.println(receivedValidation);

                        if (receivedValidation.contains("Error: Email already in use!")) {
                            DefaultListModel searchModel = new DefaultListModel();
                            searchModel.addElement(seller);
                            JList foundSeller = new JList(searchModel);

                            jLists[2] = foundSeller;
                            recipientEmail = seller;

                            if (jLists[0].getParent() == viewPanel2) {
                                viewPanel2.remove(jLists[0]);
                            } else if (jLists[1].getParent() == viewPanel2) {
                                viewPanel2.remove(jLists[1]);
                            } else if (jLists[4].getParent() == viewPanel2) {
                                viewPanel2.remove(jLists[4]);
                            } else if (statsPage.getParent() == viewPanel2) {
                                viewPanel2.remove(statsPage);
                            }
                            viewPanel2.add(jLists[2]);

                            RequestData requestData = new RequestData();
                            requestData.setCommandType("getMessageLog");
                            requestData.setEmail1(sellerName);
                            requestData.setEmail2(recipientEmail);
                            try {
                                send.writeObject(requestData);
                                send.flush();
                                String[] receivedMessageLog = (String[]) receive.readObject();
                                System.out.println(receivedMessageLog);

                                for (int i = 0; i < receivedMessageLog.length; i++) {
                                    textArea.append(receivedMessageLog[i]);
                                    textArea.append("\n\n");
                                }


                                /*
                                for (int i = 0; i < testMessageLog.length; i++) {
                                    textArea.append(testMessageLog[i]);
                                    textArea.append("\n\n");
                                }

                                 */


                            } catch (IOException ex) {
                                throw new RuntimeException(ex);
                            } catch (ClassNotFoundException ex) {
                                throw new RuntimeException(ex);
                            }

                            SellerMainDashBoard.revalidate();
                            SellerMainDashBoard.repaint();
                        } else {
                            JOptionPane.showMessageDialog(null, "Error, email doesn't already exist!",
                                                          "LinkedOut - Error", JOptionPane.INFORMATION_MESSAGE);
                        }

                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    } catch (ClassNotFoundException ex) {
                        throw new RuntimeException(ex);
                    }
                    //return a request
                }
            }
        });



        JButton viewStatsButton = new JButton("View Stats");
        viewStatsButton.setPreferredSize(new Dimension(133, 47));
        viewStatsButton.setFont(new Font("Serif", Font.ITALIC, 17));

        viewStatsButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == viewStatsButton) {

                    JOptionPane.showMessageDialog(null, "All of the stats are now viewable " +
                                                          "in the \"View\" panel.",
                                                  "LinkedOut - Store Selected", JOptionPane.INFORMATION_MESSAGE);

                    RequestData requestData = new RequestData();
                    requestData.setCommandType("GetStats");
                    requestData.setType("Customer");
                    requestData.setCustomer(new Customer(sellerName, globalPassword));
                    try {
                        send.writeObject(requestData);
                        send.flush();
                        String receivedStats = (String) receive.readObject();
                        System.out.println(receivedStats);
                        statsPage.append(receivedStats);
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    } catch (ClassNotFoundException ex) {
                        throw new RuntimeException(ex);
                    }

                    //jLists[3] = statsPage;

                    viewPanel2.remove(jLists[0]);
                    viewPanel2.remove(jLists[1]);
                    viewPanel2.remove(jLists[2]);
                    viewPanel2.remove(jLists[4]);
                    viewPanel2.add(statsPage);

                    SellerMainDashBoard.revalidate();
                    SellerMainDashBoard.repaint();

                    //return a request
                }
            }
        });

        JButton viewSettingsButton = new JButton("View Settings");
        viewSettingsButton.setPreferredSize(new Dimension(133, 47));
        viewSettingsButton.setFont(new Font("Serif", Font.ITALIC, 17));

        viewSettingsButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (e.getSource() == viewSettingsButton) {

                    JOptionPane.showMessageDialog(null, "All of the settings are now viewable " +
                                                          "in the \"View\" panel. Please select an option within the \"View\" panel.",
                                                  "LinkedOut - Store Selected", JOptionPane.INFORMATION_MESSAGE);

                    viewPanel2.remove(jLists[0]);
                    viewPanel2.remove(jLists[1]);
                    viewPanel2.remove(jLists[2]);
                    viewPanel2.remove(statsPage);
                    viewPanel2.add(jLists[4]);

                    SellerMainDashBoard.revalidate();
                    SellerMainDashBoard.repaint();

                    //return a request
                }
            }
        });


        JButton logOutButton = new JButton("Log Out");
        logOutButton.setPreferredSize(new Dimension(133, 47));
        logOutButton.setFont(new Font("Serif", Font.ITALIC, 17));

        logOutButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == logOutButton) {

                    JOptionPane.showMessageDialog(null, "Logging out, returning to main menu...",
                                                  "LinkedOut - Store Selected", JOptionPane.INFORMATION_MESSAGE);
                    SellerMainDashBoard.dispose();
                    showMainMenu();

                    //return a request
                }
            }
        });

        JButton refreshButton = new JButton("Refresh");
        refreshButton.setPreferredSize(new Dimension(133, 20));
        refreshButton.setFont(new Font("Serif", Font.ITALIC,15));

        refreshButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == refreshButton) {
                    JOptionPane.showMessageDialog(null, "Refreshing...",
                                                  "LinkedOut - Refreshing...", JOptionPane.INFORMATION_MESSAGE);

                    viewPanel2.remove(viewStoresList);
                    viewPanel2.remove(searchSellersButton);

                    SellerMainDashBoard.revalidate();
                    SellerMainDashBoard.repaint();
                    //return a request
                }
            }
        });

        JButton sendButton = new JButton("Send");
        sendButton.setPreferredSize(new Dimension(133, 20));
        sendButton.setFont(new Font("Serif", Font.ITALIC,15));
        sendButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == sendButton) {

                    RequestData requestData = new RequestData();
                    requestData.setCommandType("SendMessageCommand");
                    requestData.setMessage(textField.getText());
                    requestData.setCustomer(new Customer(sellerName, globalPassword));
                    requestData.setSeller(new Seller(recipientEmail, recipientPassword));
                    requestData.setType("customer");
                    String getTextField = textField.getText();
                    textArea.append(getTextField + "\n\n");

                    boolean success = false;
                    try {
                        send.writeObject(requestData);
                        send.flush();
                        String response = (String) receive.readObject();
                        System.out.println(response);
                        if (response.contains("Success")) {
                            success = true;
                        } else {
                            JOptionPane.showMessageDialog(null, "Message Failed to Send",
                                                          "LinkedOut - Send", JOptionPane.INFORMATION_MESSAGE);
                        }
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    } catch (ClassNotFoundException ex) {
                        throw new RuntimeException(ex);
                    }

                    textArea.setText("");
                    RequestData requestData2 = new RequestData();
                    requestData2.setCommandType("getMessageLog");
                    requestData2.setEmail1(sellerName);
                    requestData2.setEmail2(recipientEmail);
                    try {
                        send.writeObject(requestData2);
                        send.flush();
                        String[] receivedMessageLog = (String[]) receive.readObject();
                        System.out.println(receivedMessageLog);

                        for (int i = 0; i < receivedMessageLog.length; i++) {
                            textArea.append(receivedMessageLog[i]);
                            textArea.append("\n\n");
                        }
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    } catch (ClassNotFoundException ex) {
                        throw new RuntimeException(ex);
                    }
                    SellerMainDashBoard.revalidate();
                    SellerMainDashBoard.repaint();

                    if (success) {
                        JOptionPane.showMessageDialog(null, "Message Sent!",
                                                      "LinkedOut - Send", JOptionPane.INFORMATION_MESSAGE);
                    }
                    //return a request
                }
            }
        });

        JButton editButton = new JButton("Edit");
        editButton.setPreferredSize(new Dimension(133, 47));
        editButton.setFont(new Font("Serif", Font.ITALIC, 17));

        editButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == editButton) {
                    if (!recipientEmail.isEmpty()) {
                        String oldMessage = JOptionPane.showInputDialog(null, "Enter the Message you want to Edit:",
                                                                        "LinkedOut - Edit", JOptionPane.INFORMATION_MESSAGE);
                        String newMessage = JOptionPane.showInputDialog(null, "Enter the new Message you want to send:",
                                                                        "LinkedOut - Edit", JOptionPane.INFORMATION_MESSAGE);
                        RequestData requestData = new RequestData();
                        requestData.setCommandType("EditMessage");
                        requestData.setNewMessage(newMessage);
                        requestData.setOldMessage(oldMessage);
//                        requestData.setCurrentUser(new Customer(sellerName, globalPassword));
                        requestData.setEmail1(sellerName);
                        requestData.setEmail2(recipientEmail);
//                        requestData.setRecipient(new Seller(recipientEmail, recipientPassword));
                        boolean edited = false;
                        try {
                            send.writeObject(requestData);
                            send.flush();
                            String response = (String) receive.readObject();
                            System.out.println(response);
                            if (response.contains("Success"))
                                edited = true;
//                        statsPage.append(receivedStats);
                        } catch (IOException ex) {
                            throw new RuntimeException(ex);
                        } catch (ClassNotFoundException ex) {
                            throw new RuntimeException(ex);
                        }
                        if (edited)
                            JOptionPane.showMessageDialog(null, "Message Edited!",
                                                          "LinkedOut - Edit", JOptionPane.INFORMATION_MESSAGE);
                        else {
                            JOptionPane.showMessageDialog(null, "Failed to Edit Message: please check that you entered " +
                                                                  "your old message correctly!",
                                                          "LinkedOut - Edit", JOptionPane.INFORMATION_MESSAGE);
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "Please open a MessageLog first!",
                                                      "LinkedOut - Edit", JOptionPane.INFORMATION_MESSAGE);
                    }
                    textArea.setText("");
                    RequestData requestData = new RequestData();
                    requestData.setCommandType("getMessageLog");
                    requestData.setEmail1(sellerName);
                    requestData.setEmail2(recipientEmail);
                    try {
                        send.writeObject(requestData);
                        send.flush();
                        String[] receivedMessageLog = (String[]) receive.readObject();
                        System.out.println(receivedMessageLog);

                        for (int i = 0; i < receivedMessageLog.length; i++) {
                            textArea.append(receivedMessageLog[i]);
                            textArea.append("\n\n");
                        }
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    } catch (ClassNotFoundException ex) {
                        throw new RuntimeException(ex);
                    }
                    SellerMainDashBoard.revalidate();
                    SellerMainDashBoard.repaint();
                    //return a request
                }
            }
        });


        JButton deleteButton = new JButton("Delete");
        deleteButton.setPreferredSize(new Dimension(133, 47));
        deleteButton.setFont(new Font("Serif", Font.ITALIC, 17));

        deleteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == deleteButton) {
                    if (!recipientEmail.isEmpty()) {
                        String deletion = JOptionPane.showInputDialog(null, "Enter the Message you want to Delete:",
                                                                      "LinkedOut - Delete", JOptionPane.INFORMATION_MESSAGE);
                        RequestData requestData = new RequestData();
                        requestData.setCommandType("DeleteMessage");
                        requestData.setMessage(deletion);
//                        requestData.setCurrentUser(new Customer(sellerName, globalPassword));
//                        requestData.setRecipient(new Seller(recipientEmail, recipientPassword));
                        requestData.setEmail1(sellerName);
                        requestData.setEmail2(recipientEmail);
                        boolean deleted = false;
                        try {
                            send.writeObject(requestData);
                            send.flush();
                            String response = (String) receive.readObject();
                            System.out.println(response);
                            if (response.contains("Success"))
                                deleted = true;
//                            statsPage.append(receivedStats);
                        } catch (IOException ex) {
                            throw new RuntimeException(ex);
                        } catch (ClassNotFoundException ex) {
                            throw new RuntimeException(ex);
                        }
                        if (deleted) {
                            JOptionPane.showMessageDialog(null, "Message Deleted!",
                                                          "LinkedOut - Delete", JOptionPane.INFORMATION_MESSAGE);
                        } else {
                            JOptionPane.showMessageDialog(null, "Message failed to be Deleted: Please check that you " +
                                                                  "entered the message you want to delete correctly",
                                                          "LinkedOut - Delete", JOptionPane.INFORMATION_MESSAGE);
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "Please open a MessageLog first!",
                                                      "LinkedOut - Delete", JOptionPane.INFORMATION_MESSAGE);
                    }
                    textArea.setText("");
                    RequestData requestData = new RequestData();
                    requestData.setCommandType("getMessageLog");
                    requestData.setEmail1(sellerName);
                    requestData.setEmail2(recipientEmail);
                    try {
                        send.writeObject(requestData);
                        send.flush();
                        String[] receivedMessageLog = (String[]) receive.readObject();
                        System.out.println(receivedMessageLog);

                        for (int i = 0; i < receivedMessageLog.length; i++) {
                            textArea.append(receivedMessageLog[i]);
                            textArea.append("\n\n");
                        }
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    } catch (ClassNotFoundException ex) {
                        throw new RuntimeException(ex);
                    }

                    SellerMainDashBoard.revalidate();
                    SellerMainDashBoard.repaint();
                    //return a request
                }
            }
        });


        JButton exportButton = new JButton("Export");
        exportButton.setPreferredSize(new Dimension(133, 47));
        exportButton.setFont(new Font("Serif", Font.ITALIC, 17));

        exportButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == exportButton) {
                    JOptionPane.showMessageDialog(null, "Exporting the Conversation to .txt...",
                                                  "LinkedOut - Delete", JOptionPane.INFORMATION_MESSAGE);
                    RequestData requestData = new RequestData();
                    requestData.setCommandType("ExportMessages");
                    requestData.setEmail(sellerName);
                    requestData.setRecipient(new Seller(recipientEmail, recipientPassword));
                    try {
                        send.writeObject(requestData);
                        send.flush();
                        String receivedStats = (String) receive.readObject();
                        System.out.println(receivedStats);
                        statsPage.append(receivedStats);
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    } catch (ClassNotFoundException ex) {
                        throw new RuntimeException(ex);
                    }
                    JOptionPane.showMessageDialog(null, "Message Deleted!",
                                                  "LinkedOut - Send", JOptionPane.INFORMATION_MESSAGE);


                    SellerMainDashBoard.revalidate();
                    SellerMainDashBoard.repaint();
                    //return a request
                }
            }
        });


        JButton importButton = new JButton("Import");
        importButton.setPreferredSize(new Dimension(133, 47));
        importButton.setFont(new Font("Serif", Font.ITALIC, 17));

        importButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == importButton) {
                    JFileChooser fileChooser = new JFileChooser();

                    fileChooser.setDialogTitle("Choose a File");
                    int value = fileChooser.showOpenDialog(null);  // 0 if file is opened 1 if dialogue is cancelled
                    System.out.println(value);

                    File file = fileChooser.getSelectedFile();
                    System.out.println(file);

                    RequestData requestData = new RequestData();
                    requestData.setCommandType("ImportMessages");
                    requestData.setCustomer(new Customer(sellerName, globalPassword));
                    requestData.setSeller(new Seller(recipientEmail, recipientPassword));
                    requestData.setFilename(file.getAbsolutePath());

                    try {
                        send.writeObject(requestData);
                        send.flush();

                        String result = (String) receive.readObject();
                        System.out.println(result);

                        if (result.contains("Error")) {
                            JOptionPane.showMessageDialog(null, result,
                                                          "LinkedOut - Import", JOptionPane.INFORMATION_MESSAGE);
                        } else {
                            JOptionPane.showMessageDialog(null, "Import Successful!",
                                                          "LinkedOut - Import", JOptionPane.INFORMATION_MESSAGE);
                        }

                        RequestData requestData1 = new RequestData();
                        requestData1.setCommandType("GetMessages");
                        requestData1.setCustomer(new Customer(sellerName, globalPassword));
                        requestData1.setSeller(new Seller(recipientEmail, recipientPassword));

                        send.writeObject(requestData1);
                        send.flush();

                        String[] receivedMessages = (String[]) receive.readObject();

                        textArea.setText("");
                        for (String receivedMessage : receivedMessages) {
                            textArea.append(receivedMessage + "\n\n");
                        }
                    } catch (IOException | ClassNotFoundException ex) {
                        throw new RuntimeException(ex);
                    }

                    SellerMainDashBoard.revalidate();
                    SellerMainDashBoard.repaint();
                }
            }
        });


        JButton info2Button = new JButton("Msg Info");
        info2Button.setPreferredSize(new Dimension(133, 47));
        info2Button.setFont(new Font("Serif", Font.ITALIC, 17));

        info2Button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == info2Button) {
                    JOptionPane.showMessageDialog(null, "Send Messages via the " +
                                                          "text Field next to \"type here.\" Click Refresh to update the conversation!",
                                                  "LinkedOut - Store Selected", JOptionPane.INFORMATION_MESSAGE);

                    //return a request
                }
            }
        });

        //Add all functions to Panels
        welcomeMessagePanel.add(welcomeLabel);
        conversationPanel.add(conversationLabel);
        functionPanel1.add(mainFunctionsLabel);
        viewPanel1.add(viewLabel);
        textEntryPanel.add(typeMessageLabel);
        textEntryPanel.add(textField);
        messageFunctionsPanel1.add(messageFunctionsLabel);

        //messageLogPanel.add(textArea);
        messageLogPanel.add(scrollPane);

        refreshPanel.add(refreshButton);

        functionPanel2.add(infoButton);
        functionPanel3.add(viewStoresButton);
        functionPanel4.add(searchSellersButton);
        functionPanel5.add(viewStatsButton);
        functionPanel6.add(viewSettingsButton);
        functionPanel7.add(logOutButton);

        messageFunctionsPanel2.add(editButton);
        messageFunctionsPanel3.add(deleteButton);
        messageFunctionsPanel4.add(importButton);
        messageFunctionsPanel5.add(exportButton);
        messageFunctionsPanel6.add(info2Button);

        sendPanel.add(sendButton);

        viewPanel2.add(jLists[0]);


        //Add all panels to the dashboard
        SellerMainDashBoard.add(welcomeMessagePanel);
        SellerMainDashBoard.add(conversationPanel);
        SellerMainDashBoard.add(refreshPanel);


        SellerMainDashBoard.add(functionPanel1);
        SellerMainDashBoard.add(functionPanel2);
        SellerMainDashBoard.add(functionPanel3);
        SellerMainDashBoard.add(functionPanel4);
        SellerMainDashBoard.add(functionPanel5);
        SellerMainDashBoard.add(functionPanel6);
        SellerMainDashBoard.add(functionPanel7);



        //SellerMainDashBoard.add(functionPanel);

        SellerMainDashBoard.add(viewPanel1);
        SellerMainDashBoard.add(viewPanel2);

        SellerMainDashBoard.add(separatorPanel);
        SellerMainDashBoard.add(textEntryPanel);
        SellerMainDashBoard.add(messageLogPanel);

        SellerMainDashBoard.add(messageFunctionsPanel1);
        SellerMainDashBoard.add(messageFunctionsPanel2);
        SellerMainDashBoard.add(messageFunctionsPanel3);
        SellerMainDashBoard.add(messageFunctionsPanel4);
        SellerMainDashBoard.add(messageFunctionsPanel5);
        SellerMainDashBoard.add(messageFunctionsPanel6);
        SellerMainDashBoard.add(sendPanel);

        SellerMainDashBoard.setVisible(true);
    }

    class MyAdjustmentListener implements AdjustmentListener {
        private final JLabel label;
        private final JFrame frame;

        public MyAdjustmentListener(JLabel label, JFrame frame) {
            this.label = label;
            this.frame = frame;
        }

        @Override
        public void adjustmentValueChanged(AdjustmentEvent e) {
            label.setText("Slider's position is " + e.getValue());
            frame.repaint();
        }
    }
}
