// import java.util.Scanner;

// class Day6 {
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         for (int i = 0; i < n; i++) 
//          arr[i] = sc.nextInt();
//         int max=0;
//         for(int i=0;i<n;i++){
//           if(arr[i]>max)
//           max=arr[i];
//         }
//         int freq[]=new int[max+1];
//         for(int i=0;i<n;i++)
//         freq[arr[i]]++;
//         int fm=0,mc=0,mi=0;
//         for(int i=0;i<max+1;i++){
//         if(fm<freq[i]){
//         fm=freq[i];
//         mi=i;
//         }
//         if(fm==freq[i])
//         mc++;
//         }
//         if(mc>1 && freq[mi]>n/2)
//           System.out.println(mi);
//         else
//           System.out.println("No Majority");
        
//     }
// }

// import java.util.*;

// public class Day6 {
//     public static void main(String args[]) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[][] = new int[n][n];
//         for (int i = 0; i < n; i++) {
//             for (int j = 0; j < n; j++) {
//                 arr[i][j] = sc.nextInt();
//             }
//         }
//         int ls = 0, us = 0;
//         for (int i = 0; i < n; i++) {
//             for (int j = 0; j < n; j++) {
//                 if (i < j)
//                     us = us + arr[i][j];
//                 else if (i > j)
//                     ls = ls + arr[i][j];
//             }
//         }
//         System.out.println("upper sum:" + us);
//         System.out.println("Lower sum:" + ls);
//     }
// }

// import java.util.Scanner;
// class Day6{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int r = sc.nextInt();
//         int c = sc.nextInt();
//         int arr[][] = new int[r][c];
//         for (int i = 0; i < r; i++) {
//             for (int j = 0; j < c; j++) {
//                 arr[i][j] = sc.nextInt();
//             }
//         }
//         for (int j = 0; j < c; j++) {
//             for (int i = 0; i < r; i++) {
//                 System.out.print(arr[i][j] + " ");
//             }
//             System.out.println();
//         }
//     }
// }

// import java.util.*;
// public class Day6 {
//   static int row,col;
//   public static void process(int arr[][],int i,int j){
//     if(i<0 || j<0 || i>=row || j>=col || arr[i][j]==0){
//       return;
//     }
//     arr[i][j]=0;
//     process(arr,i+1,j);
//     process(arr,i+1,j+1);
//     process(arr,i+1,j-1);
//     process(arr,i-1,j);
//     process(arr,i+1,j+1);
//     process(arr,i+1,j-1);
//     process(arr,i,j+1);
//     process(arr,i+1,j+1);
//     process(arr,i-1,j+1);
//     process(arr,i,j-1);
//     process(arr,i+1,j+1);
//     process(arr,i-1,j+1);
//   }
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         int count=0;
//         row=sc.nextInt();
//         col=sc.nextInt();
//         int arr[][]=new int[row][col];
//         for(int i=0;i<row;i++){
//           for(int j=0;j<col;j++){
//             arr[i][j]=sc.nextInt();
//           }
//         }
//         for(int i=0;i<row;i++){
//           for(int j=0;j<col;j++){
//            if(arr[i][j]==1){
//             count++;
//             process(arr,i,j);
//            }
//           }
//         }
//         System.out.println(count);
//     }
// }

// import java.util.*;
// public class Day6 {
//   static int row,col;
//   public static void process(int arr[][],int i,int j,int row,int col){
    
//   }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int fresh=0,min=0;
//         int n=sc.nextInt();
//         int m=sc.nextInt();
//         int arr[][]=new int[n][m];
//         for(int i=0;i<n;i++){
//           for(int j=0;j<m;j++){
//             arr[i][j]=sc.nextInt();
//           if(arr[i][j]==1)
//           fresh++;
//           }
//         }
//         if(fresh==0)
//         System.out.println(min);
//         else{
//           boolean rotten=true;
//           while(rotten){
//             rotten=false;
//             for(int i=0;i<n;i++){
//               for(int j=0;j<m;j++){
//                 if(arr[i][j]==2){
//                   if(i+1>=0 && arr[i+1][j]==1){
//                     arr[i+1][j]=3;
//                     fresh--;
//                     rotten=true;
//                   }
//                   if(i-1>=0 && arr[i-1][j]==1){
//                     arr[i-1][j]=3;
//                     fresh--;
//                     rotten=true;
//                   }
//                   if(j+1>=0 && arr[i][j+1]==1){
//                     arr[i][j+1]=3;
//                     fresh--;
//                     rotten=true;
//                   }           
//                   if(j-1>=0 && arr[i][j-1]==1){
//                     arr[i][j-1]=3;
//                     fresh--;
//                     rotten=true;
//                   }
//                 }
//               }
//             }
//             for(int i=0;i<n;i++){
//               for(int j=0;j<m;j++){
//                 if(arr[i][j]==3){
//                   arr[i][j]=2;
//                 }
//               }
//             }
//             if(rotten)
//             min++;
//           }
//           if(fresh==0)
//           System.out.println(min);
//           else
//           System.out.println("-1");
//         }
//     }
// }

