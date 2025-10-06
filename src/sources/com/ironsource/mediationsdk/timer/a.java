package com.ironsource.mediationsdk.timer;

import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes3.dex */
public abstract class a<T> {

    /* renamed from: a, reason: collision with root package name */
    private Timer f10532a;

    /* renamed from: b, reason: collision with root package name */
    protected long f10533b;

    /* renamed from: c, reason: collision with root package name */
    protected T f10534c;

    /* renamed from: com.ironsource.mediationsdk.timer.a$a, reason: collision with other inner class name */
    class C0236a extends TimerTask {
        C0236a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            a.this.b();
        }
    }

    public a() {
    }

    public a(long j2) {
        this.f10533b = j2;
    }

    protected void a(T t) {
        if (a() || t == null) {
            return;
        }
        this.f10534c = t;
        c();
        Timer timer = new Timer();
        this.f10532a = timer;
        timer.schedule(new C0236a(), this.f10533b);
    }

    protected boolean a() {
        return this.f10533b <= 0;
    }

    protected abstract void b();

    protected void c() {
        Timer timer = this.f10532a;
        if (timer != null) {
            timer.cancel();
            this.f10532a = null;
        }
    }

    public void d() {
        this.f10534c = null;
    }
}
