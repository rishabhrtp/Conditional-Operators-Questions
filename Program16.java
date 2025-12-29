public class Program16 {
    public static void main(String[] args) {
        int a =  9,b = 2,c = 7;
        int big = (a > b && a > c)? a:(b > c ?b : c);
        int small = (a < b && a < c)? a:(b < c ?b : c);
        int midBig = a + b + c - small - big;
        System.out.println(small + " " + midBig + " " + big);
    }
}
