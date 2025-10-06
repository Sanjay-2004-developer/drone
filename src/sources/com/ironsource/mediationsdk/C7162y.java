package com.ironsource.mediationsdk;

import com.ironsource.lifecycle.C6935f;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.Calendar;
import java.util.concurrent.TimeUnit;

/* renamed from: com.ironsource.mediationsdk.y */
/* loaded from: classes3.dex */
public class C7162y {

    /* renamed from: e */
    public static final int f17056e = -1;

    /* renamed from: a */
    private Runnable f17057a = new a();

    /* renamed from: b */
    private int f17058b;

    /* renamed from: c */
    private InterfaceC6985b f17059c;

    /* renamed from: d */
    private C6935f f17060d;

    /* renamed from: com.ironsource.mediationsdk.y$a */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            IronLog.INTERNAL.verbose("loaded ads are expired");
            if (C7162y.this.f17059c != null) {
                C7162y.this.f17059c.mo20992b();
            }
        }
    }

    public C7162y(int i2, InterfaceC6985b interfaceC6985b) {
        this.f17059c = interfaceC6985b;
        this.f17058b = i2;
    }

    /* renamed from: a */
    public void m22785a() {
        if (!m22787b() || this.f17060d == null) {
            return;
        }
        IronLog.INTERNAL.verbose("canceling expiration timer");
        this.f17060d.m20742e();
        this.f17060d = null;
    }

    /* renamed from: a */
    public void m22786a(long j2) {
        if (m22787b()) {
            long millis = TimeUnit.MINUTES.toMillis(this.f17058b) - Math.max(j2, 0L);
            if (millis <= 0) {
                IronLog.INTERNAL.verbose("no delay - onAdExpired called");
                this.f17059c.mo20992b();
                return;
            }
            m22785a();
            this.f17060d = new C6935f(millis, this.f17057a, true);
            Calendar calendar = Calendar.getInstance();
            calendar.add(14, (int) millis);
            IronLog.INTERNAL.verbose("loaded ads will expire on: " + calendar.getTime() + " in " + String.format("%.2f", Double.valueOf((millis / 1000.0d) / 60.0d)) + " minutes");
        }
    }

    /* renamed from: b */
    public boolean m22787b() {
        return this.f17058b > 0;
    }
}
