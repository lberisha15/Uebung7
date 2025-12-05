package h2;
import java.util.Arrays;
public class H2_main {
    public static void main(String[] args) {

    }
    public static int [] change (int[] a, int[] b, int start, int end){
        if(end > start && Arrays.compare(a, b) != 0){
            int[] copy = Arrays.copyOf(a, a.length);
            return copy;
        }
        if(end > start && Arrays.compare(a, b) == 0){
            Arrays.sort(a);
            int[] copy2 = Arrays.copyOfRange(a, start, end);
            return copy2;
        }
        if(end <= start ){
            int[] copy3 = new int [0];
            return copy3;
        }
        return null;
    }
}
