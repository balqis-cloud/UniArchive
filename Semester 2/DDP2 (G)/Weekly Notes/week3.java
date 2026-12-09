public class week3 {
    public static int recFact(int n){
        if (n==1){
            return 1 ;
        } else{
            return n * recFact(n-1);
        }
    }

    // Pangkat
    public static int pangkat(int a, int b){
        if (b==0){
            return 1;
        } else{
            return a * pangkat(a, b-1);
        }
    }

    public static int pnjng(String x){
        if (x.substring(0) == ""){
            return 0;
        } else{
            return x.substring(0, 1).length() + pnjng(x.substring(1));
        }
    }

    public static boolean palindrome(String f){
        if (f.length() == 0 || f.length() == 1){
            return true;
        } else{
            return (f.charAt(0) == f.charAt(f.length()-1) && palindrome(f.substring(1, f.length() - 1)));
        }
    }

    public static void main(String[] args){
        System.out.println(pangkat(2,3));
        System.out.println(pnjng("Hello"));
        System.out.println(palindrome("abbA")); //!!!!!!!!!!!!
    }
}