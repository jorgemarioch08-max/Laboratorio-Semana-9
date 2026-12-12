package logica;

public class PauseControl {
    private boolean pausa;

    public synchronized void pause()  {
        pausa = true;
        notifyAll();
    }

    public synchronized void resume()  {
        pausa = false;
        notifyAll();
    }

    public synchronized boolean isPausa() {
        return pausa;
    }

    public synchronized void checkPausa() throws InterruptedException {
        while (pausa)
            wait();
    }

    public synchronized void sleep(long ms) throws InterruptedException {
        long remaining = ms;
        while (remaining > 0) {
            while (pausa)
                wait();
            long start = System.currentTimeMillis();
            wait(remaining);
            remaining -= System.currentTimeMillis() - start;
        }
    }
}
