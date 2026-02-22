public class MultiplyLeftAndRightArray {

    public int multiply(int[] arr) {
        int sum1 = 0;
        int sum2 = 0;
        int length = arr.length;

        for (int i = 0; i < length / 2; i++) {
            sum1 += arr[i];
        }

        for (int i = length / 2; i < length; i++) {
            sum2 += arr[i];
        }
        return sum1 * sum2;
    }
}
