package thread.start;

public class HelloThreadMain {
    static void main() {

        Thread thread = Thread.currentThread();

        System.out.println(thread.getName() + ": main() start");

        HelloThread helloThread = new HelloThread();
//        BadThread helloThread = new BadThread();

        System.out.println(Thread.currentThread().getName() + ": start() 호출 전");
        helloThread.start();
        System.out.println(Thread.currentThread().getName() + ": start() 호출 후");
        // main 쓰레드는 start() 메서드를 통해 Thread-0 쓰레드에게 실행을 지시할 뿐, 직접 실행시키지 않음.
        System.out.println(thread.getName() + ": main() end");


    }
}
