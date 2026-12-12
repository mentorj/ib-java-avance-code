package ib.java.avance.streams;

import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.LongStream;

public class ParallelVsSequentiel {
    static boolean estPremier(long n) {
        if (n < 2) return false;
        for (long i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
    static long mesurer(Runnable r) {
        long meilleur = Long.MAX_VALUE;
        for (int i = 0; i < 5; i++) {
            long t0 = System.nanoTime();
            r.run();
            meilleur = Math.min(meilleur, (System.nanoTime() - t0) / 1_000_000);
        }
        return meilleur;
    }
    public static void main(String[] args) {
        System.out.println("Cœurs disponibles : " + Runtime.getRuntime().availableProcessors());
        // ---- Cas 1 : calcul lourd (comptage de nombres premiers) ----
        long borne = 3_000_000L;
        long seq1 = mesurer(() ->
                LongStream.rangeClosed(1, borne).filter(ParallelVsSequentiel::estPremier).count());
        long par1 = mesurer(() ->
                LongStream.rangeClosed(1, borne).parallel().filter(ParallelVsSequentiel::estPremier).count());
        System.out.printf("Nombres premiers  : séquentiel=%d ms | parallèle=%d ms | gain x%.1f%n",
                seq1, par1, (double) seq1 / par1);
        // ---- Cas 2 : traitement trivial (somme d'entiers) ----
        int n = 1_000_000;
        List<Integer> liste = IntStream.range(0, n).boxed().toList();
        long seq2 = mesurer(() -> liste.stream().mapToLong(Integer::longValue).sum());
        long par2 = mesurer(() -> liste.parallelStream().mapToLong(Integer::longValue).sum());
        System.out.printf("Somme triviale    : séquentiel=%d ms | parallèle=%d ms | gain x%.1f%n",
                seq2, par2, (double) seq2 / Math.max(par2, 1));
    }
}
