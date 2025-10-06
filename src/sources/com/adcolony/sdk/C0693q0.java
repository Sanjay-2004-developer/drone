package com.adcolony.sdk;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* renamed from: com.adcolony.sdk.q0 */
/* loaded from: classes.dex */
class C0693q0<T> {

    /* renamed from: a */
    private final List<Callable<T>> f737a = new ArrayList();

    /* renamed from: b */
    private boolean f738b = false;

    /* renamed from: com.adcolony.sdk.q0$a */
    interface a<T> extends Callable<T> {
        /* renamed from: a */
        T m860a();
    }

    C0693q0() {
    }

    /* renamed from: a */
    void m858a(Callable<T> callable) {
        if (this.f738b) {
            return;
        }
        this.f737a.add(callable);
    }

    /* renamed from: b */
    boolean m859b() {
        return this.f737a.isEmpty();
    }

    /* renamed from: a */
    List<T> m856a() {
        return m857a(-1L);
    }

    /* renamed from: a */
    List<T> m857a(long j2) {
        List<Future<T>> invokeAll;
        this.f738b = true;
        ArrayList arrayList = new ArrayList();
        ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(this.f737a.size());
        ArrayList arrayList2 = new ArrayList();
        try {
            if (j2 > 0) {
                invokeAll = newFixedThreadPool.invokeAll(this.f737a, j2, TimeUnit.MILLISECONDS);
            } else {
                invokeAll = newFixedThreadPool.invokeAll(this.f737a);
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
            } else if (this.f737a.get(i2) instanceof a) {
                arrayList.add(((a) this.f737a.get(i2)).m860a());
            }
        }
        return arrayList;
    }
}
