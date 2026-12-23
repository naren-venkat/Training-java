// import java.util.Scanner;
// public class Main {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("1. Adam Number");
//         System.out.println("2. Happy Number");
//         System.out.println("3. Reverse Number");
//         System.out.print("Enter your choice (1-3): ");
//         int choice = sc.nextInt();
//         System.out.print("Enter a number: ");
//         int num = sc.nextInt();
//         switch (choice) {
//             case 1: 
//                 int sq = num * num;
//                 int rev = 0, temp1 = num;
//                 while (temp1 > 0) {
//                     rev = rev * 10 + (temp1 % 10);
//                     temp1 /= 10;
//                 }
//                 int revSq = rev * rev;
//                 int revOfRevSq = 0;
//                 while (revSq > 0) {
//                     revOfRevSq = revOfRevSq * 10 + (revSq % 10);
//                     revSq /= 10;
//                 }
//                 if (sq == revOfRevSq) {
//                     System.out.println(num + " is an Adam Number");
//                 } else {
//                     System.out.println(num + " is NOT an Adam Number");
//                 }
//                 break;

//             case 2:
//                 int temp2 = num;
//                 while (temp2 != 1 && temp2 != 4) {
//                     int sum = 0;
//                     while (temp2 > 0) {
//                         int d = temp2 % 10;
//                         sum += d * d;
//                         temp2 /= 10;
//                     }
//                     temp2 = sum;
//                 }
//                 if (temp2 == 1) {
//                     System.out.println(num + " is a Happy Number");
//                 } else {
//                     System.out.println(num + " is NOT a Happy Number");
//                 }
//                 break;
//             case 3:
//                 int temp3 = num, reversed = 0;
//                 while (temp3 > 0) {
//                     reversed = reversed * 10 + (temp3 % 10);
//                     temp3 /= 10;
//                 }
//                 System.out.println("Reversed Number: " + reversed);
//                 break;
//             default:
//                 System.out.println("Invalid choice");
//         }
//         sc.close();
//     }
// }


// import java.util.*;
// class Day3
// {
// static int reverse(int n)
// {
// int rev=0;
// while(n!=0)
// {
// rev=rev*10+(n%10);
// n=n/10;
// }
// return rev;
// }
// static void check_adam(int n)
// {
// int sq=n*n;
// int r=reverse(n);
// int sqr=r*r;
// int r1=reverse(sqr);
// if(r1==sq)
// System.out.println("Adam number");
// else
// System.out.println("not Adam");
// }
// static void prime()
// {
// Scanner sc=new Scanner(System.in);
// int p=sc.nextInt();
// int c=0;
// for(int i=2;i<=Math.sqrt(p);i++)
// {
// if(p%i==0)
// {
// c++;
// break;
// }
// }
// if(c==0)
// System.out.println("Prime");
// else
// System.out.println("Not Prime");
// }
// static String check_happy()
// {
// Scanner sc=new Scanner(System.in);
// int h=sc.nextInt();
// while(h>9)
// {
// int sum=0;
// while(h>0)
// {
// sum=sum+(h%10)*(h%10);
// h=h/10;
// }
// h=sum;
// }
// if(h==1 || h==7)
// return "Happy number";
// else
// return "Not Happy";
// }

// public static void main(String arg[])
// {
// Scanner sc=new Scanner(System.in);
//     int ch=0;
//     do{
// System.out.println("1.Adam's Number");
// System.out.println("2.Reverse Number");
// System.out.println("3.Prime number");
// System.out.println("4.Happy number");
//         System.out.println("5.Exit");
// ch=sc.nextInt();
// switch(ch)
// {
// case 1:
// int num=sc.nextInt();
// check_adam(num);
// break;
// case 2:
// int rnum=sc.nextInt();
// System.out.println(reverse(rnum));
// break;
// case 3:
// prime();
// break;
// case 4:
// System.out.println(check_happy());
// break;
// default:
// System.out.println("Enter correct choice");
// }
//     }while(ch!=5);
// }
// }

// import java.util.*;
// public class Day3  {
//   public static int Digitsum(int a){
//     int sum = 0;
//     while(a>0){
//       sum = sum + (a%10);
//       a/=10;
//     }
//     return sum;
//   }
//   public static int Digitprod(int a){
//     int pro = 1;
//     while(a>0){
//       pro = pro * (a%10);
//       a/=10;
//     }
//     return pro;
//   }
// public static void main(String[] args) {
//       Scanner sc = new Scanner(System.in);
//       int num = sc.nextInt();
//       int pro = Digitprod(num);
//       int sum = Digitsum(num);
//       if(pro==sum)
//       System.out.println("Accepted");
//       else
//       System.out.println("Rejected");
//     }
// }

