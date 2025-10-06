package com.apm.insight.j;

import android.os.Handler;

/* loaded from: classes.dex */
public abstract class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private Handler f1062a;

    /* renamed from: b, reason: collision with root package name */
    private final long f1063b;

    /* renamed from: c, reason: collision with root package name */
    private final long f1064c;

    a(Handler handler, long j2, long j3) {
        this.f1062a = handler;
        this.f1063b = j2;
        this.f1064c = j3;
    }

    void a() {
        long b2 = b();
        Handler handler = this.f1062a;
        if (b2 > 0) {
            handler.postDelayed(this, b());
        } else {
            handler.post(this);
        }
    }

    void a(long j2) {
        if (j2 > 0) {
            this.f1062a.postDelayed(this, j2);
        } else {
            this.f1062a.post(this);
        }
    }

    long b() {
        return this.f1063b;
    }

    long c() {
        return this.f1064c;
    }
}
