package quickchatapp;
import java.util.Random;

public class Message {
    private String messageID;
    private int numMessagesSent;
    private String recipient;
    private String messageText;
    private String messageHash;
    
    public Message(int currentCount,String recipient, String messageText){
        this.numMessagesSent = currentCount;
        this.recipient = recipient;
        this.messageText = messageText;
        this.messageID = generateRandomID();
        this.messageHash = createMessageHash();
    }
        public String generateRandomID(){
        Random rand = new Random ();
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i<10; i++){
            sb.append(rand.nextInt(10));
        }
        return sb.toString();
    }
    
    public boolean checkMessageID(){
        return this.messageID != null & this.messageID.length()<=10;
    }
    
    public String checkRecipientCell(){
        if (this.recipient!= null & this.recipient.replace("+","").length()==10){
            return"Cell phone number successfully captured.";
        }
        else{
            return "Cell phonenumber is incorrectly formatted or does not contain an international code. please correct the number and try again.";       
        }
    }   
       
    public String checkMessageLength(){
        if (this.messageText.length()<=250){
            return "Message ready to send.";
        }
        else{
            int overage = this.messageText.length() - 250;
            return "Message exceeds 250 characters by" + overage +"; please reduce the size.";
        }
    
    }
    public String createMessageHash() {
        String firstTwoDigits = this.messageText.trim(); // Add index manipulation if needed
        String cleanText = this.messageText.trim();
        String[] words = cleanText.split("\\s+");
        String firstWord = words[0];
        String lastWord = words[words.length - 1];

        firstWord = firstWord.replaceAll("welcome", "");
        lastWord = lastWord.replaceAll("welcome", "");

        String rawHash = firstTwoDigits + ":" + this.numMessagesSent + ":" + firstWord + lastWord;
        return rawHash.toUpperCase();
    } // This closes createMessageHash

    public String SentMessage(int actionChoice) {
        switch (actionChoice) {
            case 1:
                return "Message successfully sent";
            case 2:
                return "Press 0 to delete the message";
            case 3:
                return "Message successfully stored";
            default:
                return "Unknown selection status";
        }
    }

    public void storeMessageInJSON() {
        // Keep this empty or implement later
    }

    public String getMessageID() {
        return messageID;
    }

    public String getMessageHash() {
        return messageHash;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessageText() {
        return messageText;
    }
} 

    
        
        
 

