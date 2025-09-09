import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] categories = {"PCs", "notebooks", "tablets", "phones", "accessories"};

        System.out.println("==== Choisissez une catégorie ====");
        for (int i = 0; i < categories.length; i++) {
            System.out.println(i + " - " + categories[i]);
        }

        System.out.println("Entrez votre choix (0-" + (categories.length - 1) + ") : ");

        int choice = sc.nextInt();

        try {
            System.out.println("Vous avez choisi : " + categories[choice]);
        } catch (Exception e) {
            System.out.println("Choix invalide");
        }
    }
}
