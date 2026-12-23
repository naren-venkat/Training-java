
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

import java.util.*;

public class Day {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s1=sc.nextLine();
        int freq[]=new int[26];
        for(int i=0;i<s1.length();i++){
          char ch=s1.charAt(i);
          freq[ch-'a']++;
        }
        int f=0;
        for(int i=0;i<s1.length();i++){
          char ch=s1.charAt(i);
          if(freq[ch-'a']==1){
            System.out.print(ch+" ");
            System.out.println(i);
            f=1;
            break;
          }
        }
        if(f==0)
        System.out.println(-1);
    }
}