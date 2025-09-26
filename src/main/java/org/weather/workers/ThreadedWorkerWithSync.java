package org.weather.workers;

import org.weather.rc_exploiter.ResourcesExploiter;

public class ThreadedWorkerWithSync extends Thread {
    // Tài nguyên chia sẻ
    private ResourcesExploiter rExp;

    // Phương thức khởi tạo
    public ThreadedWorkerWithSync(ResourcesExploiter rExp) {
        this.rExp = rExp;
    }

    @Override
    public void run() {
        // Sử dụng synchronized để đảm bảo an toàn truy cập tài nguyên
        synchronized (rExp) {
            for (int i = 0; i < 1000; i++) {
                rExp.exploit();
            }
        }
    }
}

