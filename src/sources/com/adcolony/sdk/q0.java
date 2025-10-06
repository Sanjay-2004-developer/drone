package com.adcolony.sdk;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
class q0<T> {

    /* renamed from: a, reason: collision with root package name */
    private final List<Callable<T>> f594a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private boolean f595b = false;

    interface a<T> extends Callable<T> {
        T a();
    }

    q0() {
    }

    void a(Callable<T> callable) {
        if (this.f595b) {
            return;
        }
        this.f594a.add(callable);
    }

    boolean b() {
        return this.f594a.isEmpty();
    }

    List<T> a() {
        return a(-1L);
    }

    List<T> a(long j2) {
        List<Future<T>> invokeAll;
        this.f595b = true;
        ArrayList arrayList = new ArrayList();
        ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(this.f594a.size());
        ArrayList arrayList2 = new ArrayList();
        try {
            if (j2 > 0) {
                invokeAll = newFixedThreadPool.invokeAll(this.f594a, j2, TimeUnit.MILLISECONDS);
            } else {
                invokeAll = newFixedThreadPool.invokeAll(this.f594a);
            }
            arrayList2.addAll(invokeAll);
            newFixedThreadPool.shutdownNow();
        } catch (Exception unused) {
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            Future future = (Future) arrayList2.get(i2);
            if (!future.isCancelled()) {
                try {
                    arrayList.add(future.get());
                } catch (Exception unused2) {
                }
            } else if (this.f594a.get(i2) instanceof a) {
                arrayList.add(((a) this.f594a.get(i2)).a());
            }
        }
        return arrayList;
    }
}
