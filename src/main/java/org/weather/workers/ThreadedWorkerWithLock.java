package org.weather.workers;

import org.weather.rc_exploiter.ResourcesExploiterWithLock;

public class ThreadedWorkerWithLock extends Thread {
    // Tài nguyên chia sẻ có dùng lock
    private ResourcesExploiterWithLock rExp;

    // Phương thức khởi tạo
    public ThreadedWorkerWithLock(ResourcesExploiterWithLock rExp) {
        this.rExp = rExp;
    }

    @Override
    public void run() {
        for (int i = 0; i < 1000; i++) {
            rExp.exploit();
        }
    }
}

