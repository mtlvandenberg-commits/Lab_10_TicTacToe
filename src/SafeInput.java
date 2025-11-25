import java.util.Scanner;
public class SafeInput {
    //A: getnonzerlenstring
    public static String getNonZeroLenString(Scanner pipe, String prompt) {
        String retString = ""; // set this to zero length initially
        do {
            System.out.print("\n" + prompt + ": ");
            retString = pipe.nextLine();
        } while (retString.length() == 0);

        return retString;
    }
    //B:getint
    public static int getInt(Scanner pipe, String prompt) {
        int retInt = 0;
        boolean valid = false; // flag to check input validity
        do {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextInt()) {
                retInt = pipe.nextInt();
                valid = true;
            } else {
                System.out.println("Error! Please enter a valid integer.");
            }
            pipe.nextLine();
        } while (!valid);
        return retInt;
    }
    //C: getDouble
    public static double getDouble(Scanner pipe, String prompt) {
        double retDouble = 0.0;
        boolean valid = false;
        do {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextDouble()) {
                retDouble = pipe.nextDouble();
                valid = true;
            } else {
                System.out.println("Error! Please enter a valid double.");
            }
            pipe.nextLine();
        } while (!valid);
        return retDouble;
    }
    // D:
    public static int getRangedInt(Scanner pipe, String prompt, int low, int high) {
        int retInt = 0;
        boolean valid = false;

        // Loop until a valid integer within the range is entered
        do {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextInt()) {
                retInt = pipe.nextInt();
                if (retInt >= low && retInt <= high) {
                    valid = true;  // valid input
                } else {
                    System.out.println("Error! The value must be between " + low + " and " + high + ".");
                }
            } else {
                System.out.println("Error! Please enter a valid integer.");
            }
            pipe.nextLine(); // clear the buffer
        } while (!valid);

        return retInt;
    }
    //E
    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high) {
        double retDouble = 0.0;
        boolean valid = false;

        // Loop until a valid double within the range is entered
        do {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextDouble()) {
                retDouble = pipe.nextDouble();
                if (retDouble >= low && retDouble <= high) {
                    valid = true;  // valid input
                } else {
                    System.out.println("Error! The value must be between " + low + " and " + high + ".");
                }
            } else {
                System.out.println("Error! Please enter a valid double.");
            }
            pipe.nextLine(); // clear the buffer
        } while (!valid);

        return retDouble;
    }
    //F
    public static boolean getYNConfirm(Scanner pipe, String prompt) {
        String response = "";
        boolean valid = false;

        // Loop until a valid response (Y/N) is entered
        do {
            System.out.print("\n" + prompt + " (Y/N): ");
            response = pipe.nextLine().trim().toLowerCase(); // Read and trim input
            if (response.equals("y")) {
                valid = true;
                return true;  // Return true for "Y" or "y"
            } else if (response.equals("n")) {
                valid = true;
                return false; // Return false for "N" or "n"
            } else {
                System.out.println("Error! Please enter 'Y' for yes or 'N' for no.");
            }
        } while (!valid);

        return false;  // Default return in case of an error
    }
    //g
    public static String getRegExString(Scanner pipe, String prompt, String regEx) {
        String retString = "";
        boolean valid = false;

        // Loop until a valid string matching the RegEx pattern is entered
        do {
            System.out.print("\n" + prompt + ": ");
            retString = pipe.nextLine();

            if (retString.matches(regEx)) {
                valid = true; // valid input
            } else {
                System.out.println("Error! The input does not match the required pattern.");
            }
        } while (!valid);

        return retString;
        //next
    }
    public static void prettyHeader (String msg) {
        final int width = 60;
        // top border
        for (int i = 0; i < width; i++) System.out.print("*");
        System.out.println();

        // middle line with 3 stars, centered msg, 3 stars
        String middle = "*** " + msg + " ***";
        int spaces = width - middle.length();
        if (spaces < 0) spaces = 0; // truncate protection (optional)
        int left = spaces / 2;
        int right = spaces - left;

        for (int i = 0; i < left; i++) System.out.print(" ");
        System.out.print(middle);
        for (int i = 0; i < right; i++) System.out.print(" ");
        System.out.println();

        // bottom border
        for (int i = 0; i < width; i++) System.out.print("*");
        System.out.println();
    }
}
