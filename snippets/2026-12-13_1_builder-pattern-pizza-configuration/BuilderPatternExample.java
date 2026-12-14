// Title: Builder Pattern - Pizza Configuration

// The Builder pattern constructs complex objects step-by-step with optional parameters.
// Use it when an object has many optional fields or complex initialization logic,
// avoiding constructor parameter bloat and improving code readability.

public class BuilderPatternExample {
    public static void main(String[] args) {
        Pizza margherita = new Pizza.Builder()
            .size("Large")
            .crust("Thin")
            .cheese(true)
            .sauce(true)
            .addTopping("Basil")
            .addTopping("Tomato")
            .build();
        
        System.out.println("Pizza 1: " + margherita);
        
        Pizza supreme = new Pizza.Builder()
            .size("Extra Large")
            .crust("Stuffed")
            .cheese(true)
            .sauce(true)
            .addTopping("Pepperoni")
            .addTopping("Mushroom")
            .addTopping("Onion")
            .addTopping("Sausage")
            .gluten_free(true)
            .build();
        
        System.out.println("\nPizza 2: " + supreme);
        
        Pizza minimal = new Pizza.Builder()
            .size("Small")
            .build();
        
        System.out.println("\nPizza 3: " + minimal);
    }
}

class Pizza {
    private final String size;
    private final String crust;
    private final boolean cheese;
    private final boolean sauce;
    private final java.util.List<String> toppings;
    private final boolean glutenFree;
    
    private Pizza(Builder builder) {
        this.size = builder.size;
        this.crust = builder.crust;
        this.cheese = builder.cheese;
        this.sauce = builder.sauce;
        this.toppings = java.util.List.copyOf(builder.toppings);
        this.glutenFree = builder.glutenFree;
    }
    
    @Override
    public String toString() {
        return String.format("Pizza{size=%s, crust=%s, cheese=%s, sauce=%s, toppings=%s, glutenFree=%s}",
            size, crust, cheese, sauce, toppings, glutenFree);
    }
    
    static class Builder {
        private String size = "Medium";
        private String crust = "Regular";
        private boolean cheese = false;
        private boolean sauce = false;
        private java.util.List<String> toppings = new java.util.ArrayList<>();
        private boolean glutenFree = false;
        
        Builder size(String size) {
            this.size = size;
            return this;
        }
        
        Builder crust(String crust) {
            this.crust = crust;
            return this;
        }
        
        Builder cheese(boolean cheese) {
            this.cheese = cheese;
            return this;
        }
        
        Builder sauce(boolean sauce) {
            this.sauce = sauce;
            return this;
        }
        
        Builder addTopping(String topping) {
            this.toppings.add(topping);
            return this;
        }
        
        Builder gluten_free(boolean glutenFree) {
            this.glutenFree = glutenFree;
            return this;
        }
        
        Pizza build() {
            return new Pizza(this);
        }
    }
}
