public class App {
    public static int[] crearArry(int[] num) {
        for (int i = 0; i < num.length; i++) {
            num[i] = Integer.parseInt(System.console().readLine());
        }
        return num;
    }

    public static void pintarArray(int[] arry) {
        for (int i = 0; i < arry.length; i++) {
            System.out.println(arry[i]);
        }
    }

    public static int max(int[] arry) {
        int numMax = arry[0];
        for (int i = 0; i < arry.length; i++) {
            numMax = (arry[i] > numMax) ? arry[i] : numMax;
        }
        return numMax;
    }

    public static int min(int[] arry) {
        int numMin = arry[0];
        for (int i = 0; i < arry.length; i++) {
            numMin = (arry[i] < numMin) ? arry[i] : numMin;
        }
        return numMin;
    }

    public static void main(String[] args) throws Exception {
        int[] num = new int[8];
        num = crearArry(num);

        System.out.println();
        for (int i = 0; i < num.length; i++) {
            System.out.println(num[i]+((num[i]==max(num))?" MAXIMO":(num[i]==min(num))?" MINIMO":" "));
        }
    }
}