//home work

// import java.util.*;
// public class Day6 {
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         int[] arr=new int[n];
//         int[] ans=new int[n];
//         Stack<Integer> st = new Stack<>();
//         for (int i=0;i<n;i++) {
//             arr[i]=sc.nextInt();
//         }
//         for (int i=0;i<n;i++) {
//             while (!st.isEmpty() && arr[i]>arr[st.peek()]) {
//                 int index=st.pop();
//                 ans[index]=i-index;
//             }
//             st.push(i);
//         }
//         for (int i=0;i<n;i++) {
//             System.out.print(ans[i]+" ");
//         }
//         sc.close();
//     }
// }


// import java.util.*;
// public class Day6 {
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         int[] arr=new int[n];
//         for (int i=0;i<n;i++) {
//             arr[i]= sc.nextInt();
//         }
//         int left=0;
//         int right=n-1;
//         long maxArea = 0;
//         while(left<right) {
//             long height=Math.min(arr[left],arr[right]);
//             long width=right-left;
//             long area=height*width;
//             maxArea=Math.max(maxArea,area);
//             if(arr[left]<arr[right]) {
//                 left++;
//             } else {
//                 right--;
//             }
//         }
//         System.out.println(maxArea);

//         sc.close();
//     }
// }

// import java.util.*;
// public class Day6 {
//     public static boolean canShip(int[] arr,int n,int d,long capacity) {
//         int days=1;
//         long sum=0;
//         for (int i=0;i<n;i++) {
//             if (sum+arr[i]>capacity) {
//                 days++;
//                 sum=arr[i];
//             } else {
//                 sum+=arr[i];
//             }
//         }
//         return days<=d;
//     }
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         int d=sc.nextInt();
//         int[] arr=new int[n];
//         long low=0;
//         long high=0;
//         for (int i=0;i<n;i++) {
//             arr[i]=sc.nextInt();
//             low=Math.max(low,arr[i]);
//             high+=arr[i];
//         }
//         long ans=high;
//         while (low <= high) {
//             long mid=low+(high-low)/2;
//             if(canShip(arr,n,d,mid)) {
//                 ans=mid;
//                 high=mid-1;
//             } else {
//                 low=mid+1;
//             }
//         }
//         System.out.println(ans);
//         sc.close();
//     }
// }

import java.util.Scanner;

public class Day6 {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int r=in.nextInt();
        int c=in.nextInt();
        int[][] a=new int[r][c];
        for (int i=0;i<r;i++) {
            for (int j=0;j<c;j++) {
                a[i][j]=in.nextInt();
            }
        }
        int top=0,bottom=r-1;
        int left=0,right=c-1;
        boolean first=true;
        while(top<=bottom && left<=right) {
            for(int j=left;j<=right;j++){
                if(!first) 
                    System.out.print(" ");
                System.out.print(a[top][j]);
                first=false;
            }
            top++;
            for (int i=top;i<=bottom;i++) {
                if(!first) System.out.print(" ");
                System.out.print(a[i][right]);
                first = false;
            }
            right--;
            if (top<=bottom) {
                for(int j = right; j >= left; j--) {
                    if (!first) System.out.print(" ");
                    System.out.print(a[bottom][j]);
                    first = false;
                }
                bottom--;
            }

            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    if (!first) System.out.print(" ");
                    System.out.print(a[i][left]);
                    first = false;
                }
                left++;
            }
        }
        System.out.println();
    }
}
