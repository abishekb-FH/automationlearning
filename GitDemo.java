import java.util.Scanner;

public class GitDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int number = sc.nextInt();

        System.out.print("Enter limit: ");
        int limit = sc.nextInt();

        int i = 1;

        while (i <= limit) {
            int result = number * i;
            System.out.println(number + " * " + i + " = " + result);
            i++;
        }
    }
}