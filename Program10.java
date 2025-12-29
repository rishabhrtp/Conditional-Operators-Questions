public class Program10 {
    public static void main(String[] args) {
        char c = '@';
        String result = c>=65 && c<=90? "Uppercase":c>=97 && c<=122?"lower case":
        c>=48 && c<=57?"Digit character":
        "Special Character";
        System.out.println(result);

    }
    
}
