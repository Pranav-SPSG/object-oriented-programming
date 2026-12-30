import java.util.Scanner;
class number {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("enter any number:");
int num = sc.nextInt();
if (num > 0) {
System.out.println("Positive");
} 
else if (num < 0) {
System.out.println("Negative");
} 
else {
System.out.println("Zero");
}
}
}
