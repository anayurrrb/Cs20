package Mastery;

public class Food {

    // Private variables keep food data safe so other classes can't change it directly
    private double price;
    private double fat;
    private double carbs;
    private double fiber;

    // Constructor sets up a Food item with its price, fat, carbs, and fiber
    public Food(double p, double f, double c, double fi) {
        price = p;
        fat = f;
        carbs = c;
        fiber = fi;
    }

    // Returns the price so LunchOrder can add up the order cost
    public double getPrice() {
        return price;
    }

    // Returns the fat grams to show in the nutrition line
    public double getFat() {
        return fat;
    }

    // Returns the carb grams to show in the nutrition line
    public double getCarbs() {
        return carbs;
    }

    // Returns the fiber grams to show in the nutrition line
    public double getFiber() {
        return fiber;
    }
}




