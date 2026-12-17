public class Printer {
    public static void print(int a) {
        System.out.println(a);
    }

    public static void print(double a) {
        System.out.println(a);
    }

    public static void print(int[] a) {
        System.out.print("[");
        for (int i : a)
            System.out.print(i == a[a.length - 1] ? i : i + ",");
        System.out.println("]");
    }

    public static void print(double[] a) {
        System.out.print("[");
        for (double i : a)
            System.out.print(i == a[a.length - 1] ? i : i + ",");
        System.out.println("]");
    }
}
