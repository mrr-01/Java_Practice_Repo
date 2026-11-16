public class ExerciseOne {
    public static void modifyValues(int val, double scale) {
        val = val * 2;
        scale = scale + 5.5;
        System.out.println("Inside method: val = " + val + ", scale = " + scale);
    }

    public static void main(String[] args) {
        int val = 20;
        double scale = 10.0;

        modifyValues(val, scale);
        modifyValues(val + 5, scale * 2);

        System.out.println("Main method final: val = " + val + ", scale = " + scale);
    }
}
