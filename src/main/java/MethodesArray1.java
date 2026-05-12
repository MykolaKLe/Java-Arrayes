public class MethodesArray1 {
    public static String arraySum(char[] ar) {
        String res = "";
        for (char c: ar){
            res = res + c;
            // res +=c;

        }
        return res;
    }


    public static String arraySum(String[] ar) {
        String res = "";//empty string
        for (String s: ar) {
            //result += s;
            res = res + s + " ";
        }
        res +=".";
        return res;
    }
//


    public static int arraySum(int[] ar){
        int sum = 0;
        for (int num : ar) {
            sum += num;
            //sum = sum +num
        }
        return sum;
    }
    public static int arraySum(byte[]ar){
        int sum = 0;
        for(byte num : ar){
            sum += num;
        }
        return sum;
    }

    public static double arraySum(double[] ar){
        double sum = 0;
        for (double num : ar) {
            sum += num;
        }
        return sum;
    }
    public static double arraySum(float[] ar){
        double sum = 0;
        for (float num : ar) {
            sum += num;
        }
        return sum;

    }
    public static byte arraySum(boolean[] ar)  {
        byte res = 0;
        for (boolean num : ar) {
            if(num){
                res ++;
            }

        }
        return res;
    }
}

/*
 int sum = 0
       0  1  2  3  4  5  6  ar.length = 7
ar -> [9][6][2][1][7][4][-3]
                            num
 */

/*
HW
1.
public static int arraySum(byte[]ar)
ar->{3, 127, 5, -15, 8};
        return sum of elements
2.
public static double arraySum(double[] ar)
ar-> {8.3, 7.23, 9.12, -23.3, -2.1};
        return sum of elements
3.
public static double arraySum(float[] ar)
ar-> {6.2F, 5.7F, 8.4F};
        return sum of elements
4.
public static byte arraySum(boolean[] ar)
ar-> {true,false,true,false};
        1    0     1    0
        return sum of elements


 */