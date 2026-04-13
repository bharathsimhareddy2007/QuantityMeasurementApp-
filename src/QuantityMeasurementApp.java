package com.apps.quantitymeasurement;

public class QuantityMeasurementApp {

    // Inner class to represent Feet measurement
    public static class Feet {
        private final double value;

        // Constructor
        public Feet(double value) {
            this.value = value;
        }

        // Override equals() method
        @Override
        public boolean equals(Object obj) {

            // 1. Same reference check
            if (this == obj) {
                return true;
            }

            // 2. Null check
            if (obj == null) {
                return false;
            }

            // 3. Type check
            if (this.getClass() != obj.getClass()) {
                return false;
            }

            // 4. Value comparison
            Feet other = (Feet) obj;
            return Double.compare(this.value, other.value) == 0;
        }
    }

    // Main method (includes all test cases)
    public static void main(String[] args) {

        System.out.println("=== UC1: Feet Measurement Equality ===\n");

        Feet f1 = new Feet(1.0);
        Feet f2 = new Feet(1.0);
        Feet f3 = new Feet(2.0);

        // Test 1: Same Value
        System.out.println("Test 1 (Same Value): " + f1.equals(f2)); // true

        // Test 2: Different Value
        System.out.println("Test 2 (Different Value): " + f1.equals(f3)); // false

        // Test 3: Null Comparison
        System.out.println("Test 3 (Null Comparison): " + f1.equals(null)); // false

        // Test 4: Different Class
        System.out.println("Test 4 (Different Class): " + f1.equals("1.0")); // false

        // Test 5: Same Reference
        System.out.println("Test 5 (Same Reference): " + f1.equals(f1)); // true

        System.out.println("\nUC1 execution completed...");
    }
}