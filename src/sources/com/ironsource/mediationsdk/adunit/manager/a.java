package com.ironsource.mediationsdk.adunit.manager;

import com.ironsource.mediationsdk.logger.IronLog;
import java.util.Timer;
import java.util.TimerTask;
import k.a;

/* loaded from: classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final k.a f9220a;

    /* renamed from: b, reason: collision with root package name */
    private final g f9221b;

    /* renamed from: c, reason: collision with root package name */
    private final com.ironsource.lifecycle.timer.a f9222c = b();

    /* renamed from: d, reason: collision with root package name */
    private Timer f9223d;

    /* renamed from: com.ironsource.mediationsdk.adunit.manager.a$a, reason: collision with other inner class name */
    class RunnableC0220a implements Runnable {
        RunnableC0220a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f9221b.a();
        }
    }

    class b extends TimerTask {
        b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            a.this.f9221b.a();
        }
    }

    public a(k.a aVar, g gVar) {
        this.f9220a = aVar;
        this.f9221b = gVar;
    }

    private void a(long j2) {
        this.f9222c.a(j2);
    }

    private com.ironsource.lifecycle.timer.a b() {
        return new com.ironsource.lifecycle.timer.a(new RunnableC0220a(), com.ironsource.lifecycle.d.d(), new com.ironsource.lifecycle.timer.b());
    }

    private void b(long j2) {
        h();
        Timer timer = new Timer();
        this.f9223d = timer;
        timer.schedule(new b(), j2);
    }

    private void g() {
        this.f9222c.b();
    }

    private void h() {
        Timer timer = this.f9223d;
        if (timer != null) {
            timer.cancel();
            this.f9223d = null;
        }
    }

    public void a() {
        if (this.f9220a.a() == a.EnumC0316a.MANUAL_WITH_AUTOMATIC_RELOAD) {
            g();
        }
    }

    public void c() {
        if (this.f9220a.e()) {
            IronLog.INTERNAL.verbose();
            b(this.f9220a.c());
        }
    }

    public void d() {
        if (this.f9220a.a() == a.EnumC0316a.AUTOMATIC_LOAD_AFTER_CLOSE) {
            IronLog.INTERNAL.verbose();
            b(this.f9220a.d());
        }
    }

    public void e() {
        if (this.f9220a.e()) {
            IronLog.INTERNAL.verbose();
            b(0L);
        }
    }

    public void f() {
        if (this.f9220a.a() == a.EnumC0316a.AUTOMATIC_LOAD_WHILE_SHOW) {
            IronLog.INTERNAL.verbose();
            b(this.f9220a.d());
        }
    }

    public void i() {
        if (this.f9220a.a() != a.EnumC0316a.MANUAL_WITH_AUTOMATIC_RELOAD || this.f9220a.b() <= 0) {
            return;
        }
        IronLog.INTERNAL.verbose();
        a(this.f9220a.b());
    }
}
