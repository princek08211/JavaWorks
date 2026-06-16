public class Armstrong {
     

    void checkArmstrong(int num) {

        int original = num, sum = 0;

        while (num > 0) {
            int digit = num % 10;
            sum += digit * digit * digit; 
            num /= 10;  
        }

        if (sum == original) {
            System.out.println(original + " is an Armstrong Number");
        } else {
            System.out.println(original + " is NOT an Armstrong Number");
        }
    }

    public static void main(String[] args) {
        Armstrong obj = new Armstrong();
        obj.checkArmstrong(153);
    }

}