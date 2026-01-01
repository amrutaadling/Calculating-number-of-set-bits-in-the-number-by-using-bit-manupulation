public class noOfSetBits {
    public static int countSetBits(int n) {
        int count = 0;
        while ( n != 0) {
            int LSB = 1 & n ;
            if (LSB == 1) {
                count ++;
            }
            n = (n>>1);
        } 
        return count;

    }
    public static void main(String[] args) {
        int n = 15;
        System.out.println(countSetBits(n));
    }
}
