import java.util.Scanner;

public class SafeInput {
    private static Scanner in = new Scanner(System.in);

    public static String getNonZeroLenString(String prompt) {
        String input;
        do {
            System.out.print(prompt + ": ");
            input = in.nextLine().trim();
        } while (input.length() == 0);
        return input;
    }

    public static int getRangedInt(String prompt, int low, int high) {
        int result;
        while (true) {
            System.out.print(prompt + " [" + low + " - " + high + "]: ");
            if (in.hasNextInt()) {
                result = in.nextInt();
                in.nextLine();
                if (result >= low && result <= high) {
                    return result;
                }
            } else {
                in.nextLine();
            }
            System.out.println("Invalid input. Try again.");
        }
    }

    public static boolean getYNConfirm(String prompt) {
        String input;
        while (true) {
            System.out.print(prompt + " ");
            input = in.nextLine().trim().toUpperCase();
            if (input.equals("Y")) return true;
            if (input.equals("N")) return false;
            System.out.println("Please enter Y or N.");
        }
    }
}

