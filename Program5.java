public class Program5 {
    public static void main(String[] args) {
        int a =10;
        int b = 15;
        int c=20;
        String result = a+b>c && b+c>a && c+a>b?"is a tringle":"not a tringle";
        System.out.println(result);
    }
}
