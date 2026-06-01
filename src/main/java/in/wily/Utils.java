package in.wily;

public class Utils {

    // return an array with random value
    public static int[] primitiveList() {
        int n = (int) (Math.random() * 100);
        return primitiveList(n);
    }

    public static int[] primitiveList(int n) {
        int digit = (int)(Math.random() * 10);

        return primitiveList(n, digit);
    }

    public static int[] primitiveList(int n, int digit) {
        int[] arr = new int[n];
        int factor = (int) Math.pow(10, digit);

        for (int i = 0; i < n; i++)
            arr[i] = (int)(Math.random() * factor);

        return arr;
    }
}
