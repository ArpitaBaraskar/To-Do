public class demo {
    public static void main(String[] args) {
        try {
            // int a = 5;
            // int b = 0;
            // System.out.println(a/b);
            methodA(2, 5);
            
        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed.");
        }

        finally {
            System.out.println("Execution completed.");
        }
        // int a = 5;
        // int b = 0;
        // System.out.println(a/b);

    }
    public static void methodA(int a, int b){
        
    }
}
