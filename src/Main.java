
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Mad Lib Game");
        System.out.println();

        String adjective , name, noun , verb , animal;

        System.out.print("Enter an adjective: ");
        adjective = scanner.next();

        System.out.print("Enter a name: ");
        name = scanner.next();

        System.out.print("Enter a noun: ");
        noun = scanner.next();

        System.out.print("Enter a verb: ");
        verb = scanner.next();

        System.out.print("Enter an animal: ");

        animal = scanner.next();

        System.out.println();
        System.out.println("Here's the story");
        System.out.println();

        System.out.println("One day, a " + adjective + " pirate named " + name + " was sailing across the " + adjective + " sea.");
        System.out.println("Suddenly, they spotted a " + noun + " floating near their ship.");
        System.out.println();
        System.out.println("\"Ahoy!\" shouted the pirate. \"That looks like a " + adjective+ " treasure!\"");
        System.out.println();
        System.out.println("They quickly grabbed their "+ noun +" and started to "+verb +" toward the mysterious object.");
        System.out.println("But out jumped a "+adjective+" "+ animal+" that began to " + verb+" loudly.");
        System.out.println();
        System.out.println("In the end, the pirate laughed and said,");
        System.out.println("\"That was the most " + adjective+ " adventure of my life!\"");
      scanner.close();
    }
    }





