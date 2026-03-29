import java.util.Scanner;
public class Main {

    //1 sum of the squares
    public static int SumofSquares(int n) {
        if (n == 1) return 1;  //when n=1 just return 1

        return n * n + SumofSquares(n - 1);  //recursive, add n^2 and call function with n-1
    }
    //time complexity O(n), function runs n times


    //2 sum of elements of the array
    public static int SumArray(int[] arr, int n) {
        if (n == 1) return arr[0];  //only one element left

        return arr[n - 1] + SumArray(arr, n - 1);  //add last element and call for smaller array
    }
    //time complexity O(n), each element walks from process once
    //space complexity O(n) because of recursive calls


    //3 sum of powers
    public static int SumofPowers(int b, int n) {
        if (n == 0) return 1; //b^0=1

        return power(b, n) + SumofPowers(b, n - 1); //add current power and go smaller
    }

    public static int power(int b, int n) {  //function to find out b^n by recursion
        if (n == 0) return 1;   //each 0 power equals to 1
        return b * power(b, n - 1);   //multiply b with smaller power
    }
    //time complexity O(n^2), SumofPowers runs n times and each time power() runs up to n times
    //space complexity O(n)


    //4 reverse sequence
    public static void printReverse(int n, Scanner sc) {
        if (n == 0) return;  //stop when no numbers left
        int x = sc.nextInt();   //read each number
        printReverse(n - 1, sc);  //go smaller
        System.out.print(x + " ");   //gives reverse order
    }
    //time complexity O(n) because each number is read and printed once
    //space complexity O(n), recursion stack


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // first task
        int n1 = sc.nextInt();   //input
        System.out.println("1. Sum of squares: " + SumofSquares(n1));

        // second task
        int[] arr = {1, 2, 3, 4};
        System.out.println("2. Sum of array: " + SumArray(arr, arr.length));

        // third task
        int b = sc.nextInt();
        int n3 = sc.nextInt();
        System.out.println("3. Sum of powers: " + SumofPowers(b, n3));

        // fourth task
        int n4 = sc.nextInt();
        printReverse(n4, sc);

        sc.close();
    }
}