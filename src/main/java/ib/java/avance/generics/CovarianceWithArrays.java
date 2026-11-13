package ib.java.avance.generics;

public class CovarianceWithArrays {
    private static Long sum(Number[] numbers){
        long sum =0;
        for(Number n :numbers){
            sum+=n.longValue();
        }
        return sum;
    }
    static void main() {
        Integer[] numbers1={1,2,3};
        Long[]  numbers2={1L,2L,3L};
        Double[] numbers3 = {1d,2d,3d};
        System.out.println("Somme  entiers ="+ sum(numbers1));
        System.out.println("Somme  longs ="+ sum(numbers2));
        System.out.println("Somme  doubles ="+ sum(numbers3));
    }
}
