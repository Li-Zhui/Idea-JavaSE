package NewMethodOfInterface;

public interface NewMethod {
    default void print() // == public void print()
    {
        System.out.println("NewMethod");
    }
    static void print1() // == public static void print1()
    {
        System.out.println("NewMethod1");
    }
    private void print2() // == private void print2()
    {
        System.out.println("NewMethod2");
    }
}
