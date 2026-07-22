/**
 * Task 6: Request garbage collection using System.gc()
 * Expected Output: Object Created Garbage Collection Requested Object Destroyed
 */
public class GarbageCollection {
    public static void main(String[] args) throws InterruptedException {
        GCObject obj = new GCObject();
        System.out.print("Object Created ");
        obj = null; 
        
        System.out.print("Garbage Collection Requested ");
        System.gc();
        
        Thread.sleep(100);
    }
}

class GCObject {
    @Override
    protected void finalize() throws Throwable {
        System.out.println("Object Destroyed");
    }
}
