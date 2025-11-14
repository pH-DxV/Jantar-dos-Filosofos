import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class JantarDosFilosofos {

    public static void main(String[] args) {
        
        final int NUM_FILOSOFOS = 5;

        // O "Garçom" é um único Mutex (Lock) que protege a mesa inteira.
        // Apenas um filósofo pode obter este lock por vez.
        Lock garcom = new ReentrantLock();

        // Crie e inicie as threads dos filósofos
        Filosofo[] filosofos = new Filosofo[NUM_FILOSOFOS];
        Thread[] threads = new Thread[NUM_FILOSOFOS];

        for (int i = 0; i < NUM_FILOSOFOS; i++) {
            // Passe o mesmo "garçom" para todos os filósofos
            filosofos[i] = new Filosofo(i, garcom);
            
            threads[i] = new Thread(filosofos[i]);
            threads[i].start();
        }
        
        System.out.println("O jantar começou!");
    }
}