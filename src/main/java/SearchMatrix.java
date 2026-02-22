import java.util.Arrays;

public class SearchMatrix {

    public static void main(String[] args) {

        int[][] arr = {{44,55,776,234,4},{23,86,239,324,66},{11,34,79,5,31}};

        searchMatrix(arr,44);

    }

    public static boolean searchMatrix(int[][] mat,int target) {
        int i = 0;
        while (i < mat.length) {
            int j = 0;
            while (j < mat[i].length) {
                if (mat[i][j] == target) {
                    return true;
                }
                j++;
            }
            i++;
        }

        return false;
    }

}
