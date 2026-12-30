import java.util.Scanner;
class Division{
 public static void main(String s[]){
 Scanner sc = new Scanner(System.in);
 System.out.print("Enter first number:");
 int a = sc.nextInt();
 System.out.print("Enter second number:");
 int b = sc.nextInt();
 int div = a/b;
 System.out.print("Division="+div);
 sc.close();
 }
 }
