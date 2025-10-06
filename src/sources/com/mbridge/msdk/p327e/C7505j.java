package com.mbridge.msdk.p327e;

import android.util.Log;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: ExecutorManager.java */
/* renamed from: com.mbridge.msdk.e.j */
/* loaded from: classes3.dex */
final class C7505j {

    /* renamed from: a */
    private final Executor f19986a = new ThreadPoolExecutor(1, 1, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.mbridge.msdk.e.j.1
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new Thread(runnable, "MBridgeTrackThread");
        }
    }, new ThreadPoolExecutor.DiscardPolicy());

    /* renamed from: b */
    private final Executor f19987b = new ThreadPoolExecutor(1, 1, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.mbridge.msdk.e.j.2
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new Thread(runnable, "MBridgeTrackDatabaseThread");
        }
    }, new ThreadPoolExecutor.DiscardPolicy());

    /* renamed from: a */
    public final void m24945a(Runnable runnable) {
        this.f19986a.execute(new a(runnable));
    }

    /* renamed from: b */
    public final void m24946b(Runnable runnable) {
        this.f19987b.execute(new a(runnable));
    }

    /* compiled from: ExecutorManager.java */
    /* renamed from: com.mbridge.msdk.e.j$a */
    private static final class a implements Runnable {

        /* renamed from: a */
        private final Runnable f19990a;

        public a(Runnable runnable) {
            this.f19990a = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (C7520y.m25049a(this.f19990a)) {
                return;
            }
            try {
                this.f19990a.run();
            } catch (Exception e2) {
                if (C7462a.f19844a) {
                    Log.e("TrackManager", "execute error", e2);
                }
            }
        }
    }
}
