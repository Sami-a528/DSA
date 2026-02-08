import java.util.Scanner;

public class Even {
    public static boolean isEven(int x) {
        if(x%2 == 0){
            return true;
        }else{
            return false;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your number");
        int x = sc.nextInt();
        if(isEven(x)){
            System.out.println("Even number");
        }else{
            System.out.println("Not even");
        }
        sc.close();

    }
}
