package sweetletterapp;

import java.util.Random;

public class MiniGame {

    private int target;

    public MiniGame() {
        target = new Random().nextInt(10) + 1;
    }

    public boolean play(int guess) {
        return guess == target;
    }

    public int getReward() {
        return 10;
    }
}