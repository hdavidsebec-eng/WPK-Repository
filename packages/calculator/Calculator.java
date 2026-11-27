public class Calculator {
    public static double calculate(double a, String operator, double b) {
        return switch (operator) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "*" -> a * b;
            case "/" -> a / b;
            default -> throw new IllegalArgumentException("Invalid operator");
        };
    }

    public static void main(String[] args) {
        String expression = String.join("", args);
        String[] parts = expression.split("(?=[+*/-])|(?<=[+*/-])");

        double a = Double.parseDouble(parts[0]);
        String operator = parts[1];
        double b = Double.parseDouble(parts[2]);

        System.out.println(calculate(a, operator, b));
    }
   
}