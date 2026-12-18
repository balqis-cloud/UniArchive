import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class week5 {
    public static void main(String[] args) {
        // System.arraycopy(Object src, int srcPos, Object dest, int destPos, int length);
        int[] a = {1, 2, 3, 4, 1, 3, 7, 8, 9, 10, 3};

        System.out.println(isThereAnyDuplicate(a));
    }

    public static boolean isThereAnyDuplicate(int[] lst) {
        for (int i = 0; i < lst.length; i++) {
            for (int j = i + 1; j < lst.length; j++) {
                if (lst[i] == lst[j]) {
                    return true;
                }
            }
        }
        return false;
    }

}