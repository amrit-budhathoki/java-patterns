// Title: Grouping and Summarizing Sales by Region with Streams

// Demonstrates using Collectors.groupingBy() and downstream collectors to organize
// and summarize data. Useful for analytics, reporting, and data aggregation tasks
// where you need to group records by a key and compute statistics per group.

import java.util.*;
import java.util.stream.Collectors;

record Sale(String region, String product, double amount) {}

public class GroupingAndSummarizingExample {
    public static void main(String[] args) {
        List<Sale> sales = List.of(
            new Sale("North", "Laptop", 1200),
            new Sale("South", "Mouse", 45),
            new Sale("North", "Keyboard", 95),
            new Sale("East", "Monitor", 350),
            new Sale("South", "Keyboard", 95),
            new Sale("North", "Mouse", 45),
            new Sale("East", "Laptop", 1200),
            new Sale("West", "Monitor", 350)
        );

        // Group by region and count sales
        Map<String, Long> salesCountByRegion = sales.stream()
            .collect(Collectors.groupingBy(
                Sale::region,
                Collectors.counting()
            ));
        System.out.println("Sales count by region:");
        salesCountByRegion.forEach((region, count) -> 
            System.out.println("  " + region + ": " + count)
        );

        // Group by region and sum amounts
        Map<String, Double> totalSalesByRegion = sales.stream()
            .collect(Collectors.groupingBy(
                Sale::region,
                Collectors.summingDouble(Sale::amount)
            ));
        System.out.println("\nTotal sales by region:");
        totalSalesByRegion.forEach((region, total) -> 
            System.out.println("  " + region + ": $" + total)
        );

        // Group by region with multiple summaries
        Map<String, Map<String, Object>> regionStats = sales.stream()
            .collect(Collectors.groupingBy(
                Sale::region,
                Collectors.teeing(
                    Collectors.summingDouble(Sale::amount),
                    Collectors.averagingDouble(Sale::amount),
                    (sum, avg) -> Map.of(
                        "total", sum,
                        "average", String.format("%.2f", avg)
                    )
                )
            ));
        System.out.println("\nRegion statistics:");
        regionStats.forEach((region, stats) -> 
            System.out.println("  " + region + ": " + stats)
        );

        // Group by product and find max price per product
        Map<String, Double> maxPriceByProduct = sales.stream()
            .collect(Collectors.groupingBy(
                Sale::product,
                Collectors.collectingAndThen(
                    Collectors.maxBy(Comparator.comparingDouble(Sale::amount)),
                    opt -> opt.map(Sale::amount).orElse(0.0)
                )
            ));
        System.out.println("\nMax price by product:");
        maxPriceByProduct.forEach((product, price) -> 
            System.out.println("  " + product + ": $" + price)
        );
    }
}
