package sweetletterapp;

public class Letter {
    private String message;
    private String occasion;
    private String receiver;
    private String flowerType; // NEW FEATURE

    public Letter(String message, String occasion, String receiver, String flowerType) {
        this.message = message;
        this.occasion = occasion;
        this.receiver = receiver;
        this.flowerType = flowerType;
    }

    public void saveLetter() {
        System.out.println("Letter saved!");
    }

    public void printLetter() {
        System.out.println("To: " + receiver);
        System.out.println("Occasion: " + occasion);
        System.out.println(message);
        System.out.println("Flowers sent: " + flowerType);
    }
}