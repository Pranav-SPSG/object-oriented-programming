import java.util.Scanner;
class discount {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("enter the amount:");
double bill = sc.nextDouble();
if (bill > 1000) {
System.out.println("Discount applicable");
} 
else {
System.out.println("Discount not applicable");
}
}
}
