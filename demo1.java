public class demo1 {
    public static void main(String[] args) {
       int a= 9;
       int b= 0;

       methodA(a,b);
    }

    public static void methodA(int a, int b){
        methodB(a,b);
    }

    public static void methodB(int a, int b){
       try {
            System.out.println(a/b);
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
}
