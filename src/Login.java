 import java.util.Scanner;

public class Login {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Etunimi? ");
        String etunimi = scanner.nextLine();

        System.out.print("Sukunimi? ");
        String sukunimi = scanner.nextLine();

        System.out.print("Yrityksen verkkotunnus? ");
        String verkkotunnus = scanner.nextLine();

        if (etunimi.isEmpty() || sukunimi.isEmpty() || verkkotunnus.isEmpty()) {
            System.out.println("Virhe! Jokin tiedoista puuttui.");
        } else {
            // metodien kutsuminen
            String email = generateEmail(etunimi, sukunimi, verkkotunnus);
            String username = generateUsername(etunimi, sukunimi);

            System.out.println(email);
            System.out.println(username);
        }

        scanner.close();
    }

    public static String generateEmail(String etunimi, String sukunimi, String verkkotunnus) {
        return (etunimi + "." + sukunimi + "@" + verkkotunnus).toLowerCase();
    }

    public static String generateUsername(String etunimi, String sukunimi) {
        String alku = etunimi.substring(0, 4).toLowerCase();
        String loppu = sukunimi.substring(sukunimi.length() - 4).toLowerCase();
        return alku + loppu;
    }
}
