package com.bytedance.sdk.openadsdk.l;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* compiled from: CrashMonitor.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: b, reason: collision with root package name */
    private h f7389b;

    /* renamed from: d, reason: collision with root package name */
    private int f7391d;

    /* renamed from: e, reason: collision with root package name */
    private a f7392e;

    /* renamed from: a, reason: collision with root package name */
    private ScheduledExecutorService f7388a = null;

    /* renamed from: c, reason: collision with root package name */
    private long f7390c = 0;

    /* compiled from: CrashMonitor.java */
    public interface a {
        void a();
    }

    public b(h hVar, int i2) {
        this.f7389b = hVar;
        this.f7391d = i2;
    }

    public void a(long j2) {
        this.f7390c = j2;
    }

    public void a(int i2) {
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1);
        this.f7388a = newScheduledThreadPool;
        newScheduledThreadPool.scheduleAtFixedRate(new Runnable() { // from class: com.bytedance.sdk.openadsdk.l.b.1
            @Override // java.lang.Runnable
            public void run() {
                g.a("Playable_CrashMonitor", "-- check page stuck  " + (System.currentTimeMillis() - b.this.f7390c));
                if (System.currentTimeMillis() - b.this.f7390c > b.this.f7391d) {
                    b.this.f7388a.shutdown();
                    if (b.this.f7389b != null) {
                        b.this.f7389b.b(0, "Automatic detection of stuck");
                    }
                    if (b.this.f7392e != null) {
                        b.this.f7392e.a();
                    }
                }
            }
        }, 0L, i2, TimeUnit.MILLISECONDS);
    }

    public void a() {
        ScheduledExecutorService scheduledExecutorService = this.f7388a;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdown();
        }
    }

    public boolean b() {
        ScheduledExecutorService scheduledExecutorService = this.f7388a;
        if (scheduledExecutorService != null) {
            return scheduledExecutorService.isShutdown();
        }
        return true;
    }
}
