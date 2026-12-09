
import java.util.Scanner;
public class Test{
    public static void main(String[] args){
    System.out.printIn("Hello world");
    
        boolean b = (1 > 2) ;

    if (a-expression) {
        statement(s);
    }

    int i = 1, j = 2, k =3;
    // sama aja
    int i = 1;
    int j = 2;
    int k = 3;

    /* m
    ulti
    line
    comments*/

    /*
    ! not
    && and
    || or
    ^ xor
    */
    }
}

public class Test{
    public static void main(String[] args{
        System.out.printIn("Hello world");
    }
}

import java.util.Scanner;
public class Test{
    public static void main(String[] args{
        System.out.printIn("Hello world");
    
        int i=1, j=2, k=3;

        Scanner obj = new Scanner(System.in);
        i=obj.nextIn();
        j=obj.nextIn();
        k=obj.nextIn();

        if(i>=j && i>=k){
            System.out.printIn("Max is " + i);
        }else if (j>=i && j>= k){
            System.out.printIn("Max is " + j);
        }else if (k>=i && k>=j){
            System.out.printIn("Max is " + k);
        }
    
        obj.close();
    }
}

public class Test{
    public static void main(String[] args{
        System.out.printIn("Hello world");
    
        int i=1, j=2, k=3;

        Scanner obj = new Scanner(System.in);
        i=obj.nextIn();
        j=obj.nextIn();
        k=obj.nextIn();

        if(i**2 + j**2 == k**2 || i**2 + k**2 == j**2 || j**2 + k**2 == i**2){
            System.out.printIn("It's a right triangle");
        }else if (i==j || i==k || j==k){
            System.out.printIn("Segitiga sama kaki");
        }else if (i==j && i==k && j==k){
            System.out.printIn("Segitiga sama sisi");
        }else if ((i+j)>k || (i+k)>j || (j+k)>i){
            System.out.printIn("Segitga sembranag");
        }
    
        obj.close();
    }
}   