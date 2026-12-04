
class StudentMarks {

    static double average(int m1, int m2, int m3,
                          double w1, double w2, double w3) {

        return (m1 * w1 + m2 * w2 + m3 * w3)
                / (w1 + w2 + w3);
    }

    static String grade(double avg) {

        return avg >= 90 ? "A" :
               avg >= 75 ? "B" :
               avg >= 60 ? "C" : "F";
    }

    static boolean pass(int m1, int m2, int m3, double avg) {

        return avg >= 40 &&
              ((m1 >= 35 && m2 >= 35) ||
               (m1 >= 35 && m3 >= 35) ||
               (m2 >= 35 && m3 >= 35));
    }

    public static void main(String[] args) {

        double w1 = 0.4;
        double w2 = 0.3;
        double w3 = 0.3;

        // Student 1
        int a1 = 95, a2 = 90, a3 = 85;

        double avg1 = average(a1, a2, a3, w1, w2, w3);

        System.out.println("Student 1");
        System.out.println("Average: " + avg1);
        System.out.println("Grade: " + grade(avg1));
        System.out.println("Pass: " + pass(a1, a2, a3, avg1));

        // Student 2
        int b1 = 80, b2 = 75, b3 = 70;

        double avg2 = average(b1, b2, b3, w1, w2, w3);

        System.out.println("\nStudent 2");
        System.out.println("Average: " + avg2);
        System.out.println("Grade: " + grade(avg2));
        System.out.println("Pass: " + pass(b1, b2, b3, avg2));

        // Student 3
        int c1 = 65, c2 = 60, c3 = 55;

        double avg3 = average(c1, c2, c3, w1, w2, w3);

        System.out.println("\nStudent 3");
        System.out.println("Average: " + avg3);
        System.out.println("Grade: " + grade(avg3));
        System.out.println("Pass: " + pass(c1, c2, c3, avg3));

        // Student 4 - Edge case
        int d1 = 100, d2 = 100, d3 = 0;

        double avg4 = average(d1, d2, d3, w1, w2, w3);

        System.out.println("\nStudent 4");
        System.out.println("Average: " + avg4);
        System.out.println("Grade: " + grade(avg4));
        System.out.println("Pass: " + pass(d1, d2, d3, avg4));
    }
}
