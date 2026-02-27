package praticce;

public class Calculator {
    public int plus(int a, int b) {
        return a+b;
    }

    public int minus(int a, int b){
        return a-b;
    }
    public int times(int a, int b){
        return a*b;
    }
    public double division(int a, int b){
        return a/b;
    }
    public double sum(int[] array1) {
        int sum = 0;
        for(int i=0;i<array1.length;i++){
            sum = sum + array1[i];
        }

        return sum;
    }

    public double avg(double sum, int[] array1) {
              return sum / array1.length;
    }

    public double maxcal(int[] array1) {
        int max = array1[0];

        for(int i=0; i < array1.length; i++){
            max = Math.max(max, array1[i]);
            //max = max > array1[i] ? max : array1[i];
        }
        return max;
    }
}
