package quickchatapp;

import javax.swing.JOptionPane;

public class QuickChatApp {

    public static void main(String[] args) {
        // 1. Handle Login System Authentication
        LoginSystem loginSystem = new LoginSystem();
        
        boolean loginSuccess = loginSystem.runLoginProcess();
        
        if (!loginSuccess) {
            JOptionPane.showMessageDialog(null, "Login failed. Exiting application.");
            System.exit(0);
        }
        
        JOptionPane.showMessageDialog(null, "Welcome to QuickChat.");
        
        // 2. Validate Number of Messages Inputs
        int numMessagesToEnter = 0;
        while (numMessagesToEnter <= 0) {
            try {
                String input = JOptionPane.showInputDialog("How many messages do you wish to enter?");
                if (input == null) {
                    System.exit(0);
                }
                numMessagesToEnter = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Please enter a valid integer.");
            }
        }
        
        // 3. Initialize Message Manager
        MessageManager manager = new MessageManager(numMessagesToEnter);
        boolean running = true;
        
        // 4. Main Application Menu Loop
        while (running) {
            String menu = "Choose one of the following features:\n"
                        + "1) Send Messages\n"
                        + "2) Show recently sent messages (Coming Soon)\n"
                        + "3) Quit";
            
            String choice = JOptionPane.showInputDialog(menu);
            
            if (choice == null || choice.equals("3")) {
                running = false;
                break;
            }
            
            switch (choice) {
                case "1":
                    manager.processMessageCollection();
                    break;
                case "2":
                    JOptionPane.showMessageDialog(null, "Coming Soon.");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Invalid option. Please try again.");
            }
        }
     
        JOptionPane.showMessageDialog(null, "Total messages processed: " + manager.getTotalMessage());
    }
}