package com.naro;

import java.util.Random;

/**
 * NARO Rainfall Analysis Program
 * Analyzes 30-day rainfall data for maize demonstration farm in Namulonge
 * 
 *  Complete Java program for rainfall analysis
 */
public class NARORainfallAnalysis {
    
    public static void main(String[] args) {
        // Create Random object for generating readings
        Random random = new Random();
        int days = 30;
        double[] rainfall = new double[days];
        
        System.out.println("╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║     NARO NAMULONGE FARM - RAINFALL ANALYSIS              ║");
        System.out.println("║     Maize Demonstration Farm - 30-Day Report             ║");
        System.out.println("╚═══════════════════════════════════════════════════════════╝");
        System.out.println();
        
        // (i) Generate 30 random daily rainfall readings between 0 and 60 mm
        System.out.println("📊 DAILY RAINFALL READINGS (mm):");
        System.out.println("┌──────┬──────────┬──────┬──────────┬──────┬──────────┐");
        System.out.println("│ Day  │ Rainfall │ Day  │ Rainfall │ Day  │ Rainfall │");
        System.out.println("├──────┼──────────┼──────┼──────────┼──────┼──────────┤");
        
        for (int day = 0; day < days; day++) {
            // Generate random rainfall between 0 and 60 mm
            rainfall[day] = 0 + (60 - 0) * random.nextDouble();
            // Round to 2 decimal places
            rainfall[day] = Math.round(rainfall[day] * 100.0) / 100.0;
        }
        
        // Display in table format (3 columns)
        for (int i = 0; i < days; i += 3) {
            System.out.printf("│ %4d │ %8.2f │", (i + 1), rainfall[i]);
            if (i + 1 < days) {
                System.out.printf(" %4d │ %8.2f │", (i + 2), rainfall[i + 1]);
            } else {
                System.out.printf("      │          │");
            }
            if (i + 2 < days) {
                System.out.printf(" %4d │ %8.2f │", (i + 3), rainfall[i + 2]);
            } else {
                System.out.printf("      │          │");
            }
            System.out.println();
        }
        System.out.println("└──────┴──────────┴──────┴──────────┴──────┴──────────┘");
        System.out.println();
        
        // (ii) Compute total and average monthly rainfall
        double totalRainfall = 0;
        for (int day = 0; day < days; day++) {
            totalRainfall += rainfall[day];
        }
        double averageRainfall = totalRainfall / days;
        
        System.out.println("📈 SUMMARY STATISTICS:");
        System.out.println("┌─────────────────────────────────────────────────────────┐");
        System.out.printf("│ Total Monthly Rainfall: %31.2f mm │\n", totalRainfall);
        System.out.printf("│ Average Daily Rainfall:  %30.2f mm │\n", averageRainfall);
        System.out.println("└─────────────────────────────────────────────────────────┘");
        System.out.println();
        
        // (iii) Count and report number of "wet days" (rainfall > 30 mm)
        int wetDays = 0;
        int dryDays = 0;
        int moderateDays = 0;
        
        for (int day = 0; day < days; day++) {
            if (rainfall[day] > 30.0) {
                wetDays++;
            } else if (rainfall[day] < 5.0) {
                dryDays++;
            } else {
                moderateDays++;
            }
        }
        
        System.out.println("🌧️ RAINFALL CATEGORIES:");
        System.out.println("┌─────────────────────────────────────────────────────────┐");
        System.out.printf("│ Wet Days (>30 mm):    %27d days │\n", wetDays);
        System.out.printf("│ Moderate Days (5-30mm): %21d days │\n", moderateDays);
        System.out.printf("│ Dry Days (<5 mm):      %26d days │\n", dryDays);
        System.out.println("└─────────────────────────────────────────────────────────┘");
        System.out.println();
        
        // (iv) Classify the month using if-else-if structure
        System.out.println("🏷️ MONTH CLASSIFICATION:");
        System.out.println("┌─────────────────────────────────────────────────────────┐");
        
        String classification;
        String recommendation;
        String emoji;
        
        if (totalRainfall <= 300) {
            classification = "DRY";
            emoji = "☀️";
            recommendation = "⚠️ DROUGHT CONDITIONS - Implement irrigation";
            System.out.printf("│ Classification: %-15s %s                          │\n", 
                            classification, emoji);
            System.out.println("├─────────────────────────────────────────────────────────┤");
            System.out.printf("│ %-55s │\n", recommendation);
            System.out.printf("│ %-55s │\n", "- Reduce planting density");
            System.out.printf("│ %-55s │\n", "- Apply mulch to retain moisture");
            System.out.printf("│ %-55s │\n", "- Consider drought-resistant varieties");
            
        } else if (totalRainfall > 300 && totalRainfall < 600) {
            classification = "NORMAL";
            emoji = "🌤️";
            recommendation = "✅ FAVORABLE - Normal conditions";
            System.out.printf("│ Classification: %-15s %s                          │\n", 
                            classification, emoji);
            System.out.println("├─────────────────────────────────────────────────────────┤");
            System.out.printf("│ %-55s │\n", recommendation);
            System.out.printf("│ %-55s │\n", "- Proceed with standard farming");
            System.out.printf("│ %-55s │\n", "- Apply fertilizers as scheduled");
            System.out.printf("│ %-55s │\n", "- Monitor soil moisture regularly");
            
        } else { // totalRainfall >= 600
            classification = "FLOOD-RISK";
            emoji = "🌊";
            recommendation = "⚠️ FLOOD RISK - Take preventive measures";
            System.out.printf("│ Classification: %-15s %s                          │\n", 
                            classification, emoji);
            System.out.println("├─────────────────────────────────────────────────────────┤");
            System.out.printf("│ %-55s │\n", recommendation);
            System.out.printf("│ %-55s │\n", "- Ensure proper drainage systems");
            System.out.printf("│ %-55s │\n", "- Consider raised bed farming");
            System.out.printf("│ %-55s │\n", "- Prepare for potential crop losses");
            System.out.printf("│ %-55s │\n", "- Monitor water levels daily");
        }
        System.out.println("└─────────────────────────────────────────────────────────┘");
        System.out.println();
        
        // Additional Analysis - Detailed Report
        generateDetailedReport(rainfall, totalRainfall, averageRainfall);
        
        // Agricultural Recommendations
        generateRecommendations(rainfall, totalRainfall, wetDays, dryDays);
        
        // Visual Histogram
        generateHistogram(rainfall);
        
        // Seasonal Forecast
        generateSeasonalForecast(rainfall, totalRainfall);
    }
    
