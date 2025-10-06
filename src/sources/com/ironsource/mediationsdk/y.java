package com.ironsource.mediationsdk;

import com.ironsource.mediationsdk.logger.IronLog;
import java.util.Calendar;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class y {

    /* renamed from: e, reason: collision with root package name */
    public static final int f10740e = -1;

    /* renamed from: a, reason: collision with root package name */
    private Runnable f10741a = new a();

    /* renamed from: b, reason: collision with root package name */
    private int f10742b;

    /* renamed from: c, reason: collision with root package name */
    private b f10743c;

    /* renamed from: d, reason: collision with root package name */
    private com.ironsource.lifecycle.f f10744d;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            IronLog.INTERNAL.verbose("loaded ads are expired");
            if (y.this.f10743c != null) {
                y.this.f10743c.b();
            }
        }
    }

    public y(int i2, b bVar) {
        this.f10743c = bVar;
        this.f10742b = i2;
    }

    public void a() {
        if (!b() || this.f10744d == null) {
            return;
        }
        IronLog.INTERNAL.verbose("canceling expiration timer");
        this.f10744d.e();
        this.f10744d = null;
    }

    public void a(long j2) {
        if (b()) {
            long millis = TimeUnit.MINUTES.toMillis(this.f10742b) - Math.max(j2, 0L);
            if (millis <= 0) {
                IronLog.INTERNAL.verbose("no delay - onAdExpired called");
                this.f10743c.b();
                return;
            }
            a();
            this.f10744d = new com.ironsource.lifecycle.f(millis, this.f10741a, true);
            Calendar calendar = Calendar.getInstance();
            calendar.add(14, (int) millis);
            IronLog.INTERNAL.verbose("loaded ads will expire on: " + calendar.getTime() + " in " + String.format("%.2f", Double.valueOf((millis / 1000.0d) / 60.0d)) + " minutes");
        }
    }

    public boolean b() {
        return this.f10742b > 0;
    }
}
