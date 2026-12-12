public class recursion {

    static int fun(int n) {

        if (n == 0) {
            return 0;
        }
        else {
            System.out.println(n);
            return fun(n - 1);
            

        }
    }
    public static void main(String[] args) {
        
        fun(5);

    }
}