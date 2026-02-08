import java.util.Scanner;

public class Area {

    public static void main(String[] args) {
        System.out.println("Enter The Side");
        Scanner sc = new Scanner(System.in);
        int side = sc.nextInt();
        int area = side*side;
        System.out.println(area);
        sc.close();
    }
}
