import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ile elementów tablicy? ");
        int n = scanner.nextInt();

        int[] tablica = new int[n];
        int suma = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Podaj liczbę: ");
            tablica[i] = scanner.nextInt();

            if (tablica[i] % 5 == 0) {
                suma += tablica[i];
            }
        }

        System.out.println("Suma liczb podzielnych przez 5 = " + suma);
    }
}
