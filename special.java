import java.util.Scanner;
class special {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("enter any number:");
int num = sc.nextInt();
int temp = num;
int sum = 0;
while (temp > 0) {
int digit = temp % 10;
sum = sum + digit;
temp = temp / 10;
}
if (sum % 2 == 0) {
System.out.println("Special Number");
}
else {
System.out.println("Not a Special Number");
}
}
}
