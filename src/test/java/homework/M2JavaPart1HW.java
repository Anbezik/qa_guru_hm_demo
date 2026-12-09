package homework;

public class M2JavaPart1HW {
    public static void main(String[] args) {

        int a = 27;
        int b = 3;
        double c = 799.90;
        int statusCode = 200;
        int responseTime = 1200;
        boolean responseHasBody = true;
        int maxInteger = Integer.MAX_VALUE;
        int minInteger = Integer.MIN_VALUE;

        boolean statusCorrect = statusCode == 200;
        boolean responseFast = responseTime < 1000;
        boolean bodyExists = responseHasBody;
        boolean testPassed = statusCorrect && responseFast && bodyExists;

        //      Арифметические операции
        System.out.println(a + b);
        System.out.println(a + b + c);
        System.out.println(a - b);
        System.out.println(c - b);
        System.out.println(a * b);
        System.out.println(c / b);
        System.out.println(a / b);

        //      Логические операции
        if (a > b) {
            System.out.println("a more b");
        } else {
            System.out.println("b more a");
        }
        if (c <= (a * b)) {
            System.out.println(c);
        } else {
            System.out.println("c more over");
        }
        if (a >= b) {
            System.out.println("a more b");
        } else {
            System.out.println("b more a");
        }

        if (testPassed) {
            System.out.println("TEST PASSED");
        } else {
            System.out.println("TEST FAILED");
        }

        // Переполнение
        System.out.println(maxInteger);
        System.out.println(maxInteger + 1);
        System.out.println(minInteger);
        System.out.println(minInteger - 1);
    }
}
