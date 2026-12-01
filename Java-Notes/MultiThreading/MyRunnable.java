public class MyRunnable {
    public static void main(String[] args) {
        
        System.out.println("MulitThreading : Implements Runnable");

        // Thread t = new Thread(new MyTask(), "T1 Worker");
        // t.start();

        new Thread(() -> System.out.println("Hello , Lambda Expression ...")).start();

        MyTask task = new MyTask();  // task = just the job 
        
        Thread t = new Thread(task);   // wrap it in a thread

        t.start();




        // Simplest Runnable Example Called via Thread

        // Create a Runnable using a lambda
        Runnable task1 = () -> System.out.println("Running in: Task 1 " + Thread.currentThread().getName());

        // Wrap it in a Thread and start it
        Thread thread = new Thread(task1);
        thread.start();



        // Classic (pre-lambda) version

        Runnable task2 = new Runnable() {
            @Override 
            public void run() {
                System.out.println("Hello, I M Task2 !");
            }
        };

        new Thread(task2).start();


        // Even shorter
        new Thread(() -> System.out.println("Hi from thread")).start();

        
    }
}

class MyTask implements Runnable {

    @Override
    public void run() {
        System.out.println("Running in " + Thread.currentThread().getName());
    }
    
}


// Runnable.run() returns void and can't throw checked exceptions.
// Callable.call() returns a value and can throw.

// Race condition = multiple threads reading/writing shared data → corrupted results.

// Deadlock — The Classic Trap 
// Two threads each hold a lock the other wants → both wait forever.



// Differece Between Thread Class and Runnable Interface 
//        Thread Class                    Runnable Interface 
//      single inherit                     multiple inherit 
//        extends Thread                    implements runnable
//     The thread itself (the worker)          The task (the work to do)
// Thread = the worker.
// Runnable = the job the worker does.