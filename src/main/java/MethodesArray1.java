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



    public static int arraySum(int[] ar){
        int sum = 0;
        for (int num : ar) {
            sum += num;
            //sum = sum +num
        }
        return sum;
    }
}

/*
 int sum = 0
       0  1  2  3  4  5  6  ar.length = 7
ar -> [9][6][2][1][7][4][-3]
                            num
 */