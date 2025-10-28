import java.util.Scanner;
public class Main {
public static void main (String[] args)
{
    Scanner sc = new Scanner (System.in);
    System.out.println ("Mane Spieler1: ");
    String name1 = sc.nextLine();
    System.out.println ("Name Spieler2: ");
    String name2 =sc.nextLine();
    ConsoleGame spiel = new ConsoleGame (name1, name2);
    spiel.play();
    sc.close();
}
}