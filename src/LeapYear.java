public class LeapYear {
    // Leap: divisible by 4, except divisible by 100, except divisible by 400.
    public static boolean isLeapYear(int year) {
    if (year % 4 == 0) {
         if (year % 100 == 0) {
              if (year % 400 == 0) {
                  return true;
              } else {
                  return false;
              }
         } else {
        return true;
    }
    } else { 
        return false;
    }
    }
        

    public static void main(String[] args) {
        int[] years = {2028, 2027, 1900, 2000, 2100};
        // print each year and whether it is a leap year
        System.out.println(isLeapYear(2028));
        System.out.println(isLeapYear(2027));
        System.out.println(isLeapYear(1900));
        System.out.println(isLeapYear(2000));
        System.out.println(isLeapYear(2100));
        System.out.println(isLeapYear(1890));
        System.out.println(isLeapYear(1820));
        System.out.println(isLeapYear(1800));
    }
}
