package edu.Purdue.CS180.Gr2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GUILibrary {
    public static void main(String[] args) {
        showMainMenu();


    }

    public static void showWelcomeMessage() { //Very first GUI that introduces the user to the program
        JOptionPane.showMessageDialog(null, "Welcome to LinkedOut, " +
                        "the ONLY messaging software that connects " +
                        "REAL customers with REAL sellers!",
                "LinkedOut - WELCOME", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void showMainMenu() { //introduces the user to the main menu where they can decide between 3 options
        JFrame logInMenu = new JFrame("LinkedOut - MAIN MENU");
        logInMenu.setSize(500, 270);
        logInMenu.setLocation(565, 300);
        logInMenu.setLayout(null);
        logInMenu.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //All Buttons, textFields, Labels
        JLabel intro = new JLabel("Welcome to the MAIN MENU! Please select one of the following options:");

        JButton signUpButton = new JButton("Sign up");

        JButton logInButton = new JButton("Log In");

        JButton quitButton = new JButton("Quit");

        //Panels
        JPanel introPanel = new JPanel();
        introPanel.setBounds(0, 0, 500, 50);
        introPanel.setLayout(new FlowLayout());
        //introPanel.setBackground(Color.RED);

        JPanel signUpPanel = new JPanel();
        signUpPanel.setBounds(0, 50, 500, 50);
        signUpPanel.setLayout(new FlowLayout());
        //usernamePanel.setBackground(Color.ORANGE);

        JPanel logInPanel = new JPanel();
        logInPanel.setBounds(0, 100, 500, 50);
        logInPanel.setLayout(new FlowLayout());
        //passwordPanel.setBackground(Color.yellow);


        JPanel quitPanel = new JPanel();
        quitPanel.setBounds(0, 150, 500, 50);
        quitPanel.setLayout(new FlowLayout());
        //logInPanel.setBackground(Color.green);

        introPanel.add(intro);
        signUpPanel.add(signUpButton);
        logInPanel.add(logInButton);
        quitPanel.add(quitButton);


        logInMenu.add(introPanel);
        logInMenu.add(signUpPanel);
        logInMenu.add(logInPanel);
        logInMenu.add(quitPanel);
        logInMenu.setVisible(true);

        signUpButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == signUpButton) {
                    System.out.println("Sign Up");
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

        quitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == quitButton) {
                    System.out.println("Quit");
                    logInMenu.dispose();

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
}
