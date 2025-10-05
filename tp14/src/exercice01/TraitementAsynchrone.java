package exercice01;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class TraitementAsynchrone {
    public static void main(String[] args) throws Exception {
        // Créer un pool de threads
        ExecutorService executor = Executors.newFixedThreadPool(4);

        // Étape 1 : Téléchargement simulé
        CompletableFuture<String> telecharger = CompletableFuture.supplyAsync(() -> {
            System.out.println("Téléchargement... (Thread: " + Thread.currentThread().getName() + ")");
            try {
                TimeUnit.SECONDS.sleep(2); // Simulation de délai réseau
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return "Données téléchargées";
        }, executor);

        // Étape 2 : Traitement des données téléchargées
        CompletableFuture<String> traiter = telecharger.thenApplyAsync(donnees -> {
            System.out.println("Traitement... (Thread: " + Thread.currentThread().getName() + ")");
            try {
                TimeUnit.SECONDS.sleep(1); // Simulation de calcul
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return donnees.toUpperCase();
        }, executor);

        // Étape 3 : Affichage du résultat final
        traiter.thenAccept(resultat -> {
            System.out.println("Résultat final: " + resultat);
        });

        // Attendre la fin du traitement
        traiter.join();

        // Fermer le pool de threads
        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.SECONDS);
    }
}
