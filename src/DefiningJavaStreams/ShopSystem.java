package DefiningJavaStreams;

public class ShopSystem {
    private static final int MAX_PRODUCTS = 3;  // Максимальное количество товаров в магазине
    private static int productsInShop = 0;       // Текущее количество товаров
    private static int totalProduced = 0;        // Общее количество произведенных товаров
    private static final Object lock = new Object();

    public static void main(String[] args) {
        // Создаем потоки
        Thread producer = new Thread(ShopSystem::produceProducts);
        Thread consumer = new Thread(ShopSystem::buyProducts);

        producer.start();
        consumer.start();
    }

    // Метод производителя
    private static void produceProducts() {
        for (int i = 0; i < 5; i++) {  // Производим 5 единиц продукта
            synchronized (lock) {
                while (productsInShop >= MAX_PRODUCTS) {
                    try {
                        lock.wait();  // Ждем, если магазин заполнен
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }

                productsInShop++;
                totalProduced++;
                System.out.println("Произведено: " + totalProduced + ", в магазине: " + productsInShop);
                lock.notifyAll();  // Уведомляем покупателя
            }

            try {
                Thread.sleep(100);  // Имитация времени производства
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    // Метод покупателя
    private static void buyProducts() {
        int bought = 0;
        while (bought < 5) {  // Покупаем 5 единиц продукта
            synchronized (lock) {
                while (productsInShop == 0) {
                    try {
                        lock.wait();  // Ждем, пока что-то появится в магазине
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }

                if (totalProduced > bought) {  // Проверяем, что есть что купить
                    productsInShop--;
                    bought++;
                    System.out.println("Куплено: " + bought + ", в магазине: " + productsInShop);
                    lock.notifyAll();  // Уведомляем производителя
                }
            }

            try {
                Thread.sleep(150);  // Имитация времени покупки
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

