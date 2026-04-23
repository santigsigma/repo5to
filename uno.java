public class uno {
    private int numero1;

    public int getNumero1() {
        return numero1;
    }

    public void setNumero1(int numero1) {
        this.numero1 = numero1;
    }

    public uno(int numero1) {
        this.numero1 = numero1;
    }

    public void sumar(int a){
        System.out.println(a = a+1);
    }

    public static void main(String[] args) {
        uno hola = new uno(66);

        hola.sumar(hola.numero1);

        hola.setNumero1(19);
    }
}
