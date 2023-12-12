# GUI Testing Guide #

------------------------
## Customer ##

### Login ###

1. Run `Client.java`.
2. You should see a login screen. ![Login Screen](resources/empty_login_screen.png)
3. Enter a username and password. ![Login Screen](resources/customer_filled_login_screen.png)
4. Click the "Login" button.
5. You should see a new window with the title "LinkedOut - brad@purdue.edu Dashboard" along with a pop-up saying "Log in Successful! Welcome to your Customer Dashboard". ![Dashboard](resources/customer_initial_dashboard_screen.png)

### Sign up ###

1. Run `Client.java`.
2. You should see a login screen. ![Sign in Screen](resources/empty_login_screen.png)
3. Enter a username and password. ![Sign in Screen](resources/customer_filled_login_screen.png)
4. Click the "Sign up" button.
5. You should see pop-up saying "Account Sign Up Successful! Please enter your sign in information again to access the marketplace!". ![Sign up success](resources/signup_screen_success.png)
6. Click "OK".
7. Now you should be able to log in using your credentials.

### Dashboard ###
1. Log in as a customer.
2. You should see the dashboard. ![Dashboard](resources/customer_dashboard_screen.png)
3. Click on "F&S INFO" button. ![F&S INFO](resources/customer_fns_info_screen.png)
4. Click on "View Stores" button. ![View Stores](resources/customer_view_stores_screen.png)
5. Click on any of the available stores to message. ![Message](resources/customer_selected_store_screen.png)
6. The text area will now display any past messages between you and the store you selected.
7. Type a message in the text area and click "Send Message". ![Send Message](resources/customer_send_message_store_screen.png)
8. If you want to message a seller directly, click on "Search Seller". ![Search Seller](resources/customer_search_seller_screen.png)
9. Type in the seller's email and click "OK". ![Search](resources/customer_seller_screen.png)
10. Type a message just like you would for a seller.
11. Click "View Stats" to see your stats. ![Stats](resources/customer_stats_screen.png)
12. Click "View Settings" to see your settings. ![Settings](resources/customer_settings_screen.png)
13. Click "Change Email" to change your email. ![Change Email](resources/customer_change_email_screen.png)
14. Click "Change Password" to change your password. ![Change Password](resources/customer_change_password_screen.png)
15. Click "Delete Account" to delete your account. ![Delete Account](resources/customer_delete_account_screen.png)
16. Click "Logout" to logout and go back to the login screen. ![Logout](resources/customer_logout_screen.png)

### Messaging ###
1. Log in as a customer.
2. Find a seller to message.
3. Send a message to the seller.
4. Click on "Edit" button. Enter the message you want to edit and click "OK" and then enter a new message and click "OK".
5. Click on "Delete" button. Enter the message you want to delete and click "OK".
6. Click on "Import" button to import .csv file of all your messages.
7. Click on "Export" button to export all your messages to a .csv file.
8. Click on "Msg Info" to see the message info.
9. Click on "Refresh" to refresh the messages and view new messages.