package org.weather;

import org.weather.rc_exploiter.ResourcesExploiter;
import org.weather.workers.ThreadedWorkerWithSync;

public class Main {
    public static void main(String[] args) {
        // Tạo tài nguyên chia sẻ
        ResourcesExploiter resource = new ResourcesExploiter(0);

        // Tạo 3 worker có đồng bộ
        ThreadedWorkerWithSync worker1 = new ThreadedWorkerWithSync(resource);
        ThreadedWorkerWithSync worker2 = new ThreadedWorkerWithSync(resource);
        ThreadedWorkerWithSync worker3 = new ThreadedWorkerWithSync(resource);

        // Khởi động các luồng
        worker1.start();
        worker2.start();
        worker3.start();

        // Chờ các luồng hoàn tất
        try {
            worker1.join();
            worker2.join();
            worker3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // In kết quả cuối cùng của rsc
        System.out.println("Giá trị cuối cùng của rsc (có đồng bộ): " + resource.getRsc());
    }
}

