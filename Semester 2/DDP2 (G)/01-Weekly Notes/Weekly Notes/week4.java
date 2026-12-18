import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class week4 {
    public static void main(String[] args){    
        // ARRAYS \\

        // Cara 1
        double[] myList = new double[5];
        // Bisa dipecah jadi 2 statements
        double[] baruList;
        baruList = new double[5];

        // Cara 2
        double[] newList = {1.0, 2.0, 3.0,4.0,5.0};
        // ga bisa dipecah jadi 2 statements --> ERROR

        //* Math.random() * 100 
        // [0,1) * 100
        // [0,100) */

        // Enhanced For-loop
        for (double element: newList){
            System.out.println(element);
        }

        double[] x = new double[5];
        for (int i = 0; i < x.length; i ++){
            System.out.println(x[i]);
        }

        // ini enhanced
        for (double element: x){
            System.out.println(element);
        }

        // SHIFTING ELEMENTS TO THE RIGHT
        double[] jlist = {3.2, 1.2, 4.3, 5.7, 6.0};
        double temp = jlist[jlist.length-1];
        for (int i = jlist.length-1; i > 0; i--){
            jlist[i] = jlist[i-1];
        }
        jlist[0] = temp;
        for (int j = 0; j < jlist.length; j++){
            System.out.println(jlist[j]);
        }

        // JUMLAH RATA-RATA DALAM ARRAY
        
    }
}