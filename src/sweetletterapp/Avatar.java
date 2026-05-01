package sweetletterapp;

public class Avatar {

    private String gender;        // "Male" or "Female"
    private String hairStyle;     // "Short", "Long", etc.
    private String hairColor;     // "Red", "Black", etc.
    private String outfitColor;   // Color string

    public Avatar() {
        gender = "Female";
        hairStyle = "Long";
        hairColor = "Black";
        outfitColor = "Pink";
    }

    // Getters & Setters
    public void setGender(String gender) { this.gender = gender; }
    public void setHairStyle(String hairStyle) { this.hairStyle = hairStyle; }
    public void setHairColor(String hairColor) { this.hairColor = hairColor; }
    public void setOutfitColor(String outfitColor) { this.outfitColor = outfitColor; }

    public String getGender() { return gender; }
    public String getHairStyle() { return hairStyle; }
    public String getHairColor() { return hairColor; }
    public String getOutfitColor() { return outfitColor; }
}