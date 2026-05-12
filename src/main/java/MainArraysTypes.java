

public class MainArraysTypes {
    public static void main(String[] args) {
        //           0 1 2  3 4
        int[] ari = {9,2,5,-3,7};
        //               0   1    2     3     4
        double[] ard = {8.2,7.23,9.12,-23.3,-2.1};
        //             0   1   2   3   4
        char[] arc = {'h','e','l','l','o'};
        //            0  1  2   3  4
        byte[] arb = {3,127,5,-15,8};
        //                   0     1     2     3
        boolean[] arbool = {true,false,true,false};
        //                0        1         21
        String[] ars = {"hello", "course","QA"};
        //              0    1    2
        float[] arf = {6.2F,5.7F,8.4F};

        //MethodArray.printArray(ard);
        //MethodArray.printArray(arb);
        //MethodArray.printArray(arbool);
        //MethodArray.printArray(arf);
        //MethodArray.printArray(ard);
        //MethodArray.printArray(ari);
        //MethodArray.printArray(arc);
//
        System.out.println(MethodesArray1.arraySum(arc));
        System.out.println(MethodesArray1.arraySum(arb));
        System.out.println(MethodesArray1.arraySum(ars));
        System.out.println(MethodesArray1.arraySum(arf));
        System.out.println(MethodesArray1.arraySum(ari));
        System.out.println(MethodesArray1.arraySum(arbool));
        System.out.println(MethodesArray1.arraySum(ard));
}
}
