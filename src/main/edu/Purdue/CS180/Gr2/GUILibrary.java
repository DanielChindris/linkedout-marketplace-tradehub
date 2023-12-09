package edu.Purdue.CS180.Gr2;

import edu.Purdue.CS180.Gr2.data.RequestData;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class GUILibrary {
    //Fields

    private RequestData sendData;

    //Constructor

    public GUILibrary() {
        this.sendData = null;
    }

    public static void main(String[] args) {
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
        logInMenu.setLayout(null);
        logInMenu.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        logInMenu.getContentPane().setBackground(new Color(141, 166, 204));

        //All Buttons, textFields, Labels
        JLabel title = new JLabel("LINKED-OUT");
        title.setFont(new Font("Monospaced", Font.BOLD, 70));

        JLabel description = new JLabel("Welcome to the MAIN MENU! Please enter your information: (3-14 characters max)");
        description.setFont(new Font("DialogInput", Font.ITALIC, 16));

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



        /*
        JPanel artPanel = new JPanel();
        artPanel.setBounds(50, 400, 700, 100);
        artPanel.setBackground(new Color(141, 166, 204));

        try {
            BufferedImage myPicture = ImageIO.read(new File("images/BEST_LINKED_OUT_IMAGE_EVER.png"));
            JLabel programArt = new JLabel(new ImageIcon(myPicture));
            artPanel.add(programArt);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

         */


        titlePanel.add(title);
        descriptionUpPanel.add(description);
        userInformationPanel.add(emailLabel);
        userInformationPanel.add(emailText);
        userInformationPanel.add(passwordLabel);
        userInformationPanel.add(passwordText);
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
                    System.out.println("Sign Up");
                    //logInMenu.dispose();
                }
            }
        });

        logInButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == logInButton) {
                    System.out.println("Log In");
                    //logInMenu.dispose();

                    //return a request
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

    public static void showSignUpMenu() {//If 1st option of main menu selected, the user will be prompted to enter signup information
        JFrame logInMenu = new JFrame("LinkedOut - SIGN UP");
        logInMenu.setSize(500, 270);
        logInMenu.setLocation(565, 300);
        logInMenu.setLayout(null);
        logInMenu.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //All Buttons, textFields, Labels
        JLabel intro = new JLabel("Please enter your email and create a password! No spaces or commas allowed!");
        JLabel userLabel = new JLabel("Email:");

        JTextField userText = new JTextField(14);

        JLabel passwordLabel = new JLabel("Password:");

        JTextField passwordText = new JTextField(14);

        JButton signInButton = new JButton("Sign Up");

        JButton returnToMainMenuButton = new JButton("Return to Main Menu");

        //Panels
        JPanel introPanel = new JPanel();
        introPanel.setBounds(0, 0, 500, 50);
        introPanel.setLayout(new FlowLayout());
        //introPanel.setBackground(Color.RED);

        JPanel usernamePanel = new JPanel();
        usernamePanel.setBounds(0, 50, 500, 50);
        usernamePanel.setLayout(new FlowLayout());
        //usernamePanel.setBackground(Color.ORANGE);

        JPanel passwordPanel = new JPanel();
        passwordPanel.setBounds(0, 100, 500, 50);
        passwordPanel.setLayout(new FlowLayout());
        //passwordPanel.setBackground(Color.yellow);


        JPanel logInPanel = new JPanel();
        logInPanel.setBounds(0, 150, 500, 50);
        logInPanel.setLayout(new FlowLayout());
        //logInPanel.setBackground(Color.green);

        JPanel returnPanel = new JPanel();
        returnPanel.setBounds(0, 200, 500, 50);
        returnPanel.setLayout(new FlowLayout());

        introPanel.add(intro);
        usernamePanel.add(userLabel);
        usernamePanel.add(userText);
        passwordPanel.add(passwordLabel);
        passwordPanel.add(passwordText);
        logInPanel.add(signInButton);
        returnPanel.add(returnToMainMenuButton);


        logInMenu.add(introPanel);
        logInMenu.add(usernamePanel);
        logInMenu.add(passwordPanel);
        logInMenu.add(logInPanel);
        logInMenu.add(returnPanel);
        logInMenu.setVisible(true);

        returnToMainMenuButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == returnToMainMenuButton) {
                    System.out.println("Return");
                    logInMenu.dispose();
                }
            }
        });

        signInButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == signInButton) {
                    System.out.println(userText.getText());
                    logInMenu.dispose();

                    //return a request
                }
            }
        });
    }

    public static boolean showLogInMenu() { //If 2nd option of main menu selected, the user will get prompted to enter login information
        boolean result = false;
        JFrame logInMenu = new JFrame("LinkedOut - LOG IN");
        logInMenu.setSize(500, 270);
        logInMenu.setLocation(565, 300);
        logInMenu.setLayout(null);
        logInMenu.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //All Buttons, textFields, Labels
        JLabel intro = new JLabel("Please enter an existing email and password, then hit Log In!");
        JLabel userLabel = new JLabel("email:");

        JTextField userText = new JTextField(14);

        JLabel passwordLabel = new JLabel("password:");

        JTextField passwordText = new JTextField(14);

        JButton logInButton = new JButton("Log In");

        JButton returnToMainMenuButton = new JButton("Return to Main Menu");

        //Panels
        JPanel introPanel = new JPanel();
        introPanel.setBounds(0, 0, 500, 50);
        introPanel.setLayout(new FlowLayout());
        //introPanel.setBackground(Color.RED);

        JPanel usernamePanel = new JPanel();
        usernamePanel.setBounds(0, 50, 500, 50);
        usernamePanel.setLayout(new FlowLayout());
        //usernamePanel.setBackground(Color.ORANGE);

        JPanel passwordPanel = new JPanel();
        passwordPanel.setBounds(0, 100, 500, 50);
        passwordPanel.setLayout(new FlowLayout());
        //passwordPanel.setBackground(Color.yellow);


        JPanel logInPanel = new JPanel();
        logInPanel.setBounds(0, 150, 500, 50);
        logInPanel.setLayout(new FlowLayout());
        //logInPanel.setBackground(Color.green);

        JPanel returnPanel = new JPanel();
        returnPanel.setBounds(0, 200, 500, 50);
        returnPanel.setLayout(new FlowLayout());

        introPanel.add(intro);
        usernamePanel.add(userLabel);
        usernamePanel.add(userText);
        passwordPanel.add(passwordLabel);
        passwordPanel.add(passwordText);
        logInPanel.add(logInButton);
        returnPanel.add(returnToMainMenuButton);


        logInMenu.add(introPanel);
        logInMenu.add(usernamePanel);
        logInMenu.add(passwordPanel);
        logInMenu.add(logInPanel);
        logInMenu.add(returnPanel);
        logInMenu.setVisible(true);

        returnToMainMenuButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == returnToMainMenuButton) {
                    System.out.println("Return");
                    logInMenu.dispose();
                }
            }
        });

        logInButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == logInButton) {
                    System.out.println("Log In");
                    logInMenu.dispose();

                    //return a request
                }
            }
        });


        return result;
    }

    public static void showEmailContainsBadCharacterError() {
        JOptionPane.showMessageDialog(null, "Spaces and/or commas are not " +
                        "permitted for email creation, please try again",
                "LinkedOut - ERROR", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void showPasswordCreationError() {
        JOptionPane.showMessageDialog(null, "Invalid character or length " +
                        "detected in password creation, please try again",
                "LinkedOut - ERROR", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void showEmailNotFoundError() {
        JOptionPane.showMessageDialog(null, "There was no existing " +
                        "Account with that email, please try again",
                "LinkedOut - ERROR", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void showIncorrectPasswordError() {
        JOptionPane.showMessageDialog(null, "Incorrect Password, " +
                        "please try again or return to Main Menu",
                "LinkedOut - ERROR", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void showAccountSignUpSuccess() {
        JOptionPane.showMessageDialog(null, "Account Creation was a Success! " +
                        "Returning to Main Menu...",
                "LinkedOut - SUCCESS", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void showAccountLogInSuccess() {
        JOptionPane.showMessageDialog(null, "Account Log In was a Success! " +
                        "proceeding to Main Dashboard...",
                "LinkedOut - SUCCESS", JOptionPane.INFORMATION_MESSAGE);
    }

    //CUSTOMER VIEW
    public static void showCustomerMainDashBoardPage() {

    }
    public static void showStoresListPage() {

    }

    public static void showSellerSearchPage() {

    }

    public static void showCustomerStatisticsPage() {

    }

    public static void showCustomerSettingsPage() {

    }

    public static void showCustomerLogOutPage() {

    }

    //SELLER VIEW
    public static void showSellerMainDashBoardPage() {

    }

    public static void showCreateNewStorePage() {

    }

    public static void showListOfCustomersPage() {

    }

    public static void showCustomerSearchPage() {

    }

    public static void showSellerStatisticsPage() {

    }

    public static void showSellerSettingsPage() {

    }

    public static void showSellerLogOutPage() {

    }












    /*
    public static void panelTest() {


        // JPanel = a GUI component that functions as a container to hold other components
        ImageIcon icon = new ImageIcon("thumbsup.png");

        JLabel label = new JLabel();
        label.setText("Hi");
        label.setIcon(icon);
        label.setVerticalAlignment(JLabel.TOP);
        label.setHorizontalAlignment(JLabel.LEFT);
        //label.setBounds(100, 100, 75, 75);

        JPanel redPanel = new JPanel();
        redPanel.setBackground(Color.red);
        redPanel.setBounds(0, 0, 250, 250);
        redPanel.setLayout(new BorderLayout());

        JPanel bluePanel = new JPanel();
        bluePanel.setBackground(Color.blue);
        bluePanel.setBounds(250, 0, 250, 250);
        bluePanel.setLayout(new BorderLayout());

        JPanel greenPanel = new JPanel();
        greenPanel.setBackground(Color.green);
        greenPanel.setBounds(0, 250, 500, 250);
        greenPanel.setLayout(new BorderLayout());

        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.setSize(750, 750);
        frame.setVisible(true);
        greenPanel.add(label);
        frame.add(redPanel);
        frame.add(bluePanel);
        frame.add(greenPanel);
    }

     */

    public RequestData getSendData() {
        return sendData;
    }

    public void setSendData(RequestData sendData) {
        this.sendData = sendData;
    }
}
