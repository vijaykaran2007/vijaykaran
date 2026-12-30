public class max {
    static int maxofTwo(int a, int b){
        if (a >= b && a >= b){
            return  a;
        }
        else if (b >= a && b >= 0){
            return b;
        }
        else{
            return b;
        }
    }
    public static void main(String[] args) {
        int result = maxofTwo(10, 25);
        System.out.println("Largest number =" + result);
}
}