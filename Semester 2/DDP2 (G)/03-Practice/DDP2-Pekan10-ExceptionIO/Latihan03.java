/* 
  Notes: Ini bukan contoh pemanfaatan exception yang benar. Latihan/tugas ini sekedar untuk melatih penggunaan exception.
  Untuk pemeriksaan umur, seharusnya pakai logik if-then-else saja.   
  */


class Latihan03{ 
    static void fun() { 
        try{ 
            throw new NullPointerException("demo"); 
        } 
        catch(NullPointerException e){ 
            System.out.println("Caught inside fun()."); 
            throw e; // rethrowing the exception 
        } 
    } 

    public static void main(String args[]) { 
        try{ 
            fun(); 
        } 
        catch(NullPointerException e){ 
            System.out.println("Caught in main with message: " + e.getMessage()); 
        }       
        try{
            checkAge(19);
            checkAge(15);
        }
        catch(ArithmeticException e){
          System.out.println(e.getMessage());
        }

        System.out.println("Program berhenti normal");
    } 

    static void checkAge(int age) { 
      if (age < 18) {
        throw new ArithmeticException("Access denied - You must be at least 18 years old."); 
      } else {
        System.out.println("Access granted - You are old enough!"); 
      }
   } 


} 