package anywheresoftware.b4a;

import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class B4AThreadPool {
    private static final int THREADS_SPARE = 5;
    private final WeakHashMap<Object, ConcurrentHashMap<Integer, Future<?>>> futures = new WeakHashMap<>();
    private final ConcurrentLinkedQueue<QueuedTask> queueOfTasks = new ConcurrentLinkedQueue<>();
    private ThreadPoolExecutor pool = new ThreadPoolExecutor(0, 50, 60, TimeUnit.SECONDS, new SynchronousQueue()) { // from class: anywheresoftware.b4a.B4AThreadPool.1
        @Override // java.util.concurrent.ThreadPoolExecutor
        protected void afterExecute(Runnable r, Throwable t) {
            for (int i = 0; i < 1; i++) {
                QueuedTask qt = (QueuedTask) B4AThreadPool.this.queueOfTasks.poll();
                if (qt != null) {
                    BA.handler.post(qt);
                }
            }
        }
    };

    public B4AThreadPool() {
        this.pool.setThreadFactory(new MyThreadFactory(null));
    }

    private static class MyThreadFactory implements ThreadFactory {
        private final ThreadFactory defaultFactory;

        private MyThreadFactory() {
            this.defaultFactory = Executors.defaultThreadFactory();
        }

        /* synthetic */ MyThreadFactory(MyThreadFactory myThreadFactory) {
            this();
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r) {
            Thread t = this.defaultFactory.newThread(r);
            t.setDaemon(true);
            return t;
        }
    }

    public void submit(Runnable task, Object container, int taskId) {
        if (this.pool.getActiveCount() > this.pool.getMaximumPoolSize() - 5) {
            this.queueOfTasks.add(new QueuedTask(task, container, taskId));
        } else {
            submitToPool(task, container, taskId);
        }
    }

    class QueuedTask implements Runnable {
        final Object container;
        final Runnable task;
        final int taskId;

        public QueuedTask(Runnable task, Object container, int taskId) {
            this.task = task;
            this.container = container;
            this.taskId = taskId;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (B4AThreadPool.this.pool.getActiveCount() > B4AThreadPool.this.pool.getMaximumPoolSize() - 5) {
                BA.handler.postDelayed(this, 50L);
            } else {
                B4AThreadPool.this.submitToPool(this.task, this.container, this.taskId);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void submitToPool(Runnable task, Object container, int taskId) {
        ConcurrentHashMap<Integer, Future<?>> map;
        try {
            Future<?> f = this.pool.submit(task);
            synchronized (this.futures) {
                map = this.futures.get(container);
                if (map == null) {
                    map = new ConcurrentHashMap<>();
                    this.futures.put(container, map);
                }
            }
            Iterator<Future<?>> it = map.values().iterator();
            while (it.hasNext()) {
                Future<?> fit = it.next();
                if (fit.isDone()) {
                    it.remove();
                }
            }
            map.put(Integer.valueOf(taskId), f);
        } catch (RejectedExecutionException e) {
            try {
                Thread.sleep(100L);
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
            submitToPool(task, container, taskId);
        }
    }

    public boolean isRunning(Object container, int taskId) {
        Future<?> f;
        ConcurrentHashMap<Integer, Future<?>> map = this.futures.get(container);
        return (map == null || (f = map.get(Integer.valueOf(taskId))) == null || f.isDone()) ? false : true;
    }

    public void markTaskAsFinished(Object container, int taskId) {
        ConcurrentHashMap<Integer, Future<?>> map = this.futures.get(container);
        if (map != null) {
            map.remove(Integer.valueOf(taskId));
        }
    }
}