    /**
     * Generates a detailed analysis report
     */
    private static void generateDetailedReport(double[] rainfall, double total, double avg) {
        System.out.println("📋 DETAILED ANALYSIS:");
        System.out.println("┌─────────────────────────────────────────────────────────┐");
        
        // Find highest and lowest rainfall days
        double maxRainfall = 0;
        double minRainfall = 61;
        int maxDay = 0;
        int minDay = 0;
        
        for (int day = 0; day < rainfall.length; day++) {
            if (rainfall[day] > maxRainfall) {
                maxRainfall = rainfall[day];
                maxDay = day + 1;
            }
            if (rainfall[day] < minRainfall) {
                minRainfall = rainfall[day];
                minDay = day + 1;
            }
        }
        
        // Calculate standard deviation
        double variance = 0;
        for (double value : rainfall) {
            variance += Math.pow(value - avg, 2);
        }
        variance /= rainfall.length;
        double stdDev = Math.sqrt(variance);
        
        System.out.printf("│ Highest Rainfall:    Day %2d with %8.2f mm │\n", maxDay, maxRainfall);
        System.out.printf("│ Lowest Rainfall:     Day %2d with %8.2f mm │\n", minDay, minRainfall);
        System.out.printf("│ Standard Deviation:         %15.2f mm │\n", stdDev);
        System.out.printf("│ Total Days:                  %15d days │\n", rainfall.length);
        System.out.println("└─────────────────────────────────────────────────────────┘");
        System.out.println();
    }
    
    /**
     * Generates agricultural recommendations based on data
     */
    private static void generateRecommendations(double[] rainfall, double total, 
                                                int wetDays, int dryDays) {
        System.out.println("🌾 AGRICULTURAL RECOMMENDATIONS:");
        System.out.println("┌─────────────────────────────────────────────────────────┐");
        
        if (total < 200) {
            System.out.println("│ 🔴 CRITICAL: Severe drought conditions               │");
            System.out.println("│                                                        │");
            System.out.println("│ RECOMMENDATIONS:                                     │");
            System.out.println("│ 1. Implement emergency irrigation system             │");
            System.out.println("│ 2. Plant drought-resistant maize varieties           │");
            System.out.println("│ 3. Reduce planting density to conserve water         │");
            System.out.println("│ 4. Apply organic mulch to retain soil moisture       │");
        } else if (total >= 200 && total <= 300) {
            System.out.println("│ 🟡 WARNING: Dry conditions                            │");
            System.out.println("│                                                        │");
            System.out.println("│ RECOMMENDATIONS:                                     │");
            System.out.println("│ 1. Implement supplemental irrigation                 │");
            System.out.println("│ 2. Monitor crop stress indicators                    │");
            System.out.println("│ 3. Apply mulch to conserve moisture                  │");
            System.out.println("│ 4. Consider early planting next season               │");
        } else if (total > 300 && total < 600) {
            System.out.println("│ 🟢 GOOD: Normal rainfall conditions                   │");
            System.out.println("│                                                        │");
            System.out.println("│ RECOMMENDATIONS:                                     │");
            System.out.println("│ 1. Proceed with standard farming operations          │");
            System.out.println("│ 2. Apply fertilizers according to schedule           │");
            System.out.println("│ 3. Maintain regular crop monitoring                  │");
            System.out.println("│ 4. Document practices for best yields                │");
        } else {
            System.out.println("│ 🔴 WARNING: Flood risk conditions                     │");
            System.out.println("│                                                        │");
            System.out.println("│ RECOMMENDATIONS:                                     │");
            System.out.println("│ 1. Ensure proper drainage in fields                  │");
            System.out.println("│ 2. Consider raised bed planting techniques           │");
            System.out.println("│ 3. Prepare flood contingency plans                   │");
            System.out.println("│ 4. Monitor water levels daily                        │");
            System.out.println("│ 5. Have evacuation plans ready                       │");
        }
        System.out.println("└─────────────────────────────────────────────────────────┘");
        System.out.println();
    }
    
