    package ejercicio4;

    public class Semaforo {
        private String coche;
        public boolean verde = true;

        public void esperarVerde (String coche) throws InterruptedException {
            if (verde = false) {
                wait();
            }
        }

        public void verdeNotify () throws InterruptedException {
            if (verde != false) {
                notify();
            }
        }

        public void verdeNotifyAll () throws InterruptedException {
            if (verde != false) {
                notifyAll();
            }
        }
    }
