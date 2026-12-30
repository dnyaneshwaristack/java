import java.util.Scanner;
class Subtraction {
 public static void main(String s[]){
 Scanner sc = new Scanner(System.in);
 System.out.print("Enter first number:");
 int a = sc.nextInt();
 System.out.print("Enter second number:");
 int b = sc.nextInt();
 int sub = a-b;
 System.out.print("Subtraction ="+sub);
 sc.close();
 }
 }
