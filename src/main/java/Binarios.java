public class Binarios {
    //static int[] Byte1 = new int[8];
    static int Byte1 = 4;
    public static void main(String[] args) {
        System.out.println(Conversion(Byte1));
    }
    public static int Conversion(int N){
        if ( N == 0)
        {
            return 0;
        }
        else
        {
            for (int i = 0; i >= 0; i--){
                System.out.println(i);
            }
        }
        return Conversion(N);
    }
}
