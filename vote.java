import java.util.Scanner;
class vote {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("enter any age:");
int age = sc.nextInt();
if (age >= 18) {
System.out.println("Eligible to vote");
} 
else {
System.out.println("Not eligible to vote");
}
}
}
