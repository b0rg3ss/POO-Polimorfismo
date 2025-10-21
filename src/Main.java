public class Main {
    public static void main(String[] args) {
        Calculadora calc = new Calculadora();

        System.out.println(calc.somar(5, 3));
        System.out.println(calc.somar(2, 4, 6));
        System.out.println(calc.somar(2.5, 3.5));
    }
}
