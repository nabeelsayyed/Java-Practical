class Loops {
    public static void main(String[] args) {
        int n = 5;
        int factorial = 1;

        // For loop to calculate factorial
        for (int i = 1; i <= n; i++) {
            factorial *= i;
        }
        System.out.println("Factorial of " + n + " is: " + factorial);

        // While loop to print numbers 1 to 5
        System.out.print("Numbers 1 to 5: ");
        int j = 1;
        while (j <= 5) {
            System.out.print(j + " ");
            j++;
        }
        System.out.println();
    }
}
