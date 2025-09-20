
public class SumaNumeros {
    public static void main(String[] args) {
        int n = 5;
        System.out.print("La suma de (" + n + ") es =  ");
        int resultado = suma(n);
        System.out.println("= " + resultado);
    }

    public static int suma(int n) {
        if (n == 0) {
            System.out.print("0 "); 
            return 0;
        } else {
            System.out.print(n + " + ");
            return n + suma(n - 1);
        }
    }
}
