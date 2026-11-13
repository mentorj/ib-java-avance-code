package ib.java.avance.generics;

import java.util.List;

public class CovarianceWithListsFixed {
    private static Long sum(List<? extends Number> numbers){
        long sum =0;
        for(Number n :numbers){
            sum+=n.longValue();
        }
        return sum;
    }

    static void main() {
        List<Integer> numbers1=List.of(1,2,3);
        List<Long>numbers2=List.of(1L,2L,3L);
        List<Double> numbers3 = List.of(1d,2d,3d);
        System.out.println("Somme  entiers ="+ sum(numbers1));
        System.out.println("Somme  longs ="+ sum(numbers2));
        System.out.println("Somme  doubles ="+ sum(numbers3));
    }
}
