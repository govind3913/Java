public calss TryCatchFinally {

    public static void main(String[] args) {
        system.out.println(getTryCatchFinally());
    }


    public static string getTryCatchFinally() {
        try {
            System.out.println("Inside try block");
            return "Returning from try block";
        } catch (Exception e) {
            System.out.println("InSide catch block");
            return "Returning from catch block";
        } finally {
            System.out.println("Inside finally block");
            return "Returning from finally block";
        }
        return "Returning from main method";
    }
}