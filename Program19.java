public class Program19 {
    public static void main(String[] args) {
    int marks = 72;

        String result = marks >=75 ? "Distinction": marks >=60 ? "first class": marks >= 50? "second class": marks >= 35? "pass": "fail";
        System.out.println(result);

    }
}
