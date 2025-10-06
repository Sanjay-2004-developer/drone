package com.apm.insight.p018j;

import android.os.Handler;

/* renamed from: com.apm.insight.j.a */
/* loaded from: classes.dex */
public abstract class AbstractRunnableC0794a implements Runnable {

    /* renamed from: a */
    private Handler f1225a;

    /* renamed from: b */
    private final long f1226b;

    /* renamed from: c */
    private final long f1227c;

    AbstractRunnableC0794a(Handler handler, long j2, long j3) {
        this.f1225a = handler;
        this.f1226b = j2;
        this.f1227c = j3;
    }

    /* renamed from: a */
    void m1506a() {
        long m1508b = m1508b();
        Handler handler = this.f1225a;
        if (m1508b > 0) {
            handler.postDelayed(this, m1508b());
        } else {
            handler.post(this);
        }
    }

    /* renamed from: a */
    void m1507a(long j2) {
        if (j2 > 0) {
            this.f1225a.postDelayed(this, j2);
        } else {
            this.f1225a.post(this);
        }
    }

    /* renamed from: b */
    long m1508b() {
        return this.f1226b;
    }

    /* renamed from: c */
    long m1509c() {
        return this.f1227c;
    }
}
