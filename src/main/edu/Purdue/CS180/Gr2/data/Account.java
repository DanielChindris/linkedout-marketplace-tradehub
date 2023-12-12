package edu.Purdue.CS180.Gr2.data;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.Serializable;

/**
 * this program stores all the users' messages and calculates the statistics
 * for each seller and customer
 *
 * @author David , Aniruddh, Adya, Daniel
 * @version 11/13/23
 */
public class Account implements Serializable {

    private String email;
    private String password;
    private String type;

    //under the assumption that the format for Accounts.csv follows:
    // email,password,type, store1 store2
    public Account(String email, String password, String type) {
        this.email = email;
        this.password = password;
        this.type = type;
    }

    public void storeAccountDetails() {
        try (PrintWriter pw =
                     new PrintWriter(new FileWriter("data/Accounts.csv", true), true)) {
            pw.write(email + "," + password + "," + type + ",-\n");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // wasn't written in plan but thought it doesn't hurt to have
    public String getType() {
        return type;
    }

    // wasn't written in plan but thought it doesn't hurt to have
    public void setType(String type) {
        this.type = type;
    }
}
