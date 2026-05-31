
// =========================================================
// Core Java Exercises Index File
// All Tasks Combined with Task Count Comments
// =========================================================

import java.util.*;
import java.io.*;

public class JavaExercisesIndex {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // =====================================================
        // TASK 1 : Hello World Program
        // =====================================================
        System.out.println("Hello, World!");



        // =====================================================
        // TASK 2 : Simple Calculator
        // =====================================================
        int a = 10;
        int b = 5;

        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + (a / b));



        // =====================================================
        // TASK 3 : Even or Odd Checker
        // =====================================================
        int number = 7;

        if(number % 2 == 0){
            System.out.println(number + " is Even");
        } else {
            System.out.println(number + " is Odd");
        }



        // =====================================================
        // TASK 4 : Leap Year Checker
        // =====================================================
        int year = 2024;

        if((year % 4 == 0 && year % 100 != 0)
                || year % 400 == 0){

            System.out.println(year + " is Leap Year");

        } else {

            System.out.println(year + " is Not Leap Year");
        }



        // =====================================================
        // TASK 5 : Multiplication Table
        // =====================================================
        int table = 5;

        for(int i = 1; i <= 10; i++){

            System.out.println(table + " x " + i
                    + " = " + (table * i));
        }



        // =====================================================
        // TASK 6 : Data Type Demonstration
        // =====================================================
        int age = 25;
        float height = 5.9f;
        double salary = 50000.75;
        char grade = 'A';
        boolean isJavaFun = true;

        System.out.println(age);
        System.out.println(height);
        System.out.println(salary);
        System.out.println(grade);
        System.out.println(isJavaFun);



        // =====================================================
        // TASK 7 : Type Casting Example
        // =====================================================
        double d = 99.99;
        int convertedInt = (int)d;

        System.out.println(convertedInt);

        int x = 100;
        double convertedDouble = x;

        System.out.println(convertedDouble);



        // =====================================================
        // TASK 8 : Operator Precedence
        // =====================================================
        int result = 10 + 5 * 2;

        System.out.println("Result: " + result);



        // =====================================================
        // TASK 9 : Grade Calculator
        // =====================================================
        int marks = 85;

        if(marks >= 90){
            System.out.println("Grade A");
        } else if(marks >= 80){
            System.out.println("Grade B");
        } else if(marks >= 70){
            System.out.println("Grade C");
        } else if(marks >= 60){
            System.out.println("Grade D");
        } else {
            System.out.println("Grade F");
        }



        // =====================================================
        // TASK 10 : Number Guessing Game
        // =====================================================
        int random = 50;
        int guess = 40;

        if(guess < random){
            System.out.println("Too Low");
        } else if(guess > random){
            System.out.println("Too High");
        } else {
            System.out.println("Correct Guess");
        }



        // =====================================================
        // TASK 11 : Factorial Calculator
        // =====================================================
        int factNum = 5;
        int factorial = 1;

        for(int i = 1; i <= factNum; i++){
            factorial *= i;
        }

        System.out.println("Factorial: " + factorial);



        // =====================================================
        // TASK 12 : Method Overloading
        // =====================================================
        System.out.println(add(10,20));
        System.out.println(add(10.5,20.5));
        System.out.println(add(1,2,3));



        // =====================================================
        // TASK 13 : Recursive Fibonacci
        // =====================================================
        System.out.println("Fibonacci: " + fibonacci(6));



        // =====================================================
        // TASK 14 : Array Sum and Average
        // =====================================================
        int[] arr = {10,20,30,40,50};

        int sum = 0;

        for(int n : arr){
            sum += n;
        }

        double avg = (double)sum / arr.length;

        System.out.println("Sum: " + sum);
        System.out.println("Average: " + avg);



        // =====================================================
        // TASK 15 : String Reversal
        // =====================================================
        String text = "Java";

        String reversed = new StringBuilder(text)
                .reverse()
                .toString();

        System.out.println(reversed);



        // =====================================================
        // TASK 16 : Palindrome Checker
        // =====================================================
        String word = "madam";

        String rev = new StringBuilder(word)
                .reverse()
                .toString();

        if(word.equalsIgnoreCase(rev)){
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }



        // =====================================================
        // TASK 17 : Class and Object Creation
        // =====================================================
        Car c1 = new Car("Toyota","Camry",2020);

        c1.displayDetails();



        // =====================================================
        // TASK 18 : Inheritance Example
        // =====================================================
        Animal a1 = new Animal();
        Dog d1 = new Dog();

        a1.makeSound();
        d1.makeSound();



        // =====================================================
        // TASK 19 : Interface Implementation
        // =====================================================
        Playable guitar = new Guitar();
        Playable piano = new Piano();

        guitar.play();
        piano.play();



        // =====================================================
        // TASK 20 : Try Catch Example
        // =====================================================
        try{

            int num1 = 10;
            int num2 = 0;

            System.out.println(num1 / num2);

        } catch(ArithmeticException e){

            System.out.println("Cannot Divide by Zero");

        }



        // =====================================================
        // TASK 21 : Custom Exception
        // =====================================================
        try{

            checkAge(15);

        } catch(InvalidAgeException e){

            System.out.println(e.getMessage());

        }



        // =====================================================
        // TASK 22 : File Writing
        // =====================================================
        try{

            FileWriter fw = new FileWriter("output.txt");

            fw.write("Hello File");

            fw.close();

            System.out.println("File Written");

        } catch(IOException e){

            System.out.println(e);

        }



        // =====================================================
        // TASK 23 : File Reading
        // =====================================================
        try{

            BufferedReader br =
                    new BufferedReader(
                            new FileReader("output.txt"));

            String line;

            while((line = br.readLine()) != null){

                System.out.println(line);

            }

            br.close();

        } catch(IOException e){

            System.out.println(e);

        }



        // =====================================================
        // TASK 24 : ArrayList Example
        // =====================================================
        ArrayList<String> students = new ArrayList<>();

        students.add("Alice");
        students.add("Bob");

        System.out.println(students);



        // =====================================================
        // TASK 25 : HashMap Example
        // =====================================================
        HashMap<Integer,String> map = new HashMap<>();

        map.put(101,"John");
        map.put(102,"David");

        System.out.println(map.get(101));



        // =====================================================
        // TASK 26 : Thread Creation
        // =====================================================
        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();

        t1.start();
        t2.start();



        // =====================================================
        // TASK 27 : Lambda Expressions
        // =====================================================
        List<String> names =
                Arrays.asList("Zara","Alex","John");

        names.sort((n1,n2) -> n1.compareTo(n2));

        System.out.println(names);



        // =====================================================
        // TASK 28 : Stream API
        // =====================================================
        List<Integer> nums =
                Arrays.asList(1,2,3,4,5,6);

        nums.stream()
                .filter(n -> n % 2 == 0)
                .forEach(System.out::println);



        // =====================================================
        // TASK 29 : Records
        // =====================================================
        Person p1 = new Person("Thamz",22);

        System.out.println(p1);



        // =====================================================
        // TASK 30 : Pattern Matching Switch
        // =====================================================
        printType("Java");
        printType(100);
        printType(55.5);



        // =====================================================
        // TASK 31 : JDBC Connection
        // =====================================================
        System.out.println("JDBC Connection Example");



        // =====================================================
        // TASK 32 : JDBC Insert Update
        // =====================================================
        System.out.println("Insert and Update Example");



        // =====================================================
        // TASK 33 : JDBC Transaction Handling
        // =====================================================
        System.out.println("Transaction Example");



        // =====================================================
        // TASK 34 : Java Modules
        // =====================================================
        System.out.println("Java Modules Example");



        // =====================================================
        // TASK 35 : TCP Client Server Chat
        // =====================================================
        System.out.println("Socket Programming Example");



        // =====================================================
        // TASK 36 : HTTP Client API
        // =====================================================
        System.out.println("HTTP Client Example");



        // =====================================================
        // TASK 37 : javap Bytecode
        // =====================================================
        System.out.println("javap Example");



        // =====================================================
        // TASK 38 : Decompile Class File
        // =====================================================
        System.out.println("Decompiler Example");



        // =====================================================
        // TASK 39 : Reflection API
        // =====================================================
        System.out.println("Reflection Example");



        // =====================================================
        // TASK 40 : Virtual Threads
        // =====================================================
        Thread.startVirtualThread(() -> {

            System.out.println("Virtual Thread Running");

        });



        // =====================================================
        // TASK 41 : Executor Service and Callable
        // =====================================================
        System.out.println("Executor Service Example");

    }



    // =====================================================
    // METHOD OVERLOADING
    // =====================================================
    static int add(int a, int b){
        return a + b;
    }

    static double add(double a, double b){
        return a + b;
    }

    static int add(int a, int b, int c){
        return a + b + c;
    }



    // =====================================================
    // RECURSIVE FIBONACCI
    // =====================================================
    static int fibonacci(int n){

        if(n <= 1){
            return n;
        }

        return fibonacci(n - 1)
                + fibonacci(n - 2);
    }



    // =====================================================
    // CUSTOM EXCEPTION METHOD
    // =====================================================
    static void checkAge(int age)
            throws InvalidAgeException {

        if(age < 18){

            throw new InvalidAgeException(
                    "Age must be 18 or above");

        }

    }



    // =====================================================
    // PATTERN MATCHING SWITCH
    // =====================================================
    static void printType(Object obj){

        switch(obj){

            case Integer i ->
                    System.out.println("Integer: " + i);

            case String s ->
                    System.out.println("String: " + s);

            case Double d ->
                    System.out.println("Double: " + d);

            default ->
                    System.out.println("Unknown Type");
        }

    }

}



