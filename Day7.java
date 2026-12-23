// import java.util.*;
// public class Day7 {
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         String s=sc.nextLine();
//         int i=0,j=0,len=s.length();
//         String res= "",temp="";
//         while(j<len){
//             char ch=s.charAt(j);
//             if (ch>='0' && ch<='9') {
//                 int lt=temp.length();
//                 if(lt==0 && j<len) {
//                     temp=temp+s.substring(i, j);
//                 } else {
//                     int n=0;
//                     while(j<len && ch>='0' && ch<='9'){
//                         n=n*10+(ch-'0');
//                         j++;
//                         if(j<len)
//                             ch=s.charAt(j);
//                     }
//                     while(n>0) {
//                         res=res+temp;
//                         n--;
//                     }
//                     i=j;
//                     temp="";
//                 }
//             } else {
//                 j++;
//             }
//         }
//         System.out.println(res);
//     }
// }

// import java.util.*;
// public class Day7{
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         String s=sc.next();
//         int i=0;
//         int j=0;
//         int len=s.length();
//         String res="",temp="";
//         while(j<len){
//           char ch=s.charAt(j);
//           if(ch>='0' && ch<='9'){
//            int lt=temp.length();
//             if(lt==0 && j<len)
//             temp=temp+s.substring(i,j);
//             else{
//               int n=0;
//               int ch1=s.charAt(j);
//               while(j<len && ch1>='0' && ch1<='9'){              
//                 n=n*10+(ch1-'0');
//                 j++;
//                 if(j<len)
//                 ch1=s.charAt(j);
//               }
//               while(n>0){
//                 res=res+temp;
//                 n--;
//               }
//               i=j;
//               temp="";       
//             }
//           }
//           else
//           j++;
//         }
//         System.out.println(res);
//     }
// }

// import java.util.Scanner;
// public class Day7{
//     public static void main(String[] args) {
//         Scanner scanner = new Scanner(System.in);
//         String input = scanner.nextLine().toLowerCase();
//         boolean[] found = new boolean[26];
//         int letterCount = 0;
//         for (char ch : input.toCharArray()) {
//             if (ch >= 'a' && ch <= 'z') {
//                 int index = ch - 'a';
//                 if (!found[index]) {
//                  found[index] = true;
//                  letterCount++;
//                 }
//             }
//         }
//         if (letterCount==26) {
//             System.out.println("Pangram");
//         } else {
//             System.out.println("Not a pangram");
//         }
//     }
// }

// import java.util.*;
// public class Day7 {
//     public static void main(String[] args) {
//       Scanner sc=new Scanner(System.in);
//       String a=sc.next();
//       String b=sc.next();
//       int freq[]=new int[256];
//       if(a.length()!=b.length())
//       System.out.println("No Anagram");
//       else{
//         for(int i=0;i<a.length();i++){
//           freq[a.charAt(i)]++;
//           freq[a.charAt(i)]--;
//         }
//         for(int i=0;i<256;i++){
//           if(freq[i]!=0){
//             System.out.println("not Anagram");
//             System.exit(0);
//           }
//         }
//         System.out.println("anagram");
//       }
//   }
// }

// import java.util.*;
// public class Day7{
//     public static void main(String[] args) {
//       Scanner sc=new Scanner(System.in);
//       String a=sc.nextLine();
//       int freq[]=new int [26];
//       for(int i=0;i<a.length();i++){
//         freq[a.charAt(i)-'a']++;        
//       }
//       int count=0,ind=0;
//       for(int i=0;i<26;i++){
//         if(freq[i]%2!=0){
//           count++;
//           ind=i;
//         }
//       }
//         if(count<=1){
//           String mid="",st="",end="";
//           if(count==1){
//           mid=mid+(char)(97+ind);
//           freq[ind]--;
//           }
//           for(int i=0;i<26;i++){
//             if(freq[i]!=0){
//               int n=freq[i]/2;
//               while(n>0){
//                 st=st+(char)(97+i);
//                 end=(char)(97+i)+end;
//                 n--;
//               }
//             }
//           }
//           String res=(st+mid+end);
//           System.out.println(res);
//         }
//         else
//         System.out.println("Not Posible.");
//   }
// }

//home work
import java.util.*;
public class Day7{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        int count30=0;
        int count50=0;
        int count100=0;
        int total=0;
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            if(arr[i]<=2){
                count30++;
                total+=30;
            }
            else if(arr[i]<=5){
                count50++;
                total+=50;
            }
            else {
                count100++;
                total+=100;
            }
        }
        System.out.println(count30+" "+count50+" "+count100);
        System.out.println(total);
        sc.close();
    }
}
