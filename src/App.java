import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        // Bài tập 1
        System.out.print("Enter r: ");
        double r = sc.nextDouble();
        System.out.println(circularArea(r));

        // Bài tập 2
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        System.out.println(sum(n));

        sc.close();

    }

    public static double circularArea(double r) {
        return (r < 0) ? -1 : Math.PI * Math.pow(r, 2);
    }

    public static int sum(int n) {
        if (n < 0) {
            return -1;
        }else if (n == 0) {
            return 0;
        }else {
            return n + sum(n - 1);
        }
    }

}
