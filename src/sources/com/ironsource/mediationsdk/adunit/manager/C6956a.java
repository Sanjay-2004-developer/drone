package com.ironsource.mediationsdk.adunit.manager;

import com.ironsource.lifecycle.C6933d;
import com.ironsource.lifecycle.timer.C6937a;
import com.ironsource.lifecycle.timer.C6938b;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.Timer;
import java.util.TimerTask;
import p432k.C8747a;

/* renamed from: com.ironsource.mediationsdk.adunit.manager.a */
/* loaded from: classes3.dex */
public class C6956a {

    /* renamed from: a */
    private final C8747a f15164a;

    /* renamed from: b */
    private final InterfaceC6962g f15165b;

    /* renamed from: c */
    private final C6937a f15166c = m20886b();

    /* renamed from: d */
    private Timer f15167d;

    /* renamed from: com.ironsource.mediationsdk.adunit.manager.a$a */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C6956a.this.f15165b.mo20902a();
        }
    }

    /* renamed from: com.ironsource.mediationsdk.adunit.manager.a$b */
    class b extends TimerTask {
        b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C6956a.this.f15165b.mo20902a();
        }
    }

    public C6956a(C8747a c8747a, InterfaceC6962g interfaceC6962g) {
        this.f15164a = c8747a;
        this.f15165b = interfaceC6962g;
    }

    /* renamed from: a */
    private void m20885a(long j2) {
        this.f15166c.m20755a(j2);
    }

    /* renamed from: b */
    private C6937a m20886b() {
        return new C6937a(new a(), C6933d.m20729d(), new C6938b());
    }

    /* renamed from: b */
    private void m20887b(long j2) {
        m20889h();
        Timer timer = new Timer();
        this.f15167d = timer;
        timer.schedule(new b(), j2);
    }

    /* renamed from: g */
    private void m20888g() {
        this.f15166c.m20756b();
    }

    /* renamed from: h */
    private void m20889h() {
        Timer timer = this.f15167d;
        if (timer != null) {
            timer.cancel();
            this.f15167d = null;
        }
    }

    /* renamed from: a */
    public void m20890a() {
        if (this.f15164a.m29316a() == C8747a.a.MANUAL_WITH_AUTOMATIC_RELOAD) {
            m20888g();
        }
    }

    /* renamed from: c */
    public void m20891c() {
        if (this.f15164a.m29320e()) {
            IronLog.INTERNAL.verbose();
            m20887b(this.f15164a.m29318c());
        }
    }

    /* renamed from: d */
    public void m20892d() {
        if (this.f15164a.m29316a() == C8747a.a.AUTOMATIC_LOAD_AFTER_CLOSE) {
            IronLog.INTERNAL.verbose();
            m20887b(this.f15164a.m29319d());
        }
    }

    /* renamed from: e */
    public void m20893e() {
        if (this.f15164a.m29320e()) {
            IronLog.INTERNAL.verbose();
            m20887b(0L);
        }
    }

    /* renamed from: f */
    public void m20894f() {
        if (this.f15164a.m29316a() == C8747a.a.AUTOMATIC_LOAD_WHILE_SHOW) {
            IronLog.INTERNAL.verbose();
            m20887b(this.f15164a.m29319d());
        }
    }

    /* renamed from: i */
    public void m20895i() {
        if (this.f15164a.m29316a() != C8747a.a.MANUAL_WITH_AUTOMATIC_RELOAD || this.f15164a.m29317b() <= 0) {
            return;
        }
        IronLog.INTERNAL.verbose();
        m20885a(this.f15164a.m29317b());
    }
}
