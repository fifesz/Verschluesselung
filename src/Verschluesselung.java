import java.util.Scanner;

public class Verschluesselung {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Text eingeben: ");
        String text = scanner.nextLine();

        System.out.println("\nVerschlüsselungsart:");
        System.out.println("1-Umgekehrte Ausgabe");
        System.out.println("2-Verschiebung");
        int wahl = scanner.nextInt();

        String verschluesselt = "";
        String entschluesselt = "";

        switch (wahl) {
            case 1:
                verschluesselt = reverse(text);
                entschluesselt = reverse(verschluesselt);
                break;
            case 2:
                System.out.print("Verschieben: ");
                int shift = scanner.nextInt();
                verschluesselt = shiftText(text, shift);
                entschluesselt = shiftText(verschluesselt, -shift);
                break;
            default:
                System.out.println("Ungültig");
                System.exit(0);
        }

        System.out.println("\nVerschlüsselter Text: " + verschluesselt);
        System.out.println("Entschlüsselter Text: " + entschluesselt);
    }

    static String reverse(String text) {
        StringBuilder sb = new StringBuilder(text);
        return sb.reverse().toString();
    }

    static String shiftText(String text, int shift) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);

            if (Character.isLetter(c)) {
                char basis = Character.isUpperCase(c) ? 'A' : 'a';
                // Verschiebung im Alphabet mit Modulo (A–Z)
                c = (char) ((c - basis + shift + 26) % 26 + basis);
            }
            result.append(c);
        }

        return result.toString();
    }
}