import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Podaj ciąg znaków: ");
        String ciag = scanner.nextLine();

        int liczbaSamoglosek = 0;

        for (int i = 0; i < ciag.length(); i++) {
            char znak = Character.toLowerCase(ciag.charAt(i));

            if (znak == 'a' || znak == 'e' || znak == 'i' ||
                znak == 'o' || znak == 'u' || znak == 'y') {
                liczbaSamoglosek++;
            }
        }

        System.out.println("Liczba samogłosek: " + liczbaSamoglosek);

        scanner.close();
    }
}
