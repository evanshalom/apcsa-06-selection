public class TicketPricing {
    public static void main(String[] args) {
        // 1. In src/TicketPricing.java, declare int age and boolean isWeekend. Print the price for that
        //    visitor.
        int age = 12;
        boolean isWeekend = true;
        // 2. Weekday prices in dollars: under 13 pays 7, ages 13 to 64 pay 11, 65 and over pay 8.
        if (isWeekend){
            if (age > 13) {
                if (age >= 65) {
                    System.out.println("$10");
                } else {
                     System.out.println("$14");
                }
            } else {
                     System.out.println("$9");
            }
        }else if (!isWeekend) {
            if (age > 13) {
                if (age >= 65) {
                    System.out.println("$8");
                } else {
                     System.out.println("$11");
                }
            } else {
                     System.out.println("$7");
            }
        }
        // 3. Weekend prices: the same three groups pay 9, 14 and 10.
        // 4. Use an outer if on isWeekend and an else-if chain on age inside each branch.
        // 5. Test all six group and day combinations and record the prices in a comment. Push.
    }
}
