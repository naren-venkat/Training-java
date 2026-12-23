
// import java.util.*;
// public class Day5 {
//     public static void main(String[] args) {
//       Scanner sc = new Scanner(System.in);
//       int n = sc.nextInt();
//       int arr[] = new int[n];
//       int sum=0,lmax=0,rmax=0,min=0;
//       for(int i=0;i<n;i++){
//       arr[i]=sc.nextInt();
//       }
//       for(int i=1;i<n-1;i++){
//         lmax=arr[i-1];
//         rmax=arr[i+1];
//         for(int j=i-1;j>=0;j--){
//           if(arr[j]>lmax)
//           lmax=arr[j];
//         }
//         for(int j=i+1;j<n;j++){
//           if(arr[j]>rmax)
//           rmax=arr[j];
//       }
//       min = Math.min(lmax,rmax);
//       if((min-arr[i])>0)
//       sum=sum+(min-arr[i]);
//     System.out,println(min-arr[i]);

//     }
//     System.out.println(sum);
// }
// }


// import java.util.Scanner;
// public class Day5 {
//     public static void main(String[] args) {
//    Scanner sc = new Scanner(System.in);
//    int n = sc.nextInt();
//    int[] arr = new int[n];
//    for (int i = 0; i < n; i++) {
//    arr[i] = sc.nextInt();
//     }
//    int[] left = new int[n];
//    int[] right = new int[n];
//    left[0] = arr[0];
//    for (int i = 1; i < n; i++) {
//    left[i] = Math.max(left[i - 1], arr[i]);
//     }
//    right[n - 1] = arr[n - 1];
//    for (int i = n - 2; i >= 0; i--) {
//    right[i] = Math.max(right[i + 1], arr[i]);
//     }
//    int result = 0;
//    for (int i = 0; i < n; i++) {
//    result = result + Math.min(left[i], right[i]) - arr[i];
//    }
//    System.out.println(result);
//    sc.close();
//     }
// }

// import java.util.*;
// public class  Day5{
//     public static void main (String args[]){
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         int arr[]=new int[n];
//     }
// }