    /**
     * Generates a visual histogram of rainfall data
     */
    private static void generateHistogram(double[] rainfall) {
        System.out.println("📊 RAINFALL HISTOGRAM:");
        System.out.println("┌─────────────────────────────────────────────────────────┐");
        System.out.println("│ (Each * represents approximately 2 mm)                 │");
        System.out.println("├─────────────────────────────────────────────────────────┤");
        
        for (int day = 0; day < rainfall.length; day++) {
            int stars = (int) Math.round(rainfall[day] / 2.0);
            System.out.printf("│ Day %2d (%6.2f mm): ", (day + 1), rainfall[day]);
            
            // Use color coding for different categories
            if (rainfall[day] > 30) {
                // Wet day - blue
                for (int i = 0; i < stars && i < 30; i++) {
                    System.out.print("█");
                }
                System.out.print(" 🌧️");
            } else if (rainfall[day] < 5) {
                // Dry day - red
                for (int i = 0; i < stars && i < 30; i++) {
                    System.out.print("░");
                }
                System.out.print(" ☀️");
            } else {
                // Moderate - green
                for (int i = 0; i < stars && i < 30; i++) {
                    System.out.print("▒");
                }
                System.out.print(" 🌤️");
            }
            System.out.println();
        }
        System.out.println("└─────────────────────────────────────────────────────────┘");
        System.out.println();
        System.out.println("Legend: █ = Wet Day (>30mm)  ▒ = Moderate  ░ = Dry Day (<5mm)");
        System.out.println();
    }
    
    /**
     * Generates a seasonal forecast summary
     */
    private static void generateSeasonalForecast(double[] rainfall, double total) {
        System.out.println("🔮 SEASONAL FORECAST SUMMARY:");
        System.out.println("┌─────────────────────────────────────────────────────────┐");
        
        // Calculate trends
        double[] weeklyTotals = new double[4];
        for (int week = 0; week < 4; week++) {
            for (int day = week * 7; day < Math.min((week + 1) * 7, rainfall.length); day++) {
                weeklyTotals[week] += rainfall[day];
            }
        }
        
        System.out.println("│ Weekly Rainfall Trends:                                 │");
        for (int week = 0; week < 4; week++) {
            String weekName = "";
            switch (week) {
                case 0: weekName = "Week 1"; break;
                case 1: weekName = "Week 2"; break;
                case 2: weekName = "Week 3"; break;
                case 3: weekName = "Week 4"; break;
            }
            System.out.printf("│ %-8s: %8.2f mm %20s │\n", 
                            weekName, weeklyTotals[week], 
                            weeklyTotals[week] > 150 ? "⬆️ High" : 
                            weeklyTotals[week] > 75 ? "➡️ Moderate" : "⬇️ Low");
        }
        
        // Determine trend
        System.out.println("├─────────────────────────────────────────────────────────┤");
        if (weeklyTotals[3] > weeklyTotals[0] * 1.2) {
            System.out.println("│ 📈 Trend: INCREASING - More rain expected             │");
            System.out.println("│ ⚠️ Warning: Potential flooding in coming weeks        │");
        } else if (weeklyTotals[3] < weeklyTotals[0] * 0.8) {
            System.out.println("│ 📉 Trend: DECREASING - Drier conditions expected      │");
            System.out.println("│ ⚠️ Warning: Potential drought developing             │");
        } else {
            System.out.println("│ ➡️  Trend: STABLE - Normal conditions continuing     │");
        }
        
        System.out.println("└─────────────────────────────────────────────────────────┘");
        System.out.println();
    }
}