 //import java.util.*;
// public class Day2 {
//     public static void main(String args[]){
//        int row=6;
//         for(int i=1;i<=row;i++)
//         {
//             for(int j=1;j<=row;j++)
//             {
//                 int top=i;
//                 int left=j;
//                 int bot=row-i+1;
//                 int right=row-j+1;
//                 int min=Math.min(Math.min(top,bot),Math.min(left,right));
//                 System.out.print(min);
//             }
//             System.out.println();
//         }
//     }
// }

// public class Day2{
//     public static void printSpiral(int size)
//     {
//         int row = 0, col = 0;
//         int boundary = size - 1;
//         int sizeLeft = size - 1;
//         int flag = 1;
//         char move = 'r';
//         int matrix[][] = new int[size][size];
//         for (int i = 1; i < size * size + 1; i++) {
//             matrix[row][col] = i;
//             switch (move) {
//             case 'r':
//                 col += 1;
//                 break;
//             case 'l':
//                 col -= 1;
//                 break;
//             case 'u':
//                 row -= 1;
//                 break;
//             case 'd':
//                 row += 1;
//                 break;
//             }
//             if (i == boundary) {
//                 boundary += sizeLeft;
//                 if (flag != 2) {
//                     flag = 2;
//                 }
//                 else {
//                     flag = 1;
//                     sizeLeft -= 1;
//                 }
//                 switch (move) {
//                 case 'r':
//                     move = 'd';
//                     break;
//                 case 'd':
//                     move = 'l';
//                     break;
//                 case 'l':
//                     move = 'u';
//                     break;
//                 case 'u':
//                     move = 'r';
//                     break;
//                 }
//             }
//         }
//         for (row = 0; row < size; row++) {
//             for (col = 0; col < size; col++) {
//                 int n = matrix[row][col];
//                 System.out.print((n < 10)? (n + "  "): (n + " "));
//             }
//             System.out.println();
//         }
//     }
//     public static void main(String[] args)
//     {
//         int size = 5;
//         printSpiral(size);
//     }
// }

// import java.util.*;
// public class Day2{
//     public static void main (String args[]){
//         Scanner sc=new Scanner(System.in);
//         int row=sc.nextInt();
//         for(int i=0;i<row;i++){
//             for(int j=0;j<row;j++){
//                 int k=Math.min(Math.min(i,j),Math.min(row-i-1,row-j-1));
//                 int m=row-2*k;
//                 int start=row*row-m*m+1;
//                 if(i==k)
//                     System.out.print((start+j-k)+" ");
//                 else if(j==row-k-1)
//                     System.out.print((start+m-1+i-k)+" ");
//                 else if(i==row-k-1)
//                     System.out.print((start+3*(m-1)-j+k)+" ");
//                 else
//                     System.out.print((start+4*(m-1)-i+k)+" ");
//             }
//             System.out.println();
//         }
//     }
// // }

// import java.util.*;
// public class Day2{
//     public static void main (String args[]){
//         int rev=0;
//         Scanner sc=new Scanner(System.in);
//         int r =sc.nextInt();
//         while(r>0){
//             int d=r%10;
//             rev =rev*10+d;
//             r=r/10;
//         }
//         System.out.println(rev);
//     }
// }


// import java.util.*;

// public class Day2 {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int num = sc.nextInt();
//         int count = 0;

//         for (int i = 1; i <= num; i++) {
//             if (num % i == 0) {
//                 count++;
//             }
//         }

//         System.out.println("Divisor count: " + count);

//         if (count == 2) {
//             System.out.println(num + " is a Prime number");
//         } else {
//             System.out.println(num + " is a Non-Prime number");
//         }

//         sc.close();
//     }
// }

// import java.util.*;
// public class Day2{
// public static void main (String args[]){
//     Scanner sc = new Scanner(System.in);
//     int num=sc.nextInt();
//     int  count=0;
//     for(int i=2;i<=Math.sqrt(num);i++)
//         {
//             if(num%i==0)
//                 count++;
//         } 
//         if(count==0)
//             System.out.println("Prime");
//         else
//             System.out.println("not Prime");
// }
// }


// import java.util.*;

// public class Day2 {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int num = sc.nextInt();
//         int count = 0;

//         System.out.print("Divisors: ");
//         for (int i = 1; i <= Math.sqrt(num); i++) {
//             if (num % i == 0) {
//                 System.out.print(i + " ");
//                 count++;
//                 if (i != num / i) {
//                     System.out.print((num / i) + " ");
//                     count++;
//                 }
//             }
//         }

//         System.out.println("\nDivisor count: " + count);

//         if (count == 2) {
//             System.out.println(num + " is a Prime number");
//         } else {
//             System.out.println(num + " is a Non-Prime number");
//         }

//         sc.close();
//     }
// }

// import java.util.*;
// public class Day2 {
//     public static void main(String[] args)
//     {
//         Scanner sc = new Scanner(System.in);
//         int b=0;
//         int a = sc.nextInt();
//         for(int i=2;i<=a;i++){
//           if(a%i==0){
//             b++;
//             System.out.println(i);
//           }
//           else
//           continue;
//         }
//         if(b==1)
//         System.out.println("Prime");
//         else
//         System.out.println("Not prime");
//     }
// }

// import java.util.*;
// class Day2
// {
//     public static int reverse(int n)
//     {
//         int rev=0;
//         while(n!=0){
//             rev=rev*10+(n%10);
//             n=n/10;
//         }
//         return rev;
//     }
//     public static void main(String arg[]){
//         Scanner sc=new Scanner(System.in);
//         int num=sc.nextInt();
//         int sq=num*num;
//         int r=reverse(num);
//         int sqr=r*r;
//         int r1=reverse(sqr);
//         if(r1==sq)
//             System.out.println("Adam number");
//         else
//             System.out.println("not Adam number");
//     }
// }

// import java.util.*;

// public class Day2 {
//     static boolean isPrime(int n) {
//         if (n <= 1) return false;
//         for (int i = 2; i * i <= n; i++) {
//             if (n % i == 0) return false;
//         }
//         return true;
//     }
//     static String getPrimes(int start, int end) {
//         String result = "";
//         for (int i = start; i <= end; i++) {
//             if (isPrime(i)) {
//                 result += i + " ";
//             }
//         }
//         return result;
//     }
//      public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int start = sc.nextInt();
//         int end = sc.nextInt();
//         String primes = getPrimes(start, end);
//         System.out.println(primes);
//     }
// }