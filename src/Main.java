import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
//    int[] x = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 12, 13, 14, 15, 16, 1567, 1648, 1459, 2240, 2451, 256, 23, 24, 25, 26,
//        27, 28, 29, 30 };
//
//    for (int i = 0; i < x.length - 1; i++) {
//      for (int j = 0; j < x.length - 1 - i; j++) {
//        if (x[j] > x[j + 1]) {
//          int temp = x[j];
//          x[j] = x[j + 1];
//          x[j + 1] = temp;
//        }
//      }
//    }
//    System.out.println(Arrays.toString(x));
//
////        // fact(n) = fact(n-1) * n
////        // do I have a base/trivial case?
////        // fact(1) = 1
////        // can you express the problem in at itself
//
//    int a = 5;
//
//    Scanner input = new Scanner(System.in);
//
//    System.out.println("Please enter the number to find the Fibonacci Sequence: ");
//    int userinput = input.nextInt();
//
//    System.out.println("Please enter the number to find the Move Back Sequence: ");
//    int userinputmb = input.nextInt();
//
//    System.out.println(fact(a));
//
//    int[] arr = {1,2,3,4,5,6,7,8,9,10};
//
//    int sumOfArrayIterative = IterativeSum(arr);
//
//    System.out.println("This is the Sum in Iterative form: " + sumOfArrayIterative);
//    System.out.println("This is the Sum in Recursive form: " + RecursionSum(arr, 0));
//    System.out.println("This is the Fibonacci Sequence for your number: " + fibnumber(userinput) );
//    System.out.println("This is the Move Back Sequence: " + MoveBack(userinputmb));
//  }
//
//  public static int MoveBack(int userinputmb){
//
//      if (userinputmb == 0) {
//          return 0;
//      }
//      System.out.println(userinputmb);
//      return (MoveBack(userinputmb-1));
//  }
//
//  public static int fibnumber(int userinput){
//
//      if(userinput == 0){
//          return 1;
//      }
//      if(userinput == 1){
//          return 1;
//      }
//      return fibnumber(userinput - 1) + fibnumber(userinput - 2);
//  }
//
//  public static int IterativeSum(int[] array){
//      int Sum = 0;
//      for (int j : array) {
//          Sum = Sum + j;
//      }
//      return Sum;
//  }
//
//  public static int RecursionSum(int[] array, int index){
//
//      if(index>=array.length){
//          return 0;
//      }
//      return array[index] + RecursionSum(array, index +1);
//  }
//
//  public static int fact(int n){
//      if (n == 1){
//          return 1;
//      }
//      return (n * fact(n-1));
//  }

        //Palindrome
        // "", "A"
        //p(n) = p(0) == p(n) & p(n-2)

        String s = "AfA";

        System.out.print(isPalindrome(s));

    }

    public static boolean isPalindrome(String s){
        if(s == null){
            return true;
        }
        if(s.length()==1){
            return true;
        }
        return (s.charAt(0)) == s.charAt(s.length()-1) && (isPalindrome(s.substring(1,s.length()-1)));
    }
}
