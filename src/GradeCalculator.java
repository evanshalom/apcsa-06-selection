import java.util.Scanner;
public class GradeCalculator {
    // Cutoffs follow our syllabus: A 90+, B 80+, C 70+, D 65+, F below 65.
    public static String letterGrade(int score) {
        // your else-if chain goes here
    if (score >= 90) {
        return "A";
    } else if (score >= 80) {
        return "B";
    } else if (score >= 70) {
        return "C";
    } else if (score >= 65) {
        return "D";
    } else {
        return "F";
    }
}

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("What is the grade: ");
        int score = input.nextInt();
        System.out.println(letterGrade(score));


        
    //    int[] tests = {95, 89, 80, 65, 64};
        // print each score and its letter grade
      //  System.out.println(letterGrade(95));
    //    System.out.println(letterGrade(89));
       // System.out.println(letterGrade(80));
       // System.out.println(letterGrade(65));
       // System.out.println(letterGrade(64));

    }
}
