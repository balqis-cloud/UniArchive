public class KuisException {
  public static void main(String[] args) {
    try {
      method1();
    }
    catch (Exception ex) {
      System.out.println(ex.getMessage());
    }
  }

  public static void method1() throws Exception {
    try {
      method2();
    }
    catch (MyException2 ex) {
      throw new MyException2("New info from method1", ex);
    }
    catch (MyException1 ex) {
      throw new MyException1("New info from method1", ex);
    }
    catch (Exception ex) {
      throw new Exception("New info from method1", ex);
    }
  }
 
  public static void method2() throws MyException1 {
    throw new MyException2("New info from method2");
  }
}
 
class MyException1 extends Exception{
    MyException1(String message){
        super("MyException1: " + message);
    }
    MyException1(String message, Exception ex){
        this(message);
    }
 }
 
 
class MyException2 extends MyException1{
    MyException2(String message){
        super("MyException2: " + message);
    }
    MyException2(String message, Exception ex){
        super("MyException2: " + message, ex);
    }
}
 