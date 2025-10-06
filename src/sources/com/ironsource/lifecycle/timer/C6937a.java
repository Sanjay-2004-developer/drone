package com.ironsource.lifecycle.timer;

import android.util.Log;
import com.ironsource.lifecycle.C6933d;
import com.ironsource.lifecycle.InterfaceC6932c;
import java.util.Timer;
import java.util.TimerTask;

/* renamed from: com.ironsource.lifecycle.timer.a */
/* loaded from: classes3.dex */
public class C6937a {

    /* renamed from: g */
    private static final String f14998g = "a";

    /* renamed from: a */
    private final C6933d f14999a;

    /* renamed from: b */
    private final Runnable f15000b;

    /* renamed from: c */
    private final C6938b f15001c;

    /* renamed from: e */
    private Timer f15003e;

    /* renamed from: d */
    private final Object f15002d = new Object();

    /* renamed from: f */
    private final InterfaceC6932c f15004f = new a();

    /* renamed from: com.ironsource.lifecycle.timer.a$a */
    class a implements InterfaceC6932c {
        a() {
        }

        @Override // com.ironsource.lifecycle.InterfaceC6932c
        /* renamed from: a */
        public void mo20712a() {
        }

        @Override // com.ironsource.lifecycle.InterfaceC6932c
        /* renamed from: b */
        public void mo20713b() {
            C6937a.this.f15001c.m20761c(System.currentTimeMillis());
            C6937a.this.m20751c();
        }

        @Override // com.ironsource.lifecycle.InterfaceC6932c
        /* renamed from: c */
        public void mo20714c() {
            C6937a.this.f15001c.m20760b(System.currentTimeMillis());
            C6937a c6937a = C6937a.this;
            c6937a.m20748b(c6937a.f15001c.m20757a());
        }

        @Override // com.ironsource.lifecycle.InterfaceC6932c
        /* renamed from: d */
        public void mo20715d() {
        }
    }

    /* renamed from: com.ironsource.lifecycle.timer.a$b */
    class b extends TimerTask {
        b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C6937a.this.f14999a.m20734b(C6937a.this.f15004f);
            C6937a.this.f15001c.m20759b();
            C6937a.this.f15000b.run();
        }
    }

    public C6937a(Runnable runnable, C6933d c6933d, C6938b c6938b) {
        this.f15000b = runnable;
        this.f14999a = c6933d;
        this.f15001c = c6938b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m20748b(long j2) {
        synchronized (this.f15002d) {
            m20751c();
            Timer timer = new Timer();
            this.f15003e = timer;
            timer.schedule(new b(), j2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m20751c() {
        synchronized (this.f15002d) {
            Timer timer = this.f15003e;
            if (timer != null) {
                timer.cancel();
                this.f15003e = null;
            }
        }
    }

    /* renamed from: a */
    public void m20754a() {
        m20755a(0L);
    }

    /* renamed from: a */
    public void m20755a(long j2) {
        if (j2 < 0) {
            Log.d(f14998g, "cannot start timer with delay < 0");
            return;
        }
        this.f14999a.m20732a(this.f15004f);
        this.f15001c.m20758a(j2);
        if (this.f14999a.m20738e()) {
            this.f15001c.m20761c(System.currentTimeMillis());
        } else {
            m20748b(j2);
        }
    }

    /* renamed from: b */
    public void m20756b() {
        m20751c();
        this.f14999a.m20734b(this.f15004f);
        this.f15001c.m20759b();
    }
}
