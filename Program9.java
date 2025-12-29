public class Program9 {
    public static void main(String[] args) {
        char c = 12;
        String result = (c >= 65 && c <= 90) && (c >=97 && c <= 122)? "alphabet" : "not alphabet";
        System.out.println(result);
    }
}
