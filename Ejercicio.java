
public class Ejercicio {
    private int n;
    private double a;
    private char c;

    public void correr(int n ,  double a, char c){
        System.out.println(n);
        System.out.println(a);
        System.out.println(c);

    }

    public static void main(String[] args) {

        Ejercicio xd = new Ejercicio(1,2,'a');        

        correr(xd.a , xd.n, xd.c);

    }
}