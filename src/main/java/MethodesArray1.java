public class MethodesArray1 {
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