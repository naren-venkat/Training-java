
// import java.util.Scanner;
// public class Main {
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         String s1=sc.nextLine();
//         int left=0;
//         int right=s1.length() - 1;
//         boolean isPalindrome=true;
//         while(left<right) {
//             if (s1.charAt(left) != s1.charAt(right)) {
//             isPalindrome = false;
//             break;
//             }
//             left++;
//             right--;
//         }
//         if (isPalindrome) {
//             System.out.println("Palindrome");
//         } else {
//             System.out.println("Not Palindrome");
//         }
//     }
// }

// import java.util.*;
// public class Day66 {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         String s1=sc.nextLine();
//         int lc=0,uc=0,dc=0,spc=0,sp=0;
//         for(int i=0;i<s1.length();i++){
//           char ch=s1.charAt(i);
//           if(ch>='A' && ch<='Z')
//           uc++;
//           else if(ch>='a' &&ch<='z')
//           lc++;
//           else if(ch>='0' && ch<='9')
//           dc++;
//           else if(ch==' ')
//           spc++;
//           else sp++;
//         }
//         System.out.println(uc+" "+lc+" "+dc+" "+spc+" "+sp);
//     }
// }

// import java.util.*;
// public class Day66 {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         String s1=sc.nextLine();
//         int freq[]=new int[26];
//         for(int i=0;i<s1.length();i++){
//           char ch=s1.charAt(i);
//           freq[ch-'a']++;
//         }
        
//         for(int i=0;i<s1.length();i++){
//           char ch=s1.charAt(i);
//           if(freq[ch-'a']==1){
//             System.out.print(ch+" ");
//             System.out.println(i);
//             System.exit(0);
//           }
//         }
//         System.out.println(-1);
//     }
// }

// import java.util.*;
// public class Day66{
//     static int count=0;
//     static int sum=0;
//     static void inspect(int arr[],int index,int w) {
//         if (index==arr.length) {
//             return;
//         }
//         if (arr[index]>w) {
//             count++;
//             sum+=arr[index];
//         }
//         inspect(arr,index+1,w);
//     }
//     public static void main(String args[]) {
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         int arr[]=new int[n];
//         for (int i=0;i<n;i++) {
//             arr[i]=sc.nextInt();
//         }
//         int w=sc.nextInt();
//         inspect(arr,0,w);
//         System.out.println(count);
//         System.out.println(sum);
//     }
// }

// import java.util.*;
// public class Day66 {
//     public static void main(String args[]) {
//         Scanner sc=new Scanner(System.in);
//         double v=sc.nextDouble();
//         double angle=sc.nextDouble();
//         double h=sc.nextDouble();
//         double g=9.8;
//         double rad=Math.toRadians(angle);
//         double vx=v*Math.cos(rad);
//         double vy=v*Math.sin(rad);
//         double maxHeight=h+(vy*vy)/(2*g);
//         double flightTime=(vy+Math.sqrt(vy*vy+2*g*h))/g;
//         double distance=vx*flightTime;
//         System.out.printf("Maximum Height: %.2f%n",maxHeight);
//         System.out.printf("Flight Time: %.2f%n",flightTime);
//         System.out.printf("Horizontal Distance: %.2f%n",distance);
//     }
// }

// import java.util.*;
// public class Day66 {
//     public static void main(String args[]) {
//         Scanner sc=new Scanner(System.in);
//         String s=sc.nextLine();
//         StringBuilder sb=new StringBuilder();
//         int count=1;
//         for (int i=0;i<s.length();i++) {
//             if (i<s.length()-1&&s.charAt(i)==s.charAt(i+1)){
//                 count++;
//             } else {
//                 sb.append(s.charAt(i));
//                 sb.append(count);
//                 count=1;
//             }
//         }
//         System.out.println(sb);
//     }
// }

import java.util.*;
public class Day66 {
    public static void main(String args[]) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        String arr[]=s.trim().split("\\s+");
        StringBuilder sb=new StringBuilder();
        for (int i=arr.length-1;i>=0;i--) {
            sb.append(arr[i]);
            if(i>0){
                sb.append(" ");
            }
        }
        System.out.println(sb);
    }
}