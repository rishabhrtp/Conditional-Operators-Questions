public class Program6 {
    public static void main(String[] args) {
        int year =2010;
        String result = ((year%100!=0 && year%4==0)|| year%400 == 0)?"leap year":"not leap year";
        System.out.println(result);
    }
}
