import java.util.Scanner;

public class SafeInput {

    // ----------------------------------------------------------------------------------

    public static String getNonZeroLenString(Scanner pipe, String prompt)
    {
        String retString = "";
        do
        {
            System.out.print("\n" + prompt + ": ");  // show prompt add space
            retString = pipe.nextLine();
        } while (retString.length() == 0);
        return retString;
    }

    // ----------------------------------------------------------------------------------

    public static int getInt(Scanner pipe, String prompt)
    {
        int inputInt = 0;
        boolean isInt = false;
        String garbage = "";

        do {
            System.out.print("\n" + prompt);
            if (pipe.hasNextInt()) {
                inputInt = pipe.nextInt();
                pipe.nextLine();
                isInt = true;
            } else if (pipe.hasNextLine()) {
                garbage = pipe.nextLine();
                System.out.println(garbage + " is not an integer, try again: ");
                isInt = false;
            }
        } while (isInt == false);

        return inputInt;
    }

    // ----------------------------------------------------------------------------------

    public static double getDouble(Scanner pipe, String prompt)
    {
        double inputDouble = 0;
        boolean isDouble = false;
        String garbage;

        do {
            System.out.println("\n" + prompt);
            if (pipe.hasNextDouble()) {
                inputDouble = pipe.nextDouble();
                isDouble = true;
            } else if (pipe.hasNextLine()) {
                garbage = pipe.nextLine();
                System.out.println(garbage + " is not an double, try again: ");
                isDouble = false;
            }
        } while (isDouble == false);

        return inputDouble;
    }

    // ----------------------------------------------------------------------------------

    public static int getRangedInt(Scanner pipe, String prompt, int low, int high)
    {
        int inputInt = 0;
        boolean isInt = false;
        String garbage = "";
        boolean inRange = false;

        do {
            System.out.print("\n" + prompt + " [" + low + "-" + high + "]:");
            if (pipe.hasNextInt()) {
                inputInt = pipe.nextInt();
                pipe.nextLine();

                if ((inputInt >= low) && (inputInt <= high)) {
                    inRange = true;

                } else {
                    System.out.println("Integer is not in range, try again: "); }

            } else if (pipe.hasNextLine()) {
                garbage = pipe.nextLine();
                System.out.println(garbage + " is not an integer, try again: ");
            }
        } while (inRange == false);

        return inputInt;
    }

    // ----------------------------------------------------------------------------------

    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high)
    {
        double inputDouble = 0;
        boolean isInt = false;
        String garbage = "";
        boolean inRange = false;

        do {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]:");
            if (pipe.hasNextDouble()) {
                inputDouble = pipe.nextDouble();
                pipe.nextLine();

                if ((inputDouble >= low) && (inputDouble <= high)) {
                    inRange = true;

                } else {
                    System.out.println("Double is not in range, try again: "); }

            } else if (pipe.hasNextLine()) {
                garbage = pipe.nextLine();
                System.out.println(garbage + " is not an double, try again: ");
            }
        } while (inRange == false);

        return inputDouble;
    }

    // ----------------------------------------------------------------------------------

    public static boolean getYNConfirm(Scanner pipe, String prompt)
    {

        String input = "";
        boolean done = false;
        boolean response = false;

        do {
            System.out.println("\n" + prompt + " [Y/N]: ");
            input = pipe.nextLine();

            if (input.equalsIgnoreCase("Y")) {
                response = true;
                done = true;

            } else if (input.equalsIgnoreCase("N")) {
                response = false;
                done = true;

            } else {
                System.out.println("Incorrect input, try again");
            }

        } while (done == false);

        return response;

    }

    // ----------------------------------------------------------------------------------

    public static String getRegExString(Scanner pipe, String prompt, String regEx)
    {
        String input = "";
        boolean done = false;

        do {
            System.out.print("\n" + prompt + ": ");
            input = pipe.nextLine();

            if (input.matches(regEx)) {
                done = true;
            } else {
                System.out.println(input + " is not in the right format, try again.");
            }

        } while (!done);

        return input;
    }

    // ----------------------------------------------------------------------------------

    public static void prettyHeader(String msg)
    {
        int width = 60;
        int space = width - 6 - msg.length();   // room between the two groups of 3 stars
        int left = space / 2;                   // spaces on the left
        int right = space - left;               // spaces on the right (gets the odd one)

        for (int i = 0; i < width; i++) {       // top row: 60 stars
            System.out.print("*");
        }
        System.out.println();

        System.out.print("***");                // middle row
        for (int i = 0; i < left; i++) {
            System.out.print(" ");
        }
        System.out.print(msg);
        for (int i = 0; i < right; i++) {
            System.out.print(" ");
        }
        System.out.println("***");

        for (int i = 0; i < width; i++) {       // bottom row: 60 stars
            System.out.print("*");
        }
        System.out.println();
    }




}

