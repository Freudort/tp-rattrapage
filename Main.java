import java.util.Scanner;
public class Main
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);

        int choix = 0;
        do
        {
            do
            {
                System.out.println("1 : Exercice 1");
                System.out.println("2 : Exercice 2");
                System.out.println("3 : Exercice 3");
                System.out.println("0 : Quitter le programme");
                System.out.print("Votre choix : ");
                choix = input.nextInt();
            }while(choix < 0 || choix > 3);

            switch(choix)
            {
                case 1 :
                    Random = new Random();

                    for (int i = 0; i <= 9; i++) {
                        int nombre = random.nextInt(10);

                        System.out.print("Lancer " + i + " : ");

                        for (int j = 0; j < nombre; j++) {
                            System.out.print("*");
                        }

                        System.out.println();
                    }
            }
        }


                    break;
                case 2 :
                    System.out.print("Entrez un entier naturel n : ");



                    break;
                case 3 :

                    int nombreMembres = 0;
                    double totalCotisations = 0;
                    int ageMin = Integer.MAX_VALUE;
                    int ageMax = Integer.MIN_VALUE;

                    boolean continuer = true;

                    while (continuer) {
                        System.out.print("Entrez l'âge de l'adhérent : ");

                    break;
                case 0 :
                    System.out.println("FIN DU PROGRAMME");
                    break;
            }
        }while(choix!=0);
    }
}