import java.util.Scanner;

public class Radius {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius of circle: ");
        int r = sc.nextInt();

        double area = Math.PI * r * r;

        System.out.println("Area of circle: " + area);

        sc.close();
    }
}

