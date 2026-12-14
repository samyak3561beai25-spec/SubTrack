
package com.subtrack.threading;

import java.util.concurrent.*;
import java.util.ArrayList;
import java.util.List;

public class BackgroundTaskManager {

    private final ScheduledExecutorService scheduler;

    private final List<ScheduledFuture<?>> tasks;

    public BackgroundTaskManager() {

        scheduler =
            Executors.newScheduledThreadPool(3);

        tasks = new ArrayList<>();
    }

    // Add a repeating background task
    public void scheduleTask(
            Runnable task,
            long initialDelay,
            long interval,
            TimeUnit unit) {

        ScheduledFuture<?> future =
            scheduler.scheduleAtFixedRate(
                task,
                initialDelay,
                interval,
                unit
            );

        tasks.add(future);
    }

    // Stop all scheduled tasks
    public void stopAllTasks() {

        for (ScheduledFuture<?> task : tasks) {
            task.cancel(true);
        }

        tasks.clear();

        scheduler.shutdownNow();

        try {
            if (!scheduler.awaitTermination(
                    5, TimeUnit.SECONDS)) {

                System.out.println(
                    "Some background tasks are still stopping."
                );
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println(
            "[SYSTEM] All background tasks stopped."
        );
    }
}
