import java.util.*;
public class CalculatePowers {
    int calculatePower(int base, int exponent){

        int result=1;
        for(int i=1; i<=exponent; i++){
            result= result*base;
        }
          return result;

    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter base:");
        int base=sc.nextInt();
        System.out.print("Enter exponent:");
         int exponent=sc.nextInt();

        CalculatePowers obj = new CalculatePowers();
         int Power=obj.calculatePower(base, exponent);
         System.out.println("Output: "+Power);
    }



}