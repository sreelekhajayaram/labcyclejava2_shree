/**
 * Task 7: Demonstrate finalize() method
 * Expected Output: Object Created finalize() method called
 */
public class FinalizeMethod {
    public static void main(String[] args) throws InterruptedException {
        FinalizeTest test = new FinalizeTest();
        System.out.print("Object Created ");
        test = null;
        System.gc();
        Thread.sleep(100);
    }
}

class FinalizeTest {
    @Override
    protected void finalize() throws Throwable {
        System.out.println("finalize() method called");
    }
}
