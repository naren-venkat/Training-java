
//Break
// public class Day1{
//     public static void main (String arg[]){
//         int i=0;
//         while(i<6){
//             i++;
//             if(i==3)
//                 break;
//             System.out.println(i);
//         }
//     }
// }


//label
// public class Day1{
//     public static void main (String arg[]){
//         int i=0,j=0;
//         l1:while(i<5){
//         i++;
//         while(j<5){
//             j++;
//             if(j==3)
//                 break l1;
//              System.out.println(i+" ");
//         }
//         }
//     }
// }

//problem 1

// import java.util.Scanner;
// public class Day1 {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int amt = sc.nextInt();
//         int inc = sc.nextInt();
//         int days = sc.nextInt();
//         int tot= 0;
//         int i= 0;
//         while(i<days)
//         {
//             tot=tot+amt;
//             amt=amt+inc;
//             i++;
//         }
//         System.out.println("Total Savings:"+tot);
//         System.out.println("Last Day Savings:"+(amt-inc));
//     }
// }

//problem2
// import java.util.*;
// public class Day1{
//     public static void main (String args[]){
//         Scanner sc=new Scanner (System.in);
//         int a=sc.nextInt();
//         int b=sc.nextInt();
//         int max=0,win=0;
//         for(int i=a;i<=b;i++ )
//         {
//             int sum=0,num=i;
//             while(num>0){
//                 sum=sum+(num%10);
//                 num=num/10;
//             }
//             if(max<sum)
//             {
//                 max=sum;
//                 win=i;
//             }
//         }
//         System.out.println("wining ticket:"+win);
//         System.out.println("Digit Total:"+max);
//     }
// }

//problem3
// import java.util.*;
// public class Day1{
//     public static void main(String arg[]){
//         Scanner sc=new  Scanner(System.in);
//         int n=sc.nextInt();
//         int i=0;
//         while(n>9){
//             int sum=0;
//             while(n>0){
//                 sum =sum+n%10;
//                 n=n/10;
//             }
//             n=sum;
//             i++;
//         }
//         System.out.println("final value:"+n);
//         System.out.println("Transformation:"+i);
//     }
// }

//problem 4
// import java.util.*;
// public class Day1{
//     public static void main(String arg[]){
//         Scanner sc=new  Scanner(System.in);
//         int n=sc.nextInt();
//         int big=0,smal=9;
//         while(n>0){
//             int digit=n%10;
//             if(digit>big){
//                 big=digit;
//             }
//             if(digit<smal)
//             {
//                 smal=digit;
//             }
//             n=n/10;
//         }
//         int c=big-smal;
//         System.out.println("Largest:"+big);
//         System.out.println("smallest:"+smal);
//         System.out.println("Combination:"+c);
//     }
// }

//problem 5
// import java.util.*;
// public class Day1{
// public static void main (String arg[]){
//     Scanner sc=new Scanner(System.in);
//     int tot=0;
//     int a=sc.nextInt();
//     int a1=a;
//     while(a1>0){
//         tot =tot+a1%10;
//         a1=a1/10;
//     }
//     System.out.println("Digit Total:"+tot);
//     if((a%tot)==0)
//         System.out.println("Accepted");
//     else
//         System.out.println("Rejected");

// }
// }

//problem 6:

// import java.util.*;

// public class Day1{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         double R = sc.nextDouble();
//         double r = sc.nextDouble();
//         double w = sc.nextDouble();
//         double tc = sc.nextDouble();
//         double gc = sc.nextDouble();

//         double p = r + w;
//         double pa = Math.PI * (p * p - r * r);
//         double ga = Math.PI * (R * R - p * p);
//         double cost = pa * tc + ga * gc;

//         System.out.printf("Pathway Area: %.2f\n", pa);
//         System.out.printf("Grass Area: %.2f\n", ga);
//         System.out.printf("Total Cost: %.2f\n", cost);
//     }
// }



// import java.util.*;

// public class Day1{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int row = sc.nextInt();
//     for(int i=0;i<row;i++)
//         {
//             for(int j=0;j<=i;j++){
//                 System.out.print("*");
//             }
//             System.out.println(" ");
//         }        
       
//     }
// }

//pramid
// import java.util.*;

// public class Day1 {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();

//         for (int i = 1; i <= n; i++) {
//             for (int j = 1; j <= i; j++) {
//                 if (j == 1 || j == i || i == n)
//                     System.out.print("*");
//                 else
//                     System.out.print(" ");
//             }
//             System.out.println();
//         }
//     }
// }


//npattern
// import java.util.*;

// public class Day1 {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();

//         for (int i = 1; i <= n; i++) {
//             for (int j = 1; j <= n; j++) {
//                 if (j == 1 || j == n || i == j) {
//                     System.out.print("*");
//                 } else {
//                     System.out.print(" ");
//                 }
//             }
//             System.out.println();
//         }
//     }
// }

//rightpattern
// import java.util.*;

// public class Day1 {
//     public static void main(String[] args) {
//       Scanner sc = new Scanner(System.in);
//       int a = sc.nextInt();
//       for(int i=1;i<=a;i++){
//         for(int j=a-i;j>0;j--)
//         System.out.print(" ");
//         for(int j=1;j<=i;j++){
//           if(i==j || j==1 || i==a)
//           System.out.print("*");
//           else
//           System.out.print(" ");
//         }
//         System.out.println(" ");
//       }
//     }
// }