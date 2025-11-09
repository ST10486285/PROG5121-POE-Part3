/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prog5121;

import java.util.Scanner;
import javax.swing.JOptionPane;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * The MESSAGE CLASS - Handles message creation, validation, and management.
 * This class contains methods for message validation, hash creation, and message operations.
 * @author Chumisa Haya
 */

public class Message {
    // Message properties
    private String messageID;
    private String messageHash;
    private String recipient;
    private String messageText;
    private String status; // "Sent", "Stored", "Disregarded"
    private static int totalMessages = 0;
    private static int sentMessagesCount = 0;
    
    // Default constructor
    public Message() {
        this.messageID = "";
        this.messageHash = "";
        this.recipient = "";
        this.messageText = "";
        this.status = "";
    }
    
    /**
     * MESSAGE VALIDATION METHOD
     * Checks if message meets the 250 character limit requirement
     */
    public String checkMessageLength(String message) {
        System.out.println("Validating message length...");
        System.out.println("Message length: " + message.length() + " characters");
        
        if (message.length() <= 250) {
            String successMsg = "Message ready to send.";
            System.out.println("Message validation: SUCCESS - " + successMsg);
            return successMsg;
        } else {
            int excessChars = message.length() - 250;
            String errorMsg = "Message exceeds 250 characters by " + excessChars + ", please reduce size.";
            System.out.println("Message validation: FAILED - " + errorMsg);
            return errorMsg;
        }
    }
    
    /**
     * RECIPIENT VALIDATION METHOD
     * Reuses the cell phone validation from Login class
     */
    public String checkRecipientCell(String recipient, Login loginSystem) {
        System.out.println("Validating recipient cell number: " + recipient);
        
        if (loginSystem.checkCellPhoneNumber(recipient)) {
            String successMsg = "Cell phone number successfully captured.";
            System.out.println("Recipient validation: SUCCESS - " + successMsg);
            return successMsg;
        } else {
            String errorMsg = "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
            System.out.println("Recipient validation: FAILED - " + errorMsg);
            return errorMsg;
        }
    }
    
    /**
     * MESSAGE ID GENERATION METHOD
     * Creates a unique 10-digit message ID
     */
    public String generateMessageID() {
        // Generate random 10-digit number
        long randomID = (long) (Math.random() * 9000000000L) + 1000000000L;
        this.messageID = String.valueOf(randomID);
        System.out.println("Generated Message ID: " + this.messageID);
        return this.messageID;
    }
    
    /**
     * MESSAGE HASH CREATION METHOD
     * Creates a hash containing: first 2 digits of message ID + message number + first & last words
     */
    public String createMessageHash(int messageNum) {
        if (this.messageID.isEmpty() || this.messageText.isEmpty()) {
            System.out.println("Cannot create hash - missing message ID or text");
            return "";
        }
        
        // Get first 2 digits of message ID
        String firstTwoDigits = this.messageID.substring(0, 2);
        
        // Get first and last words from message
        String[] words = this.messageText.trim().split("\\s+");
        String firstWord = words.length > 0 ? words[0] : "";
        String lastWord = words.length > 1 ? words[words.length - 1] : firstWord;
        
        // Create hash format: 00:0:FIRSTLAST
        this.messageHash = firstTwoDigits + ":" + messageNum + ":" + firstWord + lastWord;
        this.messageHash = this.messageHash.toUpperCase();
        
        System.out.println("Generated Message Hash: " + this.messageHash);
        return this.messageHash;
    }
    
