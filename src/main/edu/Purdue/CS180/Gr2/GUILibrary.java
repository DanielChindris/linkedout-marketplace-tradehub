package edu.Purdue.CS180.Gr2;

import edu.Purdue.CS180.Gr2.data.Customer;
import edu.Purdue.CS180.Gr2.data.RequestData;
import edu.Purdue.CS180.Gr2.data.Seller;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.net.Socket;
import java.net.UnknownHostException;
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
        description2.setFont(new Font("DialogInput", Font.ITALIC, 20));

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
        customerMainDashBoard.setSize(1800, 930);
        customerMainDashBoard.setResizable(false);
        //customerMainDashBoard.setExtendedState(JFrame.MAXIMIZED_BOTH);

        System.out.println(customerMainDashBoard.getWidth());

        customerMainDashBoard.setLocation(0, 0);
        customerMainDashBoard.setLayout(null);
        customerMainDashBoard.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //customerMainDashBoard.getContentPane().setBackground(new Color(141, 166, 204));

        //Labels
        JLabel welcomeLabel = new JLabel("Welcome: " + customerName + "!");
        welcomeLabel.setFont(new Font("Serif", Font.ITALIC, 20));
        JLabel conversationLabel = new JLabel("Conversation with: " + "bob");
        conversationLabel.setFont(new Font("DialogInput", Font.PLAIN, 20));
        JLabel mainFunctionsLabel = new JLabel("  Main Functions & Settings:");
        mainFunctionsLabel.setFont(new Font("Monospaced", Font.BOLD, 16));
        JLabel viewLabel = new JLabel("View:");
        viewLabel.setFont(new Font("Serif", Font.BOLD, 20));
        JLabel typeMessageLabel = new JLabel("type here:");
        typeMessageLabel.setFont(new Font("Dialog", Font.ITALIC, 14));
        JLabel messageFunctionsLabel = new JLabel("  Message Functions:");
        messageFunctionsLabel.setFont(new Font("Monospaced", Font.BOLD, 16));

        //Text Field
        JTextField textField = new JTextField(67);

        //Text Area
        JTextArea textArea = new JTextArea();
        textArea.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        JTextArea statsPage = new JTextArea();
        statsPage.setBackground(new Color(132, 192, 245));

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
        welcomeMessagePanel.setBounds(0, 0, 600, 50);
        welcomeMessagePanel.setLayout(new FlowLayout());
        welcomeMessagePanel.setBackground(new Color(82, 170, 217));

        JPanel conversationPanel = new JPanel();
        conversationPanel.setBounds(600, 0, 900, 50);
        conversationPanel.setLayout(new FlowLayout());
        //welcomeMessage.setBackground(new Color(141, 166, 204));
        conversationPanel.setBackground(new Color(69, 150, 237));

        JPanel refreshPanel = new JPanel();
        refreshPanel.setBounds(1500, 0, 230, 50);
        refreshPanel.setLayout(new FlowLayout());
        //welcomeMessage.setBackground(new Color(141, 166, 204));
        refreshPanel.setBackground(new Color(62, 111, 163));


        JPanel functionPanel1 = new JPanel();
        functionPanel1.setBounds(0, 50, 297, 40);
        functionPanel1.setLayout(new GridLayout());
        functionPanel1.setBackground(new Color(62, 111, 163));

        JPanel functionPanel2 = new JPanel();
        functionPanel2.setBounds(0, 90, 297, 135);
        functionPanel2.setLayout(new FlowLayout());
        functionPanel2.setBackground(new Color(69, 150, 237));

        JPanel functionPanel3 = new JPanel();
        functionPanel3.setBounds(0, 225, 297, 135);
        functionPanel3.setLayout(new FlowLayout());
        functionPanel3.setBackground(new Color(69, 150, 237));

        JPanel functionPanel4 = new JPanel();
        functionPanel4.setBounds(0, 360, 297, 135);
        functionPanel4.setLayout(new FlowLayout());
        functionPanel4.setBackground(new Color(69, 150, 237));

        JPanel functionPanel5 = new JPanel();
        functionPanel5.setBounds(0, 495, 297, 135);
        functionPanel5.setLayout(new FlowLayout());
        functionPanel5.setBackground(new Color(69, 150, 237));

        JPanel functionPanel6 = new JPanel();
        functionPanel6.setBounds(0, 630, 297, 135);
        functionPanel6.setLayout(new FlowLayout());
        functionPanel6.setBackground(new Color(69, 150, 237));

        JPanel functionPanel7 = new JPanel();
        functionPanel7.setBounds(0, 765, 297, 135);
        functionPanel7.setLayout(new FlowLayout());
        functionPanel7.setBackground(new Color(69, 150, 237));

        JPanel separatorPanel = new JPanel();
        separatorPanel.setBounds(297, 50, 6, 850);
        separatorPanel.setBackground(Color.BLACK);

        JPanel viewPanel1 = new JPanel();
        viewPanel1.setBounds(303, 50, 297, 40);
        viewPanel1.setLayout(new FlowLayout());
        //welcomeMessage.setBackground(new Color(141, 166, 204));
        viewPanel1.setBackground(new Color(62, 111, 163));

        JPanel viewPanel2 = new JPanel();
        viewPanel2.setBounds(303, 90, 297, 810);
        viewPanel2.setLayout(new GridLayout());
        //viewPanel2.setBackground(new Color(62, 111, 163));
        viewPanel2.setBackground(new Color(132, 192, 245));

        JPanel textEntryPanel = new JPanel();
        textEntryPanel.setBounds(600, 850, 900, 50);
        textEntryPanel.setLayout(new FlowLayout());
        //welcomeMessage.setBackground(new Color(141, 166, 204));
        textEntryPanel.setBackground(new Color(222, 222, 222));

        JPanel messageLogPanel = new JPanel();
        messageLogPanel.setBounds(600, 50, 900, 800);
        messageLogPanel.setLayout(new GridLayout());
        //welcomeMessage.setBackground(new Color(141, 166, 204));
        messageLogPanel.setBackground(new Color(255,255,255));

        JPanel messageFunctionsPanel1 = new JPanel();
        messageFunctionsPanel1.setBounds(1500, 50, 230, 133);
        messageFunctionsPanel1.setLayout(new GridLayout());
        //welcomeMessage.setBackground(new Color(141, 166, 204));
        messageFunctionsPanel1.setBackground(new Color(132, 192, 245));

        JPanel messageFunctionsPanel2 = new JPanel();
        messageFunctionsPanel2.setBounds(1500, 183, 230, 133);
        messageFunctionsPanel2.setLayout(new FlowLayout());
        //welcomeMessage.setBackground(new Color(141, 166, 204));
        messageFunctionsPanel2.setBackground(new Color(132, 192, 245));

        JPanel messageFunctionsPanel3 = new JPanel();
        messageFunctionsPanel3.setBounds(1500, 316, 230, 136);
        messageFunctionsPanel3.setLayout(new FlowLayout());
        //welcomeMessage.setBackground(new Color(141, 166, 204));
        messageFunctionsPanel3.setBackground(new Color(132, 192, 245));

        JPanel messageFunctionsPanel4 = new JPanel();
        messageFunctionsPanel4.setBounds(1500, 452, 230, 133);
        messageFunctionsPanel4.setLayout(new FlowLayout());
        //welcomeMessage.setBackground(new Color(141, 166, 204));
        messageFunctionsPanel4.setBackground(new Color(132, 192, 245));

        JPanel messageFunctionsPanel5 = new JPanel();
        messageFunctionsPanel5.setBounds(1500, 585, 230, 133);
        messageFunctionsPanel5.setLayout(new FlowLayout());
        //welcomeMessage.setBackground(new Color(141, 166, 204));
        messageFunctionsPanel5.setBackground(new Color(132, 192, 245));

        JPanel messageFunctionsPanel6 = new JPanel();
        messageFunctionsPanel6.setBounds(1500, 718, 230, 133);
        messageFunctionsPanel6.setLayout(new FlowLayout());
        //welcomeMessage.setBackground(new Color(141, 166, 204));
        messageFunctionsPanel6.setBackground(new Color(132, 192, 245));

        JPanel sendPanel = new JPanel();
        sendPanel.setBounds(1500, 850, 230, 50);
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
        introList.setFont(new Font("Serif", Font.BOLD, 20));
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
        viewStoresList.setFont(new Font("Serif", Font.BOLD, 20));
        viewStoresList.setBackground(new Color(132, 192, 245));


        //JList viewStoresList = null;

        DefaultListModel settingsModel = new DefaultListModel();
        settingsModel.addElement("1. Change Email");
        settingsModel.addElement("2. Change Password");
        settingsModel.addElement("3. Delete Account");

        JList viewSettingsList = new JList(settingsModel);
        viewSettingsList.setFont(new Font("Serif", Font.BOLD, 20));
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
        infoButton.setPreferredSize(new Dimension(200, 70));
        infoButton.setFont(new Font("Serif", Font.ITALIC, 25));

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
        viewStoresButton.setPreferredSize(new Dimension(200, 70));
        viewStoresButton.setFont(new Font("Serif", Font.ITALIC, 25));

        viewStoresButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == viewStoresButton) {

                    JOptionPane.showMessageDialog(null, "All of the stores are now viewable " +
                                     "in the \"View\" panel. Please select a store within the \"View\" panel.",
                            "LinkedOut - Store Selected", JOptionPane.INFORMATION_MESSAGE);
                    //ArrayList<String> listOfStores = new ArrayList<String>();

                    RequestData requestData1 = new RequestData();
                    requestData1.setCommandType("getStores");

                    try {
                        send.writeObject(requestData1);
                        send.flush();
                        //ArrayList<String> receivedStoresList = (ArrayList<String>) receive.readObject();
                        ArrayList<String> receivedStoresList = (ArrayList<String>) receive.readObject();
                        System.out.println(receivedStoresList);
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    } catch (ClassNotFoundException ex) {
                        throw new RuntimeException(ex);
                    }

                    /*
                    DefaultListModel storesModel = new DefaultListModel();
                    for (int i = 0; i < listOfStores.size(); i++) {
                        storesModel.addElement(listOfStores.get(i));
                    }

                    JList viewStoresList = new JList(storesModel);
                    viewStoresList.setFont(new Font("Serif", Font.BOLD, 20));
                    viewStoresList.setBackground(new Color(132, 192, 245));

                     */

                    ArrayList<String> listOfStores = new ArrayList<String>();
                    for (int i = 0; i < 5; i++) {
                        listOfStores.add("Big Store");
                    }

                    DefaultListModel storesModel = new DefaultListModel();
                    for (int i = 0; i < listOfStores.size(); i++) {
                        storesModel.addElement(listOfStores.get(i));
                    }

                    JList newViewStoresList = new JList(storesModel);
                    newViewStoresList.setFont(new Font("Serif", Font.BOLD, 20));
                    newViewStoresList.setBackground(new Color(132, 192, 245));

                    viewPanel2.remove(jLists[0]);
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
        searchSellersButton.setPreferredSize(new Dimension(200, 70));
        searchSellersButton.setFont(new Font("Serif", Font.ITALIC, 25));

        searchSellersButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == searchSellersButton) {

                    String seller = JOptionPane.showInputDialog(null, "What is the Name of the Seller you are trying to contact?",
                            "LinkedOut - Search Customer", JOptionPane.QUESTION_MESSAGE);
                    System.out.println(seller);

                    DefaultListModel searchModel = new DefaultListModel();
                    searchModel.addElement(seller);
                    JList foundSeller = new JList(searchModel);

                    jLists[2] = foundSeller;

                    viewPanel2.remove(jLists[0]);
                    viewPanel2.remove(jLists[1]);
                    viewPanel2.remove(statsPage);
                    viewPanel2.remove(jLists[4]);
                    viewPanel2.add(jLists[2]);

                    customerMainDashBoard.revalidate();
                    customerMainDashBoard.repaint();
                    //return a request
                }
            }
        });



        JButton viewStatsButton = new JButton("View Stats");
        viewStatsButton.setPreferredSize(new Dimension(200, 70));
        viewStatsButton.setFont(new Font("Serif", Font.ITALIC, 25));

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
        viewSettingsButton.setPreferredSize(new Dimension(200, 70));
        viewSettingsButton.setFont(new Font("Serif", Font.ITALIC, 25));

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
        logOutButton.setPreferredSize(new Dimension(200, 70));
        logOutButton.setFont(new Font("Serif", Font.ITALIC, 25));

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
        refreshButton.setPreferredSize(new Dimension(200, 30));
        refreshButton.setFont(new Font("Serif", Font.ITALIC, 20));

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
        sendButton.setPreferredSize(new Dimension(200, 30));
        sendButton.setFont(new Font("Serif", Font.ITALIC, 20));
        sendButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == sendButton) {

                    RequestData requestData = new RequestData();
                    requestData.setCommandType("SendMessageCommand");
                    requestData.setMessage(textField.getText());
                    requestData.setCustomer(new Customer(customerName, globalPassword));
                    requestData.setSeller(new Seller(recipientEmail, recipientPassword));
                    String getTextField = textField.getText();
                    textArea.append(getTextField + "\n\n");
                    /*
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
                    JOptionPane.showMessageDialog(null, "Message Sent!",
                            "LinkedOut - Send", JOptionPane.INFORMATION_MESSAGE);


                     */
                    customerMainDashBoard.revalidate();
                    customerMainDashBoard.repaint();
                    //return a request
                }
            }
        });

        JButton editButton = new JButton("Edit");
        editButton.setPreferredSize(new Dimension(200, 70));
        editButton.setFont(new Font("Serif", Font.ITALIC, 25));

        editButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == editButton) {
                    String oldMessage = JOptionPane.showInputDialog(null, "Enter the Message you want to Edit:",
                            "LinkedOut - Edit", JOptionPane.INFORMATION_MESSAGE);
                    String newMessage = JOptionPane.showInputDialog(null, "Enter the new Message you want to send:",
                            "LinkedOut - Edit", JOptionPane.INFORMATION_MESSAGE);
                    RequestData requestData = new RequestData();
                    requestData.setCommandType("EditMessage");
                    requestData.setNewMessage(newMessage);
                    requestData.setOldMessage(oldMessage);
                    requestData.setCustomer(new Customer(customerName, globalPassword));
                    requestData.setSeller(new Seller(recipientEmail, recipientPassword));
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
                    JOptionPane.showMessageDialog(null, "Message Edited!",
                            "LinkedOut - Send", JOptionPane.INFORMATION_MESSAGE);


                    customerMainDashBoard.revalidate();
                    customerMainDashBoard.repaint();
                    //return a request
                }
            }
        });


        JButton deleteButton = new JButton("Delete");
        deleteButton.setPreferredSize(new Dimension(200, 70));
        deleteButton.setFont(new Font("Serif", Font.ITALIC, 25));

        deleteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == deleteButton) {
                    String deletion = JOptionPane.showInputDialog(null, "Enter the Message you want to Delete:",
                            "LinkedOut - Delete", JOptionPane.INFORMATION_MESSAGE);
                    RequestData requestData = new RequestData();
                    requestData.setCommandType("DeleteMessage");
                    requestData.setMessage(deletion);
                    requestData.setCustomer(new Customer(customerName, globalPassword));
                    requestData.setSeller(new Seller(recipientEmail, recipientPassword));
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


        JButton exportButton = new JButton("Export");
        exportButton.setPreferredSize(new Dimension(200, 70));
        exportButton.setFont(new Font("Serif", Font.ITALIC, 25));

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
        importButton.setPreferredSize(new Dimension(200, 70));
        importButton.setFont(new Font("Serif", Font.ITALIC, 25));

        importButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == importButton) {
                    JFileChooser fileChooser = new JFileChooser();

                    fileChooser.setDialogTitle("Choose a File");
                    int value = fileChooser.showOpenDialog(null);  // 0 if file is oopened 1 if dialogue is cancelled
                    System.out.println(value);

                    File file = fileChooser.getSelectedFile();
                    System.out.println(file);

                    String fileName = file.toString();
                    String foundFile = "";
                    String[] fileNameArr = fileName.split("/");
                    for (int i = 0; i < fileNameArr.length; i++) {
                        System.out.println(fileNameArr[i]);
                        if (fileNameArr[i].contains(".txt")) {
                            foundFile = fileNameArr[i];
                        }
                    }

                    RequestData requestData = new RequestData();
                    requestData.setCommandType("ImportMessages");
                    requestData.setFilename(foundFile);
                    try {
                        send.writeObject(requestData);
                        send.flush();
                        String receivedImport = (String) receive.readObject();
                        System.out.println(receivedImport);
                        textArea.append(receivedImport);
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


        JButton info2Button = new JButton("Msg Info");
        info2Button.setPreferredSize(new Dimension(200, 70));
        info2Button.setFont(new Font("Serif", Font.ITALIC, 25));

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
    public static void showSellerMainDashBoardPage(String customerName) {
        System.out.println("Seller class started!");
        JOptionPane.showMessageDialog(null, "Log In SuccessFul! Welcome to your Dashboard",
                "LinkedOut - Seller MainDashboard", JOptionPane.INFORMATION_MESSAGE);
    }

    public void textAreaTest() {
        JLabel label = new JLabel();
        JFrame frame = new JFrame("Scroll Bars");

        frame.repaint();

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 200);

        JScrollBar horizontal = new JScrollBar(JScrollBar.HORIZONTAL, 0, 100, 0, 500);
        horizontal.addAdjustmentListener(new MyAdjustmentListener(label, frame));
        frame.getContentPane().add(horizontal, BorderLayout.SOUTH);
        frame.getContentPane().add(label, BorderLayout.CENTER);
        frame.setVisible(true);
        /*
        JFrame frame = new JFrame("Scroll Bars");
        frame.setLocation(0, 0);
        JTextArea textArea = new JTextArea(5, 5);

        JScrollPane scrollPane = new JScrollPane(textArea);

        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);

        JPanel newPanel = new JPanel();
        newPanel.setBounds(0, 0, 600, 200);
        newPanel.setLayout(new FlowLayout());
        newPanel.setBackground(new Color(82, 170, 217));

        newPanel.add(textArea);
        newPanel.add(scrollPane);

        frame.add(newPanel);

        frame.getContentPane().add(scrollPane);
        frame.setVisible(true);

         */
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
