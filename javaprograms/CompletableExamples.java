import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class CompletableExamples {

    static void main(String[] args) throws ExecutionException, InterruptedException {
        // Example of using CompletableFuture to run asynchronous tasks
        CompletableFuture<String> futureObj = CompletableFuture.supplyAsync(() ->
                "Result from async task"
        );
        System.out.println(futureObj.get()); //Result from async task

        CompletableFuture<Integer> future = CompletableFuture.supplyAsync(() -> 10);
        CompletableFuture<Integer> thenapply = future.thenApply(n -> n * 2);
        // Combine two independent futures
        CompletableFuture<Integer> combined = future.thenCombine(
                CompletableFuture.supplyAsync(() -> 5),
                Integer::sum
        );

        // Chain a dependent task
        CompletableFuture<Integer> composed = future.thenCompose(n ->
                CompletableFuture.supplyAsync(() -> n * 3));

        System.out.println("ThenApply:" + thenapply.join()); // ThenApply:20
        System.out.println("thenCombine: " + combined.join());// thenCombine: 15
        System.out.println("thenCompose: " + composed.join()); //   thenCompose: 30


        CompletableFuture<Integer> f1 = CompletableFuture.supplyAsync(() -> 10);

        CompletableFuture<Integer> f2 = CompletableFuture.supplyAsync(() -> 20);

        // Wait for all futures
        CompletableFuture.allOf(f1, f2).join();

        System.out.println("Future 1: " + f1.join()); //Future 1: 10
        System.out.println("Future 2: " + f2.join()); //Future 2: 20

        // Retrieve the result of any completed future
        Object result = CompletableFuture.anyOf(f1, f2).join();

        System.out.println("Any result: " + result); //Any result: 10

        CompletableFuture<Integer> operations = CompletableFuture.supplyAsync(() -> 10 / 0);

        // Return a fallback value
        CompletableFuture<Integer> recovered = operations.exceptionally(ex -> 0);

        // Handle both result and exception
        CompletableFuture<String> handled = operations.handle((results, ex) ->
                ex != null ? "Computation failed" : "Result: " + results);

        System.out.println(recovered.join());  //0
        System.out.println(handled.join()); //Computation failed
    }
}
