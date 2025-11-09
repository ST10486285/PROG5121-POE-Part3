/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package prog5121;

import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * @author Chumisa Haya
 * PROG5121 POE - Part 3 Chat Application
 * Enhanced version of my Part 2 assignment.
 * 
 * AI Attribution:
 * - OpenAI. (2023). ChatGPT [Large language model]. Used for JSON storage implementation
 *   and regular expression patterns for phone number validation.
 */

public class ChatApp {
    private static final Login loginSystem = new Login();
    private static final List<Message> allMessages = new ArrayList<>();
    private static int totalMessagesSent = 0;

    public static void main(String[] args) {
        showWelcomeMessage();
        runApplication();
    }

    /**
     * Shows welcome message and main application flow
     */
    private static void showWelcomeMessage() {
        JOptionPane.showMessageDialog(null, 
            "  ⋆｡‧˚ʚWelcome To WeChat!ɞ˚‧｡⋆ \n" +
            " PROG5121 POE - Part 3 - Chat Application \n" +
            "                \n" +
            "     𝚂𝚎𝚌𝚞𝚛𝚎 • 𝙵𝚊𝚜𝚝 • 𝚁𝚎𝚕𝚒𝚊𝚋𝚕𝚎        \n" +
            "                \n" +        
            " 🔐 𝙲𝚛𝚎𝚊𝚝𝚎 𝚢𝚘𝚞𝚛 𝚜𝚎𝚌𝚞𝚛𝚎 𝚊𝚌𝚌𝚘𝚞𝚗𝚝 \n" +
            " 📱 𝙲𝚘𝚗𝚗𝚎𝚌𝚝 𝚠𝚒𝚝𝚑 𝚏𝚛𝚒𝚎𝚗𝚍𝚜 & 𝚌𝚘𝚕𝚕𝚎𝚊𝚐𝚞𝚎𝚜 \n" +
            " ✉️ 𝚂𝚎𝚗𝚍 𝚖𝚎𝚜𝚜𝚊𝚐𝚎𝚜 𝚠𝚒𝚝𝚑 𝚌𝚘𝚗𝚏𝚒𝚍𝚎𝚗𝚌𝚎 \n" +
            " 📈 𝚃𝚛𝚊𝚌𝚔 𝚢𝚘𝚞𝚛 𝚖𝚎𝚜𝚜𝚊𝚐𝚎 𝚑𝚒𝚜𝚝𝚘𝚛𝚢 \n" +
            "                \n" +        
            " Let's get this chatroom started! \n" +
            " 𝚁𝚎𝚐𝚒𝚜𝚝𝚎𝚛 𝚗𝚘𝚠 𝚊𝚗𝚍 𝚜𝚎𝚗𝚍 𝚢𝚘𝚞𝚛 𝚏𝚒𝚛𝚜𝚝 𝚖𝚎𝚜𝚜𝚊𝚐𝚎!", 
            "QuickChat", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Main application workflow
     */
    private static void runApplication() {
        boolean running = true;
        
        while (running) {
            String[] options = {
                "Register User", 
                "Login", 
                "Send Messages", 
                "Show Messages", 
                "Run Unit Tests", 
                "Exit"
            };
            
            int choice = JOptionPane.showOptionDialog(null,
                "Welcome to QuickChat!\nPlease choose an option:",
                "Main Menu",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null, options, options[0]);

            switch (choice) {
                case 0:
                    registerUser();
                    break;
                case 1:
                    loginUser();
                    break;
                case 2:
                    if (isLoggedIn()) {
                        sendMessages();
                    } else {
                        JOptionPane.showMessageDialog(null, 
                            "Please login first!", 
                            "Login Required", JOptionPane.WARNING_MESSAGE);
                    }
                    break;
                case 3:
                    if (isLoggedIn()) {
                        showRecentMessages();
                    } else {
                        JOptionPane.showMessageDialog(null, 
                            "Please login first!", 
                            "Login Required", JOptionPane.WARNING_MESSAGE);
                    }
                    break;
                case 4:
                    runComprehensiveUnitTests();
                    break;
                case 5:
                case JOptionPane.CLOSED_OPTION:
                    running = false;
                    JOptionPane.showMessageDialog(null, 
                        "Thank you for using QuickChat! Goodbye! 👋", 
                        "Exit", JOptionPane.INFORMATION_MESSAGE);
                    break;
                default:
                    break;
            }
        }
    }

    /**
     * User registration with validation
     */
    private static void registerUser() {
        // Get user details using JOptionPane
        String firstName = JOptionPane.showInputDialog("Enter your first name:");
        if (firstName == null) return; // User cancelled
        
        String lastName = JOptionPane.showInputDialog("Enter your last name:");
        if (lastName == null) return;
        
        String username = JOptionPane.showInputDialog(
            "Enter username:\n(Must contain '_' and be ≤5 characters)");
        if (username == null) return;
        
        String password = JOptionPane.showInputDialog(
            "Enter password:\n(Min 8 chars, capital letter, number, special character)");
        if (password == null) return;
        
        String cellPhone = JOptionPane.showInputDialog(
            "Enter South African cell number:\n(Format: +27831234567)");
        if (cellPhone == null) return;

        // Register user
        String result = loginSystem.registerUser(username, password, cellPhone, firstName, lastName);
        JOptionPane.showMessageDialog(null, result, "Registration Result", 
            result.contains("successfully") ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.ERROR_MESSAGE);
    }

    /**
     * User login with validation
     */
    private static void loginUser() {
        String username = JOptionPane.showInputDialog("Enter username:");
        if (username == null) return;
        
        String password = JOptionPane.showInputDialog("Enter password:");
        if (password == null) return;

        boolean loginSuccess = loginSystem.loginUser(username, password);
        String message = loginSystem.returnLoginStatus(loginSuccess);
        
        JOptionPane.showMessageDialog(null, message, "Login Result",
            loginSuccess ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.ERROR_MESSAGE);
    }

    /**
     * Check if user is logged in
     */
    private static boolean isLoggedIn() {
        return loginSystem.isUserLoggedIn();
    }

    /**
     * Send messages with full workflow
     */
    private static void sendMessages() {
        try {
            String numMessagesStr = JOptionPane.showInputDialog(
                "How many messages do you want to send?");
            if (numMessagesStr == null) return;
            
            int numMessages = Integer.parseInt(numMessagesStr);
            int successfulMessages = 0;
            
            // Use a single scanner for all message input
            Scanner scanner = new Scanner(System.in);
            
            for (int i = 0; i < numMessages; i++) {
                if (sendSingleMessage(i + 1, scanner)) {
                    successfulMessages++;
                }
            }
            
            scanner.close();
            
            // Show summary
            JOptionPane.showMessageDialog(null,
                "Messaging completed!\n\n" +
                "Attempted: " + numMessages + " messages\n" +
                "Successful: " + successfulMessages + " messages\n" +
                "Total sent in session: " + totalMessagesSent + "\n" +
                "All messages stored in JSON format.",
                "Messaging Summary", JOptionPane.INFORMATION_MESSAGE);
                
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, 
                "Please enter a valid number!", 
                "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Send a single message with full validation
     */
    private static boolean sendSingleMessage(int messageNumber, Scanner scanner) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("CREATING MESSAGE #" + messageNumber);
        System.out.println("=".repeat(50));
        
        // Get recipient
        System.out.print("Enter recipient number (+27 format): ");
        String recipient = scanner.nextLine();
        
        // Validate recipient format
        if (!loginSystem.checkCellPhoneNumber(recipient)) {
            System.out.println("❌ Invalid cell number format");
            JOptionPane.showMessageDialog(null,
                "Cell phone number is incorrectly formatted or does not contain international code.\n" +
                "Please use format: +27831234567",
                "Invalid Number", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        // Get message text
        System.out.print("Enter message (max 250 chars): ");
        String messageText = scanner.nextLine();
        
        // Validate message length
        if (messageText.length() > 250) {
            int excess = messageText.length() - 250;
            System.out.println("❌ Message too long: " + messageText.length() + "/250 chars");
            JOptionPane.showMessageDialog(null,
                "Message exceeds 250 characters by " + excess + ", please reduce size.",
                "Message Too Long", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        // Create message object
        Message message = new Message();
        message.setRecipient(recipient);
        message.setMessageText(messageText);
        message.generateMessageID();
        message.createMessageHash(messageNumber);

        // Show message options via console
        System.out.println("\n📨 MESSAGE OPTIONS:");
        System.out.println("1. Send Message");
        System.out.println("2. Store Message");
        System.out.println("3. Disregard Message");
        System.out.print("Choose option (1-3): ");
        
        int choice;
        try {
            choice = scanner.nextInt();
            scanner.nextLine(); // Clear buffer
        } catch (Exception e) {
            choice = 3;
            scanner.nextLine(); // Clear buffer
        }
        
        String statusMessage = "";
        switch (choice) {
            case 1:
                message.setStatus("Sent");
                totalMessagesSent++;
                statusMessage = "Message successfully sent!";
                System.out.println("✅ Message sent!");
                break;
            case 2:
                message.setStatus("Stored");
                statusMessage = "Message successfully stored!";
                System.out.println("✅ Message stored!");
                break;
            case 3:
                message.setStatus("Disregarded");
                statusMessage = "Message disregarded.";
                System.out.println("❌ Message disregarded");
                return false;
            default:
                message.setStatus("Disregarded");
                statusMessage = "Invalid choice. Message disregarded.";
                System.out.println("❌ Invalid choice");
                return false;
        }
        
        // Add to collection and store
        allMessages.add(message);
        Message.storeMessagesToJSON(allMessages, "messages.json");
        
        // Show confirmation via GUI
        JOptionPane.showMessageDialog(null,
            statusMessage + "\n\n" +
            "Message Details:\n" +
            "Hash: " + message.getMessageHash() + "\n" +
            "To: " + message.getRecipient() + "\n" +
            "Status: " + message.getStatus() + "\n" +
            "Length: " + message.getMessageText().length() + "/250 characters",
            "Message Processed", JOptionPane.INFORMATION_MESSAGE);
        
        return true;
    }

    /**
     * Show recently sent messages
     */
    private static void showRecentMessages() {
        if (allMessages.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                "No messages sent yet.\nPlease use the 'Send Messages' option first.",
                "No Messages", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        StringBuilder messageList = new StringBuilder();
        messageList.append("Recent Messages:\n\n");
        
        int count = 0;
        for (int i = allMessages.size() - 1; i >= 0 && count < 5; i--, count++) {
            Message msg = allMessages.get(i);
            String preview = msg.getMessageText().length() > 30 ? 
                msg.getMessageText().substring(0, 30) + "..." : msg.getMessageText();
            messageList.append("• To: ").append(msg.getRecipient())
                      .append(" - ").append(preview)
                      .append(" (").append(msg.getStatus()).append(")\n");
        }

        messageList.append("\nTotal messages: ").append(allMessages.size());
        messageList.append("\nSent messages: ").append(totalMessagesSent);

        JOptionPane.showMessageDialog(null, messageList.toString(),
            "Recent Messages", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Run comprehensive unit tests as per assignment requirements
     */
    private static void runComprehensiveUnitTests() {
        StringBuilder testResults = new StringBuilder();
        testResults.append("🧪 UNIT TEST EXECUTION\n");
        testResults.append("=".repeat(50)).append("\n\n");

        // Run Login tests
        testResults.append("LOGIN TESTS:\n");
        LoginTest loginTest = new LoginTest();
        loginTest.runAllLoginTests();
        testResults.append("✅ Login validation tests completed\n\n");

        // Run Message tests  
        testResults.append("MESSAGE TESTS:\n");
        MessageTest messageTest = new MessageTest();
        messageTest.runAllMessageTests();
        testResults.append("✅ Message functionality tests completed\n\n");

        testResults.append("=".repeat(50)).append("\n");
        testResults.append("ALL TESTS EXECUTED SUCCESSFULLY!\n\n");
        testResults.append("The following tests were run:\n");
        testResults.append("• Username validation (kyl_1, kyle!!!!!!!)\n");
        testResults.append("• Password complexity (Ch&&sec@ke99!, password)\n");
        testResults.append("• Cell phone validation (+27838968976, 08966553)\n");
        testResults.append("• Message length validation\n");
        testResults.append("• Recipient validation\n");
        testResults.append("• Message hash generation\n");
        testResults.append("• Message ID generation\n\n");
        testResults.append("Check console for detailed test results.");

        JOptionPane.showMessageDialog(null, testResults.toString(),
            "Unit Test Execution Complete", JOptionPane.INFORMATION_MESSAGE);
    }
}