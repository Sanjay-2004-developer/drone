package com.bytedance.sdk.openadsdk.p270l;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* compiled from: CrashMonitor.java */
/* renamed from: com.bytedance.sdk.openadsdk.l.b */
/* loaded from: classes2.dex */
public class C3107b {

    /* renamed from: b */
    private C3113h f12668b;

    /* renamed from: d */
    private int f12670d;

    /* renamed from: e */
    private a f12671e;

    /* renamed from: a */
    private ScheduledExecutorService f12667a = null;

    /* renamed from: c */
    private long f12669c = 0;

    /* compiled from: CrashMonitor.java */
    /* renamed from: com.bytedance.sdk.openadsdk.l.b$a */
    public interface a {
        /* renamed from: a */
        void m17865a();
    }

    public C3107b(C3113h c3113h, int i2) {
        this.f12668b = c3113h;
        this.f12670d = i2;
    }

    /* renamed from: a */
    public void m17863a(long j2) {
        this.f12669c = j2;
    }

    /* renamed from: a */
    public void m17862a(int i2) {
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1);
        this.f12667a = newScheduledThreadPool;
        newScheduledThreadPool.scheduleAtFixedRate(new Runnable() { // from class: com.bytedance.sdk.openadsdk.l.b.1
            @Override // java.lang.Runnable
            public void run() {
                C3112g.m17886a("Playable_CrashMonitor", "-- check page stuck  " + (System.currentTimeMillis() - C3107b.this.f12669c));
                if (System.currentTimeMillis() - C3107b.this.f12669c > C3107b.this.f12670d) {
                    C3107b.this.f12667a.shutdown();
                    if (C3107b.this.f12668b != null) {
                        C3107b.this.f12668b.m17944b(0, "Automatic detection of stuck");
                    }
                    if (C3107b.this.f12671e != null) {
                        C3107b.this.f12671e.m17865a();
                    }
                }
            }
        }, 0L, i2, TimeUnit.MILLISECONDS);
    }

    /* renamed from: a */
    public void m17861a() {
        ScheduledExecutorService scheduledExecutorService = this.f12667a;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdown();
        }
    }

    /* renamed from: b */
    public boolean m17864b() {
        ScheduledExecutorService scheduledExecutorService = this.f12667a;
        if (scheduledExecutorService != null) {
            return scheduledExecutorService.isShutdown();
        }
        return true;
    }
}
