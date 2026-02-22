package beginnerdsacurriculum;

public class Main {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,6,7};
        MissingInArray ma = new MissingInArray();
        int tot = ma.missingNum(arr);
        System.out.println(tot);
    }
}