// import java.util.*;
// public class Day3 {
//   public static int fact(int c,int n){
//     if(n==0){
//       System.out.println(c);
//       return 1;
//       }
//     System.out.println(n);
//     return n*fact(c+1,n-1);
//   }
// public static void main (String args[]){
//   Scanner sc=new Scanner(System.in);
//   int num=sc.nextInt();
//   int count=0;
//   System.out.println(fact(count,num));
// }
// }

// import java.util.*;
// public class Day3{
//   public static void process(int n,int s,int p)
//   {
//     if(n==0)
//     {
//       if(sum==prod)
//         System.out.println("Accepted");
//       else
//          System.out.println("Rejected");
//         return;
//     }
//     s=s+(n%10);
//     p=p*(n%10);
//     n=n/10;
//     process(n,s,p);
//     return;
//   }
//   public static void main(String args[]){
//     Scanner sc=new Scanner (System.in);
//     int num=sc.nextInt();
//     int sum=0,prod=1;
//     process(num,sum,prod);
//     System.out.println();
//   }
// }

// import java.util.*;
// public class Day3{
//     static void reverse(int n, int rev) {
//         if (n == 0) {
//             System.out.println("Reverse:"+rev);
//             return;
//         }
//         reverse(n/10,rev*10+n%10);
//         return;
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int num = sc.nextInt();
//         reverse(num,0);
// }
// }

// import java.util.*;
// public class Day3{
//     static int reverse(int n, int rev) {
//         if (n == 0) {
//             return rev;
//         }
//         return reverse(n/10,rev*10+n%10);
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int num = sc.nextInt();
//         System.out.println(reverse(num,0));
// }
// }

// import java.util.*;
// public class Day3{
//     public static int fibb(int n)
//     {
//         if(n==0)
//             return 0;
//         if(n==1)
//             return 1;
//         return fibb(n-1)+fibb(n-2);
//     }
//     public static void main(String arg[]){
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         for(int i=0;i<n;i++)
//             System.out.println(fibb(i)+" ");
//     }
// }

// import java.util.*;
// public class Day3{
//      static int arr[]=new int[10];
//      public static int fibb(int n)
//     {
//         if(n==0)
//             return 0;
//         if(n==1)
//             return 1;
//         if(arr[n]!=-1)
//             return arr[n];
//         return arr[n]=fibb(n-1)+fibb(n-2);
//     }
//     public static void main(String arg[]){
//         Arrays.fill(arr,-1);
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         for(int i=0;i<n;i++)
//             System.out.println(fibb(i)+" ");
//     }
// }

//amstrong number HOME WORK
// import java.util.*;
// public class Day3 {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int temp = n;
//         int sum = 0;
//         int digits = 0;
//         int t = n;
//         while (t > 0) {
//             digits++;
//             t = t / 10;
//         }

//         while (temp > 0) {
//             int d = temp % 10;
//             sum += Math.pow(d, digits);
//             temp = temp / 10;
//         }
//         if (sum == n) {
//             System.out.println("Armstrong Number");
//         } else {
//             System.out.println("Not a Armstrong Number");
//         }
//     }
// }

//palindrome number using home work

// import java.util.*;
// public class Day3 {
//     static int reverse(int n, int rev) {
//         if (n == 0) {
//             return rev;
//         }
//         return reverse(n / 10, rev * 10 + n % 10);
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int rev = reverse(n, 0);
//         if (n == rev) {
//             System.out.println("Palindrome Number");
//         } else {
//             System.out.println("Not a Palindrome Number");
//         }
//     }
// }


//factorial of n
// import java.util.*;
// public class Day3 {
//     static int countLamps(int n) {
//         if (n == 0) {
//             return 0;
//         }
//         return n + countLamps(n - 1);
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         System.out.println(countLamps(n));
//     }
// }


// import java.util.*;
// public class Day3 {
//     static long countArrangements(int n) {
//         long fact = 1;
//         for (int i = 1; i <= n; i++) {
//             fact = fact * i;
//         }
//         return fact;
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         System.out.println(countArrangements(n));
//     }
// }

