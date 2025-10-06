package com.ironsource.environment.workerthread;

import com.ironsource.environment.workerthread.WorkerResult;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class WorkerManager<T> {

    /* renamed from: a */
    List<Callable<T>> f14915a = new ArrayList();

    /* renamed from: b */
    private final ExecutorService f14916b;

    public interface WorkEndedListener<T> {
        void onWorkCompleted(List<WorkerResult<T>> list, long j2);

        void onWorkFailed(String str);
    }

    public WorkerManager(ExecutorService executorService) {
        this.f14916b = executorService;
    }

    public void addCallable(Callable<T> callable) {
        this.f14915a.add(callable);
    }

    public void startWork(WorkEndedListener<T> workEndedListener, long j2, TimeUnit timeUnit) {
        WorkerResult.Canceled canceled;
        if (this.f14916b.isShutdown()) {
            workEndedListener.onWorkFailed("can not start work, executor has been shut down");
            return;
        }
        if (this.f14915a.isEmpty()) {
            workEndedListener.onWorkFailed("can not start work, callable list is empty");
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        try {
            List<Future<T>> invokeAll = this.f14916b.invokeAll(this.f14915a, j2, timeUnit);
            for (int i2 = 0; i2 < invokeAll.size(); i2++) {
                Future<T> future = invokeAll.get(i2);
                if (!future.isDone() || future.isCancelled()) {
                    canceled = new WorkerResult.Canceled(this.f14915a.get(i2));
                } else {
                    try {
                        arrayList.add(new WorkerResult.Completed(future.get()));
                    } catch (InterruptedException e2) {
                        e = e2;
                        arrayList.add(new WorkerResult.Failed(this.f14915a.get(i2), e));
                    } catch (CancellationException unused) {
                        canceled = new WorkerResult.Canceled(this.f14915a.get(i2));
                    } catch (ExecutionException e3) {
                        e = e3;
                        arrayList.add(new WorkerResult.Failed(this.f14915a.get(i2), e));
                    }
                }
                arrayList.add(canceled);
            }
            workEndedListener.onWorkCompleted(arrayList, System.currentTimeMillis() - currentTimeMillis);
            this.f14916b.shutdownNow();
        } catch (Exception e4) {
            e4.printStackTrace();
            workEndedListener.onWorkFailed("failed to invoke callables, error= " + e4.getMessage());
            this.f14916b.shutdownNow();
        }
    }
}
