package tanpadi.calculator;

class Calculator {

    public void calculate(int a, int b) {
        // Hardcoded: Logika langsung ditulis di sini
        // Calculator menentukan sendiri operasinya (Tight Coupling)
        int result = a + b;

        System.out.println("Result: " + result);
    }
}