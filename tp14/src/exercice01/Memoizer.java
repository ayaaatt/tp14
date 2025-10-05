package exercice01;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

public class Memoizer {
    public static void main(String[] args) {
        // Fonction coûteuse : calcul de Fibonacci (non optimisée)
        Function<Integer, Long> fibonacci = new Function<>() {
            @Override
            public Long apply(Integer n) {
                if (n <= 1) return (long) n;
                System.out.println("Calcul de fibonacci(" + n + ")");
                return apply(n - 1) + apply(n - 2);
            }
        };

        // Version optimisée avec mémoïsation
        Function<Integer, Long>[] memoizedRef = new Function[1]; // Pour capturer la fonction récursive
        memoizedRef[0] = memoize(n -> {
            if (n <= 1) return (long) n;
            System.out.println("Calcul de fibonacci(" + n + ")");
            return memoizedRef[0].apply(n - 1) + memoizedRef[0].apply(n - 2);
        });

        // Test avec la version non-memoized (plus lente)
        System.out.println("Version non-memoized:");
        long start = System.currentTimeMillis();
        System.out.println("fibonacci(10) = " + fibonacci.apply(10));
        System.out.println("Temps: " + (System.currentTimeMillis() - start) + " ms");

        // Test avec la version memoized (beaucoup plus rapide)
        System.out.println("\nVersion memoized:");
        start = System.currentTimeMillis();
        System.out.println("fibonacci(10) = " + memoizedRef[0].apply(10));
        System.out.println("Temps: " + (System.currentTimeMillis() - start) + " ms");

        // Deuxième appel (devrait être instantané grâce au cache)
        System.out.println("\nDeuxième appel memoized:");
        start = System.currentTimeMillis();
        System.out.println("fibonacci(10) = " + memoizedRef[0].apply(10));
        System.out.println("Temps: " + (System.currentTimeMillis() - start) + " ms");
    }

    // Mémoïsation générique
    public static <T, R> Function<T, R> memoize(Function<T, R> function) {
        Map<T, R> cache = new ConcurrentHashMap<>();
        return input -> cache.computeIfAbsent(input, function);
    }
}
