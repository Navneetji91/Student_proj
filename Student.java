import java.util.Scanner;

public class Student {

    // Method to print Fibonacci series up to 'n' terms
    public void printFibonacci(int n) {
        int first = 0, second = 1;
        System.out.print("Fibonacci Series: " + first + " " + second);

        for (int i = 2; i < n; i++) {
            int next = first + second;
            System.out.print(" " + next);
            first = second;
            second = next;
        }
    }

    // Main method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of terms: ");
        int numberOfTerms = sc.nextInt();

        Student obj = new Student();
        obj.printFibonacci(numberOfTerms);
    }
}
