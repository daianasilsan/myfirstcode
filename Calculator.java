public class Calculadora {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double num1, num2;

        System.out.println("Enter the first number:");
        num1 = input.nextDouble();

        System.out.println("Enter the second number:");
        num2 = input.nextDouble();

        double sum = num1 + num2;
        double sub = num1 - num2;
        double mult = num1 * num2;
        double div = num1 / num2;

        System.out.println("Sum: " + sum);
        System.out.println("Subtraction: " + sub);
        System.out.println("Multiplication: " + mult);

        if (num2 != 0) {
            System.out.println("Division: " + div);
        } else {
            System.out.println("Division: cannot divide by zero");
        }
    }
}
