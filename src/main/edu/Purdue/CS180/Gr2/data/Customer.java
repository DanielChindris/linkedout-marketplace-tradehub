package edu.Purdue.CS180.Gr2.data;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * This program creates a customer with the stores they have message and the number of messages they have sent to
 * each store as well as the number of occurences of each word they have sent
 * @author David panek
 * @version 11/13/23
 */
public class Customer extends Account implements Serializable {
    public Customer(String email, String pswd) {
        super(email, pswd, "Customer");
    }
}
