public class DelayTask {
    public static void main(String[] args) {
        System.out.println("Запуск потокiв (чекаємо)...");

        // Створюємо перший потік: чекає 1 секунду і виводить "1"
        Thread thread1 = new Thread(() -> {
            try {
                Thread.sleep(1000); // 1000 мілісекунд = 1 секунда
                System.out.println("1");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        // Створюємо другий потік: чекає 2 секунди і виводить "2"
        Thread thread2 = new Thread(() -> {
            try {
                Thread.sleep(2000); // 2000 мілісекунд = 2 секунди
                System.out.println("2");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        // Створюємо третій потік: чекає 3 секунди і виводить "3"
        Thread thread3 = new Thread(() -> {
            try {
                Thread.sleep(3000); // 3000 мілісекунд = 3 секунди
                System.out.println("3");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        // Запускаємо всі три потоки одночасно
        thread1.start();
        thread2.start();
        thread3.start();
    }
}