public class BmiCategory {
    public static void main(String[] args) {
        // 1. In src/BmiCategory.java, compute double bmi = 703.0 * pounds / (inches * inches).
        double pounds = 250.0;
        double inches = 70.0;
        double bmi = 703.0 * pounds / (inches * inches);
        // 2. Chain: under 18.5 Underweight, under 25 Healthy range, under 30 Overweight, else Obese.
        if (bmi <= 18.5) {
            System.out.println("Underweight");
        } else if (bmi <= 25.0) {
             System.out.println("Healthy");
        } else if (bmi <= 30.0) {
             System.out.println("Overweight");
        } else {
             System.out.println("Obese");
        }
        // 3. Test 120 lb/70 in, 150/66, 175/66, 250/70. All four categories should appear.
        //120 lb/70 is underwieght
        // 150/66 is healthy
        //175/66 is overwieght
        // 25o/70 is obese
        // 4. In a comment, explain which branch a BMI of exactly 25.0 lands in, and why.
        // bmi of 25 is healthy because i matches the condition bmi <= 25.0
        // 5. Commit with a real message and push your fork.
    }
}
