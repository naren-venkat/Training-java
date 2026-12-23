// 

// import java.util.*;
// class ElectricityBill {
//     int consumerId;
//     String consumerName;
//     int unitsConsumed;
//     void setDetails(int id,String name,int units) {
//         consumerId=id;
//         consumerName=name;
//         unitsConsumed=units;
//     }
//     double calculateBill() {
//         double bill=50;
//         if (unitsConsumed<=100) {
//             bill=bill+(unitsConsumed*2);
//         }
//         else if(unitsConsumed<=200) {
//             bill=bill+(100*2);
//             bill=bill+((unitsConsumed-100)*3);
//         }
//         else{
//             bill=bill+(100*2);
//             bill=bill+(100*3);
//             bill=bill+((unitsConsumed-200)*5);
//         }
//         return bill;
//     }
//     void displayBill(){
//         System.out.println(consumerId+" "+consumerName);
//         System.out.printf("%.2f%n",calculateBill());
//     }
// }
// public class Day8{
//     public static void main(String[] args){
//         Scanner sc=new Scanner(System.in);
//         int id=sc.nextInt();
//         String name=sc.next();
//         int units=sc.nextInt();
//         ElectricityBill obj=new ElectricityBill();
//         obj.setDetails(id,name,units);
//         obj.displayBill();
//     }
// }

// import java.util.*;
// class ElectricityBill {
//     int consumerId;
//     String consumerName;
//     int unit;
//     void setDetails(int id,String name,int units) {
//         consumerId=id;
//         consumerName=name;
//         unit=units;
//     }
//     double calculateBill() {

//         if(unit>200)
//         {
//             unit=unit-200;
//             tot=tot+()
//         }
//     }

//consructor
// import java.util.*;
// class Sample
// {
// int no,u;
// String n;
// public Sample(int no1,String n1,int u1)
// {
// no=no1;
// n=n1;
// u=u1;
// }
// public double calculateBill()
// {
// double tot=0;
// if(u>200)
// {
// u=u-200;
// tot=tot+(u*5)+550;
// }
// else if(u<=200 && u>=101)
// {
// u=u-100;
// tot=tot+(u*3)+250;
// }
// else
// {
// tot=tot+(u*2)+50;
// }
// return tot;
// }
// public void displayBill()
// {
// System.out.println(no+" "+n);
// System.out.printf("%.2f",calculateBill());
// }
// public static void main(String arg[])
// {
// Scanner sc=new Scanner(System.in);
// int num=sc.nextInt();
// String name=sc.next();
// int unit=sc.nextInt();
// Sample s1=new Sample(num,name,unit);

// s1.displayBill();
// }}

//static keyword

// import java.util.*;
// class Sample
// {
// int no,u;
// String n;
// public Sample(int no1,String n1,int u1)
// {
// no=no1;
// n=n1;
// u=u1;
// }
// public double calculateBill()
// {
// double tot=0;
// if(u>200)
// {
// u=u-200;
// tot=tot+(u*5)+550;
// }
// else if(u<=200 && u>=101)
// {
// u=u-100;
// tot=tot+(u*3)+250;
// }
// else
// {
// tot=tot+(u*2)+50;
// }
// return tot;
// }

// public static void main(String arg[])
// {


// Sample1.displayBill();
// }}
// class Sample1
//     {
//         public static void displayBill()
// {
//     Scanner sc=new Scanner(System.in);
// int num=sc.nextInt();
// String name=sc.next();
// int unit=sc.nextInt();
// Sample s1=new Sample(num,name,unit);
// System.out.println(s1.no+" "+s1.n);
// System.out.printf("%.2f",s1.calculateBill());
// }
// }

