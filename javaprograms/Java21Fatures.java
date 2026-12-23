
record EmployeeEvent(String eventType, String employeeId, String department, String status) {
}
public class Java21Fatures {

    static void main(String[] args) throws InterruptedException {
        // Using the new 'record' feature in Java 21
        EmployeeEvent event = new EmployeeEvent("Hired", "E123", "Engineering", "Active");
        if (event instanceof EmployeeEvent(String eventType, String employeeId, String department, String status)) {
            System.out.println(employeeId);
        }

        //pattern matching for switch
        Object number = 10L;
        String result = switch (number) {
            case Integer i -> "Integer " + i;
            case Long l -> "Long " + l;
            case String s -> "String " + s;
            default -> "Unknown";
        };
        System.out.print(result);


        Thread vThread = Thread.startVirtualThread(() -> {
            System.out.println("Virtual Thread Running");
        });

        // Wait for the virtual thread to finish before main exits
        vThread.join();
    }
}
