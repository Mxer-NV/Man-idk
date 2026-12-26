package Madlibs;
import java.util.Scanner;
public class main {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a adjective");
        String Adjective1 = scanner.nextLine();

        System.out.println("Enter an adverb");
        String Adverb1 = scanner.nextLine();

        System.out.println("Enter a verb");
        String Verb1 = scanner.nextLine();

        System.out.println("Enter another adjective");
        String Adjective2 = scanner.nextLine();

        System.out.println("Enter a noun");
        String Noun1 = scanner.nextLine();

        System.out.println("Enter another noun");
        String Noun2 = scanner.nextLine();

        scanner.close();

        System.out.println("Today I went to a " + Adjective1 + " zoo by " + Verb1 + "ing there.");
        System.out.println("Then I saw a " + Adjective2 + " " + Noun1 + " eating a GIANORMOUS " + Noun2 + " while " + Adverb1 + " walking.");


    }
}

/*javac main.java && java main*/