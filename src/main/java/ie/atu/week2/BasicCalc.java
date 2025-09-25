package ie.atu.week2;

import java.util.Scanner;

public class BasicCalc {

    public static void main(String[] args){
        Scanner scan1=new Scanner(System.in);

        System.out.println("Enter first number:");
        double firstNum = scan1.nextDouble();
        System.out.println("You entered:  " + firstNum);

        System.out.println("Enter second number:");
        double secondNum = scan1.nextDouble();
        System.out.println("You entered:  " + secondNum);

        double sum=firstNum+secondNum;
        System.out.println("The sum is:  " + sum);

        System.out.println("Select operator");
        String operation = scan1.next();

    double result=switch(operation) {//Operations
        case "add" -> {
            yield firstNum + secondNum;
        }
        case "+" -> {
            yield firstNum + secondNum;
        }

        case "subtract" ->   {
           yield firstNum - secondNum;
        }
        case "-" ->   {
            yield firstNum - secondNum;
        }

        case "multiply" ->  {
            yield firstNum * secondNum;
        }
        case "*" ->  {
            yield firstNum * secondNum;
        }
        case "divide" ->  {//division with divide by 0 error check
            if(secondNum==0){
                System.out.println("You can't divide by zero");
                System.out.println("Re-enter second number");
                secondNum=scan1.nextDouble();
                yield firstNum / secondNum;}
            else{
                yield firstNum / secondNum;}
        }
        case "/" ->  {//division with divide by 0 error check
            if(secondNum==0){

                System.out.println("You can't divide by zero");
                System.out.println("Re-enter second number");
                secondNum=scan1.nextDouble();
                yield firstNum / secondNum;}
            else{
                yield firstNum / secondNum;}
        }
        default -> {
            System.out.println("Invalid operation");
        yield 0;
        }

    };
        System.out.println("Answer is "+ result );

    }
}