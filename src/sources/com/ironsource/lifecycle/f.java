package com.ironsource.lifecycle;

import java.util.Calendar;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes3.dex */
public class f implements c {

    /* renamed from: b, reason: collision with root package name */
    private Timer f9098b;

    /* renamed from: e, reason: collision with root package name */
    private long f9101e;

    /* renamed from: f, reason: collision with root package name */
    private Runnable f9102f;

    /* renamed from: a, reason: collision with root package name */
    private String f9097a = "INTERNAL";

    /* renamed from: c, reason: collision with root package name */
    private boolean f9099c = false;

    /* renamed from: d, reason: collision with root package name */
    private Long f9100d = null;

    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            f.this.f9102f.run();
        }
    }

    public f(long j2, Runnable runnable, boolean z) {
        this.f9101e = j2;
        this.f9102f = runnable;
        if (z) {
            g();
        }
    }

    private void f() {
        Timer timer = this.f9098b;
        if (timer != null) {
            timer.cancel();
            this.f9098b = null;
        }
    }

    private void h() {
        if (this.f9098b == null) {
            Timer timer = new Timer();
            this.f9098b = timer;
            timer.schedule(new a(), this.f9101e);
            Calendar.getInstance().setTimeInMillis(this.f9100d.longValue());
        }
    }

    @Override // com.ironsource.lifecycle.c
    public void a() {
    }

    @Override // com.ironsource.lifecycle.c
    public void b() {
        if (this.f9098b != null) {
            f();
        }
    }

    @Override // com.ironsource.lifecycle.c
    public void c() {
        Long l2;
        if (this.f9098b == null && (l2 = this.f9100d) != null) {
            long longValue = l2.longValue() - System.currentTimeMillis();
            this.f9101e = longValue;
            if (longValue > 0) {
                h();
            } else {
                e();
                this.f9102f.run();
            }
        }
    }

    @Override // com.ironsource.lifecycle.c
    public void d() {
    }

    public void e() {
        f();
        this.f9099c = false;
        this.f9100d = null;
        d.d().b(this);
    }

    public void g() {
        if (this.f9099c) {
            return;
        }
        this.f9099c = true;
        d.d().a(this);
        this.f9100d = Long.valueOf(System.currentTimeMillis() + this.f9101e);
        if (d.d().e()) {
            return;
        }
        h();
    }
}
