import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    System.out.println("Podaj slowo:");
    String slowo = scanner.nextLine();
    int samogloski = 0;
    int spolgloski = 0;
    for(int i=0; i<slowo.length(); i++){
      switch(slowo.charAt(i)){
        case 'a':
        case 'e':
        case 'i':
        case 'u':
        case 'y':
        case 'o':
          samogloski++;
          break;
        default:
          spolgloski++;
          break;
      }
    }
    System.out.println("Samogloski: " + samogloski);
  }
}