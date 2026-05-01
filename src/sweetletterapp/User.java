package sweetletterapp;

public class User {

    private Avatar avatar;

    private int money;

    // 🎁 Inventory
    private int chocolates;
    private int roses;
    private int lilies;
    private int sunflowers;
    private int daisies;

    private int vanillaCupcakes;
    private int chocolateCupcakes;
    private int strawberryCupcakes;
    
    public User() {
        money = 0;
    }

    // 👤 Avatar
    public void setAvatar(Avatar avatar) {
        this.avatar = avatar;
    }

    public Avatar getAvatar() {
        return avatar;
    }

    // 💰 Money
    public void addMoney(int amount) {
        money += amount;
    }

    public boolean spendMoney(int amount) {

        if (money >= amount) {
            money -= amount;
            return true;
        }

        return false;
    }

    public int getMoney() {
        return money;
    }

    public int getRoses() {
        return roses;
    }

    public int getLilies() {
        return lilies;
    }

    public int getSunflowers() {
        return sunflowers;
    }

    public int getDaisies() {
        return daisies;
    }

    public int getVanillaCupcakes() {
        return vanillaCupcakes;
    }

    public int getChocolateCupcakes() {
        return chocolateCupcakes;
    }

    public int getStrawberryCupcakes() {
        return strawberryCupcakes;
    }

    // 🍫 Chocolates
    public void addChocolate() {
        chocolates++;
    }

    public int getChocolates() {
        return chocolates;
    }


    public void addRoses() {
        roses++;
    }

    public void addLilies() {
        lilies++;
    }

    public void addSunflowers() {
        sunflowers++;
    }

    public void addDaisies() {
        daisies++;
    }

    public void addVanillaCupcake() {
        vanillaCupcakes++;
    }

    public void addChocolateCupcake() {
        chocolateCupcakes++;
    }

    public void addStrawberryCupcake() {
        strawberryCupcakes++;
    }

    // 🍫 Use Chocolate
    public void useChocolate() {

        if (chocolates > 0)
            chocolates--;
    }

    // 🌹 Use Roses
    public void useRoses() {

        if (roses > 0)
            roses--;
    }

    // 🌸 Use Lilies
    public void useLilies() {

        if (lilies > 0)
            lilies--;
    }

    // 🌻 Use Sunflowers
    public void useSunflowers() {

        if (sunflowers > 0)
            sunflowers--;
    }

    // 🌼 Use Daisies
    public void useDaisies() {

        if (daisies > 0)
            daisies--;
    }

    // 🧁 Use Vanilla Cupcake
    public void useVanillaCupcake() {

        if (vanillaCupcakes > 0)
            vanillaCupcakes--;
    }

    // 🍫 Use Chocolate Cupcake
    public void useChocolateCupcake() {

        if (chocolateCupcakes > 0)
            chocolateCupcakes--;
    }

    // 🍓 Use Strawberry Cupcake
    public void useStrawberryCupcake() {

        if (strawberryCupcakes > 0)
            strawberryCupcakes--;
    }
}