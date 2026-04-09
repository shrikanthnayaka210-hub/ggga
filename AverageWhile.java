import java.util.Scanner;

public class AverageWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int i = 1, n, sum = 0;
        System.out.print("Enter count: ");
        n = sc.nextInt();

        while(i <= n) {
            System.out.print("Enter number: ");
            sum += sc.nextInt();
            i++;
        }

        double avg = sum / (double)n;
        System.out.println("Average = " + avg);
    }
}