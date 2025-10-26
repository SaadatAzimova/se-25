
public class frame
{
    public static void main(String[] args) {
        String text = "Hello, Java!";
        int textLength = text.length();

        // Top border
        for (int i = 0; i < textLength + 4; i++) {
            System.out.print("*");
        }
        System.out.println();

        // Side borders and text
        System.out.println("* " + text + " *");

        // Bottom border
        for (int i = 0; i < textLength + 4; i++) {
            System.out.print("*");
        }
        System.out.println();
    }
}