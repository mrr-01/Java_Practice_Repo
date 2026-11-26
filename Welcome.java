public class Welcome{
    public static void main(String [] args){
        System.out.println("Nice to see you, react!");
        int[] i1 = new int[5];
        int[] i2 = {1,2,3,4,5};

        //String
        String[] a1 = new String[5];
        //String[] a2 =
        String[][] names = {{"Mr.", "Mrs.", "Ms."},
            {"Smith", "Jones"}};
        System.out.println(names[0][0] + names[1][0]);
        System.out.println(names[0][2] + names[1][1]);

        int result = -1;
        result++;
        System.out.println(result++);
        --result;
        System.out.println(--result);
        ++result;
        System.out.println(++result);

    }
}
