import java.util.*;

public class Methods {
//    method
    static int square(int n){
        return n*n;
    }
//    SUM class :
    static int sum (int n){
        int sum = 0;

        for(int i = 0; i<=n;i++){
            sum += i;

        }
        return sum;
    }

//    Main Method
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

//        System.out.print("Enter your number");
//        int c = sc.nextInt();
        System.out.println("Enter your number for sum");
        int n = sc.nextInt();

//        int result = square(c);
        int sum_all = sum(5);
//        System.out.println("Square: "+ result);
        System.out.println("Sum: "+ sum_all);

    }
}

