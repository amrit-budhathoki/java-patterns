// Title: Template Method Pattern - Recipe Cooking

// The Template Method pattern defines the skeleton of an algorithm in a base class,
// letting subclasses override specific steps. Use this when multiple classes share
// similar algorithm structures but differ in implementation details.

public class TemplateMethodRecipe {
    public static void main(String[] args) {
        Recipe pancakes = new PancakeRecipe();
        Recipe omelet = new OmeletRecipe();
        
        System.out.println("=== Making Pancakes ===");
        pancakes.cook();
        
        System.out.println("\n=== Making Omelet ===");
        omelet.cook();
    }
}

abstract class Recipe {
    // Template method - defines the algorithm structure
    public final void cook() {
        gatherIngredients();
        prepareIngredients();
        cookFood();
        plate();
        cleanup();
    }
    
    protected void gatherIngredients() {
        System.out.println("Gathering ingredients...");
    }
    
    protected abstract void prepareIngredients();
    
    protected abstract void cookFood();
    
    protected void plate() {
        System.out.println("Plating the dish...");
    }
    
    protected void cleanup() {
        System.out.println("Cleaning up...");
    }
}

class PancakeRecipe extends Recipe {
    @Override
    protected void prepareIngredients() {
        System.out.println("  - Mixing flour, eggs, milk, and baking powder");
    }
    
    @Override
    protected void cookFood() {
        System.out.println("  - Pouring batter onto griddle");
        System.out.println("  - Cooking until golden brown");
        System.out.println("  - Flipping and cooking other side");
    }
}

class OmeletRecipe extends Recipe {
    @Override
    protected void prepareIngredients() {
        System.out.println("  - Beating eggs with salt and pepper");
        System.out.println("  - Chopping vegetables and cheese");
    }
    
    @Override
    protected void cookFood() {
        System.out.println("  - Heating butter in pan");
        System.out.println("  - Pouring eggs into hot pan");
        System.out.println("  - Adding fillings and folding");
    }
}
