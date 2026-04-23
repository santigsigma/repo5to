public class DivisibleFor {
    private int a;


    public void DivisiblesAmbos(int un){
        for (int i = 1; i <= un; i++) {
            if (i % 6 == 0){
                System.out.println(i);
            }
        }
    }

public static void main(String[] args) {
    DivisibleFor(100);
}