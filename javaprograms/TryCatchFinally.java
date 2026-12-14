public class TryCatchFinally {

    static void main(String[] args) {
        System.out.println(getTryCatchFinally());
    }


    public static String getTryCatchFinally() {
        try {
            return "Returning from try block";
        } catch (Exception e) {
            System.out.println("InSide catch block");
            return "Returning from catch block";
        } finally {
            System.out.println("Inside finally block");
            return "Returning from finally block";
        }
        //return "Returning from main method"; this line will never be
        // executed because the return statement in the finally block will
        // always be executed before this line.
    }
}

// finally block is always executed whether an exception is handled or not.
// If there is a return statement in the finally block,
// it will override any previous return statements in the try or catch blocks.
////output will be Inside try block
/// Inside finally block
/// Returning from finally block