package beginnerdsacurriculum;

public class MissingInArray {

    int missingNum(int arr[]) {
        int total = 0;
        int desiredTotal = 0;

        int length = arr.length;

        while (length > 0) {
            desiredTotal += length;
            length--;
            System.out.println(desiredTotal);
        }

        for (int i = 0; i < arr.length; i++) {
            total += arr[i];
        }



        return total;
    }
}
