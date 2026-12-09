import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class SampleExecutors {

    public static void main(String[] args){

        // Create a fixed thread pool
        ExecutorService executor = Executors.newFixedThreadPool(2);

        try{

            // Submit a task
            Future<String> result = executor.submit(() -> "Hello Govind");

            // Retrieve the result
            System.out.println(result.get());

        } catch (InterruptedException e){
            Thread.currentThread().interrupt();
        } catch (ExecutionException e){
            System.out.println(e.getCause());
        } finally{

            // Shut down the executor
            executor.shutdown();
        }
    }
}

