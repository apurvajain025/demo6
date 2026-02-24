/*
 * OOPSBannerApp UC6 – OOPS Banner Application (Use Case 6)
 * This version uses static helper methods to generate
 * character patterns for O, P, and S.
 */

public class OOPSBannerApp {

    // Method to generate pattern for letter 'O'
    public static String[] getOPattern() {
        return new String[] {
            "  *****  ",
            " **     ** ",
            "**       **",
            "**       **",
            "**       **",
            " **     ** ",
            "  *****  "
        };
    }

    // Method to generate pattern for letter 'P'
    public static String[] getPPattern() {
        return new String[] {
            "******   ",
            "**    ** ",
            "**    ** ",
            "******   ",
            "**       ",
            "**       ",
            "**       "
        };
    }

    // Method to generate pattern for letter 'S'
    public static String[] getSPattern() {
        return new String[] {
            " ******  ",
            "**       ",
            "**       ",
            " *****   ",
            "       **",
            "       **",
            " ******  "
        };
    }

    // Main method
    public static void main(String[] args) {

        // Call methods to get patterns
        String[] oPattern = getOPattern();
        String[] pPattern = getPPattern();
        String[] sPattern = getSPattern();

        // Loop to print banner line by line
        for (int i = 0; i < oPattern.length; i++) {
            System.out.println(oPattern[i] + "  "
                    + oPattern[i] + "  "
                    + pPattern[i] + "  "
                    + sPattern[i]);
        }
    }
}