// =========================================================
// CAR CLASS
// =========================================================
class Car {

    String make;
    String model;
    int year;

    Car(String make, String model, int year){

        this.make = make;
        this.model = model;
        this.year = year;
    }

    void displayDetails(){

        System.out.println(make + " "
                + model + " "
                + year);
    }
}



// =========================================================
// INHERITANCE EXAMPLE
// =========================================================
class Animal {

    void makeSound(){

        System.out.println("Animal Sound");
    }
}

class Dog extends Animal {

    @Override
    void makeSound(){

        System.out.println("Bark");
    }
}



// =========================================================
// INTERFACE EXAMPLE
// =========================================================
interface Playable {

    void play();
}

class Guitar implements Playable {

    public void play(){

        System.out.println("Playing Guitar");
    }
}

class Piano implements Playable {

    public void play(){

        System.out.println("Playing Piano");
    }
}



// =========================================================
// CUSTOM EXCEPTION CLASS
// =========================================================
class InvalidAgeException extends Exception {

    InvalidAgeException(String message){

        super(message);
    }
}



// =========================================================
// THREAD CLASS
// =========================================================
class MyThread extends Thread {

    public void run(){

        for(int i = 1; i <= 3; i++){

            System.out.println(
                    Thread.currentThread().getName()
                            + " Running");

        }
    }
}



// =========================================================
// RECORD EXAMPLE
// =========================================================
record Person(String name, int age){}