//Concepts: Method overloading, compile-time polymorphism, method return values and mathematical calculations.
// import java.util.*;
// class ManufacturingEstimator {
//     double getMaterialRate(int material) {
//         switch(material){
//             case 1:
//                 return 5;
//             case 2:
//                 return 8;
//             case 3:
//                 return 12;
//             default:
//                 return 0;
//         }
//     }
//     double calculateCost(int side,int material){
//         double area=side*side;
//         return area*getMaterialRate(material);
//     }
//     double calculateCost(int length,int breadth,int material) {
//         double area=length*breadth;
//         return area*getMaterialRate(material);
//     }
//     double calculateCost(double radius,int material) {
//         double area=Math.PI*radius*radius;
//         return area*getMaterialRate(material);
//     }
// }
// public class Day8 {
//     public static void main(String[] args){
//         Scanner sc=new Scanner(System.in);
//         ManufacturingEstimator obj=new ManufacturingEstimator();
//         int n=sc.nextInt();
//         double total=0;
//         for (int i=0;i<n;i++) {
//             int shape=sc.nextInt();
//             double cost=0;
//             switch(shape){
//                 case 1:
//                     int side=sc.nextInt();
//                     int material1=sc.nextInt();
//                     cost=obj.calculateCost(side,material1);
//                     break;
//                 case 2:
//                     int length=sc.nextInt();
//                     int breadth=sc.nextInt();
//                     int material2=sc.nextInt();
//                     cost=obj.calculateCost(length,breadth,material2);
//                     break;
//                 case 3:
//                     double radius=sc.nextDouble();
//                     int material3=sc.nextInt();
//                     cost=obj.calculateCost(radius,material3);
//                     break;
//             }
//             System.out.printf("%.2f%n",cost);
//             total+=cost;
//         }
//         System.out.printf("%.2f%n",total);
//         sc.close();
//     }
// }

//homework
// import java.util.*;
// class TravelExpense{
//     double calculateExpense(int distance) {
//         return distance*12;
//     }
//     double calculateExpense(int distance,int days){
//         return(distance*12)+(days*1500);
//     }
//     double calculateExpense(int distance,int days,int persons) {
//         return(distance*12)+(days*1500)
//                 + (days*persons*500);
//     }
//     double calculateDiscount(double amount) {
//         if (amount>=10000) {
//             return amount*0.10;
//         }
//         return 0;
//     }
//     double calculateFinalAmount(double amount) {
//         return amount -calculateDiscount(amount);
//     }
// }
// public class Day8{
//     public static void main(String[] args){
//         Scanner sc=new Scanner(System.in);
//         int t=sc.nextInt();
//         TravelExpense obj=new TravelExpense();
//         double amount=0;
//         switch (t) {
//             case 1:
//                 int distance=sc.nextInt();
//                 amount=obj.calculateExpense(distance);
//                 break;
//             case 2:
//                 distance=sc.nextInt();
//                 int days=sc.nextInt();
//                 amount=obj.calculateExpense(distance,days);
//                 break;
//             case 3:
//                 distance=sc.nextInt();
//                 days=sc.nextInt();
//                 int persons=sc.nextInt();
//                 amount=obj.calculateExpense(distance,days,persons);
//                 break;
//         }
//         double discount=obj.calculateDiscount(amount);
//         double finalAmount=obj.calculateFinalAmount(amount);
//         System.out.printf("%.2f%n",amount);
//         System.out.printf("%.2f%n",discount);
//         System.out.printf("%.2f%n",finalAmount);
//         sc.close();
//     }
// }


//2


