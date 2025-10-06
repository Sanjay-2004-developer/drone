package com.ironsource.mediationsdk;

import com.ironsource.mediationsdk.utils.C7142d;
import java.util.Timer;
import java.util.TimerTask;

/* renamed from: com.ironsource.mediationsdk.a1 */
/* loaded from: classes3.dex */
public class C6943a1 {

    /* renamed from: a */
    private C7142d f15047a;

    /* renamed from: b */
    private InterfaceC6987b1 f15048b;

    /* renamed from: c */
    private Timer f15049c = null;

    /* renamed from: com.ironsource.mediationsdk.a1$a */
    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C6943a1.this.f15048b.mo21177a();
        }
    }

    /* renamed from: com.ironsource.mediationsdk.a1$b */
    class b extends TimerTask {
        b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C6943a1.this.f15048b.mo21177a();
        }
    }

    public C6943a1(C7142d c7142d, InterfaceC6987b1 interfaceC6987b1) {
        this.f15047a = c7142d;
        this.f15048b = interfaceC6987b1;
    }

    /* renamed from: d */
    private void m20786d() {
        Timer timer = this.f15049c;
        if (timer != null) {
            timer.cancel();
            this.f15049c = null;
        }
    }

    /* renamed from: a */
    public synchronized void m20787a() {
        m20786d();
        Timer timer = new Timer();
        this.f15049c = timer;
        timer.schedule(new b(), this.f15047a.m22592b());
    }

    /* renamed from: b */
    public void m20788b() {
        synchronized (this) {
            m20786d();
        }
        this.f15048b.mo21177a();
    }

    /* renamed from: c */
    public synchronized void m20789c() {
        m20786d();
        Timer timer = new Timer();
        this.f15049c = timer;
        timer.schedule(new a(), this.f15047a.m22600j());
    }
}
