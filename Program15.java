public class Program15 {
    public static void main(String[] args) {
        int a = 1;
        int b = 13;
        int c = 4;
        int big = (a > b && a > c)? a:(b > c ?b : c);
        int small = (a < b && a < c)? a:(b < c ?b : c);
        int secondBig = a+b+c-big-small;
        System.out.println(secondBig);

    }
}