    /**
     * MESSAGE SENDING METHOD
     * Handles the send/store/disregard options for messages
     */
    public String sendMessage(Scanner scanner) {
        System.out.println("\n📨 MESSAGE OPTIONS:");
        System.out.println("1. Send Message");
        System.out.println("2. Store Message");
        System.out.println("3. Disregard Message");
        System.out.print("Choose an option (1-3): ");
        
        int choice;
        try {
            choice = scanner.nextInt();
            scanner.nextLine(); // Clear buffer
        } catch (Exception e) {
            choice = 0;
            scanner.nextLine(); // Clear buffer
        }
        
        switch (choice) {
            case 1:
                this.status = "Sent";
                sentMessagesCount++;
                totalMessages++;
                System.out.println("Message status: SENT");
                return "Message successfully sent.";
                
            case 2:
                this.status = "Stored";
                totalMessages++;
                System.out.println("Message status: STORED");
                return "Message successfully stored.";
                
            case 3:
                this.status = "Disregarded";
                System.out.println("Message status: DISREGARDED");
                return "Press 0 to delete message.";
                
            default:
                this.status = "Disregarded";
                System.out.println("Invalid choice. Message disregarded.");
                return "Press 0 to delete message.";
        }
    }
    
    /**
     * MESSAGE DISPLAY METHOD
     * Shows full message details using JOptionPane
     */
    public void displayMessageDetails() {
        String details = "📋 MESSAGE DETAILS:\n" +
                       "Message ID: " + this.messageID + "\n" +
                       "Message Hash: " + this.messageHash + "\n" +
                       "Recipient: " + this.recipient + "\n" +
                       "Message: " + this.messageText + "\n" +
                       "Status: " + this.status + "\n" +
                       "Total Messages: " + totalMessages;
        
        JOptionPane.showMessageDialog(null, details, "Message Information", JOptionPane.INFORMATION_MESSAGE);
        System.out.println("\n" + details);
    }
    
    /**
     * COMPLETE MESSAGE CREATION PROCESS
     * Handles the entire message creation flow
     */
    public boolean createMessage(Login loginSystem, int messageNum, Scanner scanner) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("CREATING MESSAGE #" + messageNum);
        System.out.println("=".repeat(50));
        
        // Get recipient number
        System.out.print("Enter recipient's cell number (+27 format): ");
        String recipientInput = scanner.nextLine();
        
        String recipientValidation = checkRecipientCell(recipientInput, loginSystem);
        if (!recipientValidation.contains("successfully")) {
            System.out.println("❌ " + recipientValidation);
            return false;
        }
        this.recipient = recipientInput;
        
        // Get message text
        System.out.print("Enter your message (max 250 chars): ");
        String messageInput = scanner.nextLine();
        
        String messageValidation = checkMessageLength(messageInput);
        if (!messageValidation.contains("ready to send")) {
            System.out.println("❌ " + messageValidation);
            return false;
        }
        this.messageText = messageInput;
        
        // Generate message ID and hash
        generateMessageID();
        createMessageHash(messageNum);
        
        // Handle send/store/disregard - PASS SCANNER
        String sendResult = sendMessage(scanner);
        System.out.println("📩 " + sendResult);
        
        // Display details
        displayMessageDetails();
        
