package com.ironsource.mediationsdk;

import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes3.dex */
public class a1 {

    /* renamed from: a, reason: collision with root package name */
    private com.ironsource.mediationsdk.utils.d f9154a;

    /* renamed from: b, reason: collision with root package name */
    private b1 f9155b;

    /* renamed from: c, reason: collision with root package name */
    private Timer f9156c = null;

    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            a1.this.f9155b.a();
        }
    }

    class b extends TimerTask {
        b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            a1.this.f9155b.a();
        }
    }

    public a1(com.ironsource.mediationsdk.utils.d dVar, b1 b1Var) {
        this.f9154a = dVar;
        this.f9155b = b1Var;
    }

    private void d() {
        Timer timer = this.f9156c;
        if (timer != null) {
            timer.cancel();
            this.f9156c = null;
        }
    }

    public synchronized void a() {
        d();
        Timer timer = new Timer();
        this.f9156c = timer;
        timer.schedule(new b(), this.f9154a.b());
    }

    public void b() {
        synchronized (this) {
            d();
        }
        this.f9155b.a();
    }

    public synchronized void c() {
        d();
        Timer timer = new Timer();
        this.f9156c = timer;
        timer.schedule(new a(), this.f9154a.j());
    }
}
