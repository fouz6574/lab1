import java.beans.PropertyEditorSupport;
import java.util.Collections;
import java.util.Scanner;
import java.util.SortedMap;
import java.util.TreeMap;


public class Main {
    public static void main(String[] args) {
//1. Write a Java program to print the sum (addition), multiply, subtract, divide and remainder of two numbers , takes two numbers as input
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter the first number : ");
        int  first = input.nextInt();
        System.out.println("Please enter the second number : ");
        int second = input.nextInt();
        int sum = first + second;
        int mul = first * second;
        int div = first / second;
        int sub = first - second;
        int remi = first % second;
        System.out.println(first + " + " + second +" = "+sum);
        System.out.println(first + " * " + second +" = "+mul);
        System.out.println(first + " / " + second +" = "+div);
        System.out.println(first + " - " + second +" = "+sub);
        System.out.println(first + " % " + second +" = "+remi);

//2. Write a Java program that takes a number as input and prints its multiplication table up to 10.
        System.out.println("inter any number to find the multiplication table from 1 - 10");
        int  num = input.nextInt();
        for (int i = 1; i <= 10; i++) {
            int result = num * i;
            System.out.println(num+" * "+i+ " = "+result);
        }

//3. Write a Java program to print the area and perimeter of a circle.
       System.out.println("inter number of radius to find area and perimeter of a circle");
        double radius = input.nextDouble();
        double pi=3.14;
        double area = (radius*radius)*pi;
        double perimeter = (2*radius)*pi;
        System.out.println("Area of the circle is "+area);
        System.out.println("Perimeter of the circle is "+perimeter);

//4. Java program to find out the average of a set of integers
        System.out.println("inter numbers to find the avrage of them and -1 if you want to stop:");
        int summation = 0;
        int count = 0;
        int numbers;
        while (true) {
            System.out.println("Enter an enteger");
            numbers = input.nextInt();
            if (numbers == -1)
                break;
            summation += numbers;
            count++;
        }
        if (count > 0) {
            double average = (double) summation / count;
            System.out.printf("Average = " + average);
        } else {
            System.out.println("you dont enter any numbers");
        }


//5. Write a Java program that accepts three integers as input, adds the first two integers together, and then determines whether the sum is equal to the third integer.
        System.out.print("inter the first number: ");
        int num1 = input.nextInt();
        System.out.print("inter the second number: ");
        int num2 = input.nextInt();
        System.out.print("inter the third number: ");
        int num3 = input.nextInt();
        if (num1+num2==num3) {
            System.out.print("the result is: true");
        }else{
            System.out.print("the result is: false");
        }


//6. Write a Java program to reverse a word.
        System.out.print("inter a word to reversed: ");
        String word = input.nextLine();
        StringBuilder stringBuilder = new StringBuilder(word);
        String reversedString = stringBuilder.reverse().toString();
        System.out.println("reversed word : "+reversedString);


//7 - Java program to check whether the given number is even or odd
        System.out.println("inter number to check if its even or odd");
        int check = input.nextInt();
        if (check % 2 == 0){
            System.out.print("the number is even");
        }else {
            System.out.print("the number is odd");
        }


//8 - Java program to convert the temperature in Centigrade to Fahrenheit
        System.out.println("Enter temperature in Centigrade: ");
        int temperature = input.nextInt();
        double fahrenheit = temperature*1.8+32;
        System.out.printf("Temperature in Fahrenheit is: "+fahrenheit);


//9.Write a Java program that takes a string and a number from the user,then prints the character in the given index.
        System.out.println("Input a string: ");
        String str = input.nextLine();
        System.out.println("Input a number: ");
        int index = input.nextInt();
        for(int i = 0; i < str.length(); i++) {
            if(str.charAt(i) == str.charAt(index)) {
            System.out.println("the chatecter is :" + str.charAt(i));
            }
        }
//10. Write a Java program to print the area and perimeter of a rectangle.
        System.out.println("inter number of height and width to find area and perimeter of a rectangle");
        System.out.println("Enter number of height: ");
        double height = input.nextDouble();
        System.out.println("Enter width: ");
        double width = input.nextDouble();
        double recPer = (width + height) * 2;
        double recArea = width * height;
        System.out.println("Area of the rectangle is "+recArea);
        System.out.println("Perimeter of the rectangle is "+recPer);


//11. Write a Java program to compare two numbers.
        System.out.println("inter tow numbers to combare between them");
        System.out.println("inter the first number: ");
        int firstNum = input.nextInt();
        System.out.println("inter the second number: ");
        int secondNum = input.nextInt();
        if (firstNum == secondNum) {
            System.out.println(firstNum + " == " + secondNum);
        }if (firstNum != secondNum) {
            System.out.println(firstNum + " != " + secondNum);
        }if (firstNum > secondNum) {
            System.out.println(firstNum + " > " + secondNum);
        }if (firstNum < secondNum) {
            System.out.println(firstNum + " < " + secondNum);
        }if (firstNum >= secondNum) {
            System.out.println(firstNum + " >= " + secondNum);
        }if (firstNum <= secondNum) {
            System.out.println(firstNum + " <= " + secondNum);}

//12. Write a Java program to convert seconds to hours, minutes and seconds.
        System.out.println("inter the second to convert it: ");
        int seconds = input.nextInt();
        int hours = seconds / 3600;
        int minutes = seconds % 3600 / 60;
        int secondscount = seconds % 60;
        System.out.print(hours + " : " + minutes + " : " + secondscount);

//13. Write a Java program that accepts four integers from the user and prints equal if all four are equal, and not equal otherwise.
        System.out.println("inter first number: ");
        int first1 = input.nextInt();
        System.out.println("inter second number: ");
        int second2 = input.nextInt();
        System.out.println("inter third number: ");
        int third3 = input.nextInt();
        System.out.println("inter third number: ");
        int third4 = input.nextInt();

        if (first1 == second2 && first1 == third3 && second2 == third4) {
            System.out.println("numbers are equal!");
        } else {
            System.out.println("numbers are not equal!");}


//14. Write a Java program that reads an integer and check whether it is negative, zero, or positive.
        System.out.println("write an integer:");
        int integer1 = input.nextInt();

        if(integer1>0){
            System.out.println("its positive number");
        } else if (integer1<0) {
            System.out.println("its negative number");

        }else{
            System.out.println("its zero");}

//15.Write a program to enter the numbers till the user wants and at the end it should display the count of positive, negative and zeros entered
        System.out.println("inter numbers to find the avrage of them then press -1 if you want to stop:");
        int count2 = 0;
        int numbers3;
        int positive=0;
        int minus = 0;
        int zero = 0;
        while (true) {
            System.out.println("Enter an integer");
            numbers3 = input.nextInt();
            count2++;
            if (numbers3 == -1){
                break;}
            if(numbers3< 0){
               minus++;
            } else if (numbers3>0) {
             positive++;
            }else {
                zero++;
            }
        }
        System.out.println("positive : "+positive);
        System.out.println("negative : "+minus);
        System.out.println("zero : "+zero);

//16 - Write a program that prompts the user to input an integer and then outputs the numbers with the digits reversed
        System.out.println("inter any number you want");
        int inputnum = input.nextInt();
        int rev = 0;
        while (inputnum != 0) {
            int digit = inputnum % 10;
            rev = rev * 10 + digit;
            inputnum /= 10;
        }
        System.out.println("Reversed number: " + rev);

//17 - Write a program to enter the numbers till the user wants and at the end the program should display the largest and smallest numbers entered.
        int number5;
        int largest = 0;
        int smallest = 0;
        boolean firstnumber = true;
        String choice;
        while (true) {
            System.out.print("Enter a number: ");
            number5 = input.nextInt();
            if (firstnumber) {
                largest = number5;
                smallest = number5;
                firstnumber = false;
            } else {
                if (number5 > largest) {
                    largest = number5;
                }
                if (number5 < smallest) {
                    smallest = number5;
                }
            }
            System.out.print("Do you want to stop? (yes/no): ");
            choice = input.next();
            if (choice.equals("yes")) {
                break;
            }
        }
        System.out.println("the largest number is: " + largest);
        System.out.println("the smallest number is:" + smallest);


//18 - Determine and print the number of times the character ‘a’ appears in the input entered by the user.
        System.out.print("Enter String: ");
        String text = input.nextLine();
        int counterr = 0;
            for (int i = 0; i < text.length(); i++) {
               if (text.charAt(i) == 'a' || text.charAt(i) == 'A') {
                   counterr++;
               }}
                System.out.println("Number of a's: " + counterr);
            }
        }



