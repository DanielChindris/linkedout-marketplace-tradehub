package edu.Purdue.CS180.Gr2.data;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * this program stores all the users' messages and calculates the statistics
 * for each seller and customer
 *
 * @author David , Aniruddh, Adya, Daniel
 * @version 11/13/23
 */
public class Customer extends Account implements Serializable {
    public Customer(String email, String pswd) {
        super(email, pswd, "Customer");
    }
}
