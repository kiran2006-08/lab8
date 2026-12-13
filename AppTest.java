public class AppTest {
    public static void main(String[] args) {
        int a = 1000;
        int b = 20;
        int sum = a + b;

        System.out.println("Value of a: " + a);
        System.out.println("Value of b: " + b);
        System.out.println("Sum: " + sum);
      if(sum == 30){
         System.out.println("Test passed");
    }else{
         throw new RuntimeException("Test Failed");
}
    }
}