// import java.util.*;
// class Warehouse{
//     private int capacity;
//     private int currentStock;
//     private int successfulDeliveries;
//     private int rejectedDeliveries;
//     Warehouse(int capacity,int currentStock) {
//         this.capacity=capacity;
//         this.currentStock=currentStock;
//         this.successfulDeliveries=0;
//         this.rejectedDeliveries=0;
//     }
//     int getAvailableSpace(){
//         return capacity-currentStock;
//     }
//     boolean addStock(int quantity){
//         if (quantity<=getAvailableSpace()) {
//             currentStock+=quantity;
//             successfulDeliveries++;
//             return true;
//         }
//         rejectedDeliveries++;
//         return false;
//     }
//     boolean addStock(int boxes,int productsPerBox){
//         long total=(long) boxes*productsPerBox;
//         if (total<=getAvailableSpace()){
//             currentStock+=(int)total;
//             successfulDeliveries++;
//             return true;
//         }
//         rejectedDeliveries++;
//         return false;
//     }
//     boolean addStock(int[] quantities) {
//         long total=0;
//         for (int q:quantities) {
//             total+=q;
//         }
//         if (total<=getAvailableSpace()){
//             currentStock+=(int)total;
//             successfulDeliveries++;
//             return true;
//         }
//         rejectedDeliveries++;
//         return false;
//     }
//     void displaySummary() {
//         System.out.println(currentStock);
//         System.out.println(getAvailableSpace());
//         System.out.println(successfulDeliveries+" "+rejectedDeliveries);
//     }
// }
// public class Day8{
//     public static void main(String[] args){
//         Scanner sc=new Scanner(System.in);
//         int capacity=sc.nextInt();
//         int currentStock=sc.nextInt();
//         Warehouse obj=new Warehouse(capacity,currentStock);
//         int n=sc.nextInt();
//         for (int i=0;i<n;i++) {
//             int type=sc.nextInt();
//             boolean result=false;
//             switch(type){
//                 case 1:
//                     int quantity=sc.nextInt();
//                     result=obj.addStock(quantity);
//                     break;
//                 case 2:
//                     int boxes=sc.nextInt();
//                     int productsPerBox=sc.nextInt();
//                     result=obj.addStock(boxes,productsPerBox);
//                     break;
//                 case 3:
//                     int k=sc.nextInt();
//                     int[] quantities=new int[k];
//                     for (int j=0;j<k;j++){
//                         quantities[j]=sc.nextInt();
//                     }
//                     result=obj.addStock(quantities);
//                     break;
//             }
//             if(result){
//                 System.out.println("Accepted");
//             } else {
//                 System.out.println("Rejected");
//             }
//         }
//         obj.displaySummary();
//         sc.close();
//     }
// }

//3

import java.util.*;
class Candidate{
    String candidateName;
    double finalScore;
    Candidate(String candidateName, double finalScore) {
        this.candidateName=candidateName;
        this.finalScore=finalScore;
    }
}
class RecruitmentEvaluator{
    double evaluate(int technical){
        return technical;
    }
    double evaluate(int technical,int communication){
        return (technical*0.70)+(communication*0.30);
    }
    double evaluate(int technical,int communication,int practical) {
        return (technical*0.50)
                +(communication*0.20)
                +(practical*0.30);
    }
    double evaluate(Candidate[] candidates){
        double total=0;
        for (int i=0;i<candidates.length;i++){
            total+=candidates[i].finalScore;
        }
        return total/candidates.length;
    }
    String determineStatus(double score){
        if(score>=85){
            return "Excellent";
        } else if(score>=70){
            return "Selected";
        } else if(score>=50){
            return "Waiting List";
        }else{
            return "Rejected";
        }
    }
}
public class Day8{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        RecruitmentEvaluator obj=new RecruitmentEvaluator();
        int t=sc.nextInt();
        double score=0;
        switch(t){
            case 1:
                int technical=sc.nextInt();
                score=obj.evaluate(technical);
                break;
            case 2:
                technical=sc.nextInt();
                int communication=sc.nextInt();
                score=obj.evaluate(technical,communication);
                break;
            case 3:
                technical=sc.nextInt();
                communication=sc.nextInt();
                int practical=sc.nextInt();
                score=obj.evaluate(technical,communication,practical);
                break;
            case 4:
                int n=sc.nextInt();
                Candidate[] candidates=new Candidate[n];
                for (int i=0;i<n;i++){
                    String name=sc.next();
                    double finalScore=sc.nextDouble();
                    candidates[i]=new Candidate(name,finalScore);
                }
                score=obj.evaluate(candidates);
                break;
        }
        System.out.printf("%.2f%n",score);
        System.out.println(obj.determineStatus(score));
        sc.close();
    }
}
