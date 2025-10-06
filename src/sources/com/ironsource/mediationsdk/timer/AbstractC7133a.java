package com.ironsource.mediationsdk.timer;

import java.util.Timer;
import java.util.TimerTask;

/* renamed from: com.ironsource.mediationsdk.timer.a */
/* loaded from: classes3.dex */
public abstract class AbstractC7133a<T> {

    /* renamed from: a */
    private Timer f16680a;

    /* renamed from: b */
    protected long f16681b;

    /* renamed from: c */
    protected T f16682c;

    /* renamed from: com.ironsource.mediationsdk.timer.a$a */
    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            AbstractC7133a.this.mo22501b();
        }
    }

    public AbstractC7133a() {
    }

    public AbstractC7133a(long j2) {
        this.f16681b = j2;
    }

    /* renamed from: a */
    protected void m22499a(T t) {
        if (m22500a() || t == null) {
            return;
        }
        this.f16682c = t;
        m22502c();
        Timer timer = new Timer();
        this.f16680a = timer;
        timer.schedule(new a(), this.f16681b);
    }

    /* renamed from: a */
    protected boolean m22500a() {
        return this.f16681b <= 0;
    }

    /* renamed from: b */
    protected abstract void mo22501b();

    /* renamed from: c */
    protected void m22502c() {
        Timer timer = this.f16680a;
        if (timer != null) {
            timer.cancel();
            this.f16680a = null;
        }
    }

    /* renamed from: d */
    public void m22503d() {
        this.f16682c = null;
    }
}
