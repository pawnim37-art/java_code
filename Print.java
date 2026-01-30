import java.util.Scanner;

public class Print {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number:");
        int n = sc.nextInt();

        System.out.println("Table of " + num + ":");
        for(int i = 2; i<11; i++) {
            System.out.println(i*n);
        }
        
    }
    
}
