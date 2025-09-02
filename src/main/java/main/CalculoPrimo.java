package main;


public class CalculoPrimo {

    public static boolean ePrimo(long inicio, long fim) {
        int conta = 0;
        int metade = (int) Math.sqrt(inicio);
        for (long j = metade; j >= 1; j--) {
            if (inicio % j == 0) {
                return false;
            }

        }
        return true;
    }

    public static void main(String [] arg) {

        long inicio = 1;
        long fim = 50;
        for (long i = inicio; i <= fim; i++) {
                if (ePrimo(i,2)) {
                    System.out.println("O numero" + i + " e primo");

                }
            }

        }
    }
