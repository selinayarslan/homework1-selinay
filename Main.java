import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Dikdörtgenin uzun kenarını giriniz: ");
        double uzunKenar = scanner.nextDouble();

        System.out.print("Dikdörtgenin kısa kenarını giriniz: ");
        double kisaKenar = scanner.nextDouble();

        double cevre = 2 * (uzunKenar + kisaKenar);

        System.out.println("Dikdörtgenin Çevresi: " + cevre);
    }
}