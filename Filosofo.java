import java.util.Random;
import java.util.concurrent.locks.Lock;

public class Filosofo implements Runnable {

    private int id;
    private Lock garcom; // O Mutex central
    private Random random = new Random();

    public Filosofo(int id, Lock garcom) {
        this.id = id;
        this.garcom = garcom;
    }

    // Ação de pensar
    private void pensar() throws InterruptedException {
        System.out.println("Filósofo f" + id + " está PENSANDO.");
        // Pensa por um tempo aleatório
        Thread.sleep(random.nextInt(1500) + 500);
    }

    // Ação de comer
    private void comer() throws InterruptedException {
        System.out.println("Filósofo f" + id + " está COMENDO (pegou p" + id + " e p" + ((id + 1) % 5) + ").");
        // Come por um tempo aleatório
        Thread.sleep(random.nextInt(1500) + 500);
    }

    @Override
    public void run() {
        try {
            while (true) {
                
                // 1. PENSAR
                pensar();

                // 2. PEDIR PERMISSÃO AO GARÇOM
                System.out.println("Filósofo f" + id + " está FAMINTO e chama o Garçom.");
                
                // Tenta pegar o lock. Se estiver ocupado, a thread
                // "dorme" e entra na fila (espera bloqueada).
                // Isso evita deadlock e inanição (se o lock for "justo").
                garcom.lock();
                
                try {
                    // 3. COMER
                    // Se ele chegou aqui, o Garçom deu permissão.
                    // Ele tem acesso exclusivo à mesa.
                    comer();
                
                } finally {
                    // 4. LIBERAR O GARÇOM
                    // Libera o lock para que o próximo na fila possa comer.
                    System.out.println("Filósofo f" + id + " soltou os hashis e liberou o Garçom.");
                    garcom.unlock();
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Filósofo f" + id + " foi interrompido.");
        }
    }
}