        return true;
    }
    
    /**
     * SIMPLE MESSAGE STORAGE (Without JSON)
     * Stores messages to a simple text file
     */
    public static void storeMessagesToFile(List<Message> messages, String filename) {
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write("=== QUICKCHAT MESSAGES ===\n");
            writer.write("Total Messages: " + messages.size() + "\n");
            writer.write("Generated: " + java.time.LocalDateTime.now() + "\n\n");
            
            for (Message message : messages) {
                writer.write("MessageID: " + message.getMessageID() + "\n");
                writer.write("Hash: " + message.getMessageHash() + "\n");
                writer.write("Recipient: " + message.getRecipient() + "\n");
                writer.write("Message: " + message.getMessageText() + "\n");
                writer.write("Status: " + message.getStatus() + "\n");
                writer.write("Length: " + message.getMessageText().length() + " characters\n");
                writer.write("---\n");
            }
            System.out.println("✅ Messages successfully stored in " + filename);
        } catch (IOException e) {
            System.out.println("❌ Error storing messages: " + e.getMessage());
        }
    }
    
    /**
     * SIMPLE MESSAGE STORAGE FOR SINGLE MESSAGE
     * Alternative method for storing single messages
     */
    public static void storeMessagesToJSON(List<Message> messages, String filename) {
        // This method now uses the simple text storage
        storeMessagesToFile(messages, filename);
    }
    
    /**
     * SIMPLE MESSAGE LOADING (Without JSON)
     * Basic message loading functionality
     */
    public static List<Message> loadMessagesFromJSON(String filename) {
        List<Message> loadedMessages = new ArrayList<>();
        System.out.println("📥 Loading messages from " + filename);
        
        try {
            List<String> lines = Files.readAllLines(Paths.get(filename));
            Message currentMessage = null;
            
            for (String line : lines) {
                if (line.startsWith("MessageID: ")) {
                    currentMessage = new Message();
                    currentMessage.setMessageID(line.substring(11));
                } else if (line.startsWith("Hash: ") && currentMessage != null) {
                    currentMessage.setMessageHash(line.substring(6));
                } else if (line.startsWith("Recipient: ") && currentMessage != null) {
                    currentMessage.setRecipient(line.substring(11));
                } else if (line.startsWith("Message: ") && currentMessage != null) {
                    currentMessage.setMessageText(line.substring(9));
                } else if (line.startsWith("Status: ") && currentMessage != null) {
                    currentMessage.setStatus(line.substring(8));
                    loadedMessages.add(currentMessage);
                    currentMessage = null;
                }
            }
            
            System.out.println("✅ Loaded " + loadedMessages.size() + " messages from " + filename);
            
        } catch (IOException e) {
            System.out.println("❌ Error loading messages: " + e.getMessage());
        }
        
        return loadedMessages;
    }
    
    // Getter methods
    public String getMessageID() { return messageID; }
    public String getMessageHash() { return messageHash; }
    public String getRecipient() { return recipient; }
    public String getMessageText() { return messageText; }
    public String getStatus() { return status; }
    public static int getTotalMessages() { return totalMessages; }
    public static int getSentMessagesCount() { return sentMessagesCount; }
    
    // Setter methods
    public void setMessageID(String messageID) { this.messageID = messageID; }
    public void setMessageHash(String messageHash) { this.messageHash = messageHash; }
    public void setRecipient(String recipient) { this.recipient = recipient; }
    public void setMessageText(String messageText) { this.messageText = messageText; }
    public void setStatus(String status) { this.status = status; }
    
    /**
     * MANUAL TESTING METHOD
     * Tests message functionality with sample data
     */
    public void runMessageTests(Login loginSystem) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("TESTING MESSAGE FUNCTIONALITY");
        System.out.println("=".repeat(60));
        
        // Test 1: Message length validation
        System.out.println("\n--- TEST 1: MESSAGE LENGTH VALIDATION ---");
        System.out.println("Short message: " + checkMessageLength("Hello there!"));
        System.out.println("Long message: " + checkMessageLength("A".repeat(300)));
        
        // Test 2: Recipient validation
        System.out.println("\n--- TEST 2: RECIPIENT VALIDATION ---");
        System.out.println("Valid recipient: " + checkRecipientCell("+27831234567", loginSystem));
        System.out.println("Invalid recipient: " + checkRecipientCell("0831234567", loginSystem));
        
        // Test 3: Message hash generation
        System.out.println("\n--- TEST 3: MESSAGE HASH GENERATION ---");
        this.messageID = "1234567890";
        this.messageText = "Hello world this is a test";
        System.out.println("Generated hash: " + createMessageHash(1));
        
        // Test 4: Assignment test data
        System.out.println("\n--- TEST 4: ASSIGNMENT TEST DATA ---");
        this.messageID = "1000000001";
        this.messageText = "Hi Mike can you join us for dinner tonight";
        String testHash = createMessageHash(1);
        System.out.println("Test hash: " + testHash);
        System.out.println("Expected: 10:1:HIMIKETONIGHT");
        System.out.println("Match: " + "10:1:HIMIKETONIGHT".equals(testHash));
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("MESSAGE TESTS COMPLETED");
        System.out.println("=".repeat(60));
    }
}