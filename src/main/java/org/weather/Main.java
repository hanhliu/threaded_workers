package org.weather;

import org.weather.rc_exploiter.ResourcesExploiterWithLock;
import org.weather.workers.ThreadedWorkerWithLock;

public class Main {
    public static void main(String[] args) {
        // Tạo tài nguyên chia sẻ với lock
        ResourcesExploiterWithLock resource = new ResourcesExploiterWithLock(0);

        // Tạo 3 worker dùng lock
        ThreadedWorkerWithLock worker1 = new ThreadedWorkerWithLock(resource);
        ThreadedWorkerWithLock worker2 = new ThreadedWorkerWithLock(resource);
        ThreadedWorkerWithLock worker3 = new ThreadedWorkerWithLock(resource);

        // Khởi động các luồng
        worker1.start();
        worker2.start();
        worker3.start();

        // Chờ các luồng kết thúc
        try {
            worker1.join();
            worker2.join();
            worker3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // In kết quả cuối cùng của rsc
        System.out.println("Giá trị cuối cùng của rsc (dùng Lock): " + resource.getRsc());
    }
}


