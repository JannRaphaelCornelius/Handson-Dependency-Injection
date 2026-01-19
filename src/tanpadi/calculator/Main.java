package tanpadi.calculator;

public class Main {
    public static void main(String[] args) {
        // Kita tidak bisa menyuntikkan (inject) operasi apa pun
        Calculator calc = new Calculator();

        calc.calculate(5, 3); // Output: Result: 8
    }
}