package academy.devdojo.maratonajava.javacore.Oexception.runtime.test;

public class RuntimeExceptionTest02 {
    static void main() {
        divisao(1, 0);

        System.out.println("Codigo finalizado");
    }

    /**
     *
     * @param a
     * @param b não pode ser zero
     * @return a / b
     * @throws IllegalArgumentException
     */

    private static int divisao(int a, int b) throws IllegalArgumentException {
//        try {
//            return a / b;
//        } catch (ArithmeticException e) {
//            e.printStackTrace();
//        }
//        System.out.println("erro...");
//        return 0;

        if (b == 0) {
            throw new IllegalArgumentException("Argumento ilegal, não pode ser 0");
        }
        return a / b;
    }
}
