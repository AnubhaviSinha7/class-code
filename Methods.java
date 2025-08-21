import java.util.Scanner;

public class Methods {

    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     System.out.println("Enter the number:"); 
    //     int n = sc.nextInt();

    //     // Call method and store result
    //     if (isArmstrong(n)) {
    //         System.out.println("It is an Armstrong number");
    //     } else {
    //         System.out.println("It is not an Armstrong number");
    //     }

    //     sc.close();
    // }

    // static boolean isArmstrong(int num) {
    //     int result = 0;
    //     int original = num;
    //     while (num != 0) {
    //         int digit = num % 10;
    //         result += digit * digit * digit;
    //         num = num / 10;
    //     }
    //     return original == result;
    // }

    // public static void main(String[]args){
    //     Scanner sc=new Scanner (System.in);
    //     System.out.println("Enter the number");
    //     int n=sc.nextInt();
    //     if (isPalindrome(n)){
    //         System.out.println("It is a palindrome");
    //     }else{
    //         System.out.println("It is not a palindrome");
    //     }
    //     sc.close();
    // }
    // static boolean isPalindrome(int num) {
    //     int originalNum = num;
    //     int rev = 0;
        
    //     while (num != 0) {
    //         int digit = num % 10;
    //         rev = rev * 10 + digit;
    //         num = num / 10;
    //     }
        
    //     return originalNum == rev;
    // }
      


    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     System.out.println("Enter the number");
    //     int n = sc.nextInt();

    //     if (isPrime(n)) {
    //         System.out.println("It is a prime");
    //     } else {
    //         System.out.println("It is not a prime");
    //     }
    // }

    // static boolean isPrime(int num) {
    //     if (num <= 1) {
    //         return false;
    //     }

    //     int count = 0;
    //     for (int i = 1; i <= num; i++) {
    //         if (num % i == 0) {
    //             count++;
    //         }
    //     }
    //     return count == 2;
    // }

    
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter the number of terms: ");
//         int n = sc.nextInt();

//         FibonacciSeries obj = new FibonacciSeries(); // create object
//         obj.printFibonacci(n); // method call

//         sc.close();
//     }

    
//     void printFibonacciSeries(int n) {
//         int first = 0, second = 1;

//         System.out.print("Fibonacci Series: ");
//         if (n >= 1) System.out.print(first + " ");
//         if (n >= 2) System.out.print(second + " ");

//         for (int i = 3; i <= n; i++) {
//             int next = first + second;
//             System.out.print(next + " ");
//             first = second;
//             second = next;
//         }
//     }

//Q1. Create a class StudentInfo with a method displayInfo() that prints your name, age, and grade.

            // void StudentInfo(){
            //     System.out.println("Name: Aman Sharma ");
            //     System.out.println("AGE : 16");
            //     System.out.println("Grade : 10th");
            // }
            // public static void main(String[] args){
            //     Methods Student= new Methods();
            //     Student.StudentInfo();
                
            // }

//Q2. Create a class Calculator with a method addNumbers() that adds two numbers and prints the result.
            
        // void addNumbers(){
        //     Scanner sc=new Scanner(System.in);
        //     System.out.println("Enter first number");
        //     int num1=sc.nextInt();
        //     System.out.println("Enter second number ");
        //     int num2=sc.nextInt();
        //     int c=num1+num2;
        //     System.out.println("Sum of given number is:"+c);
            
        // }
        // public static void main(String[]args){
        //     Methods sum =new Methods();
        //     sum.addNumbers();
             

        // }
//Q3. Create a class Greeting with a method sayHello() that takes your name as a parameter and prints:
        // void sayHello(){
        //     Scanner sc=new Scanner(System.in);
        //     System.out.println("Enter name");
        //     String name=sc.nextLine();
        //     System.out.println("Hello,"+name+"!Welcome to Java programming");

            
        // }
        //  public static void main(String[]args){
        //     Methods name =new Methods();
        //     name.sayHello();
        //  }    
        
        // void CalculateArea(){
        //     Scanner sc=new Scanner(System.in);
        //     System.out.println("enter radius");
        //     double radius=sc.nextDouble();
        //     double pie=3.14;
        //     double area=pie*radius*radius;

        //     System.out.println("Area of circle: "+area);

        // }
        // public static void main(String[]args){
        //     Methods Circle=new Methods();
        //     Circle.CalculateArea();
            
        // }

        
        // public static void displayInfo(String name, int age) {
        //         if(name.length()<50&&age<120){
        //                 System.out.println("Hello "+ name+",you are "+age+" years old");
        //         }else{
        //                 System.out.println("Invalid");
        //         }
        
                

        // }
        // public static void main(String[] args) {
                
        //         Scanner sc=new Scanner(System.in);
        //         System.out.println("enter name");
        //         String name=sc.nextLine();
        //         System.out.println("enter age");
        //         int age=sc.nextInt();
        //         displayInfo(name, age);
        // }

        // public static void performOperation(int a,int b){
        //         if((a<-10000 || a>10000) && (b<-10000 || b>10000)){
        //                 System.out.println("out of range");
        //                 return;
        //         }
        //         System.out.println("Sum "+ (a+b));
        //         System.out.println("diff "+ (a-b));
        //         System.out.println("product "+ (a*b));
        //         if(b!=0){
        //                 System.out.println("quotient "+(a/b));
        //         }else{
        //                 System.out.println("invalid");
        //         }
        // }
        // public static void main(String[]args){
        //         Scanner sc=new Scanner(System.in);
        //         Methods m1=new Methods();
        //         int a=sc.nextInt();
        //         int b=sc.nextInt();
        //         performOperation(a, b);
        // }

        // public static void  checkEvenOdd(int n){
        //         if(n>1000000 || n<-1000000){
        //                 System.out.println("out of range");
        //         }
        //         if(n%2==0){
        //                 System.out.println("Even");
        //         }else{
        //                 System.out.println("odd");
        //         }
        // }
        // public static void main(String[] args) {
        //         Scanner sc=new Scanner(System.in);
        //         int n=sc.nextInt();
        //         checkEvenOdd(n);

                
        // }/

        public static void findLargest(int a,int b,int c){
                if((a>1000000||a<-100000) && (b>1000000||b<-1000000) && (c>1000000||c<1000000))
                {
                        System.out.println("out of range");
                }
                if(a>b && a>c){
                        System.out.println(a);

                }if(b>a && b>c){
                        System.out.println(b);

                }else{
                        System.out.println(c);
                }
        }
        public static void main(String[] args) {
                Scanner sc=new Scanner(System.in);
                int a=sc.nextInt();
                int b=sc.nextInt();
                int c=sc.nextInt();
                findLargest(a, b, c);
        }        


}       