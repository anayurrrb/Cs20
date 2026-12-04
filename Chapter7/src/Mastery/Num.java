package Mastery;

public class Num {
    // Private variable keeps the number safe so outside code can't change it directly
    private int number;

    // Constructor saves the user's integer when a Num object is created
    public Num(int n) {
        number = n;
    }

    // Returns the full number so the user can view it without changing it
    public int getWholeNumber() {
        return number;
    }

    // Uses modulo 10 to get the remainder, which is the ones digit
    public int getOnesDigit() {
        return number % 10;
    }

    // Divides by 10 first to shift digits right,then uses % 10 to get the tens digit
    public int getTensDigit() {
        return (number / 10) % 10;
    }

    // Divides by 100first to shift digits right twice, then uses % 10 to get the hundreds digit
    public int getHundredsDigit() {
        return (number / 100) % 10;
    }
}


