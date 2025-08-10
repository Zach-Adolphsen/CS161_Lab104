
/**
 *
 * @author Zachary Adolphsen
 * @version February 9, 2024
 * 
 * Client class that implements the methods in the Recursion class. Also implements a menu that the user can interact with
 */

import java.io.File;
import java.util.Scanner;

public class Client {

    public static void main(String[] args) {

        Scanner keyScan = new Scanner(System.in);
        boolean quit = false;
    while (!quit) {
        //loop until the user wants to quit
        System.out.println("======== Menu ========");
        System.out.println("A) log2 of a number");
        System.out.println("B) Multiply two positive integers");
        System.out.println("C) Find a file path of a specific file");
        System.out.println("D) Quit");

        
            System.out.println("Enter choice: ");
            String choice = keyScan.nextLine();

            switch (choice) {
                case "A":
                case "a":
                    callLogTwo();
                    break;
                case "B":
                case "b":
                    callMultTwo();
                    break;
                case "C":
                case "c":
                    callFind();
                    break;
                case "D":
                case "d":
                    quit = true;
                    break;

                default:
                    System.out.println("INVALID CHOICE, PLEASE TRY AGAIN");
            }
        }
    }

    public static void callLogTwo() {
        System.out.println("Option A has been called");
        Scanner keyScan = new Scanner(System.in);

        String answer = "";

        boolean tryAgain = true;
        int n = 0;

        while (tryAgain) { // loop until user does want to try again
            boolean inValidInput = true;

            while (inValidInput) {
                System.out.println("Enter a positive Integer: ");
                answer = keyScan.nextLine();

                try {
                    n = Integer.parseInt(answer);

                    if (n < 0) {
                        throw new IllegalArgumentException("Parameter must be >= 0");
                    }

                    inValidInput = false;
                } catch (NumberFormatException nfe) {
                    System.out.println("You must enter an integer value. Try Again");
                } catch (IllegalArgumentException iae) {
                    System.out.println(iae.getMessage() + "Try Again");
                }
            }

            System.out.printf("logTwo( %d ) = %,d \n", n, OptionA(n));

            System.out.println("Would you like to calculate another logTwo? (Y/N): ");
            answer = keyScan.nextLine();
            if (answer.equalsIgnoreCase("N")) {
                tryAgain = false;
            }
        }

    }

    private static int OptionA(int n) {
        return Recursion.logTwo(n);
    }

    public static void callMultTwo() {
        System.out.println("Option B has been called");
        Scanner keyScan = new Scanner(System.in);

        String operand1 = "";
        String operand2 = "";
        String answer = "";

        boolean tryAgain = true;
        int n = 0, m = 0;

        while (tryAgain) { // loop until user does not want to try again
            boolean inValidInput = true;

            while (inValidInput) {
                System.out.println("Enter a positive integer (operand1): ");
                operand1 = keyScan.nextLine();
                System.out.println("Enter another positive integer (operand2)");
                operand2 = keyScan.nextLine();

                try {
                    n = Integer.parseInt(operand1);
                    m = Integer.parseInt(operand2);

                    if (n < 0 || m < 0) {
                        throw new IllegalArgumentException("Both parameters must be >= 0");
                    }

                    inValidInput = false;
                } catch (NumberFormatException nfe) {
                    System.out.println("You must enter an integer value. Try Again");
                } catch (IllegalArgumentException iae) {
                    System.out.println(iae.getMessage() + "Try Again");
                }
            }

            System.out.printf("%d * %d = %d", n, m, OptionB(m, n));

            System.out.println("\nWould you like to calculate more numbers? (Y/N): ");
            answer = keyScan.nextLine();
            if (answer.equalsIgnoreCase("N")) {
                tryAgain = false;
            }
        }

    }

    private static int OptionB(int m, int n) {
        return Recursion.multTwo(m, n);
    }

    public static void callFind() {
        System.out.println("Option C has been called");
        Scanner keyScan = new Scanner(System.in);

        String startpath = "";
        String filename = "";
        String answer = "";

        boolean tryAgain = true;

        while (tryAgain) {
            boolean inValidInput = true;

            while (inValidInput) {
                System.out.println("Enter a start path: ");
                startpath = keyScan.nextLine();
                System.out.println("Enter a target file name: ");
                filename = keyScan.nextLine();

                File s = new File(startpath);

                if (s.exists()) {
                    inValidInput = false;
                } else {
                    System.out.println("Please enter a valid start path");
                }

                if (filename.isEmpty()) {
                    inValidInput = true;
                    System.out.println("Please enter a valid file name");
                }

            }
            System.out.printf("User entered startpath %s and filename %s\n", startpath, filename);
            Recursion.find(startpath, filename);
        
        System.out.println("\nWould you like to find another file path? (Y/N): ");
            answer = keyScan.nextLine();
            if (answer.equalsIgnoreCase("N")) {
                tryAgain = false;
            }
        }
    }
}
//C:\Apps\YR2T2\AUMIDs.txt