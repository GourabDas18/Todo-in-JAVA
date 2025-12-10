package org.example;

import org.example.Controller.Controller;

import java.util.InputMismatchException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);
        boolean runApp = true;
        Controller controller = new Controller(scanner);
                //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        while(runApp){
            System.out.println("------ Todo Manager -----");
            System.out.println("1. New");
            System.out.println("2. List");
            System.out.println("3. Update");
            System.out.println("4. Delete");
            System.out.println("5. Exit");
            System.out.print("Choose a option : ");

            try {
                int choice = scanner.nextInt();
                scanner.nextLine();
                switch (choice){
                    case  1:
                        controller.makeNewTodo();
                        break;
                    case 2:
                        controller.getTodoList();
                        break;
                    case 3:
                        controller.updateTodo();
                        break;
                    case  4:
                        controller.deleteTodo();
                        break;
                        case  5:
                        runApp = false;
                        break;
                    default:
                        System.out.println("Please enter a valid  option!");
                        scanner.nextLine();
                }


            } catch (InputMismatchException e) {
                System.out.println("Please enter a number only!");
                scanner.nextLine();
            }

        }
    }
}