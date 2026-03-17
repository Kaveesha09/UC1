/**
 * OOPSBannerApp UC2 - Banner Display Application
 * * This class demonstrates the creation of a visual banner displaying the word "OOPS"
 * using ASCII art composed of asterisks (*) and spaces. The banner is printed to the 
 * console using individual print statements for each line, creating a decorative 
 * text effect.
 * * @author Developer
 * @version 2
 */
public class UC2 {

    // Main method to run the banner display
    public static void main(String[] args) {
        
        /* * Each letter (O, O, P, S) is built using manual string concatenation (+).
         * Each letter block is 9 characters wide to ensure vertical alignment.
         */
        
        System.out.println("   ***    " + " " + "   ***    " + " " + " *****    " + " " + "   *****  ");
        System.out.println(" **   **  " + " " + " **   **  " + " " + " **   **  " + " " + "  **      ");
        System.out.println("**     ** " + " " + "**     ** " + " " + " **    ** " + " " + " **       ");
        System.out.println("**     ** " + " " + "**     ** " + " " + " **** **  " + " " + "  *****   ");
        System.out.println("**     ** " + " " + "**     ** " + " " + " **       " + " " + "       ** ");
        System.out.println(" **   **  " + " " + " **   **  " + " " + " **       " + " " + "      **  ");
        System.out.println("   ***    " + " " + "   ***    " + " " + " **       " + " " + "  *****   ");
    }
    
}