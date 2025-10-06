package com.ironsource.lifecycle;

import java.util.Calendar;
import java.util.Timer;
import java.util.TimerTask;

/* renamed from: com.ironsource.lifecycle.f */
/* loaded from: classes3.dex */
public class C6935f implements InterfaceC6932c {

    /* renamed from: b */
    private Timer f14991b;

    /* renamed from: e */
    private long f14994e;

    /* renamed from: f */
    private Runnable f14995f;

    /* renamed from: a */
    private String f14990a = "INTERNAL";

    /* renamed from: c */
    private boolean f14992c = false;

    /* renamed from: d */
    private Long f14993d = null;

    /* renamed from: com.ironsource.lifecycle.f$a */
    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C6935f.this.f14995f.run();
        }
    }

    public C6935f(long j2, Runnable runnable, boolean z) {
        this.f14994e = j2;
        this.f14995f = runnable;
        if (z) {
            m20743g();
        }
    }

    /* renamed from: f */
    private void m20740f() {
        Timer timer = this.f14991b;
        if (timer != null) {
            timer.cancel();
            this.f14991b = null;
        }
    }

    /* renamed from: h */
    private void m20741h() {
        if (this.f14991b == null) {
            Timer timer = new Timer();
            this.f14991b = timer;
            timer.schedule(new a(), this.f14994e);
            Calendar.getInstance().setTimeInMillis(this.f14993d.longValue());
        }
    }

    @Override // com.ironsource.lifecycle.InterfaceC6932c
    /* renamed from: a */
    public void mo20712a() {
    }

    @Override // com.ironsource.lifecycle.InterfaceC6932c
    /* renamed from: b */
    public void mo20713b() {
        if (this.f14991b != null) {
            m20740f();
        }
    }

    @Override // com.ironsource.lifecycle.InterfaceC6932c
    /* renamed from: c */
    public void mo20714c() {
        Long l2;
        if (this.f14991b == null && (l2 = this.f14993d) != null) {
            long longValue = l2.longValue() - System.currentTimeMillis();
            this.f14994e = longValue;
            if (longValue > 0) {
                m20741h();
            } else {
                m20742e();
                this.f14995f.run();
            }
        }
    }

    @Override // com.ironsource.lifecycle.InterfaceC6932c
    /* renamed from: d */
    public void mo20715d() {
    }

    /* renamed from: e */
    public void m20742e() {
        m20740f();
        this.f14992c = false;
        this.f14993d = null;
        C6933d.m20729d().m20734b(this);
    }

    /* renamed from: g */
    public void m20743g() {
        if (this.f14992c) {
            return;
        }
        this.f14992c = true;
        C6933d.m20729d().m20732a(this);
        this.f14993d = Long.valueOf(System.currentTimeMillis() + this.f14994e);
        if (C6933d.m20729d().m20738e()) {
            return;
        }
        m20741h();
    }
}
