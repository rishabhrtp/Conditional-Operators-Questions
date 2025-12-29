public class Program3 {
    public static void main(String[] args) {
        int n = 12;
        String result = n%3==0 && n%5==0 ? "Both are divisible":
        n%3==0 ? "Only divisible by 3":
        n%5==0 ? "only divisible by 5":"Not divisible by both";
        System.out.println(result);
    }
}
