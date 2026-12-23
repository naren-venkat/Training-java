// import java.util.*;
// public class Day4 {
//     public static void main(String[] args) {
//       Scanner sc = new Scanner(System.in);
//       int sum = 0,samp=0;
//       System.out.print("Enter the size: ");
//       int n = sc.nextInt();
//       int arr[]=new int[n];
//       System.out.println();
//       for(int i = 0;i<n;i++)
//       arr[i]=sc.nextInt();
//       System.out.println();
//       int lucky = sc.nextInt();
//       for(int i = 0;i<n;i++){
//         samp = arr[i];
//         while(samp>0){
//           int last = samp%10;
//           if(last == lucky){
//           sum=sum+arr[i];
//           samp/=10;
//           }
//           else
//           samp/=10;
//         }
//       }
//       System.out.println("\nAnswer: "+sum);
//     }
// }

// import java.util.*;
// public class Day4 {
//     public static void main(String[] args) {
//       Scanner sc = new Scanner(System.in);
//       int n=sc.nextInt();
//       int arr[]=new int[n];
//       for(int i=0;i<n;i++)
//       arr[i]=sc.nextInt();
//       int min=arr[0],max=arr[0];
//       for(int i=0;i<n;i++){
//         if(arr[i]<min)
//         min=arr[i];
//         else if(arr[i]>max)
//         max=arr[i];
//       }
//       System.out.println(min+" "+max);
//     }
// }

// import java.util.*;
// class Day4 {
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         int arr[]=new int[n];
//         for(int i=0;i<n;i++)
//             arr[i]=sc.nextInt();
//         int k=sc.nextInt();
//         int arr2[]=new int[n];
//         int max=0,mi=0;
//         for(int i=0;i<k;i++){
//             max=Integer.MIN_VALUE;
//             mi=-1;
//             for(int j=0;j<n;j++){
//                 if(arr2[j]==0 && max<arr[j] ){
//                     max=arr[j];
//                     mi=j;
//                 }
//             }
//             arr2[mi]=1;
//             System.out.println(Arrays.toString(arr2));
//         }
//         System.out.println(max);
//   }
// }

// import java.util.*;
// public class Day4 {
//     static void convertToBinary(int n) {
//         if (n == 0) {
//             return;
//         }
//         convertToBinary(n / 2);
//         System.out.print(n % 2);
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();

//         if (n == 0) {
//             System.out.println(0);
//         } else {
//             convertToBinary(n);
//         }
//         sc.close();
//     }
// }

// import java.util.*;
// public class Day4 {
//     static int[] dp = new int[46];
//     static int countWays(int n) {
//         if (n == 0 || n == 1) {
//             return 1;
//         }
//         if (dp[n] != 0) {
//             return dp[n];
//         }
//         dp[n] = countWays(n - 1) + countWays(n - 2);
//         return dp[n];
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         System.out.println(countWays(n));
//         sc.close();
//     }
// }