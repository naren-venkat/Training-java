// import java.util.Scanner;
// public class Col1 {
//     public static void main(String args[]){
//         Scanner sc  = new Scanner(System.in);
//         int a=sc.nextInt();
//         int b=sc.nextInt();
//         int c=sc.nextInt();
//         int big=(a>b)?(a>c?a:c):(b>c?b:c);
//         System.out.println(big);
        
//     }
// }

//simple if
// import java.util.Scanner;
// public class Col1{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         if(n%3==0){
//             System.out.println("Hi");
//             if(n%5==0)
//              System.out.println("Hello");
//         }
//     }
// }


// import java.util.Scanner;
// public class Col1{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         if(){
//             System.out.println("Hi");
//             if(n%5==0)
//              System.out.println("Hello");
//         }
//     }
// }



// if else
// import java.util.Scanner;
// public class Col1{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         if((n/2)*2==n){
//             System.out.println("even");
//         }
//         else{
//              System.out.println("odd");
//         }
//     }
// }

 
// import java.util.Scanner;
// public class Col1 {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         if (b!=0) {
//             if (a%b==0) {
//                 int quotient=a/b;
//                 System.out.println("divisible");
//                 System.out.println("quotient:"+quotient);
//                 if (quotient%2==0) {
//                     System.out.println("Even");
//                 } else {
//                     System.out.println("Odd");
//                 }
//             } else {
//                 System.out.println("Not Divisible");
//             }
//         } else {
//             System.out.println("Division by zero is not");
//         }
//         sc.close();
//     }
// }


//else if
// import java.util.Scanner;
// public class Col1 {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int dis=0;
//         if(a>10000)
//             dis=a*30/100;
//         if(a<=9999 && a>=5000)
//             dis=a*20/100;
//         if(a<=4999 && a>=1000)
//             dis=a*10/100;
//         System.out.println("Discount:"+dis);
//         System.out.println("Total amount:"+(a-dis)); 
        
//     }
// }


//while
//  import  java.util.*;
//  class Col1{
//     public static void main(String arg[]){
//         short i=1;
//         while(i!=0){
//             i++;
//         System.out.println(i+" ");
//     }}
//  }

//dowhile

// class Col1{
//     public static void main(String arg[]){
//         int i=0;
//         while(i<8)
//         {
//             do{
//                 i++;
//                 if(i==3)
//                     break;
//                 System.out.println(i);
//             }while(i<5);
//         }
//     }
// }
import java.util.Scanner;

public class Col1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        while (n != 1 && n != 4) {
            int sum = 0;
            while (n > 0) {
                int digit = n % 10;
                sum += digit * digit;
                n /= 10;
            }
            n = sum;
        }

        if (n == 1) {
            System.out.println("Stable");
        } else {
            System.out.println("Unstable");
        }
        sc.close();
    }
}