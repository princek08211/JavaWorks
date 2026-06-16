// public class Method{

//     int addNumbers(int a, int b) {
//         int sum = a + b;
//         return sum;   
//     }

//     public static void main(String[] args) {
//         Method obj = new Method();

//         int result = obj.addNumbers(10, 20);  // method call
//         System.out.println("Sum = " + result);
//     }
// }

  // public class Method{
  //   int multinumber(int a, int b){
  //       int multi=a*b;
  //       return multi;
  //   }
  //   public static void main(String[] args) {
  //       Method obj= new Method();
  //       int result =obj.multinumber(22, 33);
  //       System.err.println("multiplication: "+result);
  //   }
  // }

  // java method
  // java mrthod are block of code that perform a specific task. A method allows to reuse code, 
  // improving both efficiency and organization. All method in java  must belong to a class.
  //Method are similar to functions and expose the behavior of objects.

  //. A method allos to write a piece of once and reuse it wherever needed in the program.
  //.This helps keep your code clean, organized, easier to understand and manage.

  //  public class Method{
  //   int multinumber(int a, int b){
  //       int multi=a*b;
  //       return multi;
  //   }
  //   public static void main(String[] args) {
  //       Method obj= new Method();
  //       int result =obj.multinumber(22, 33);
  //       System.err.println("multiplication: "+result);
  //   }
  // }


  // public class Method {
  
  //  public int addnumber(int a, int b){  //  with parameter and with return type 
  //     int sum=a+b;
  //     return sum;

  //   }
  //   public static void main(String[] args) {
  //    Method obj = new Method();
  //     int result=obj.addnumber(45, 70);
  //     System.err.println("sum="+result);
  //   }
  // }

  // public class Method {
  
  //   public int max(int x, int y){
  //     if(x>y){
  //       return x;
  //     }
  //       else{
  //        return y;
        
  //     }
  //   }
  //   public static void main(String[] args) {
  //     Method obj= new Method();
  //     int result=obj.max(10, 55);
  //     System.err.println("max value= "+result);
  //   }
  // }


  // leet code problem no.2235

 //program for static method
// public class Method {

//     static void show(){
//         System.err.println("static method");
//     }
//         public static void main(String [] args){
//             show();
//         }

    
// }


public class Method{
    public int sum(int num1, int num2) {
        return num1 + num2;
    }

    public static void main(String[] args) {
        Method obj = new Method();

        int result = obj.sum(12, 5);

        System.out.println("Sum = " + result);
    }
}