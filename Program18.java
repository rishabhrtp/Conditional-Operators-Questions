public class Program18 {
    public static void main(String[] args) {
        int a = 10000;
        int b = 20;
        int c = 25;
        int d = 100;
        int small =((a<b?a:b)<c?(a<b?a:b):c)<d?((a<b?a:b)<c?(a<b?a:b):c):d;
        System.out.println(small);
    }
}
