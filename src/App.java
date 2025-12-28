public class App {
    public static void main(String[] args) throws Exception {
        int[] num = new int[15];

        System.out.println("Introduce 15 números:");

        for(int i = 0; i < 15; i++){
            num[i] = Integer.parseInt(System.console().readLine());
        }

        int ultimo = num[14];

        for(int i = 14; i > 0; i--){
            num[i] = num[i - 1];
        }

        num[0] = ultimo;

        System.out.println("Array rotado:");
        for(int i = 0; i < 15; i++){
            System.out.println(num[i]);
        }
    }
}
