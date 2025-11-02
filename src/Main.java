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

//        //Palindrome
//        // "", "A"
//        //p(n) = p(0) == p(n) & p(n-2)
//
//        String s = "AfA";
//
//        System.out.print(isPalindrome(s));
//
//    }
//
//    public static boolean isPalindrome(String s) {
//        if (s == null) {
//            return true;
//        }
//        if (s.length() == 1) {
//            return true;
//        }
//        return (s.charAt(0)) == s.charAt(s.length() - 1) && (isPalindrome(s.substring(1, s.length() - 1)));
//    }

//        N
//        N/2 N/2
//        MERGE
//        Sort(N) = Sort(N/2),Sort(N/2) + MERGE

//        int[] array = {1,3,2,56,34,23,56,68,8,56,23,24,45,65,765,424,5426465,7642,3456452,745,62,};
//
//        mergeSort(array,0,array.length-1);
//    }
//    public static void mergeSort(int[] array, int l, int r) {
//
//        if(l>=r){
//            return;
//        }
//        int mid = l + (r-l)/2;
//        mergeSort(array,l,mid);
//        mergeSort(array,mid+1,r);
//        mergeArray(array,l,mid,r);
//    }
//
//    public static void mergeArray(int[] array, int l, int mid, int r){
//
//        int n1 = mid - l +1;
//        int n2 = r - mid;
//
//        int[] arr1 = new int[n1];
//        int[] arr2 = new int[n2];
//
//        for(int i = 0; i < n1; i++){
//            arr1[i] = arr1[mid];
//        }
//    }

        int number = 3467;

        System.out.println(SumNumber(number));

    }

    public static int SumNumber(int number){
        if(number == 0) {
            return 0;
        }
        else {
            return number % 10 + SumNumber(number / 10);
        }
    }

}
