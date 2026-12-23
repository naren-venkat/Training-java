// import java.util.*;
// class Bank {
//     int bal;
//     public Bank() {
//         bal = 0;
//     }
//     public Bank(int b) {
//         bal = b;
//     }
//     public void print() {
//         System.out.println("Balance :" + bal);
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         int ch = sc.nextInt();

//         if (ch == 1) {
//             Bank b1 = new Bank();
//             b1.print();
//         }
//         else if (ch == 2) {
//             int b = sc.nextInt();
//             Bank b2 = new Bank(b);
//             b2.print();
//         }
//         else {
//             System.out.println("Invalid choice");
//         }
//         sc.close();
//     }
// }

import java.util.Scanner;
class CourierBooking {
    int packageId;
    double weight;
    boolean expressDelivery;
    double declaredValue;
    public CourierBooking(int packageId,double weight) {
        this.packageId=packageId;
        this.weight=weight;
        this.expressDelivery=false;
        this.declaredValue=0.0;
    }
    public CourierBooking(int packageId,double weight,boolean expressDelivery) {
        this.packageId=packageId;
        this.weight=weight;
        this.expressDelivery=expressDelivery;
        this.declaredValue=0.0;
    }
    public CourierBooking(int packageId,double weight,boolean expressDelivery,double declaredValue){
        this.packageId=packageId;
        this.weight=weight;
        this.expressDelivery=expressDelivery;
        this.declaredValue=declaredValue;
    }
    double calculateCharge(){
        double totalCharge=weight*40.0;
        if (expressDelivery){
            totalCharge+=100.0;
        }
        if (declaredValue>0){
            totalCharge+=declaredValue*0.02;
        }
        return totalCharge;
    }
    void displayBooking(){
        System.out.println(packageId);
        System.out.printf("%.2f%n",calculateCharge());
    }
}
public class Day9{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        if (!sc.hasNextInt()) {
            return;
        }
        int T=sc.nextInt();
        CourierBooking booking=null;
        if (T==1){
            int packageId=sc.nextInt();
            double weight=sc.nextDouble();
            booking=new CourierBooking(packageId,weight);
        } else if (T==2){
            int packageId=sc.nextInt();
            double weight=sc.nextDouble();
            boolean expressDelivery=(sc.nextInt()==1);
            booking=new CourierBooking(packageId,weight,expressDelivery);
        } else if(T==3){
            int packageId=sc.nextInt();
            double weight=sc.nextDouble();
            boolean expressDelivery=(sc.nextInt()==1);
            double declaredValue=sc.nextDouble();
            booking=new CourierBooking(packageId,weight,expressDelivery,declaredValue);
        }
        if (booking!=null){
            booking.displayBooking();
        }
        sc.close();
    }
}