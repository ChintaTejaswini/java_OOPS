import java.util.Scanner;
public class filehandling {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        
        try {
            int result = a / b;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("cant divide a number by zero: " + e.getMessage());
        } finally {
            System.out.println("Cleanup run");
        }

        sc.close();
    }
}
