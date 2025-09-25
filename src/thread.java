public class thread extends Thread {
    public void run() {
        try{
            for (int i = 1; i < 11; i++) {
                if (i%2!=0)
                    System.out.println("thread 1 " + i);
                Thread.sleep(10000);

            }
        }
        catch (InterruptedException e){
            System.out.println(e.getMessage());
        }

    }
}