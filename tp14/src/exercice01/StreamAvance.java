package exercice01;

import java.util.*;
import java.util.stream.Collectors;

class personne {
    private String nom;
    private int age;
    private String ville;

    public personne(String nom, int age, String ville) {
        this.nom = nom;
        this.age = age;
        this.ville = ville;
    }

    public String getNom() { return nom; }
    public int getAge() { return age; }
    public String getVille() { return ville; }

    @Override
    public String toString() {
        return nom + " (" + age + ") - " + ville;
    }
}

public class StreamAvance {
    public static void main(String[] args) {
        List<personne> personnes = Arrays.asList(
            new personne("Jean", 25, "Paris"),
            new personne("Marie", 30, "Lyon"),
            new personne("Pierre", 20, "Paris"),
            new personne("Sophie", 35, "Lyon"),
            new personne("Paul", 40, "Marseille")
        );

        // Grouper par ville
        Map<String, List<personne>> parVille = personnes.stream()
                                                      .collect(Collectors.groupingBy(personne::getVille));
        System.out.println("personnes par ville: " + parVille);

        // Âge moyen
        double ageMoyen = personnes.stream()
                                  .mapToInt(personne::getAge)
                                  .average()
                                  .orElse(0);
        System.out.println("Âge moyen: " + ageMoyen);

        // Personne la plus âgée
        personne plusAgee = personnes.stream()
                                    .max((p1, p2) -> p1.getAge() - p2.getAge())
                                    .orElse(null);
        System.out.println("Personne la plus âgée: " + plusAgee);

        // Noms des personnes de Paris, en majuscules
        List<String> parisiens = personnes.stream()
                                         .filter(p -> p.getVille().equals("Paris"))
                                         .map(personne::getNom)
                                         .map(String::toUpperCase)
                                         .collect(Collectors.toList());
        System.out.println("Parisiens: " + parisiens);
    }
}
